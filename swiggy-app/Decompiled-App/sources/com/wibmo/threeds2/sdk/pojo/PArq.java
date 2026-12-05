package com.wibmo.threeds2.sdk.pojo;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.wibmo.threeds2.sdk.pojo.itp.MessageExtension;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class PArq implements Serializable {
    private static final long serialVersionUID = 1;
    private String acctNumber;
    private String acquirerBIN;
    private String acquirerMerchantID;
    private String addrMatch;
    private String billAddrCity;
    private String billAddrCountry;
    private String billAddrLine1;
    private String billAddrLine2;
    private String billAddrLine3;
    private String billAddrPostCode;
    private String billAddrState;
    private String cardExpiryDate;
    private String cardholderName;
    private String deviceChannel;
    private String deviceInfo;
    private DeviceRenderOptions deviceRenderOptions;
    private String dsRefNumber;
    private String dsReferenceNumber;
    private String dsTransID;
    private String dsURL;
    private String email;
    private a homePhone;
    private String mcc;
    private String merchantCountryCode;
    private String merchantName;
    private String messageCategory;
    private List<MessageExtension> messageExtension = null;
    private String messageType;
    private String messageVersion;
    private b mobilePhone;
    private String p_messageVersion;
    private String purchaseAmount;
    private String purchaseCurrency;
    private String purchaseDate;
    private String purchaseExponent;
    private String sdkAppID;
    private String sdkEncData;
    private SdkEphemPubKey sdkEphemPubKey;
    private String sdkMaxTimeout;
    private String sdkReferenceNumber;
    private String sdkTransID;
    private String shipAddrCity;
    private String shipAddrCountry;
    private String shipAddrLine1;
    private String shipAddrLine2;
    private String shipAddrLine3;
    private String shipAddrPostCode;
    private String shipAddrState;
    private String threeDSRequestor3RIInd;
    private String threeDSRequestorAuthenticationInd;
    private String threeDSRequestorID;
    private String threeDSRequestorName;
    private String threeDSRequestorURL;
    private String threeDSServerRefNumber;
    private String threeDSServerTransID;
    private String threeDSServerURL;
    private String transType;
    private c workPhone;

    public String getAcctNumber() {
        return this.acctNumber;
    }

    public String getAcquirerBIN() {
        return this.acquirerBIN;
    }

    public String getAcquirerMerchantID() {
        return this.acquirerMerchantID;
    }

    public String getAddrMatch() {
        return this.addrMatch;
    }

    public String getBillAddrCity() {
        return this.billAddrCity;
    }

    public String getBillAddrCountry() {
        return this.billAddrCountry;
    }

    public String getBillAddrLine1() {
        return this.billAddrLine1;
    }

    public String getBillAddrLine2() {
        return this.billAddrLine2;
    }

    public String getBillAddrLine3() {
        return this.billAddrLine3;
    }

    public String getBillAddrPostCode() {
        return this.billAddrPostCode;
    }

    public String getBillAddrState() {
        return this.billAddrState;
    }

    public String getCardExpiryDate() {
        return this.cardExpiryDate;
    }

    public String getCardholderName() {
        return this.cardholderName;
    }

    public String getDeviceChannel() {
        return this.deviceChannel;
    }

    public String getDeviceInfo() {
        return this.deviceInfo;
    }

    public DeviceRenderOptions getDeviceRenderOptions() {
        return this.deviceRenderOptions;
    }

    public String getDsRefNumber() {
        return this.dsRefNumber;
    }

    public String getDsReferenceNumber() {
        return this.dsReferenceNumber;
    }

    public String getDsTransID() {
        return this.dsTransID;
    }

    public String getDsURL() {
        return this.dsURL;
    }

    public String getEmail() {
        return this.email;
    }

    public a getHomePhone() {
        return null;
    }

    public String getMcc() {
        return this.mcc;
    }

    public String getMerchantCountryCode() {
        return this.merchantCountryCode;
    }

    public String getMerchantName() {
        return this.merchantName;
    }

    public String getMessageCategory() {
        return this.messageCategory;
    }

    public List<MessageExtension> getMessageExtension() {
        return this.messageExtension;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getMessageVersion() {
        return this.messageVersion;
    }

    public b getMobilePhone() {
        return null;
    }

    public String getP_messageVersion() {
        return this.p_messageVersion;
    }

    public String getPurchaseAmount() {
        return this.purchaseAmount;
    }

    public String getPurchaseCurrency() {
        return this.purchaseCurrency;
    }

    public String getPurchaseDate() {
        return this.purchaseDate;
    }

    public String getPurchaseExponent() {
        return this.purchaseExponent;
    }

    public String getSdkAppID() {
        return this.sdkAppID;
    }

    public String getSdkEncData() {
        return this.sdkEncData;
    }

    public SdkEphemPubKey getSdkEphemPubKey() {
        return this.sdkEphemPubKey;
    }

    public String getSdkMaxTimeout() {
        return this.sdkMaxTimeout;
    }

    public String getSdkReferenceNumber() {
        return this.sdkReferenceNumber;
    }

    public String getSdkTransID() {
        return this.sdkTransID;
    }

    public String getShipAddrCity() {
        return this.shipAddrCity;
    }

    public String getShipAddrCountry() {
        return this.shipAddrCountry;
    }

    public String getShipAddrLine1() {
        return this.shipAddrLine1;
    }

    public String getShipAddrLine2() {
        return this.shipAddrLine2;
    }

    public String getShipAddrLine3() {
        return this.shipAddrLine3;
    }

    public String getShipAddrPostCode() {
        return this.shipAddrPostCode;
    }

    public String getShipAddrState() {
        return this.shipAddrState;
    }

    public String getThreeDSRequestor3RIInd() {
        return this.threeDSRequestor3RIInd;
    }

    public String getThreeDSRequestorAuthenticationInd() {
        return this.threeDSRequestorAuthenticationInd;
    }

    public String getThreeDSRequestorID() {
        return this.threeDSRequestorID;
    }

    public String getThreeDSRequestorName() {
        return this.threeDSRequestorName;
    }

    public String getThreeDSRequestorURL() {
        return this.threeDSRequestorURL;
    }

    public String getThreeDSServerRefNumber() {
        return this.threeDSServerRefNumber;
    }

    public String getThreeDSServerTransID() {
        return this.threeDSServerTransID;
    }

    public String getThreeDSServerURL() {
        return this.threeDSServerURL;
    }

    public String getTransType() {
        return this.transType;
    }

    public c getWorkPhone() {
        return null;
    }

    public void setAcctNumber(String str) {
        this.acctNumber = str;
    }

    public void setAcquirerBIN(String str) {
        this.acquirerBIN = str;
    }

    public void setAcquirerMerchantID(String str) {
        this.acquirerMerchantID = str;
    }

    public void setAddrMatch(String str) {
        this.addrMatch = str;
    }

    public void setBillAddrCity(String str) {
        this.billAddrCity = str;
    }

    public void setBillAddrCountry(String str) {
        this.billAddrCountry = str;
    }

    public void setBillAddrLine1(String str) {
        this.billAddrLine1 = str;
    }

    public void setBillAddrLine2(String str) {
        this.billAddrLine2 = str;
    }

    public void setBillAddrLine3(String str) {
        this.billAddrLine3 = str;
    }

    public void setBillAddrPostCode(String str) {
        this.billAddrPostCode = str;
    }

    public void setBillAddrState(String str) {
        this.billAddrState = str;
    }

    public void setCardExpiryDate(String str) {
        this.cardExpiryDate = str;
    }

    public void setCardholderName(String str) {
        this.cardholderName = str;
    }

    public void setDeviceChannel(String str) {
        this.deviceChannel = str;
    }

    public void setDeviceInfo(String str) {
        this.deviceInfo = str;
    }

    public void setDeviceRenderOptions(DeviceRenderOptions deviceRenderOptions) {
        this.deviceRenderOptions = deviceRenderOptions;
    }

    public void setDsRefNumber(String str) {
        this.dsRefNumber = str;
    }

    public void setDsReferenceNumber(String str) {
        this.dsReferenceNumber = str;
    }

    public void setDsTransID(String str) {
        this.dsTransID = str;
    }

    public void setDsURL(String str) {
        this.dsURL = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setHomePhone(a aVar) {
    }

    public void setMcc(String str) {
        this.mcc = str;
    }

    public void setMerchantCountryCode(String str) {
        this.merchantCountryCode = str;
    }

    public void setMerchantName(String str) {
        this.merchantName = str;
    }

    public void setMessageCategory(String str) {
        this.messageCategory = str;
    }

    public void setMessageExtension(List<MessageExtension> list) {
        this.messageExtension = list;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setMessageVersion(String str) {
        this.messageVersion = str;
    }

    public void setMobilePhone(b bVar) {
    }

    public void setP_messageVersion(String str) {
        this.p_messageVersion = str;
    }

    public void setPurchaseAmount(String str) {
        this.purchaseAmount = str;
    }

    public void setPurchaseCurrency(String str) {
        this.purchaseCurrency = str;
    }

    public void setPurchaseDate(String str) {
        this.purchaseDate = str;
    }

    public void setPurchaseExponent(String str) {
        this.purchaseExponent = str;
    }

    public void setSdkAppID(String str) {
        this.sdkAppID = str;
    }

    public void setSdkEncData(String str) {
        this.sdkEncData = str;
    }

    public void setSdkEphemPubKey(SdkEphemPubKey sdkEphemPubKey) {
        this.sdkEphemPubKey = sdkEphemPubKey;
    }

    public void setSdkMaxTimeout(String str) {
        this.sdkMaxTimeout = str;
    }

    public void setSdkReferenceNumber(String str) {
        this.sdkReferenceNumber = str;
    }

    public void setSdkTransID(String str) {
        this.sdkTransID = str;
    }

    public void setShipAddrCity(String str) {
        this.shipAddrCity = str;
    }

    public void setShipAddrCountry(String str) {
        this.shipAddrCountry = str;
    }

    public void setShipAddrLine1(String str) {
        this.shipAddrLine1 = str;
    }

    public void setShipAddrLine2(String str) {
        this.shipAddrLine2 = str;
    }

    public void setShipAddrLine3(String str) {
        this.shipAddrLine3 = str;
    }

    public void setShipAddrPostCode(String str) {
        this.shipAddrPostCode = str;
    }

    public void setShipAddrState(String str) {
        this.shipAddrState = str;
    }

    public void setThreeDSRequestor3RIInd(String str) {
        this.threeDSRequestor3RIInd = str;
    }

    public void setThreeDSRequestorAuthenticationInd(String str) {
        this.threeDSRequestorAuthenticationInd = str;
    }

    public void setThreeDSRequestorID(String str) {
        this.threeDSRequestorID = str;
    }

    public void setThreeDSRequestorName(String str) {
        this.threeDSRequestorName = str;
    }

    public void setThreeDSRequestorURL(String str) {
        this.threeDSRequestorURL = str;
    }

    public void setThreeDSServerRefNumber(String str) {
        this.threeDSServerRefNumber = str;
    }

    public void setThreeDSServerTransID(String str) {
        this.threeDSServerTransID = str;
    }

    public void setThreeDSServerURL(String str) {
        this.threeDSServerURL = str;
    }

    public void setTransType(String str) {
        this.transType = str;
    }

    public void setWorkPhone(c cVar) {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PArq{messageVersion=");
        sb.append(this.messageVersion);
        sb.append(", p_messageVersion=");
        sb.append(this.p_messageVersion);
        sb.append(", threeDSRequestorID=");
        sb.append(this.threeDSRequestorID);
        sb.append(", threeDSRequestor3RIInd=");
        sb.append(this.threeDSRequestor3RIInd);
        sb.append(", threeDSRequestorName=");
        sb.append(this.threeDSRequestorName);
        sb.append(", threeDSRequestorURL=");
        sb.append(this.threeDSRequestorURL);
        sb.append(", threeDSServerRefNumber=");
        sb.append(this.threeDSServerRefNumber);
        sb.append(", threeDSServerTransID=");
        sb.append(this.threeDSServerTransID);
        sb.append(", threeDSServerURL=");
        sb.append(this.threeDSServerURL);
        sb.append(", acquirerBIN=");
        sb.append(this.acquirerBIN);
        sb.append(", acquirerMerchantID=");
        sb.append(this.acquirerMerchantID);
        sb.append(", addrMatch=");
        sb.append(this.addrMatch);
        sb.append(", cardExpiryDate=");
        sb.append(this.cardExpiryDate);
        sb.append(", billAddrCity=");
        sb.append(this.billAddrCity);
        sb.append(", billAddrCountry=");
        sb.append(this.billAddrCountry);
        sb.append(", billAddrLine1=");
        sb.append(this.billAddrLine1);
        sb.append(", billAddrLine2=");
        sb.append(this.billAddrLine2);
        sb.append(", billAddrLine3=");
        sb.append(this.billAddrLine3);
        sb.append(", billAddrPostCode=");
        sb.append(this.billAddrPostCode);
        sb.append(", billAddrState=");
        sb.append(this.billAddrState);
        sb.append(", email=");
        sb.append(this.email);
        sb.append(", homePhone=null, mobilePhone=null, cardholderName=");
        sb.append(this.cardholderName);
        sb.append(", shipAddrCity=");
        sb.append(this.shipAddrCity);
        sb.append(", shipAddrCountry=");
        sb.append(this.shipAddrCountry);
        sb.append(", shipAddrLine1=");
        sb.append(this.shipAddrLine1);
        sb.append(", shipAddrLine2=");
        sb.append(this.shipAddrLine2);
        sb.append(", shipAddrLine3=");
        sb.append(this.shipAddrLine3);
        sb.append(", acctNumber=");
        sb.append(this.acctNumber);
        sb.append(", shipAddrPostCode=");
        sb.append(this.shipAddrPostCode);
        sb.append(", shipAddrState=");
        sb.append(this.shipAddrState);
        sb.append(", workPhone=null, deviceChannel=");
        sb.append(this.deviceChannel);
        sb.append(", deviceInfo=");
        sb.append(this.deviceInfo);
        sb.append(", deviceRenderOptions=");
        sb.append(this.deviceRenderOptions);
        sb.append(", dsReferenceNumber=");
        sb.append(this.dsReferenceNumber);
        sb.append(", dsTransID=");
        sb.append(this.dsTransID);
        sb.append(", dsURL=");
        sb.append(this.dsURL);
        sb.append(", mcc=");
        sb.append(this.mcc);
        sb.append(", merchantCountryCode=");
        sb.append(this.merchantCountryCode);
        sb.append(", merchantName=");
        sb.append(this.merchantName);
        sb.append(", messageCategory=");
        sb.append(this.messageCategory);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", purchaseAmount=");
        sb.append(this.purchaseAmount);
        sb.append(", purchaseCurrency=");
        sb.append(this.purchaseCurrency);
        sb.append(", purchaseExponent=");
        sb.append(this.purchaseExponent);
        sb.append(", purchaseDate=");
        sb.append(this.purchaseDate);
        sb.append(", sdkAppID=");
        sb.append(this.sdkAppID);
        sb.append(", sdkEncData=");
        sb.append(this.sdkEncData);
        sb.append(", sdkEphemPubKey=");
        sb.append(this.sdkEphemPubKey);
        sb.append(", sdkReferenceNumber=");
        sb.append(this.sdkReferenceNumber);
        sb.append(", sdkTransID=");
        sb.append(this.sdkTransID);
        sb.append(", transType=");
        sb.append(this.transType);
        sb.append(", dsRefNumber=");
        return l.t(sb, this.dsRefNumber, '}');
    }
}
