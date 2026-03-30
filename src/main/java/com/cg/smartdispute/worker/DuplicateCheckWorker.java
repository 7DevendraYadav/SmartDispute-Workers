package com.cg.smartdispute.worker;

import com.cg.smartdispute.dto.CentralCustomerDetailDTO;
import com.cg.smartdispute.dto.CentralTransactionDetailDTO;
import com.cg.smartdispute.model.TransactionDetail;
import com.cg.smartdispute.repo.SmartDisputeDetailRepo;
import com.cg.smartdispute.repo.TransactionDetailRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DuplicateCheckWorker {

  @Autowired
  private TransactionDetailRepo transactionDetailRepo;

  @Autowired
  private SmartDisputeDetailRepo smartDisputeDetailRepo;
//
//  @JobWorker(type = "check-duplicate-transaction", autoComplete = false)
//  public void handleDuplicateCheck(final JobClient client, final ActivatedJob job) {
//
//    Map<String, Object> variables = job.getVariablesAsMap();
//
//    ObjectMapper objectMapper = new ObjectMapper();
//    CentralCustomerDetailDTO customerDetailDTO = objectMapper.convertValue(
//        variables.get("customerDetail"), CentralCustomerDetailDTO.class);
//    boolean isDuplicate = false;
//    if (customerDetailDTO != null && customerDetailDTO.getTransactions() != null
//        && !customerDetailDTO.getTransactions().isEmpty()) {
//      for (CentralTransactionDetailDTO transactionDetailDTO : customerDetailDTO.getTransactions()) {
//        Integer count = transactionDetailRepo.countByTranId(transactionDetailDTO.getTranId());
//        if (count > 1) {
//          isDuplicate = true;
//          break;
//        }
//      }
//    }
//    variables.put("isDuplicate", isDuplicate);
//    client.newCompleteCommand(job.getKey()).variables(variables).send().join();
//  }

  @JobWorker(type = "check-duplicate-transaction")
  public void handleDuplicateCheck(final JobClient client, final ActivatedJob job) {
    Map<String, Object> variables = job.getVariablesAsMap();
    System.out.println("i am generating variables:" + variables);
    List<TransactionDetail> transactions =
        null != transactionDetailRepo.findAll() ? transactionDetailRepo.findAll()
            : new ArrayList<>();
    boolean isDuplicate = false;
    for (TransactionDetail transaction : transactions) {
      Integer count = transactionDetailRepo.countByTranId(transaction.getTranId());
      System.out.println("Count:: " + count);
      if (count > 1) {
        isDuplicate = true;
        break;
      }
    }
    variables.put("isDuplicate", isDuplicate);
    client.newCompleteCommand(job.getKey()).variables(variables).send().join();
  }
}
