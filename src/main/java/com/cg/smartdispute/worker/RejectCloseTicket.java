package com.cg.smartdispute.worker;

import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import org.springframework.stereotype.Component;

@Component
public class RejectCloseTicket {


  @JobWorker(name = "rejectClose", type = "rejectClose", autoComplete = false)
  public void sendConfirm(ActivatedJob job, JobClient jobClient) {
    System.out.println("Reject closed..!!!");

    jobClient.newCompleteCommand(job.getKey()).variables(job.getVariables()).send().join();

  }


}
