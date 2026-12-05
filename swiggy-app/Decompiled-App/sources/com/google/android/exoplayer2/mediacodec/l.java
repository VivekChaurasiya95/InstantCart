package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17940a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f17942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17946h;

    public l(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.f17940a = str;
        this.b = str2;
        this.f17941c = str3;
        this.f17942d = codecCapabilities;
        this.f17945g = z;
        this.f17943e = z2;
        this.f17944f = z3;
        this.f17946h = com.google.android.exoplayer2.util.m.l(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(x.f(i2, widthAlignment) * widthAlignment, x.f(i3, heightAlignment) * heightAlignment);
        int i4 = point.x;
        int i5 = point.y;
        return (d2 == -1.0d || d2 < 1.0d) ? videoCapabilities.isSizeSupported(i4, i5) : videoCapabilities.areSizeAndRateSupported(i4, i5, Math.floor(d2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public static l g(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        boolean z3;
        int i2;
        if (codecCapabilities == null || (i2 = x.f19759a) < 19 || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z3 = false;
        } else {
            if (i2 <= 22) {
                String str4 = x.f19761d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (codecCapabilities != null && x.f19759a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new l(str, str2, str3, codecCapabilities, z, z3, z2 || (codecCapabilities != null && x.f19759a >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    public final com.google.android.exoplayer2.decoder.g b(o0 o0Var, o0 o0Var2) {
        o0 o0Var3;
        o0 o0Var4;
        int i2 = !x.a(o0Var.f18089l, o0Var2.f18089l) ? 8 : 0;
        if (this.f17946h) {
            if (o0Var.t != o0Var2.t) {
                i2 |= 1024;
            }
            if (!this.f17943e && (o0Var.q != o0Var2.q || o0Var.r != o0Var2.r)) {
                i2 |= 512;
            }
            if (!x.a(o0Var.x, o0Var2.x)) {
                i2 |= Barcode.FORMAT_PDF417;
            }
            if (x.f19761d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f17940a) && !o0Var.b(o0Var2)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new com.google.android.exoplayer2.decoder.g(this.f17940a, o0Var, o0Var2, o0Var.b(o0Var2) ? 3 : 2, 0);
            }
            o0Var3 = o0Var;
            o0Var4 = o0Var2;
        } else {
            o0Var3 = o0Var;
            o0Var4 = o0Var2;
            if (o0Var3.y != o0Var4.y) {
                i2 |= 4096;
            }
            if (o0Var3.z != o0Var4.z) {
                i2 |= 8192;
            }
            if (o0Var3.A != o0Var4.A) {
                i2 |= 16384;
            }
            String str = this.b;
            if (i2 == 0 && "audio/mp4a-latm".equals(str)) {
                Pair pairD = s.d(o0Var3);
                Pair pairD2 = s.d(o0Var4);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new com.google.android.exoplayer2.decoder.g(this.f17940a, o0Var3, o0Var4, 3, 0);
                    }
                }
            }
            if (!o0Var3.b(o0Var4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new com.google.android.exoplayer2.decoder.g(this.f17940a, o0Var3, o0Var4, 1, 0);
            }
        }
        return new com.google.android.exoplayer2.decoder.g(this.f17940a, o0Var3, o0Var4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public final boolean c(o0 o0Var) {
        Pair pairD;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        boolean z;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i2;
        String str = o0Var.f18089l;
        int i3 = o0Var.r;
        int i4 = o0Var.q;
        String str2 = o0Var.f18086i;
        String str3 = this.b;
        if (!str3.equals(str) && !str3.equals(s.b(o0Var))) {
            return false;
        }
        boolean z2 = this.f17946h;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17942d;
        if (str2 == null || (pairD = s.d(o0Var)) == null) {
            z = false;
        } else {
            int iIntValue = ((Integer) pairD.first).intValue();
            int iIntValue2 = ((Integer) pairD.second).intValue();
            int i5 = 2;
            if ("video/dolby-vision".equals(o0Var.f18089l)) {
                if ("video/avc".equals(str3)) {
                    iIntValue2 = 0;
                    iIntValue = 8;
                } else if ("video/hevc".equals(str3)) {
                    iIntValue2 = 0;
                    iIntValue = 2;
                }
            }
            if (z2 || iIntValue == 42) {
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                z = false;
                if (x.f19759a <= 23 && "video/x-vnd.on2.vp9".equals(str3) && codecProfileLevelArr.length == 0) {
                    int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    if (iIntValue3 >= 180000000) {
                        i5 = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i5 = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i5 = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i5 = 128;
                    } else if (iIntValue3 >= 18000000) {
                        i5 = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i5 = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i5 = 16;
                    } else if (iIntValue3 >= 3600000) {
                        i5 = 8;
                    } else if (iIntValue3 >= 1800000) {
                        i5 = 4;
                    } else if (iIntValue3 < 800000) {
                        i5 = 1;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i5;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                int length = codecProfileLevelArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        int length2 = str2.length() + 22;
                        String str4 = this.f17941c;
                        StringBuilder sb = new StringBuilder(str4.length() + length2);
                        sb.append("codec.profileLevel, ");
                        sb.append(str2);
                        sb.append(", ");
                        sb.append(str4);
                        f(sb.toString());
                        return false;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i6];
                    if (codecProfileLevel2.profile == iIntValue && codecProfileLevel2.level >= iIntValue2) {
                        break;
                    }
                    i6++;
                }
            } else {
                z = false;
            }
        }
        if (!z2) {
            int i7 = x.f19759a;
            if (i7 >= 21) {
                int i8 = o0Var.z;
                if (i8 != -1) {
                    if (codecCapabilities == null) {
                        f("sampleRate.caps");
                        return z;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        f("sampleRate.aCaps");
                        return z;
                    }
                    if (!audioCapabilities.isSampleRateSupported(i8)) {
                        StringBuilder sb2 = new StringBuilder(31);
                        sb2.append("sampleRate.support, ");
                        sb2.append(i8);
                        f(sb2.toString());
                        return z;
                    }
                }
                int i9 = o0Var.y;
                if (i9 != -1) {
                    if (codecCapabilities == null) {
                        f("channelCount.caps");
                        return z;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        f("channelCount.aCaps");
                        return z;
                    }
                    int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                    if (maxInputChannelCount <= 1 && ((i7 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str3) && !"audio/3gpp".equals(str3) && !"audio/amr-wb".equals(str3) && !"audio/mp4a-latm".equals(str3) && !"audio/vorbis".equals(str3) && !"audio/opus".equals(str3) && !"audio/raw".equals(str3) && !"audio/flac".equals(str3) && !"audio/g711-alaw".equals(str3) && !"audio/g711-mlaw".equals(str3) && !"audio/gsm".equals(str3))) {
                        if ("audio/ac3".equals(str3)) {
                            i2 = 6;
                        } else {
                            i2 = "audio/eac3".equals(str3) ? 16 : 30;
                        }
                        String str5 = this.f17940a;
                        StringBuilder sb3 = new StringBuilder(com.appsflyer.internal.k.b(59, str5));
                        sb3.append("AssumedMaxChannelAdjustment: ");
                        sb3.append(str5);
                        sb3.append(", [");
                        sb3.append(maxInputChannelCount);
                        sb3.append(" to ");
                        sb3.append(i2);
                        sb3.append("]");
                        LogInstrumentation.w("MediaCodecInfo", sb3.toString());
                        maxInputChannelCount = i2;
                    }
                    if (maxInputChannelCount < i9) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("channelCount.support, ");
                        sb4.append(i9);
                        f(sb4.toString());
                        return z;
                    }
                }
            }
        } else if (i4 > 0 && i3 > 0) {
            if (x.f19759a >= 21) {
                return e(o0Var.s, i4, i3);
            }
            boolean z3 = i4 * i3 <= s.j() ? true : z;
            if (!z3) {
                StringBuilder sb5 = new StringBuilder(40);
                sb5.append("legacyFrameSize, ");
                sb5.append(i4);
                sb5.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                sb5.append(i3);
                f(sb5.toString());
            }
            return z3;
        }
        return true;
    }

    public final boolean d(o0 o0Var) {
        if (this.f17946h) {
            return this.f17943e;
        }
        Pair pairD = s.d(o0Var);
        return pairD != null && ((Integer) pairD.first).intValue() == 42;
    }

    public final boolean e(double d2, int i2, int i3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17942d;
        if (codecCapabilities == null) {
            f("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            f("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i2, i3, d2)) {
            return true;
        }
        if (i2 < i3) {
            String str = this.f17940a;
            if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(x.b)) && a(videoCapabilities, i3, i2, d2)) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("sizeAndRate.rotated, ");
                sb.append(i2);
                sb.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                sb.append(i3);
                sb.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                sb.append(d2);
                String string = sb.toString();
                String str2 = x.f19762e;
                int iB = com.appsflyer.internal.k.b(string.length() + 25, str);
                String str3 = this.b;
                StringBuilder sb2 = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(iB, str3), str2));
                sb2.append("AssumedSupport [");
                sb2.append(string);
                sb2.append("] [");
                sb2.append(str);
                androidx.compose.ui.unit.a.z(sb2, ", ", str3, "] [", str2);
                sb2.append("]");
                LogInstrumentation.d("MediaCodecInfo", sb2.toString());
                return true;
            }
        }
        StringBuilder sb3 = new StringBuilder(69);
        sb3.append("sizeAndRate.support, ");
        sb3.append(i2);
        sb3.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
        sb3.append(i3);
        sb3.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
        sb3.append(d2);
        f(sb3.toString());
        return false;
    }

    public final void f(String str) {
        String str2 = x.f19762e;
        int length = str.length() + 20;
        String str3 = this.f17940a;
        int iB = com.appsflyer.internal.k.b(length, str3);
        String str4 = this.b;
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(iB, str4), str2));
        sb.append("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str3);
        androidx.compose.ui.unit.a.z(sb, ", ", str4, "] [", str2);
        sb.append("]");
        LogInstrumentation.d("MediaCodecInfo", sb.toString());
    }

    public final String toString() {
        return this.f17940a;
    }
}
