package com.phonepe.intent.sdk.api;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import krrvc.oohtx;
import rmqfk.rmqfk;

/* JADX INFO: loaded from: classes4.dex */
public class AvailabilityCheckRequest extends rmqfk {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public String f25311chmha;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f25312jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public final HashMap f25313rmqfk = new HashMap();

    public static class AvailabilityCheckRequestBuilder {

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public String f25314cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public String f25315irjuc;

        public AvailabilityCheckRequest build() {
            if (oohtx.chmha(this.f25314cqqlq)) {
                throw new InvalidMandatoryRequestParamException("checksum");
            }
            if (oohtx.chmha(this.f25315irjuc)) {
                throw new InvalidMandatoryRequestParamException("data");
            }
            AvailabilityCheckRequest availabilityCheckRequest = new AvailabilityCheckRequest();
            availabilityCheckRequest.f25311chmha = this.f25314cqqlq;
            availabilityCheckRequest.f25312jmjou = this.f25315irjuc;
            return availabilityCheckRequest;
        }

        public AvailabilityCheckRequestBuilder setChecksum(@NonNull String str) {
            this.f25314cqqlq = str;
            return this;
        }

        public AvailabilityCheckRequestBuilder setData(@NonNull String str) {
            this.f25315irjuc = str;
            return this;
        }
    }

    public String getChecksum() {
        return this.f25311chmha;
    }

    public String getData() {
        return this.f25312jmjou;
    }

    public Map<String, String> getHeaderMap() {
        this.f25313rmqfk.put("X-VERIFY", this.f25311chmha);
        return this.f25313rmqfk;
    }
}
