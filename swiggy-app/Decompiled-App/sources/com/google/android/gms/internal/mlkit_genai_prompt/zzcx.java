package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcx extends Exception {
    private final int zza;

    /* JADX WARN: Illegal instructions before constructor call */
    private zzcx(int i2, int i3, String str, Throwable th) {
        String str2 = "UNKNOWN";
        String str3 = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "UNKNOWN" : "CONNECTION_ERROR" : "PREPARATION_ERROR" : "INFERENCE_ERROR" : "DOWNLOAD_ERROR";
        if (i3 == 18 || i3 == 20) {
            str2 = "INTERNAL_ERROR";
        } else if (i3 == 501) {
            str2 = "NOT_ENOUGH_DISK_SPACE";
        } else if (i3 == 29) {
            str2 = "INTERNAL_ERROR";
        } else if (i3 != 30) {
            switch (i3) {
                case 2:
                    str2 = "BAD_DATA";
                    break;
                case 3:
                    str2 = "BAD_REQUEST";
                    break;
                case 4:
                    str2 = "REQUEST_PROCESSING_ERROR";
                    break;
                case 5:
                    str2 = "COMPUTE_ERROR";
                    break;
                case 6:
                    str2 = "IPC_ERROR";
                    break;
                case 7:
                    str2 = "CANCELLED";
                    break;
                case 8:
                    str2 = "NOT_AVAILABLE";
                    break;
                case 9:
                    str2 = "BUSY";
                    break;
                case 10:
                    str2 = "SERVICE_PROCESSING_ERROR";
                    break;
                case 11:
                    str2 = "RESPONSE_PROCESSING_ERROR";
                    break;
                case 12:
                    str2 = "REQUEST_TOO_LARGE";
                    break;
                default:
                    switch (i3) {
                        case 14:
                            str2 = "INTERNAL_ERROR";
                            break;
                        case 15:
                            str2 = "RESPONSE_GENERATION_ERROR";
                            break;
                        case 16:
                            str2 = "NOT_SUPPORTED";
                            break;
                        default:
                            switch (i3) {
                                case 601:
                                    str2 = "BINDING_FAILURE";
                                    break;
                                case 602:
                                    str2 = "SERVICE_DISCONNECTED";
                                    break;
                                case 603:
                                    str2 = "BINDING_DIED";
                                    break;
                                case GenAiException.ErrorCode.NEEDS_SYSTEM_UPDATE /* 604 */:
                                    str2 = "NEEDS_SYSTEM_UPDATE";
                                    break;
                                case 605:
                                    str2 = "NULL_BINDING";
                                    break;
                                case 606:
                                    str2 = "FEATURE_NOT_FOUND";
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            str2 = "BACKGROUND_USE_BLOCKED";
        }
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "AICore failed with error type ", "-", str3, " and error code ");
        androidx.compose.ui.unit.a.x(sbN, i3, "-", str2, ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sbN.append(str);
        super(sbN.toString(), th);
        this.zza = i3;
    }

    public static zzcx zzb(int i2, String str, Throwable th) {
        return new zzcx(4, i2, str, th);
    }

    public static zzcx zzc(int i2, String str, Throwable th) {
        return new zzcx(1, i2, str, th);
    }

    public static zzcx zzd(String str) {
        return new zzcx(3, 606, str, null);
    }

    public static zzcx zze(int i2, String str, Throwable th) {
        return new zzcx(2, i2, str, th);
    }

    public static zzcx zzf(int i2, String str, Throwable th) {
        return new zzcx(3, i2, str, th);
    }

    public static zzcx zzg(int i2, String str, Throwable th) {
        return new zzcx(5, i2, str, th);
    }

    public final int zza() {
        return this.zza;
    }
}
