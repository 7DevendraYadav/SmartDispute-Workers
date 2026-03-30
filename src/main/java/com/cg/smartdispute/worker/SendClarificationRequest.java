package com.cg.smartdispute.worker;

import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class SendClarificationRequest {

  @JobWorker(name = "sendClarificationRequest", type = "sendClarificationRequest", autoComplete = false)
  public void sendConfirm(ActivatedJob job, JobClient jobClient) {
    System.out.println("send Clarification Request..!!!");
    Map<String, Object> variable=job.getVariablesAsMap();
    if(variable.get("caseId")!=null) {
      System.out.println("Provide Information on :- http://localhost:4200/customer/" + variable.get("caseId").toString() + "/post-info");
    }
    jobClient.newCompleteCommand(job.getKey()).variables(job.getVariables()).send().join();

  }
}