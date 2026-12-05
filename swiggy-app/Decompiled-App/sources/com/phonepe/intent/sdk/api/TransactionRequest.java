package com.phonepe.intent.sdk.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import krrvc.cqqlq;
import krrvc.oohtx;
import krrvc.rcibs;

/* JADX INFO: loaded from: classes4.dex */
public class TransactionRequest implements Parcelable {
    public static final Parcelable.Creator<TransactionRequest> CREATOR = new irjuc();

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public String f25333chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public String f25334cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public String f25335irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f25336jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public final HashMap f25337rmqfk;

    public static class TransactionRequestBuilder {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public String f25338chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public String f25339cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public String f25340irjuc;

        /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
        public String f25341jmjou;

        /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
        public HashMap<String, String> f25342rmqfk;

        public TransactionRequest build() {
            if (oohtx.chmha(this.f25338chmha)) {
                throw new InvalidMandatoryRequestParamException("data");
            }
            if (oohtx.chmha(this.f25340irjuc)) {
                throw new InvalidMandatoryRequestParamException("checksum");
            }
            if (oohtx.chmha(this.f25339cqqlq)) {
                throw new InvalidMandatoryRequestParamException("apiUrl");
            }
            TransactionRequest transactionRequest = new TransactionRequest(0);
            String str = this.f25338chmha;
            transactionRequest.f25333chmha = str;
            transactionRequest.f25335irjuc = this.f25340irjuc;
            transactionRequest.f25334cqqlq = this.f25339cqqlq;
            transactionRequest.f25336jmjou = this.f25341jmjou;
            oohtx.cqqlq(str);
            HashMap<String, String> map = this.f25342rmqfk;
            if (map != null && !map.isEmpty()) {
                transactionRequest.f25337rmqfk.putAll(this.f25342rmqfk);
            }
            try {
                cqqlq cqqlqVar = (cqqlq) PhonePe.getObjectFactory().irjuc(cqqlq.class);
                cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_TRANSACTION_REQUEST_CREATED"));
                return transactionRequest;
            } catch (PhonePeInitException e2) {
                rcibs.irjuc("TrxRequestBuilder", e2.getMessage(), e2);
                return transactionRequest;
            }
        }

        public TransactionRequestBuilder setChecksum(@NonNull String str) {
            this.f25340irjuc = str;
            return this;
        }

        public TransactionRequestBuilder setData(@NonNull String str) {
            this.f25338chmha = str;
            return this;
        }

        public TransactionRequestBuilder setHeaders(@NonNull HashMap<String, String> map) {
            this.f25342rmqfk = map;
            return this;
        }

        public TransactionRequestBuilder setRedirectUrl(@NonNull String str) {
            this.f25341jmjou = str;
            return this;
        }

        public TransactionRequestBuilder setUrl(@NonNull String str) {
            this.f25339cqqlq = str;
            return this;
        }
    }

    public class irjuc implements Parcelable.Creator<TransactionRequest> {
        @Override // android.os.Parcelable.Creator
        public final TransactionRequest createFromParcel(Parcel parcel) {
            return new TransactionRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final TransactionRequest[] newArray(int i2) {
            return new TransactionRequest[i2];
        }
    }

    public TransactionRequest(Parcel parcel) {
        this.f25335irjuc = parcel.readString();
        this.f25334cqqlq = parcel.readString();
        this.f25333chmha = parcel.readString();
        this.f25336jmjou = parcel.readString();
        this.f25337rmqfk = parcel.readHashMap(TransactionRequest.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAPIUrl() {
        return this.f25334cqqlq;
    }

    public String getChecksum() {
        return this.f25335irjuc;
    }

    public String getData() {
        return this.f25333chmha;
    }

    public Map<String, String> getHeaderMap() {
        this.f25337rmqfk.put("X-VERIFY", this.f25335irjuc);
        return this.f25337rmqfk;
    }

    public String getRedirectUrl() {
        return this.f25336jmjou;
    }

    public boolean isDebitRequest() {
        return this.f25334cqqlq.contains("debit");
    }

    public String toString() {
        return "TransactionRequest{checksum='" + this.f25335irjuc + "', apiUrl='" + this.f25334cqqlq + "', data='" + this.f25333chmha + "', redirectUrl='" + this.f25336jmjou + "', headers=" + this.f25337rmqfk + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25335irjuc);
        parcel.writeString(this.f25334cqqlq);
        parcel.writeString(this.f25333chmha);
        parcel.writeString(this.f25336jmjou);
        parcel.writeMap(this.f25337rmqfk);
    }

    public /* synthetic */ TransactionRequest(int i2) {
        this();
    }

    private TransactionRequest() {
        this.f25337rmqfk = new HashMap();
    }
}
