package com.wibmo.threeds2.sdk.pojo;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CReq implements Serializable {
    private static final long serialVersionUID = 1;
    private String acsTransID;
    private String challengeCancel;
    private String challengeDataEntry;
    private String challengeHTMLDataEntry;
    private String challengeNoEntry;
    private String challengeWindowSize;
    private List<AccountAndMessageInfo> messageExtension;
    private String messageType;
    private String messageVersion;
    private String notificationURL;
    private Boolean oobContinue = null;
    private String resendChallenge;
    private String sdkCounterStoA;
    private String sdkTransID;
    private String threeDSRequestorAppURL;
    private String threeDSServerTransID;
    private String whitelistingDataEntry;

    public String getAcsTransID() {
        return this.acsTransID;
    }

    public String getChallengeCancel() {
        return this.challengeCancel;
    }

    public String getChallengeDataEntry() {
        return this.challengeDataEntry;
    }

    public String getChallengeHTMLDataEntry() {
        return this.challengeHTMLDataEntry;
    }

    public String getChallengeNoEntry() {
        return this.challengeNoEntry;
    }

    public String getChallengeWindowSize() {
        return this.challengeWindowSize;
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

    public String getNotificationURL() {
        return this.notificationURL;
    }

    public Boolean getOobContinue() {
        return this.oobContinue;
    }

    public String getResendChallenge() {
        return this.resendChallenge;
    }

    public String getSdkCounterStoA() {
        return this.sdkCounterStoA;
    }

    public String getSdkTransID() {
        return this.sdkTransID;
    }

    public String getThreeDSRequestorAppURL() {
        return this.threeDSRequestorAppURL;
    }

    public String getThreeDSServerTransID() {
        return this.threeDSServerTransID;
    }

    public String getWhitelistingDataEntry() {
        return this.whitelistingDataEntry;
    }

    public void setAcsTransID(String str) {
        this.acsTransID = str;
    }

    public void setChallengeCancel(String str) {
        this.challengeCancel = str;
    }

    public void setChallengeDataEntry(String str) {
        this.challengeDataEntry = str;
    }

    public void setChallengeHTMLDataEntry(String str) {
        this.challengeHTMLDataEntry = str;
    }

    public void setChallengeNoEntry(String str) {
        this.challengeNoEntry = str;
    }

    public void setChallengeWindowSize(String str) {
        this.challengeWindowSize = str;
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

    public void setNotificationURL(String str) {
        this.notificationURL = str;
    }

    public void setOobContinue(Boolean bool) {
        this.oobContinue = bool;
    }

    public void setResendChallenge(String str) {
        this.resendChallenge = str;
    }

    public void setSdkCounterStoA(String str) {
        this.sdkCounterStoA = str;
    }

    public void setSdkTransID(String str) {
        this.sdkTransID = str;
    }

    public void setThreeDSRequestorAppURL(String str) {
        this.threeDSRequestorAppURL = str;
    }

    public void setThreeDSServerTransID(String str) {
        this.threeDSServerTransID = str;
    }

    public void setWhitelistingDataEntry(String str) {
        this.whitelistingDataEntry = str;
    }

    public String toString() {
        boolean zBooleanValue = this.oobContinue.booleanValue();
        String str = this.threeDSServerTransID;
        if (!zBooleanValue) {
            StringBuilder sbV = w.v("CReq{threeDSServerTransID=", str, ", acsTransID=");
            sbV.append(this.acsTransID);
            sbV.append(", challengeCancel=");
            sbV.append(this.challengeCancel);
            sbV.append(", challengeDataEntry=");
            sbV.append(this.challengeDataEntry);
            sbV.append(", challengeHTMLDataEntry=");
            sbV.append(this.challengeHTMLDataEntry);
            sbV.append(", challengeWindowSize=");
            sbV.append(this.challengeWindowSize);
            sbV.append(", messageExtension=");
            sbV.append(this.messageExtension);
            sbV.append(", messageType=");
            sbV.append(this.messageType);
            sbV.append(", messageVersion=");
            sbV.append(this.messageVersion);
            sbV.append(", notificationURL=");
            sbV.append(this.notificationURL);
            sbV.append(", resendChallenge=");
            sbV.append(this.resendChallenge);
            sbV.append(", sdkTransID=");
            sbV.append(this.sdkTransID);
            sbV.append(", sdkCounterStoA=");
            return l.t(sbV, this.sdkCounterStoA, '}');
        }
        StringBuilder sbV2 = w.v("CReq{threeDSServerTransID=", str, ", acsTransID=");
        sbV2.append(this.acsTransID);
        sbV2.append(", challengeCancel=");
        sbV2.append(this.challengeCancel);
        sbV2.append(", challengeDataEntry=");
        sbV2.append(this.challengeDataEntry);
        sbV2.append(", challengeHTMLDataEntry=");
        sbV2.append(this.challengeHTMLDataEntry);
        sbV2.append(", challengeWindowSize=");
        sbV2.append(this.challengeWindowSize);
        sbV2.append(", messageExtension=");
        sbV2.append(this.messageExtension);
        sbV2.append(", messageType=");
        sbV2.append(this.messageType);
        sbV2.append(", messageVersion=");
        sbV2.append(this.messageVersion);
        sbV2.append(", notificationURL=");
        sbV2.append(this.notificationURL);
        sbV2.append(", oobContinue=");
        sbV2.append(this.oobContinue);
        sbV2.append(", resendChallenge=");
        sbV2.append(this.resendChallenge);
        sbV2.append(", sdkTransID=");
        sbV2.append(this.sdkTransID);
        sbV2.append(", sdkCounterStoA=");
        return l.t(sbV2, this.sdkCounterStoA, '}');
    }
}
