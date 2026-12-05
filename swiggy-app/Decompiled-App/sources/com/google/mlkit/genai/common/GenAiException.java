package com.google.mlkit.genai.common;

import androidx.activity.a;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class GenAiException extends Exception {

    @ErrorCode
    private final int zza;

    public @interface ErrorCode {
        public static final int AICORE_INCOMPATIBLE = -101;
        public static final int BACKGROUND_USE_BLOCKED = 30;
        public static final int BUSY = 9;
        public static final int CACHE_PROCESSING_ERROR = -103;
        public static final int CANCELLED = 7;
        public static final int INVALID_INPUT_IMAGE = -102;
        public static final int NEEDS_SYSTEM_UPDATE = 604;
        public static final int NOT_AVAILABLE = 8;
        public static final int NOT_ENOUGH_DISK_SPACE = 501;
        public static final int PER_APP_BATTERY_USE_QUOTA_EXCEEDED = 27;
        public static final int REQUEST_PROCESSING_ERROR = 4;
        public static final int REQUEST_TOO_LARGE = 12;
        public static final int REQUEST_TOO_SMALL = -100;
        public static final int RESPONSE_GENERATION_ERROR = 15;
        public static final int RESPONSE_PROCESSING_ERROR = 11;
        public static final int UNKNOWN = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GenAiException(Throwable th, @ErrorCode int i2) {
        String message;
        if (i2 == 4) {
            message = "Request doesn't pass certain policy check. Please try a different input.";
        } else if (i2 == 15) {
            message = "Couldn't generate a response due to policy check failure. Please try a different input.";
        } else if (i2 == 30) {
            message = "Background usage is blocked. Please use the API when your app is in the foreground instead.";
        } else if (i2 == 501) {
            message = "Not enough storage. Please clear some space.";
        } else if (i2 == 604) {
            message = "Android version is too low. Please update.";
        } else if (i2 == 7) {
            message = "The request is canceled.";
        } else if (i2 == 8) {
            message = "This feature is not available on this device. It is due to either the device not supporting it or the latest configuration file has not been downloaded.";
        } else if (i2 == 9) {
            message = "Request cannot be processed. Either your app is out of usage quota (try again later) or the request is from disallowed background usage (use the API while the app is in the foreground).";
        } else if (i2 == 11) {
            message = "Generated response doesn't pass certain policy check. Please try a different input.";
        } else if (i2 == 12) {
            message = "Request too large. Please shorten your input.";
        } else if (i2 == 27) {
            message = "A long-duration (for example per-day) quota for the calling app's uid has been exceeded. Use of AICore from this app has been restricted to preserve battery.";
        } else if (i2 != 28) {
            switch (i2) {
                case ErrorCode.INVALID_INPUT_IMAGE /* -102 */:
                    message = "Invalid input image. It can be due to invalid image URL, failure to decode to bitmap, invalid mime type or other image processing failures.";
                    break;
                case ErrorCode.AICORE_INCOMPATIBLE /* -101 */:
                    message = "AICore is either not installed or the installed version is too low.";
                    break;
                case -100:
                    message = "Request too small. Please provide a longer input.";
                    break;
                default:
                    if (th == null) {
                        message = "Unknown error.";
                    } else {
                        message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                    }
                    break;
            }
        } else {
            message = "A long-duration (for example per-day) quota for the device has been exceeded. Use of AICore (from any app) has been restricted to preserve battery.";
        }
        super(a.i(i2, "[ErrorCode ", "] ", message), th);
        this.zza = i2;
    }

    @ErrorCode
    public int getErrorCode() {
        int i2 = this.zza;
        if (i2 == 28) {
            return 9;
        }
        return i2;
    }

    public GenAiException(@NonNull String str, Throwable th, @ErrorCode int i2) {
        super(str, th);
        this.zza = i2;
    }
}
