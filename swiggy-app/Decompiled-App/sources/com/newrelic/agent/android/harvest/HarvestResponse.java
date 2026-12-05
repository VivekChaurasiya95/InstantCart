package com.newrelic.agent.android.harvest;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.tejas.r;

/* JADX INFO: loaded from: classes.dex */
public class HarvestResponse {
    private static final String DISABLE_STRING = "DISABLE_NEW_RELIC";
    private String responseBody;
    private long responseTime;
    private int statusCode;

    /* JADX INFO: renamed from: com.newrelic.agent.android.harvest.HarvestResponse$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$harvest$HarvestResponse$Code;

        static {
            int[] iArr = new int[Code.values().length];
            $SwitchMap$com$newrelic$agent$android$harvest$HarvestResponse$Code = iArr;
            try {
                iArr[Code.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$harvest$HarvestResponse$Code[Code.ACCEPTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum Code {
        OK(200),
        ACCEPTED(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED),
        UNAUTHORIZED(r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN),
        FORBIDDEN(r.ERROR_CODE_INTERNAL_SECONDARY),
        REQUEST_TIMEOUT(r.ERROR_CODE_REQUEST_TIMEOUT),
        CONFIGURATION_UPDATE(409),
        ENTITY_TOO_LARGE(413),
        UNSUPPORTED_MEDIA_TYPE(415),
        TOO_MANY_REQUESTS(r.ERROR_CODE_THROTTLE),
        INVALID_AGENT_ID(450),
        INTERNAL_SERVER_ERROR(500),
        UNKNOWN(-1);

        int statusCode;

        Code(int i2) {
            this.statusCode = i2;
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public boolean isError() {
            return !isOK();
        }

        public boolean isOK() {
            int i2 = AnonymousClass1.$SwitchMap$com$newrelic$agent$android$harvest$HarvestResponse$Code[ordinal()];
            return i2 == 1 || i2 == 2;
        }
    }

    public String getResponseBody() {
        return this.responseBody;
    }

    public Code getResponseCode() {
        for (Code code : Code.values()) {
            if (code.getStatusCode() == this.statusCode) {
                return code;
            }
        }
        return Code.UNKNOWN;
    }

    public long getResponseTime() {
        return this.responseTime;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public boolean isDisableCommand() {
        return Code.FORBIDDEN == getResponseCode() && DISABLE_STRING.equals(getResponseBody());
    }

    public boolean isError() {
        return this.statusCode >= 400;
    }

    public boolean isNetworkError() {
        return getResponseCode() == Code.UNKNOWN || getResponseCode() == Code.REQUEST_TIMEOUT || getResponseCode() == Code.TOO_MANY_REQUESTS;
    }

    public boolean isOK() {
        int i2 = this.statusCode;
        return i2 == 200 || i2 == 201;
    }

    public boolean isUnknown() {
        return getResponseCode() == Code.UNKNOWN;
    }

    public void setResponseBody(String str) {
        this.responseBody = str;
    }

    public void setResponseTime(long j2) {
        this.responseTime = j2;
    }

    public void setStatusCode(int i2) {
        this.statusCode = i2;
    }
}
