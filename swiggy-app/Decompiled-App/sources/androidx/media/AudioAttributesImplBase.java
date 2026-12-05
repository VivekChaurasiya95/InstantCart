package androidx.media;

import androidx.camera.camera2.internal.l;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10910a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10912d;

    public final boolean equals(Object obj) {
        int i2;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.b == audioAttributesImplBase.b) {
            int i3 = this.f10911c;
            int i4 = audioAttributesImplBase.f10911c;
            int i5 = audioAttributesImplBase.f10912d;
            if (i5 == -1) {
                int i6 = audioAttributesImplBase.f10910a;
                int i7 = AudioAttributesCompat.b;
                if ((i4 & 1) != 1) {
                    i2 = 4;
                    if ((i4 & 4) != 4) {
                        switch (i6) {
                            case 2:
                                i2 = 0;
                                break;
                            case 3:
                                i2 = 8;
                                break;
                            case 4:
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i2 = 5;
                                break;
                            case 6:
                                i2 = 2;
                                break;
                            case 11:
                                i2 = 10;
                                break;
                            case 12:
                            default:
                                i2 = 3;
                                break;
                            case 13:
                                i2 = 1;
                                break;
                        }
                    } else {
                        i2 = 6;
                    }
                } else {
                    i2 = 7;
                }
            } else {
                i2 = i5;
            }
            if (i2 == 6) {
                i4 |= 4;
            } else if (i2 == 7) {
                i4 |= 1;
            }
            if (i3 == (i4 & 273) && this.f10910a == audioAttributesImplBase.f10910a && this.f10912d == i5) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.f10911c), Integer.valueOf(this.f10910a), Integer.valueOf(this.f10912d)});
    }

    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f10912d != -1) {
            sb.append(" stream=");
            sb.append(this.f10912d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i2 = this.f10910a;
        int i3 = AudioAttributesCompat.b;
        switch (i2) {
            case 0:
                strI = "USAGE_UNKNOWN";
                break;
            case 1:
                strI = "USAGE_MEDIA";
                break;
            case 2:
                strI = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strI = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strI = "USAGE_ALARM";
                break;
            case 5:
                strI = "USAGE_NOTIFICATION";
                break;
            case 6:
                strI = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strI = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strI = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strI = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strI = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strI = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strI = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strI = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strI = "USAGE_GAME";
                break;
            case 15:
            default:
                strI = l.i(i2, "unknown usage ");
                break;
            case 16:
                strI = "USAGE_ASSISTANT";
                break;
        }
        sb.append(strI);
        sb.append(" content=");
        sb.append(this.b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f10911c).toUpperCase());
        return sb.toString();
    }
}
