package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.appcompat.widget.a1;
import androidx.camera.core.b0;
import androidx.compose.foundation.gestures.k0;
import com.appsflyer.attribution.RequestError;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f17951a = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f17952c = -1;

    public static void a(String str, ArrayList arrayList) {
        int i2 = 2;
        int i3 = 1;
        if ("audio/raw".equals(str)) {
            if (x.f19759a < 26 && x.b.equals("R9") && arrayList.size() == 1 && ((l) arrayList.get(0)).f17940a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(l.g("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, false));
            }
            Collections.sort(arrayList, new androidx.camera.core.internal.compat.workaround.a(new o(i3), i2));
        }
        int i4 = x.f19759a;
        if (i4 < 21 && arrayList.size() > 1) {
            String str2 = ((l) arrayList.get(0)).f17940a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new androidx.camera.core.internal.compat.workaround.a(new o(i2), i2));
            }
        }
        if (i4 >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((l) arrayList.get(0)).f17940a)) {
            return;
        }
        arrayList.add((l) arrayList.remove(0));
    }

    public static String b(o0 o0Var) {
        Pair pairD;
        if ("audio/eac3-joc".equals(o0Var.f18089l)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(o0Var.f18089l) || (pairD = d(o0Var)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairD.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01af  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x0203  */
    /* JADX WARN: Code duplicated, block: B:135:0x0205  */
    /* JADX WARN: Code duplicated, block: B:138:0x020d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0210  */
    /* JADX WARN: Code duplicated, block: B:142:0x0218  */
    /* JADX WARN: Code duplicated, block: B:143:0x021a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0222  */
    /* JADX WARN: Code duplicated, block: B:149:0x0229  */
    /* JADX WARN: Code duplicated, block: B:150:0x022b  */
    /* JADX WARN: Code duplicated, block: B:151:0x022d  */
    /* JADX WARN: Code duplicated, block: B:152:0x022f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0231  */
    /* JADX WARN: Code duplicated, block: B:154:0x0233  */
    /* JADX WARN: Code duplicated, block: B:155:0x0235  */
    /* JADX WARN: Code duplicated, block: B:156:0x0238  */
    /* JADX WARN: Code duplicated, block: B:157:0x023b  */
    /* JADX WARN: Code duplicated, block: B:158:0x023e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0241  */
    /* JADX WARN: Code duplicated, block: B:160:0x0244  */
    /* JADX WARN: Code duplicated, block: B:162:0x0248  */
    /* JADX WARN: Code duplicated, block: B:164:0x0254  */
    /* JADX WARN: Code duplicated, block: B:165:0x0259  */
    /* JADX WARN: Code duplicated, block: B:168:0x0262  */
    /* JADX WARN: Code duplicated, block: B:172:0x0276  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:302:0x03fd A[PHI: r1
  0x03fd: PHI (r1v59 int) = (r1v58 int), (r1v61 int), (r1v62 int), (r1v63 int), (r1v64 int) binds: [B:283:0x03d6, B:287:0x03de, B:289:0x03e2, B:291:0x03e6, B:293:0x03ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:337:0x048c  */
    /* JADX WARN: Code duplicated, block: B:340:0x0497  */
    /* JADX WARN: Code duplicated, block: B:525:0x073d  */
    /* JADX WARN: Code duplicated, block: B:527:0x0745  */
    /* JADX WARN: Code duplicated, block: B:528:0x0748  */
    /* JADX WARN: Code duplicated, block: B:529:0x074b  */
    /* JADX WARN: Code duplicated, block: B:530:0x074e  */
    /* JADX WARN: Code duplicated, block: B:531:0x0751  */
    /* JADX WARN: Code duplicated, block: B:532:0x0754  */
    /* JADX WARN: Code duplicated, block: B:534:0x0757  */
    /* JADX WARN: Code duplicated, block: B:535:0x075a  */
    /* JADX WARN: Code duplicated, block: B:536:0x075d  */
    /* JADX WARN: Code duplicated, block: B:537:0x0760  */
    /* JADX WARN: Code duplicated, block: B:538:0x0763  */
    /* JADX WARN: Code duplicated, block: B:539:0x0766  */
    /* JADX WARN: Code duplicated, block: B:540:0x0769  */
    /* JADX WARN: Code duplicated, block: B:541:0x076c  */
    /* JADX WARN: Code duplicated, block: B:542:0x076f  */
    /* JADX WARN: Code duplicated, block: B:543:0x0772  */
    /* JADX WARN: Code duplicated, block: B:544:0x0775  */
    /* JADX WARN: Code duplicated, block: B:545:0x0778  */
    /* JADX WARN: Code duplicated, block: B:546:0x077b  */
    /* JADX WARN: Code duplicated, block: B:547:0x077d  */
    /* JADX WARN: Code duplicated, block: B:548:0x0780  */
    /* JADX WARN: Code duplicated, block: B:550:0x0784  */
    /* JADX WARN: Code duplicated, block: B:552:0x078a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0182  */
    /* JADX WARN: Code duplicated, block: B:94:0x0189  */
    /* JADX WARN: Code duplicated, block: B:95:0x018c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x0199  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair d(o0 o0Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        char c2;
        Integer num;
        String str;
        byte b2;
        String strValueOf;
        String str2;
        String strValueOf2;
        String str3;
        Integer numValueOf = 1024;
        Integer numValueOf2 = Integer.valueOf(Barcode.FORMAT_PDF417);
        int i12 = 1;
        String str4 = o0Var.f18086i;
        String str5 = o0Var.f18086i;
        if (str4 == null) {
            return null;
        }
        String[] strArrSplit = str4.split("\\.");
        boolean zEquals = "video/dolby-vision".equals(o0Var.f18089l);
        Pattern pattern = f17951a;
        if (zEquals) {
            if (strArrSplit.length < 3) {
                String strValueOf3 = String.valueOf(str5);
                LogInstrumentation.w("MediaCodecUtil", strValueOf3.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf3) : new String("Ignoring malformed Dolby Vision codec string: "));
                return null;
            }
            Matcher matcher = pattern.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                String strValueOf4 = String.valueOf(str5);
                LogInstrumentation.w("MediaCodecUtil", strValueOf4.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf4) : new String("Ignoring malformed Dolby Vision codec string: "));
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                c2 = 2;
                switch (strGroup) {
                    case "00":
                        num = 1;
                        break;
                    case "01":
                        num = 2;
                        break;
                    case "02":
                        num = 4;
                        break;
                    case "03":
                        num = 8;
                        break;
                    case "04":
                        num = 16;
                        break;
                    case "05":
                        num = 32;
                        break;
                    case "06":
                        num = 64;
                        break;
                    case "07":
                        num = 128;
                        break;
                    case "08":
                        num = 256;
                        break;
                    case "09":
                        num = 512;
                        break;
                }
                if (num == null) {
                    strValueOf2 = String.valueOf(strGroup);
                    if (strValueOf2.length() != 0) {
                        str3 = "Unknown Dolby Vision profile string: ".concat(strValueOf2);
                    } else {
                        str3 = new String("Unknown Dolby Vision profile string: ");
                    }
                    LogInstrumentation.w("MediaCodecUtil", str3);
                    return null;
                }
                str = strArrSplit[c2];
                if (str == null) {
                    switch (str.hashCode()) {
                        case 1537:
                            if (str.equals("01")) {
                                b2 = -1;
                            } else {
                                b2 = 0;
                            }
                            break;
                        case 1538:
                            if (str.equals("02")) {
                                b2 = -1;
                            } else {
                                b2 = 1;
                            }
                            break;
                        case 1539:
                            if (str.equals("03")) {
                                b2 = -1;
                            } else {
                                b2 = c2;
                            }
                            break;
                        case 1540:
                            if (str.equals("04")) {
                                b2 = -1;
                            } else {
                                b2 = 3;
                            }
                            break;
                        case 1541:
                            if (str.equals(APIConstants.WIBMO_SDK_MAX_TIMEOUT)) {
                                b2 = -1;
                            } else {
                                b2 = 4;
                            }
                            break;
                        case 1542:
                            if (str.equals("06")) {
                                b2 = -1;
                            } else {
                                b2 = 5;
                            }
                            break;
                        case 1543:
                            if (str.equals("07")) {
                                b2 = -1;
                            } else {
                                b2 = 6;
                            }
                            break;
                        case 1544:
                            if (str.equals("08")) {
                                b2 = -1;
                            } else {
                                b2 = 7;
                            }
                            break;
                        case 1545:
                            if (str.equals("09")) {
                                b2 = -1;
                            } else {
                                b2 = 8;
                            }
                            break;
                        case 1567:
                            if (str.equals("10")) {
                                b2 = -1;
                            } else {
                                b2 = 9;
                            }
                            break;
                        case 1568:
                            if (str.equals("11")) {
                                b2 = -1;
                            } else {
                                b2 = 10;
                            }
                            break;
                        case 1569:
                            if (str.equals("12")) {
                                b2 = -1;
                            } else {
                                b2 = 11;
                            }
                            break;
                        case 1570:
                            if (str.equals("13")) {
                                b2 = -1;
                            } else {
                                b2 = 12;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        case 0:
                            numValueOf = 1;
                            break;
                        case 1:
                            numValueOf = 2;
                            break;
                        case 2:
                            numValueOf = 4;
                            break;
                        case 3:
                            numValueOf = 8;
                            break;
                        case 4:
                            numValueOf = 16;
                            break;
                        case 5:
                            numValueOf = 32;
                            break;
                        case 6:
                            numValueOf = 64;
                            break;
                        case 7:
                            numValueOf = 128;
                            break;
                        case 8:
                            numValueOf = 256;
                            break;
                        case 9:
                            numValueOf = 512;
                            break;
                        case 10:
                            break;
                        case 11:
                            numValueOf = numValueOf2;
                            break;
                        case 12:
                            numValueOf = 4096;
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    return new Pair(num, numValueOf);
                }
                strValueOf = String.valueOf(str);
                if (strValueOf.length() != 0) {
                    str2 = "Unknown Dolby Vision level string: ".concat(strValueOf);
                } else {
                    str2 = new String("Unknown Dolby Vision level string: ");
                }
                LogInstrumentation.w("MediaCodecUtil", str2);
                return null;
            }
            c2 = 2;
            num = null;
            if (num == null) {
                strValueOf2 = String.valueOf(strGroup);
                if (strValueOf2.length() != 0) {
                    str3 = "Unknown Dolby Vision profile string: ".concat(strValueOf2);
                } else {
                    str3 = new String("Unknown Dolby Vision profile string: ");
                }
                LogInstrumentation.w("MediaCodecUtil", str3);
                return null;
            }
            str = strArrSplit[c2];
            if (str == null) {
                switch (str.hashCode()) {
                    case 1537:
                        if (str.equals("01")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1538:
                        if (str.equals("02")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1539:
                        if (str.equals("03")) {
                            b2 = c2;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1540:
                        if (str.equals("04")) {
                            b2 = 3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1541:
                        if (str.equals(APIConstants.WIBMO_SDK_MAX_TIMEOUT)) {
                            b2 = 4;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1542:
                        if (str.equals("06")) {
                            b2 = 5;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1543:
                        if (str.equals("07")) {
                            b2 = 6;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1544:
                        if (str.equals("08")) {
                            b2 = 7;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1545:
                        if (str.equals("09")) {
                            b2 = 8;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1567:
                        if (str.equals("10")) {
                            b2 = 9;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1568:
                        if (str.equals("11")) {
                            b2 = 10;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1569:
                        if (str.equals("12")) {
                            b2 = 11;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1570:
                        if (str.equals("13")) {
                            b2 = 12;
                        } else {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case 0:
                        numValueOf = 1;
                        break;
                    case 1:
                        numValueOf = 2;
                        break;
                    case 2:
                        numValueOf = 4;
                        break;
                    case 3:
                        numValueOf = 8;
                        break;
                    case 4:
                        numValueOf = 16;
                        break;
                    case 5:
                        numValueOf = 32;
                        break;
                    case 6:
                        numValueOf = 64;
                        break;
                    case 7:
                        numValueOf = 128;
                        break;
                    case 8:
                        numValueOf = 256;
                        break;
                    case 9:
                        numValueOf = 512;
                        break;
                    case 10:
                        break;
                    case 11:
                        numValueOf = numValueOf2;
                        break;
                    case 12:
                        numValueOf = 4096;
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return new Pair(num, numValueOf);
            }
            strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                str2 = "Unknown Dolby Vision level string: ".concat(strValueOf);
            } else {
                str2 = new String("Unknown Dolby Vision level string: ");
            }
            LogInstrumentation.w("MediaCodecUtil", str2);
            return null;
        }
        String str6 = strArrSplit[0];
        str6.getClass();
        switch (str6) {
            case "av01":
                com.google.android.exoplayer2.video.b bVar = o0Var.x;
                if (strArrSplit.length < 4) {
                    String strValueOf5 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf5.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf5) : new String("Ignoring malformed AV1 codec string: "));
                    return null;
                }
                try {
                    int i13 = Integer.parseInt(strArrSplit[1]);
                    int i14 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                    int i15 = Integer.parseInt(strArrSplit[3]);
                    if (i13 != 0) {
                        a1.s(32, i13, "Unknown AV1 profile: ", "MediaCodecUtil");
                        return null;
                    }
                    if (i15 != 8 && i15 != 10) {
                        a1.s(34, i15, "Unknown AV1 bit depth: ", "MediaCodecUtil");
                        return null;
                    }
                    int i16 = i15 == 8 ? 1 : (bVar == null || !(bVar.f19790d != null || (i2 = bVar.f19789c) == 7 || i2 == 6)) ? 2 : 4096;
                    switch (i14) {
                        case 0:
                            i3 = 1;
                            break;
                        case 1:
                            i3 = 2;
                            break;
                        case 2:
                            i3 = 4;
                            break;
                        case 3:
                            i3 = 8;
                            break;
                        case 4:
                            i3 = 16;
                            break;
                        case 5:
                            i3 = 32;
                            break;
                        case 6:
                            i3 = 64;
                            break;
                        case 7:
                            i3 = 128;
                            break;
                        case 8:
                            i3 = 256;
                            break;
                        case 9:
                            i3 = 512;
                            break;
                        case 10:
                            i3 = 1024;
                            break;
                        case 11:
                            i3 = Barcode.FORMAT_PDF417;
                            break;
                        case 12:
                            i3 = 4096;
                            break;
                        case 13:
                            i3 = 8192;
                            break;
                        case 14:
                            i3 = 16384;
                            break;
                        case 15:
                            i3 = 32768;
                            break;
                        case 16:
                            i3 = 65536;
                            break;
                        case 17:
                            i3 = 131072;
                            break;
                        case 18:
                            i3 = 262144;
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            i3 = 524288;
                            break;
                        case 20:
                            i3 = 1048576;
                            break;
                        case 21:
                            i3 = 2097152;
                            break;
                        case 22:
                            i3 = 4194304;
                            break;
                        case 23:
                            i3 = 8388608;
                            break;
                        default:
                            i3 = -1;
                            break;
                    }
                    if (i3 != -1) {
                        return new Pair(Integer.valueOf(i16), Integer.valueOf(i3));
                    }
                    a1.s(30, i14, "Unknown AV1 level: ", "MediaCodecUtil");
                    return null;
                } catch (NumberFormatException unused) {
                    String strValueOf6 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf6.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf6) : new String("Ignoring malformed AV1 codec string: "));
                    return null;
                }
            case "avc1":
            case "avc2":
                if (strArrSplit.length < 2) {
                    String strValueOf7 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf7.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf7) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
                try {
                    if (strArrSplit[1].length() == 6) {
                        i4 = 16;
                        i5 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                        i6 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                    } else {
                        i4 = 16;
                        if (strArrSplit.length < 3) {
                            String strValueOf8 = String.valueOf(str5);
                            LogInstrumentation.w("MediaCodecUtil", strValueOf8.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf8) : new String("Ignoring malformed AVC codec string: "));
                            return null;
                        }
                        i5 = Integer.parseInt(strArrSplit[1]);
                        i6 = Integer.parseInt(strArrSplit[2]);
                    }
                    if (i5 != 66) {
                        if (i5 == 77) {
                            i8 = -1;
                            i7 = 2;
                        } else if (i5 == 88) {
                            i8 = -1;
                            i7 = 4;
                        } else if (i5 == 100) {
                            i8 = -1;
                            i7 = 8;
                        } else if (i5 == 110) {
                            i7 = i4;
                        } else if (i5 == 122) {
                            i8 = -1;
                            i7 = 32;
                        } else if (i5 != 244) {
                            i8 = -1;
                            i7 = -1;
                        } else {
                            i8 = -1;
                            i7 = 64;
                        }
                        if (i7 == i8) {
                            a1.s(32, i5, "Unknown AVC profile: ", "MediaCodecUtil");
                            return null;
                        }
                        switch (i6) {
                            case 10:
                                break;
                            case 11:
                                i12 = 4;
                                break;
                            case 12:
                                i12 = 8;
                                break;
                            case 13:
                                i12 = i4;
                                break;
                            default:
                                switch (i6) {
                                    case 20:
                                        i12 = 32;
                                        break;
                                    case 21:
                                        i12 = 64;
                                        break;
                                    case 22:
                                        i12 = 128;
                                        break;
                                    default:
                                        switch (i6) {
                                            case 30:
                                                i12 = 256;
                                                break;
                                            case 31:
                                                i12 = 512;
                                                break;
                                            case 32:
                                                i12 = 1024;
                                                break;
                                            default:
                                                switch (i6) {
                                                    case 40:
                                                        i12 = Barcode.FORMAT_PDF417;
                                                        break;
                                                    case RequestError.NO_DEV_KEY /* 41 */:
                                                        i12 = 4096;
                                                        break;
                                                    case 42:
                                                        i12 = 8192;
                                                        break;
                                                    default:
                                                        switch (i6) {
                                                            case 50:
                                                                i12 = 16384;
                                                                break;
                                                            case 51:
                                                                i12 = 32768;
                                                                break;
                                                            case 52:
                                                                i12 = 65536;
                                                                break;
                                                            default:
                                                                i12 = -1;
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        if (i12 == -1) {
                            return new Pair(Integer.valueOf(i7), Integer.valueOf(i12));
                        }
                        a1.s(30, i6, "Unknown AVC level: ", "MediaCodecUtil");
                        return null;
                    }
                    i7 = 1;
                    i8 = -1;
                    if (i7 == i8) {
                        a1.s(32, i5, "Unknown AVC profile: ", "MediaCodecUtil");
                        return null;
                    }
                    switch (i6) {
                        case 10:
                            break;
                        case 11:
                            i12 = 4;
                            break;
                        case 12:
                            i12 = 8;
                            break;
                        case 13:
                            i12 = i4;
                            break;
                        default:
                            switch (i6) {
                                case 20:
                                    i12 = 32;
                                    break;
                                case 21:
                                    i12 = 64;
                                    break;
                                case 22:
                                    i12 = 128;
                                    break;
                                default:
                                    switch (i6) {
                                        case 30:
                                            i12 = 256;
                                            break;
                                        case 31:
                                            i12 = 512;
                                            break;
                                        case 32:
                                            i12 = 1024;
                                            break;
                                        default:
                                            switch (i6) {
                                                case 40:
                                                    i12 = Barcode.FORMAT_PDF417;
                                                    break;
                                                case RequestError.NO_DEV_KEY /* 41 */:
                                                    i12 = 4096;
                                                    break;
                                                case 42:
                                                    i12 = 8192;
                                                    break;
                                                default:
                                                    switch (i6) {
                                                        case 50:
                                                            i12 = 16384;
                                                            break;
                                                        case 51:
                                                            i12 = 32768;
                                                            break;
                                                        case 52:
                                                            i12 = 65536;
                                                            break;
                                                        default:
                                                            i12 = -1;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (i12 == -1) {
                        return new Pair(Integer.valueOf(i7), Integer.valueOf(i12));
                    }
                    a1.s(30, i6, "Unknown AVC level: ", "MediaCodecUtil");
                    return null;
                } catch (NumberFormatException unused2) {
                    String strValueOf9 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf9.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf9) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
            case "hev1":
            case "hvc1":
                if (strArrSplit.length < 4) {
                    String strValueOf10 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf10.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf10) : new String("Ignoring malformed HEVC codec string: "));
                    return null;
                }
                Matcher matcher2 = pattern.matcher(strArrSplit[1]);
                if (!matcher2.matches()) {
                    String strValueOf11 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf11.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf11) : new String("Ignoring malformed HEVC codec string: "));
                    return null;
                }
                String strGroup2 = matcher2.group(1);
                if ("1".equals(strGroup2)) {
                    i9 = 1;
                } else {
                    if (!APIConstants.AUTH_OUTSIDE_PAYU.equals(strGroup2)) {
                        String strValueOf12 = String.valueOf(strGroup2);
                        LogInstrumentation.w("MediaCodecUtil", strValueOf12.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf12) : new String("Unknown HEVC profile string: "));
                        return null;
                    }
                    i9 = 2;
                }
                String str7 = strArrSplit[3];
                if (str7 != null) {
                    switch (str7.hashCode()) {
                        case 70821:
                            if (!str7.equals("H30")) {
                                i10 = -1;
                            } else {
                                i10 = 0;
                            }
                            break;
                        case 70914:
                            if (!str7.equals("H60")) {
                                i10 = -1;
                            } else {
                                i10 = i12;
                            }
                            break;
                        case 70917:
                            if (!str7.equals("H63")) {
                                i10 = -1;
                            } else {
                                i10 = 2;
                            }
                            break;
                        case 71007:
                            if (!str7.equals("H90")) {
                                i10 = -1;
                            } else {
                                i10 = 3;
                            }
                            break;
                        case 71010:
                            if (!str7.equals("H93")) {
                                i10 = -1;
                            } else {
                                i10 = 4;
                            }
                            break;
                        case 74665:
                            if (!str7.equals(CLConstants.ERROR_INVALID_CREDTYPE)) {
                                i10 = -1;
                            } else {
                                i10 = 5;
                            }
                            break;
                        case 74758:
                            if (!str7.equals("L60")) {
                                i10 = -1;
                            } else {
                                i10 = 6;
                            }
                            break;
                        case 74761:
                            if (!str7.equals("L63")) {
                                i10 = -1;
                            } else {
                                i10 = 7;
                            }
                            break;
                        case 74851:
                            if (!str7.equals("L90")) {
                                i10 = -1;
                            } else {
                                i10 = 8;
                            }
                            break;
                        case 74854:
                            if (!str7.equals("L93")) {
                                i10 = -1;
                            } else {
                                i10 = 9;
                            }
                            break;
                        case 2193639:
                            if (!str7.equals("H120")) {
                                i10 = -1;
                            } else {
                                i10 = 10;
                            }
                            break;
                        case 2193642:
                            if (!str7.equals("H123")) {
                                i10 = -1;
                            } else {
                                i10 = 11;
                            }
                            break;
                        case 2193732:
                            if (!str7.equals("H150")) {
                                i10 = -1;
                            } else {
                                i12 = 12;
                                i10 = i12;
                            }
                            break;
                        case 2193735:
                            if (!str7.equals("H153")) {
                                i10 = -1;
                            } else {
                                i12 = 13;
                                i10 = i12;
                            }
                            break;
                        case 2193738:
                            if (!str7.equals("H156")) {
                                i10 = -1;
                            } else {
                                i12 = 14;
                                i10 = i12;
                            }
                            break;
                        case 2193825:
                            if (!str7.equals("H180")) {
                                i10 = -1;
                            } else {
                                i12 = 15;
                                i10 = i12;
                            }
                            break;
                        case 2193828:
                            if (!str7.equals("H183")) {
                                i10 = -1;
                            } else {
                                i10 = 16;
                            }
                            break;
                        case 2193831:
                            if (!str7.equals("H186")) {
                                i10 = -1;
                            } else {
                                i12 = 17;
                                i10 = i12;
                            }
                            break;
                        case 2312803:
                            if (!str7.equals("L120")) {
                                i10 = -1;
                            } else {
                                i12 = 18;
                                i10 = i12;
                            }
                            break;
                        case 2312806:
                            if (!str7.equals("L123")) {
                                i10 = -1;
                            } else {
                                i12 = 19;
                                i10 = i12;
                            }
                            break;
                        case 2312896:
                            if (!str7.equals("L150")) {
                                i10 = -1;
                            } else {
                                i10 = 20;
                            }
                            break;
                        case 2312899:
                            if (!str7.equals("L153")) {
                                i10 = -1;
                            } else {
                                i12 = 21;
                                i10 = i12;
                            }
                            break;
                        case 2312902:
                            if (!str7.equals("L156")) {
                                i10 = -1;
                            } else {
                                i12 = 22;
                                i10 = i12;
                            }
                            break;
                        case 2312989:
                            if (!str7.equals("L180")) {
                                i10 = -1;
                            } else {
                                i12 = 23;
                                i10 = i12;
                            }
                            break;
                        case 2312992:
                            if (!str7.equals("L183")) {
                                i10 = -1;
                            } else {
                                i12 = 24;
                                i10 = i12;
                            }
                            break;
                        case 2312995:
                            if (!str7.equals("L186")) {
                                i10 = -1;
                            } else {
                                i12 = 25;
                                i10 = i12;
                            }
                            break;
                        default:
                            i10 = -1;
                            break;
                    }
                    switch (i10) {
                        case 0:
                            numValueOf = 2;
                            break;
                        case 1:
                            numValueOf = 8;
                            break;
                        case 2:
                            numValueOf = 32;
                            break;
                        case 3:
                            numValueOf = 128;
                            break;
                        case 4:
                            numValueOf = 512;
                            break;
                        case 5:
                            numValueOf = 1;
                            break;
                        case 6:
                            numValueOf = 4;
                            break;
                        case 7:
                            numValueOf = 16;
                            break;
                        case 8:
                            numValueOf = 64;
                            break;
                        case 9:
                            numValueOf = 256;
                            break;
                        case 10:
                            numValueOf = numValueOf2;
                            break;
                        case 11:
                            numValueOf = 8192;
                            break;
                        case 12:
                            numValueOf = Integer.valueOf(MessageValidator.MAX_MESSAGE_LEN);
                            break;
                        case 13:
                            numValueOf = 131072;
                            break;
                        case 14:
                            numValueOf = 524288;
                            break;
                        case 15:
                            numValueOf = 2097152;
                            break;
                        case 16:
                            numValueOf = 8388608;
                            break;
                        case 17:
                            numValueOf = 33554432;
                            break;
                        case 18:
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            numValueOf = 4096;
                            break;
                        case 20:
                            numValueOf = 16384;
                            break;
                        case 21:
                            numValueOf = Integer.valueOf(Streams.DEFAULT_BUFFER_SIZE);
                            break;
                        case 22:
                            numValueOf = 262144;
                            break;
                        case 23:
                            numValueOf = 1048576;
                            break;
                        case 24:
                            numValueOf = 4194304;
                            break;
                        case 25:
                            numValueOf = 16777216;
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return new Pair(Integer.valueOf(i9), numValueOf);
                }
                String strValueOf13 = String.valueOf(str7);
                LogInstrumentation.w("MediaCodecUtil", strValueOf13.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf13) : new String("Unknown HEVC level string: "));
                return null;
            case "mp4a":
                if (strArrSplit.length != 3) {
                    String strValueOf14 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf14.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf14) : new String("Ignoring malformed MP4A codec string: "));
                    return null;
                }
                try {
                    if ("audio/mp4a-latm".equals(com.google.android.exoplayer2.util.m.e(Integer.parseInt(strArrSplit[1], 16)))) {
                        int i17 = Integer.parseInt(strArrSplit[2]);
                        int i18 = 17;
                        if (i17 == 17) {
                            i12 = i18;
                        } else if (i17 != 20) {
                            i18 = 23;
                            if (i17 != 23) {
                                i18 = 29;
                                if (i17 != 29) {
                                    i18 = 39;
                                    if (i17 != 39) {
                                        i18 = 42;
                                        if (i17 != 42) {
                                            switch (i17) {
                                                case 1:
                                                    break;
                                                case 2:
                                                    i12 = 2;
                                                    break;
                                                case 3:
                                                    i12 = 3;
                                                    break;
                                                case 4:
                                                    i12 = 4;
                                                    break;
                                                case 5:
                                                    i12 = 5;
                                                    break;
                                                case 6:
                                                    i12 = 6;
                                                    break;
                                                default:
                                                    i12 = -1;
                                                    break;
                                            }
                                        } else {
                                            i12 = i18;
                                        }
                                    } else {
                                        i12 = i18;
                                    }
                                } else {
                                    i12 = i18;
                                }
                            } else {
                                i12 = i18;
                            }
                        } else {
                            i12 = 20;
                        }
                        if (i12 != -1) {
                            return new Pair(Integer.valueOf(i12), 0);
                        }
                    }
                } catch (NumberFormatException unused3) {
                    String strValueOf15 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf15.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf15) : new String("Ignoring malformed MP4A codec string: "));
                }
                return null;
            case "vp09":
                if (strArrSplit.length < 3) {
                    String strValueOf16 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf16.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf16) : new String("Ignoring malformed VP9 codec string: "));
                    return null;
                }
                try {
                    int i19 = Integer.parseInt(strArrSplit[1]);
                    int i20 = Integer.parseInt(strArrSplit[2]);
                    if (i19 == 0) {
                        i11 = 1;
                    } else if (i19 == 1) {
                        i11 = 2;
                    } else if (i19 != 2) {
                        i11 = i19 != 3 ? -1 : 8;
                    } else {
                        i11 = 4;
                    }
                    if (i11 == -1) {
                        a1.s(32, i19, "Unknown VP9 profile: ", "MediaCodecUtil");
                        return null;
                    }
                    if (i20 != 10) {
                        if (i20 == 11) {
                            i12 = 2;
                        } else if (i20 == 20) {
                            i12 = 4;
                        } else if (i20 == 21) {
                            i12 = 8;
                        } else if (i20 == 30) {
                            i12 = 16;
                        } else if (i20 == 31) {
                            i12 = 32;
                        } else if (i20 == 40) {
                            i12 = 64;
                        } else if (i20 == 41) {
                            i12 = 128;
                        } else if (i20 == 50) {
                            i12 = 256;
                        } else if (i20 != 51) {
                            switch (i20) {
                                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                                    i12 = Barcode.FORMAT_PDF417;
                                    break;
                                case 61:
                                    i12 = 4096;
                                    break;
                                case 62:
                                    i12 = 8192;
                                    break;
                                default:
                                    i12 = -1;
                                    break;
                            }
                        } else {
                            i12 = 512;
                        }
                    }
                    if (i12 != -1) {
                        return new Pair(Integer.valueOf(i11), Integer.valueOf(i12));
                    }
                    a1.s(30, i20, "Unknown VP9 level: ", "MediaCodecUtil");
                    return null;
                } catch (NumberFormatException unused4) {
                    String strValueOf17 = String.valueOf(str5);
                    LogInstrumentation.w("MediaCodecUtil", strValueOf17.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf17) : new String("Ignoring malformed VP9 codec string: "));
                    return null;
                }
            default:
                return null;
        }
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        try {
            p pVar = new p(str, z, z2);
            HashMap map = b;
            List list = (List) map.get(pVar);
            if (list != null) {
                return list;
            }
            int i2 = x.f19759a;
            int i3 = 25;
            ArrayList arrayListF = f(pVar, i2 >= 21 ? new k0(z, z2) : new in.swiggy.android.commonsui.ui.fragment.e(i3));
            if (z && arrayListF.isEmpty() && 21 <= i2 && i2 <= 23) {
                arrayListF = f(pVar, new in.swiggy.android.commonsui.ui.fragment.e(i3));
                if (!arrayListF.isEmpty()) {
                    String str2 = ((l) arrayListF.get(0)).f17940a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    LogInstrumentation.w("MediaCodecUtil", sb.toString());
                }
            }
            a(str, arrayListF);
            ImmutableList immutableListJ = ImmutableList.j(arrayListF);
            map.put(pVar, immutableListJ);
            return immutableListJ;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static ArrayList f(p pVar, q qVar) throws MediaCodecUtil$DecoderQueryException {
        String strC;
        String str;
        String str2;
        p pVar2 = pVar;
        boolean z = pVar2.b;
        try {
            ArrayList arrayList = new ArrayList();
            String str3 = pVar2.f17949a;
            int iO = qVar.o();
            boolean zB = qVar.B();
            int i2 = 0;
            while (i2 < iO) {
                MediaCodecInfo mediaCodecInfoB = qVar.b(i2);
                int i3 = x.f19759a;
                if (i3 < 29 || !mediaCodecInfoB.isAlias()) {
                    String name = mediaCodecInfoB.getName();
                    if (h(mediaCodecInfoB, name, zB, str3) && (strC = c(mediaCodecInfoB, name, str3)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoB.getCapabilitiesForType(strC);
                            boolean zK = qVar.k("tunneled-playback", strC, capabilitiesForType);
                            boolean zN = qVar.n("tunneled-playback", capabilitiesForType);
                            boolean z2 = pVar2.f17950c;
                            if ((z2 || !zN) && (!z2 || zK)) {
                                boolean zK2 = qVar.k("secure-playback", strC, capabilitiesForType);
                                boolean zN2 = qVar.n("secure-playback", capabilitiesForType);
                                if ((z || !zN2) && (!z || zK2)) {
                                    boolean zIsHardwareAccelerated = i3 >= 29 ? mediaCodecInfoB.isHardwareAccelerated() : !i(mediaCodecInfoB, str3);
                                    i(mediaCodecInfoB, str3);
                                    if (i3 >= 29) {
                                        mediaCodecInfoB.isVendor();
                                    } else {
                                        String strF = com.google.common.base.n.f(mediaCodecInfoB.getName());
                                        if (!strF.startsWith("omx.google.") && !strF.startsWith("c2.android.")) {
                                            strF.startsWith("c2.google.");
                                        }
                                    }
                                    if (!(zB && z == zK2) && (zB || z)) {
                                        boolean z3 = zIsHardwareAccelerated;
                                        str2 = name;
                                        if (!zB && zK2) {
                                            str = strC;
                                            try {
                                                arrayList.add(l.g(String.valueOf(str2).concat(".secure"), str3, str, capabilitiesForType, z3, true));
                                                break;
                                            } catch (Exception e2) {
                                                e = e2;
                                                if (x.f19759a <= 23 || arrayList.isEmpty()) {
                                                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 25 + str.length());
                                                    sb.append("Failed to query codec ");
                                                    sb.append(str2);
                                                    sb.append(" (");
                                                    sb.append(str);
                                                    sb.append(")");
                                                    LogInstrumentation.e("MediaCodecUtil", sb.toString());
                                                    throw e;
                                                }
                                                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 46);
                                                sb2.append("Skipping codec ");
                                                sb2.append(str2);
                                                sb2.append(" (failed to query capabilities)");
                                                LogInstrumentation.e("MediaCodecUtil", sb2.toString());
                                                i2++;
                                                pVar2 = pVar;
                                            }
                                        }
                                    } else {
                                        str = strC;
                                        try {
                                            l lVarG = l.g(name, str3, str, capabilitiesForType, zIsHardwareAccelerated, false);
                                            str2 = name;
                                            try {
                                                arrayList.add(lVarG);
                                            } catch (Exception e3) {
                                                e = e3;
                                                str = str;
                                                if (x.f19759a <= 23) {
                                                }
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 25 + str.length());
                                                sb3.append("Failed to query codec ");
                                                sb3.append(str2);
                                                sb3.append(" (");
                                                sb3.append(str);
                                                sb3.append(")");
                                                LogInstrumentation.e("MediaCodecUtil", sb3.toString());
                                                throw e;
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            str2 = name;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str = strC;
                            str2 = name;
                        }
                    }
                }
                i2++;
                pVar2 = pVar;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new MediaCodecUtil$DecoderQueryException("Failed to query underlying media codecs", e6);
        }
    }

    public static ArrayList g(List list, o0 o0Var) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new androidx.camera.core.internal.compat.workaround.a(new b0(o0Var, 24), 2));
        return arrayList;
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        if (!z && str.endsWith(".secure")) {
            return false;
        }
        int i2 = x.f19759a;
        if (i2 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i2 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = x.b;
            if ("a70".equals(str3)) {
                return false;
            }
            if ("Xiaomi".equals(x.f19760c) && str3.startsWith("HM")) {
                return false;
            }
        }
        if (i2 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = x.b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i2 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = x.b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i2 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(x.f19760c))) {
            String str6 = x.b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i2 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(x.f19760c)) {
            String str7 = x.b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i2 <= 19 && x.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i2 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
        if (x.f19759a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (com.google.android.exoplayer2.util.m.j(str)) {
            return true;
        }
        String strF = com.google.common.base.n.f(mediaCodecInfo.getName());
        if (strF.startsWith("arc.")) {
            return false;
        }
        if (strF.startsWith("omx.google.") || strF.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strF.startsWith("omx.sec.") && strF.contains(".sw.")) || strF.equals("omx.qcom.video.decoder.hevcswvdec") || strF.startsWith("c2.android.") || strF.startsWith("c2.google.")) {
            return true;
        }
        return (strF.startsWith("omx.") || strF.startsWith("c2.")) ? false : true;
    }

    public static int j() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i2;
        if (f17952c == -1) {
            int iMax = 0;
            List listE = e("video/avc", false, false);
            l lVar = listE.isEmpty() ? null : (l) listE.get(0);
            if (lVar != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = lVar.f17942d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i3 = codecProfileLevelArr[iMax].level;
                    if (i3 != 1 && i3 != 2) {
                        switch (i3) {
                            case 8:
                            case 16:
                            case 32:
                                i2 = 101376;
                                break;
                            case 64:
                                i2 = 202752;
                                break;
                            case 128:
                            case 256:
                                i2 = 414720;
                                break;
                            case 512:
                                i2 = 921600;
                                break;
                            case 1024:
                                i2 = 1310720;
                                break;
                            case Barcode.FORMAT_PDF417 /* 2048 */:
                            case 4096:
                                i2 = 2097152;
                                break;
                            case 8192:
                                i2 = 2228224;
                                break;
                            case 16384:
                                i2 = 5652480;
                                break;
                            case MessageValidator.MAX_MESSAGE_LEN /* 32768 */:
                            case Streams.DEFAULT_BUFFER_SIZE /* 65536 */:
                                i2 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i2 = 35651584;
                                break;
                            default:
                                i2 = -1;
                                break;
                        }
                    } else {
                        i2 = 25344;
                    }
                    iMax2 = Math.max(i2, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, x.f19759a >= 21 ? 345600 : 172800);
            }
            f17952c = iMax;
        }
        return f17952c;
    }
}
