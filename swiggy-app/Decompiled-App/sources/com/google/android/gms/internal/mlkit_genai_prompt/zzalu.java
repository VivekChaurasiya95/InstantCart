package com.google.android.gms.internal.mlkit_genai_prompt;

import android.annotation.SuppressLint;
import com.google.mlkit.genai.common.GenAiException;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zzalu {
    @SuppressLint({"NonSdkVisibleApi"})
    public static zzaew zza(@GenAiException.ErrorCode int i2) {
        if (i2 == 27) {
            return zzaew.SAPI_PER_APP_BATTERY_USE_QUOTA_EXCEEDED;
        }
        if (i2 == 28) {
            return zzaew.SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED;
        }
        if (i2 == 30) {
            return zzaew.SAPI_BACKGROUND_USE_BLOCKED;
        }
        if (i2 == 501) {
            return zzaew.SAPI_NOT_ENOUGH_DISK_SPACE;
        }
        switch (i2) {
            case GenAiException.ErrorCode.INVALID_INPUT_IMAGE /* -102 */:
                return zzaew.SAPI_INVALID_INPUT_IMAGE;
            case GenAiException.ErrorCode.AICORE_INCOMPATIBLE /* -101 */:
                return zzaew.SAPI_AICORE_INCOMPATIBLE;
            case -100:
                return zzaew.SAPI_REQUEST_TOO_SMALL;
            default:
                switch (i2) {
                    case 2:
                        return zzaew.SAPI_BAD_DATA;
                    case 3:
                        return zzaew.SAPI_BAD_REQUEST;
                    case 4:
                        return zzaew.SAPI_REQUEST_PROCESSING_ERROR;
                    case 5:
                        return zzaew.SAPI_COMPUTE_ERROR;
                    case 6:
                        return zzaew.SAPI_IPC_ERROR;
                    case 7:
                        return zzaew.SAPI_CANCELLED;
                    case 8:
                        return zzaew.SAPI_NOT_AVAILABLE;
                    case 9:
                        return zzaew.SAPI_BUSY;
                    case 10:
                        return zzaew.SAPI_SERVICE_PROCESSING_ERROR;
                    case 11:
                        return zzaew.SAPI_RESPONSE_PROCESSING_ERROR;
                    case 12:
                        return zzaew.SAPI_REQUEST_TOO_LARGE;
                    case 13:
                        return zzaew.SAPI_SUSPENDED;
                    case 14:
                        return zzaew.SAPI_INTERNAL_ERROR;
                    case 15:
                        return zzaew.SAPI_RESPONSE_GENERATION_ERROR;
                    case 16:
                        return zzaew.SAPI_NOT_SUPPORTED;
                    case 17:
                        return zzaew.SAPI_SUSPENDED_STATELESS;
                    case 18:
                        return zzaew.SAPI_INTERNAL_ERROR_DOUBLE_MODEL_LOAD_ATTEMPT;
                    default:
                        switch (i2) {
                            case 601:
                                return zzaew.SAPI_BINDING_FAILURE;
                            case 602:
                                return zzaew.SAPI_SERVICE_DISCONNECTED;
                            case 603:
                                return zzaew.SAPI_BINDING_DIED;
                            case GenAiException.ErrorCode.NEEDS_SYSTEM_UPDATE /* 604 */:
                                return zzaew.SAPI_NEEDS_SYSTEM_UPDATE;
                            case 605:
                                return zzaew.SAPI_NULL_BINDING;
                            case 606:
                                return zzaew.SAPI_FEATURE_NOT_FOUND;
                            case 607:
                                return zzaew.SAPI_APK_SERVING_GROUP_MISMATCH;
                            default:
                                return zzaew.UNKNOWN_ERROR;
                        }
                }
        }
    }
}
