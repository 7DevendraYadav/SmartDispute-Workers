package com.cg.smartdispute.dto;

import java.sql.Time;
import java.util.Date;


public class CentralTransactionDetailDTO {

  //	@Id
//	@GeneratedValue(strategy= GenerationType.IDENTITY)
  //@Column(name="id")
  private Long id;
  //@Column(name="tran_id")
  private Long tranId;
  //@Column(name="tran_amt")
  private Double tranAmt;
  //@Column(name="tran_dt")
  private Date tranDt;
  //@Column(name="tran_time")
  private Time tranTime;
  //@Column(name="tran_desc")
  private String tranDesc;
  //@Column(name="fraud_ind")
  private String fraudInd;
  //@Column(name="acct_no")
  private Long acctNo;
  //@Column(name = "created_on")
  private Date createdOn;
  //@Column(name = "created_by")
  private String createdBy;
  //@Column(name = "last_updated_on")
  private Date lastUpdatedOn;
  //@Column(name = "last_updated_By")
  private String lastUpdatedBy;
  //@Column(name="ref_no")
  private Long refNo;
  //@Column(name="mer_name")
  private String merchantName;
  //@Column(name="mer_category")
  private String merchantCategory;
  //@Column(name="comm_source")
  private String communicationSource;
  //@Column(name = "request_date")
  private Date requestDate;
  //@Column(name="auth_code")
  private Long authCode;
  //@Column(name="arn")
  private Long arn;

  //@Column(name="mer_description")
  private String merchantDescription;

  //@Column(name="posted_date")
  private Date postedDate;

  //@Column(name="post_amount")
  private Double disputeAmount;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getTranId() {
    return tranId;
  }

  public void setTranId(Long tranId) {
    this.tranId = tranId;
  }

  public Double getTranAmt() {
    return tranAmt;
  }

  public void setTranAmt(Double tranAmt) {
    this.tranAmt = tranAmt;
  }

  public Date getTranDt() {
    return tranDt;
  }

  public void setTranDt(Date tranDt) {
    this.tranDt = tranDt;
  }

  public Time getTranTime() {
    return tranTime;
  }

  public void setTranTime(Time tranTime) {
    this.tranTime = tranTime;
  }

  public String getTranDesc() {
    return tranDesc;
  }

  public void setTranDesc(String tranDesc) {
    this.tranDesc = tranDesc;
  }

  public String getFraudInd() {
    return fraudInd;
  }

  public void setFraudInd(String fraudInd) {
    this.fraudInd = fraudInd;
  }

  public Long getAcctNo() {
    return acctNo;
  }

  public void setAcctNo(Long acctNo) {
    this.acctNo = acctNo;
  }

  public Date getCreatedOn() {
    return createdOn;
  }

  public void setCreatedOn(Date createdOn) {
    this.createdOn = createdOn;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public Date getLastUpdatedOn() {
    return lastUpdatedOn;
  }

  public void setLastUpdatedOn(Date lastUpdatedOn) {
    this.lastUpdatedOn = lastUpdatedOn;
  }

  public String getLastUpdatedBy() {
    return lastUpdatedBy;
  }

  public void setLastUpdatedBy(String lastUpdatedBy) {
    this.lastUpdatedBy = lastUpdatedBy;
  }

  public Long getRefNo() {
    return refNo;
  }

  public void setRefNo(Long refNo) {
    this.refNo = refNo;
  }

  public String getMerchantName() {
    return merchantName;
  }

  public void setMerchantName(String merchantName) {
    this.merchantName = merchantName;
  }

  public String getMerchantCategory() {
    return merchantCategory;
  }

  public void setMerchantCategory(String merchantCategory) {
    this.merchantCategory = merchantCategory;
  }

  public String getCommunicationSource() {
    return communicationSource;
  }

  public void setCommunicationSource(String communicationSource) {
    this.communicationSource = communicationSource;
  }

  public Date getRequestDate() {
    return requestDate;
  }

  public void setRequestDate(Date requestDate) {
    this.requestDate = requestDate;
  }

  public Long getAuthCode() {
    return authCode;
  }

  public void setAuthCode(Long authCode) {
    this.authCode = authCode;
  }

  public Long getArn() {
    return arn;
  }

  public void setArn(Long arn) {
    this.arn = arn;
  }

  public String getMerchantDescription() {
    return merchantDescription;
  }

  public void setMerchantDescription(String merchantDescription) {
    this.merchantDescription = merchantDescription;
  }

  public Date getPostedDate() {
    return postedDate;
  }

  public void setPostedDate(Date postedDate) {
    this.postedDate = postedDate;
  }

  public Double getDisputeAmount() {
    return disputeAmount;
  }

  public void setDisputeAmount(Double disputeAmount) {
    this.disputeAmount = disputeAmount;
  }
}
