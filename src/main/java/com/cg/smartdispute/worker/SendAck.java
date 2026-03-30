package com.cg.smartdispute.worker;

import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class SendAck {


  @JobWorker(name = "sendAck", type = "sendAck", autoComplete = false)
  public void sendConfirm(ActivatedJob job, JobClient jobClient) {
    System.out.println("Sending Acknowledgement..!!!");
    Map<String, Object>  variable=job.getVariablesAsMap();
    if(variable.get("caseId")!=null) {
      System.out.println("Request Completed!!!");
    }
    jobClient.newCompleteCommand(job.getKey()).variables(job.getVariables()).send().join();
  }

}
