package com.cg.smartdispute.worker;

import com.cg.smartdispute.model.DisputeQualify;
import com.cg.smartdispute.model.SmartDisputeDetail;
import com.cg.smartdispute.repo.SmartDisputeDetailRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import java.time.LocalTime;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class QualifyDispute {

  @Autowired
  SmartDisputeDetailRepo smartDisputeDetailRepo;


  @JobWorker(type = "qualifyDispute", autoComplete = false)
  public void handleDuplicateCheck(final JobClient client, final ActivatedJob job) {

    Map<String, Object> variables = job.getVariablesAsMap();

    ObjectMapper objectMapper = new ObjectMapper();
    objectMapper.registerModule(new JavaTimeModule());
    SmartDisputeDetail smartDisputeDetail = objectMapper.convertValue(variables,
        SmartDisputeDetail.class);

    Optional<SmartDisputeDetail> smartDisputeDetail1 = smartDisputeDetailRepo.findById(
        smartDisputeDetail.getId());
    smartDisputeDetail1.ifPresent(
        disputeDetail -> BeanUtils.copyProperties(disputeDetail, smartDisputeDetail));
    smartDisputeDetail.setStatus("claim");

    DisputeQualify disputeQualify = new DisputeQualify(
        smartDisputeDetail.getDisputeReason(), "", smartDisputeDetail.getDisputeCategory(),
        smartDisputeDetail.getLastExpectedReceiptDate(),
        LocalTime.now(), "",
        smartDisputeDetail.getContactMerchant(), smartDisputeDetail.getWhatNotReceived(),
        smartDisputeDetail.getIsFraud(), smartDisputeDetail.getAmount(),
        smartDisputeDetail.getRiskAssessment(), smartDisputeDetail.getAuthorizationNeeded());

    smartDisputeDetail.setDisputeQualify(disputeQualify);
    smartDisputeDetailRepo.saveAndFlush(smartDisputeDetail);
    client.newCompleteCommand(job.getKey()).variables(variables).send().join();
  }
}
