package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.a1;
import com.google.common.collect.ImmutableList;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f19695a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f19696c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int[] f19697d = new int[10];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f19698e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f19699f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f19700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f19701h;

    public static long a() throws UnknownHostException {
        synchronized (f19699f) {
        }
        InetAddress byName = InetAddress.getByName("time.android.com");
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis == 0) {
                Arrays.fill(bArr, 40, 48, (byte) 0);
            } else {
                long j2 = jCurrentTimeMillis / 1000;
                long j3 = j2 + 2208988800L;
                bArr[40] = (byte) (j3 >> 24);
                bArr[41] = (byte) (j3 >> 16);
                bArr[42] = (byte) (j3 >> 8);
                bArr[43] = (byte) j3;
                long j4 = ((jCurrentTimeMillis - (j2 * 1000)) * 4294967296L) / 1000;
                bArr[44] = (byte) (j4 >> 24);
                bArr[45] = (byte) (j4 >> 16);
                bArr[46] = (byte) (j4 >> 8);
                bArr[47] = (byte) (Math.random() * 255.0d);
            }
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j5 = (jElapsedRealtime2 - jElapsedRealtime) + jCurrentTimeMillis;
            byte b2 = bArr[0];
            byte b3 = (byte) ((b2 >> 6) & 3);
            byte b4 = (byte) (b2 & 7);
            int i2 = bArr[1] & 255;
            long jM = m(24, bArr);
            long jM2 = m(32, bArr);
            long jM3 = m(40, bArr);
            if (b3 == 3) {
                kotlinx.io.a.B("SNTP: Unsynchronized server");
            } else if (b4 != 4 && b4 != 5) {
                kotlinx.io.a.B(a1.i(26, b4, "SNTP: Untrusted mode: "));
            } else if (i2 == 0 || i2 > 15) {
                kotlinx.io.a.B(a1.i(36, i2, "SNTP: Untrusted stratum: "));
            } else if (jM3 == 0) {
                kotlinx.io.a.B("SNTP: Zero transmitTime");
            }
            long j6 = (j5 + (((jM3 - j5) + (jM2 - jM)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j6;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static String b(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                    break;
                }
                if (cause instanceof UnknownHostException) {
                    strReplace = "UnknownHostException (no network)";
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strReplace2 = strReplace.replace("\n", "\n  ");
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(str.length() + 4, strReplace2));
        sb.append(str);
        sb.append("\n  ");
        sb.append(strReplace2);
        sb.append('\n');
        return sb.toString();
    }

    public static void c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void d(String str, String str2, Throwable th) {
        LogInstrumentation.e(str, b(str2, th));
    }

    public static int e(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        c.i(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            c(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            c(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            c(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    c(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static ImmutableList f(com.google.android.exoplayer2.f fVar, ArrayList arrayList) {
        int i2 = ImmutableList.b;
        Object[] objArrCopyOf = new Object[4];
        int i3 = 0;
        int i4 = 0;
        while (i3 < arrayList.size()) {
            Bundle bundle = (Bundle) arrayList.get(i3);
            bundle.getClass();
            com.google.android.exoplayer2.g gVarA = fVar.a(bundle);
            gVarA.getClass();
            int i5 = i4 + 1;
            if (objArrCopyOf.length < i5) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i5));
            }
            objArrCopyOf[i4] = gVarA;
            i3++;
            i4 = i5;
        }
        return ImmutableList.i(i4, objArrCopyOf);
    }

    public static int[] g(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i2 = iIndexOf5 + 2;
        if (i2 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i2) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static int h(String str) {
        String str2 = str;
        if (str2 == null) {
            return -1;
        }
        ArrayList arrayList = m.f19722a;
        switch (str2) {
            case "audio/x-flac":
                str2 = "audio/flac";
                break;
            case "audio/x-wav":
                str2 = "audio/wav";
                break;
            case "audio/mp3":
                str2 = "audio/mpeg";
                break;
        }
        switch (str2) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/jpeg":
                return 14;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "text/vtt":
                return 13;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int i(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    public static n j(int i2, byte[] bArr, int i3) {
        com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x(bArr, i2 + 2, i3);
        int i4 = 4;
        xVar.r(4);
        int i5 = xVar.i(3);
        xVar.q();
        int i6 = xVar.i(2);
        boolean zH = xVar.h();
        int i7 = xVar.i(5);
        int i8 = 0;
        for (int i9 = 0; i9 < 32; i9++) {
            if (xVar.h()) {
                i8 |= 1 << i9;
            }
        }
        int i10 = 6;
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = xVar.i(8);
        }
        int i12 = 0;
        int i13 = xVar.i(8);
        for (int i14 = 0; i14 < i5; i14++) {
            if (xVar.h()) {
                i12 += 89;
            }
            if (xVar.h()) {
                i12 += 8;
            }
        }
        xVar.r(i12);
        if (i5 > 0) {
            xVar.r((8 - i5) * 2);
        }
        xVar.l();
        int iL = xVar.l();
        if (iL == 3) {
            xVar.q();
        }
        int iL2 = xVar.l();
        int iL3 = xVar.l();
        if (xVar.h()) {
            int iL4 = xVar.l();
            int iL5 = xVar.l();
            int iL6 = xVar.l();
            int iL7 = xVar.l();
            iL2 -= (iL4 + iL5) * ((iL == 1 || iL == 2) ? 2 : 1);
            iL3 -= (iL6 + iL7) * (iL == 1 ? 2 : 1);
        }
        xVar.l();
        xVar.l();
        int iL8 = xVar.l();
        for (int i15 = xVar.h() ? 0 : i5; i15 <= i5; i15++) {
            xVar.l();
            xVar.l();
            xVar.l();
        }
        xVar.l();
        xVar.l();
        xVar.l();
        xVar.l();
        xVar.l();
        xVar.l();
        if (xVar.h() && xVar.h()) {
            int i16 = 0;
            while (i16 < i4) {
                int i17 = 0;
                while (i17 < i10) {
                    if (xVar.h()) {
                        int iMin = Math.min(64, 1 << ((i16 << 1) + 4));
                        if (i16 > 1) {
                            xVar.m();
                        }
                        for (int i18 = 0; i18 < iMin; i18++) {
                            xVar.m();
                        }
                    } else {
                        xVar.l();
                    }
                    i17 += i16 == 3 ? 3 : 1;
                    i10 = 6;
                }
                i16++;
                i4 = 4;
                i10 = 6;
            }
        }
        xVar.r(2);
        if (xVar.h()) {
            xVar.r(8);
            xVar.l();
            xVar.l();
            xVar.q();
        }
        int iL9 = xVar.l();
        boolean zH2 = false;
        int i19 = 0;
        for (int i20 = 0; i20 < iL9; i20++) {
            if (i20 != 0) {
                zH2 = xVar.h();
            }
            if (zH2) {
                xVar.q();
                xVar.l();
                for (int i21 = 0; i21 <= i19; i21++) {
                    if (!xVar.h()) {
                        xVar.q();
                    }
                }
            } else {
                int iL10 = xVar.l();
                int iL11 = xVar.l();
                int i22 = iL10 + iL11;
                for (int i23 = 0; i23 < iL10; i23++) {
                    xVar.l();
                    xVar.q();
                }
                for (int i24 = 0; i24 < iL11; i24++) {
                    xVar.l();
                    xVar.q();
                }
                i19 = i22;
            }
        }
        if (xVar.h()) {
            for (int i25 = 0; i25 < xVar.l(); i25++) {
                xVar.r(iL8 + 5);
            }
        }
        xVar.r(2);
        float f2 = 1.0f;
        if (xVar.h()) {
            if (xVar.h()) {
                int i26 = xVar.i(8);
                if (i26 == 255) {
                    int i27 = xVar.i(16);
                    int i28 = xVar.i(16);
                    if (i27 != 0 && i28 != 0) {
                        f2 = i27 / i28;
                    }
                } else if (i26 < 17) {
                    f2 = b[i26];
                } else {
                    a1.s(46, i26, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (xVar.h()) {
                xVar.q();
            }
            if (xVar.h()) {
                xVar.r(4);
                if (xVar.h()) {
                    xVar.r(24);
                }
            }
            if (xVar.h()) {
                xVar.l();
                xVar.l();
            }
            xVar.q();
            if (xVar.h()) {
                iL3 *= 2;
            }
        }
        return new n(i6, zH, i7, i8, iArr, i13, iL2, iL3, f2);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x0125  */
    /* JADX WARN: Code duplicated, block: B:74:0x0129  */
    /* JADX WARN: Code duplicated, block: B:83:0x0151  */
    /* JADX WARN: Code duplicated, block: B:87:0x0164  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x016d  */
    public static p k(int i2, byte[] bArr, int i3) {
        int iL;
        boolean zH;
        int i4;
        int iL2;
        boolean z;
        boolean zH2;
        int i5;
        int i6;
        int i7;
        float f2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = 1;
        com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x(bArr, i2 + 1, i3);
        int i13 = 8;
        int i14 = xVar.i(8);
        int i15 = xVar.i(8);
        int i16 = xVar.i(8);
        int iL3 = xVar.l();
        if (i14 == 100 || i14 == 110 || i14 == 122 || i14 == 244 || i14 == 44 || i14 == 83 || i14 == 86 || i14 == 118 || i14 == 128 || i14 == 138) {
            iL = xVar.l();
            zH = iL == 3 ? xVar.h() : false;
            xVar.l();
            xVar.l();
            xVar.q();
            if (xVar.h()) {
                int i17 = iL != 3 ? 8 : 12;
                int i18 = 0;
                while (i18 < i17) {
                    if (xVar.h()) {
                        int i19 = i18 < 6 ? 16 : 64;
                        int iM = 8;
                        int i20 = 8;
                        for (int i21 = 0; i21 < i19; i21++) {
                            if (iM != 0) {
                                iM = ((xVar.m() + i20) + 256) % 256;
                            }
                            if (iM != 0) {
                                i20 = iM;
                            }
                        }
                    }
                    i18++;
                }
            }
        } else {
            iL = 1;
            zH = false;
        }
        int iL4 = xVar.l() + 4;
        int iL5 = xVar.l();
        if (iL5 != 0) {
            if (iL5 == 1) {
                boolean zH3 = xVar.h();
                xVar.m();
                xVar.m();
                i4 = 16;
                long jL = xVar.l();
                xVar = xVar;
                for (int i22 = 0; i22 < jL; i22++) {
                    xVar.l();
                }
                z = zH3;
                i13 = 8;
                iL2 = 0;
            } else {
                i4 = 16;
                iL2 = 0;
            }
            xVar.l();
            xVar.q();
            int iL6 = xVar.l() + 1;
            int iL7 = xVar.l() + 1;
            zH2 = xVar.h();
            i5 = 2 - (zH2 ? 1 : 0);
            int i23 = iL7 * i5;
            if (!zH2) {
                xVar.q();
            }
            xVar.q();
            i6 = iL6 * 16;
            i7 = i23 * 16;
            if (xVar.h()) {
                int iL8 = xVar.l();
                int iL9 = xVar.l();
                int iL10 = xVar.l();
                int iL11 = xVar.l();
                if (iL != 0) {
                    if (iL == 3) {
                        i11 = 1;
                    } else {
                        i11 = 2;
                    }
                    i5 *= iL == 1 ? 2 : 1;
                    i12 = i11;
                }
                i6 -= (iL8 + iL9) * i12;
                i7 -= (iL10 + iL11) * i5;
            }
            int i24 = i6;
            f2 = 1.0f;
            if (xVar.h() && xVar.h()) {
                i8 = xVar.i(i13);
                if (i8 == 255) {
                    int i25 = i4;
                    i9 = xVar.i(i25);
                    i10 = xVar.i(i25);
                    if (i9 != 0 && i10 != 0) {
                        f2 = i9 / i10;
                    }
                } else if (i8 < 17) {
                    f2 = b[i8];
                } else {
                    a1.s(46, i8, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            return new p(i14, i15, i16, iL3, i24, i7, f2, zH, zH2, iL4, iL5, iL2, z);
        }
        iL2 = xVar.l() + 4;
        i4 = 16;
        z = false;
        xVar.l();
        xVar.q();
        int iL12 = xVar.l() + 1;
        int iL13 = xVar.l() + 1;
        zH2 = xVar.h();
        i5 = 2 - (zH2 ? 1 : 0);
        int i26 = iL13 * i5;
        if (!zH2) {
            xVar.q();
        }
        xVar.q();
        i6 = iL12 * 16;
        i7 = i26 * 16;
        if (xVar.h()) {
            int iL14 = xVar.l();
            int iL15 = xVar.l();
            int iL16 = xVar.l();
            int iL17 = xVar.l();
            if (iL != 0) {
                if (iL == 3) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                i5 *= iL == 1 ? 2 : 1;
                i12 = i11;
            }
            i6 -= (iL14 + iL15) * i12;
            i7 -= (iL16 + iL17) * i5;
        }
        int i27 = i6;
        f2 = 1.0f;
        if (xVar.h()) {
            i8 = xVar.i(i13);
            if (i8 == 255) {
                int i28 = i4;
                i9 = xVar.i(i28);
                i10 = xVar.i(i28);
                if (i9 != 0) {
                    f2 = i9 / i10;
                }
            } else if (i8 < 17) {
                f2 = b[i8];
            } else {
                a1.s(46, i8, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
            }
        }
        return new p(i14, i15, i16, iL3, i27, i7, f2, zH, zH2, iL4, iL5, iL2, z);
    }

    public static long l(int i2, byte[] bArr) {
        int i3 = bArr[i2];
        int i4 = bArr[i2 + 1];
        int i5 = bArr[i2 + 2];
        int i6 = bArr[i2 + 3];
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        return (((long) i3) << 24) + (((long) i4) << 16) + (((long) i5) << 8) + ((long) i6);
    }

    public static long m(int i2, byte[] bArr) {
        long jL = l(i2, bArr);
        long jL2 = l(i2 + 4, bArr);
        if (jL == 0 && jL2 == 0) {
            return 0L;
        }
        return ((jL2 * 1000) / 4294967296L) + ((jL - 2208988800L) * 1000);
    }

    public static String n(StringBuilder sb, int i2, int i3) {
        int i4;
        int iLastIndexOf;
        if (i2 >= i3) {
            return sb.toString();
        }
        if (sb.charAt(i2) == '/') {
            i2++;
        }
        int i5 = i2;
        int i6 = i5;
        while (i5 <= i3) {
            if (i5 == i3) {
                i4 = i5;
            } else if (sb.charAt(i5) == '/') {
                i4 = i5 + 1;
            } else {
                i5++;
            }
            int i7 = i6 + 1;
            if (i5 == i7 && sb.charAt(i6) == '.') {
                sb.delete(i6, i4);
                i3 -= i4 - i6;
            } else {
                if (i5 == i6 + 2 && sb.charAt(i6) == '.' && sb.charAt(i7) == '.') {
                    iLastIndexOf = sb.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING, i6 - 2) + 1;
                    int i8 = iLastIndexOf > i2 ? iLastIndexOf : i2;
                    sb.delete(i8, i4);
                    i3 -= i4 - i8;
                } else {
                    iLastIndexOf = i5 + 1;
                }
                i6 = iLastIndexOf;
            }
            i5 = i6;
        }
        return sb.toString();
    }

    public static String o(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrG = g(str2);
        if (iArrG[0] != -1) {
            sb.append(str2);
            n(sb, iArrG[1], iArrG[2]);
            return sb.toString();
        }
        int[] iArrG2 = g(str);
        if (iArrG[3] == 0) {
            sb.append((CharSequence) str, 0, iArrG2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrG[2] == 0) {
            sb.append((CharSequence) str, 0, iArrG2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i2 = iArrG[1];
        if (i2 != 0) {
            int i3 = iArrG2[0] + 1;
            sb.append((CharSequence) str, 0, i3);
            sb.append(str2);
            return n(sb, iArrG[1] + i3, i3 + iArrG[2]);
        }
        if (str2.charAt(i2) == '/') {
            sb.append((CharSequence) str, 0, iArrG2[1]);
            sb.append(str2);
            int i4 = iArrG2[1];
            return n(sb, i4, iArrG[2] + i4);
        }
        int i5 = iArrG2[0] + 2;
        int i6 = iArrG2[1];
        if (i5 >= i6 || i6 != iArrG2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrG2[2] - 1);
            int i7 = iLastIndexOf == -1 ? iArrG2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i7);
            sb.append(str2);
            return n(sb, iArrG2[1], i7 + iArrG[2]);
        }
        sb.append((CharSequence) str, 0, i6);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(str2);
        int i8 = iArrG2[1];
        return n(sb, i8, iArrG[2] + i8 + 1);
    }

    public static Uri p(String str, String str2) {
        return Uri.parse(o(str, str2));
    }

    public static int q(int i2, byte[] bArr) {
        int i3;
        synchronized (f19696c) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    if (i4 >= i2 - 2) {
                        i4 = i2;
                        break;
                    }
                    try {
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArr = f19697d;
                    if (iArr.length <= i5) {
                        f19697d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f19697d[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = f19697d[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static void r(String str, String str2, Exception exc) {
        LogInstrumentation.w(str, b(str2, exc));
    }
}
