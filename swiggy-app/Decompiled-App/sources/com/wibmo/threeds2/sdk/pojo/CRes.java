package com.wibmo.threeds2.sdk.pojo;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CRes implements Serializable {
    private static final long serialVersionUID = 1;
    private String acsCounterAtoS;
    private String acsHTML;
    private String acsHTMLRefresh;
    private String acsTransID;
    private String acsUiType;
    private String challengeAddInfo;
    private String challengeCompletionInd;
    private String challengeDataEntry;
    private String challengeInfoHeader;
    private String challengeInfoLabel;
    private String challengeInfoText;
    private String challengeInfoTextIndicator;
    private List<Map<String, String>> challengeSelectInfo;
    private String expandInfoLabel;
    private String expandInfoText;
    private ImageInfo issuerImage;
    private List<AccountAndMessageInfo> messageExtension;
    private String messageType;
    private String messageVersion;
    private String oobAppLabel;
    private String oobAppURL;
    private String oobContinueLabel;
    private ImageInfo psImage;
    private String resendInformationLabel;
    private String sdkTransID;
    private String submitAuthenticationLabel;
    private String threeDSServerTransID;
    private String transStatus;
    private String whitelistingInfoText;
    private String whyInfoLabel;
    private String whyInfoText;

    public String getAcsCounterAtoS() {
        return this.acsCounterAtoS;
    }

    public String getAcsHTML() {
        return this.acsHTML;
    }

    public String getAcsHTMLRefreshHTML() {
        return this.acsHTMLRefresh;
    }

    public String getAcsTransID() {
        return this.acsTransID;
    }

    public String getAcsUiType() {
        return this.acsUiType;
    }

    public String getChallengeAddInfo() {
        return this.challengeAddInfo;
    }

    public String getChallengeCompletionInd() {
        return this.challengeCompletionInd;
    }

    public String getChallengeDataEntry() {
        return this.challengeDataEntry;
    }

    public String getChallengeInfoHeader() {
        String str;
        return (this.acsUiType.equals("01") && ((str = this.challengeInfoHeader) == null || str.isEmpty())) ? "Purchase Authentication" : this.challengeInfoHeader;
    }

    public String getChallengeInfoLabel() {
        String str;
        return (this.acsUiType.equals("01") && ((str = this.challengeInfoLabel) == null || str.isEmpty())) ? "Enter your OTP code below:" : this.challengeInfoLabel;
    }

    public String getChallengeInfoText() {
        return this.challengeInfoText;
    }

    public String getChallengeInfoTextIndicator() {
        return this.challengeInfoTextIndicator;
    }

    public List<Map<String, String>> getChallengeSelectInfo() {
        return this.challengeSelectInfo;
    }

    public String getExpandInfoLabel() {
        return this.expandInfoLabel;
    }

    public String getExpandInfoText() {
        return this.expandInfoText;
    }

    public ImageInfo getIssuerImage() {
        return this.issuerImage;
    }

    public List<AccountAndMessageInfo> getMessageExtension() {
        return this.messageExtension;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getMessageVersion() {
        return this.messageVersion;
    }

    public String getOobAppLabel() {
        return this.oobAppLabel;
    }

    public String getOobAppURL() {
        return this.oobAppURL;
    }

    public String getOobContinueLabel() {
        return this.oobContinueLabel;
    }

    public ImageInfo getPsImage() {
        return this.psImage;
    }

    public String getResendInformationLabel() {
        return this.resendInformationLabel;
    }

    public String getSdkTransID() {
        return this.sdkTransID;
    }

    public String getSubmitAuthenticationLabel() {
        String str;
        return (this.acsUiType.equals("01") && ((str = this.submitAuthenticationLabel) == null || str.isEmpty())) ? "Submit" : this.submitAuthenticationLabel;
    }

    public String getThreeDSServerTransID() {
        return this.threeDSServerTransID;
    }

    public String getTransStatus() {
        return this.transStatus;
    }

    public String getWhitelistingInfoText() {
        return this.whitelistingInfoText;
    }

    public String getWhyInfoLabel() {
        return this.whyInfoLabel;
    }

    public String getWhyInfoText() {
        return this.whyInfoText;
    }

    public void setAcsCounterAtoS(String str) {
        this.acsCounterAtoS = str;
    }

    public void setAcsHTML(String str) {
        this.acsHTML = str;
    }

    public void setAcsHTMLRefresh(String str) {
        this.acsHTMLRefresh = str;
    }

    public void setAcsTransID(String str) {
        this.acsTransID = str;
    }

    public void setAcsUiType(String str) {
        this.acsUiType = str;
    }

    public void setChallengeAddInfo(String str) {
        this.challengeAddInfo = str;
    }

    public void setChallengeCompletionInd(String str) {
        this.challengeCompletionInd = str;
    }

    public void setChallengeDataEntry(String str) {
        this.challengeDataEntry = str;
    }

    public void setChallengeInfoHeader(String str) {
        this.challengeInfoHeader = str;
    }

    public void setChallengeInfoLabel(String str) {
        this.challengeInfoLabel = str;
    }

    public void setChallengeInfoText(String str) {
        this.challengeInfoText = str;
    }

    public void setChallengeInfoTextIndicator(String str) {
        this.challengeInfoTextIndicator = str;
    }

    public void setChallengeSelectInfo(List<Map<String, String>> list) {
        this.challengeSelectInfo = list;
    }

    public void setExpandInfoLabel(String str) {
        this.expandInfoLabel = str;
    }

    public void setExpandInfoText(String str) {
        this.expandInfoText = str;
    }

    public void setIssuerImage(ImageInfo imageInfo) {
        this.issuerImage = imageInfo;
    }

    public void setMessageExtension(List<AccountAndMessageInfo> list) {
        this.messageExtension = list;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setMessageVersion(String str) {
        this.messageVersion = str;
    }

    public void setOobAppLabel(String str) {
        this.oobAppLabel = str;
    }

    public void setOobAppURL(String str) {
        this.oobAppURL = str;
    }

    public void setOobContinueLabel(String str) {
        this.oobContinueLabel = str;
    }

    public void setPsImage(ImageInfo imageInfo) {
        this.psImage = imageInfo;
    }

    public void setResendInformationLabel(String str) {
        this.resendInformationLabel = str;
    }

    public void setSdkTransID(String str) {
        this.sdkTransID = str;
    }

    public void setSubmitAuthenticationLabel(String str) {
        this.submitAuthenticationLabel = str;
    }

    public void setThreeDSServerTransID(String str) {
        this.threeDSServerTransID = str;
    }

    public void setTransStatus(String str) {
        this.transStatus = str;
    }

    public void setWhitelistingInfoText(String str) {
        this.whitelistingInfoText = str;
    }

    public void setWhyInfoLabel(String str) {
        this.whyInfoLabel = str;
    }

    public void setWhyInfoText(String str) {
        this.whyInfoText = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CRes{threeDSServerTransID=");
        sb.append(this.threeDSServerTransID);
        sb.append(", acsTransID=");
        sb.append(this.acsTransID);
        sb.append(", acsHTML=");
        sb.append(this.acsHTML);
        sb.append(", acsUiType=");
        sb.append(this.acsUiType);
        sb.append(", challengeAddInfo=");
        sb.append(this.challengeAddInfo);
        sb.append(", challengeDataEntry=");
        sb.append(this.challengeDataEntry);
        sb.append(", challengeCompletionInd=");
        sb.append(this.challengeCompletionInd);
        sb.append(", challengeInfoHeader=");
        sb.append(this.challengeInfoHeader);
        sb.append(", challengeInfoLabel=");
        sb.append(this.challengeInfoLabel);
        sb.append(", challengeInfoText=");
        sb.append(this.challengeInfoText);
        sb.append(", challengeInfoTextIndicator=");
        sb.append(this.challengeInfoTextIndicator);
        sb.append(", challengeSelectInfo=");
        sb.append(this.challengeSelectInfo);
        sb.append(", expandInfoLabel1=");
        sb.append(this.expandInfoLabel);
        sb.append(", expandInfoText1=");
        sb.append(this.expandInfoText);
        sb.append(", issuerImage=");
        sb.append(this.issuerImage);
        sb.append(", messageExtension=");
        sb.append(this.messageExtension);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", messageVersion=");
        sb.append(this.messageVersion);
        sb.append(", oobAppURL=");
        sb.append(this.oobAppURL);
        sb.append(", oobAppLabel=");
        sb.append(this.oobAppLabel);
        sb.append(", oobContinueLabel=");
        sb.append(this.oobContinueLabel);
        sb.append(", psImage=");
        sb.append(this.psImage);
        sb.append(", resendInformationLabel=");
        sb.append(this.resendInformationLabel);
        sb.append(", sdkTransID=");
        sb.append(this.sdkTransID);
        sb.append(", submitAuthenticationLabel=");
        sb.append(this.submitAuthenticationLabel);
        sb.append(", transStatus=");
        sb.append(this.transStatus);
        sb.append(", whyInfoLabel1=");
        sb.append(this.whyInfoLabel);
        sb.append(", whyInfoText1=");
        sb.append(this.whyInfoText);
        sb.append(", acsCounterAtoS=");
        return l.t(sb, this.acsCounterAtoS, '}');
    }
}
