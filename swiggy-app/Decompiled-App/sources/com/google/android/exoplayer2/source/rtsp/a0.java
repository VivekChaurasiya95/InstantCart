package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18674a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f18675c;

    public a0(int i2, long j2, Uri uri) {
        this.f18674a = j2;
        this.b = i2;
        this.f18675c = uri;
    }

    public static ImmutableList a(Uri uri, String str) throws ParserException {
        Object[] objArrCopyOf = new Object[4];
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        int i3 = -1;
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            String str2 = strArrSplit[i4];
            String[] strArrSplit2 = str2.split(";", i3);
            int length2 = strArrSplit2.length;
            int i6 = i3;
            int i7 = i4;
            long j2 = -9223372036854775807L;
            int i8 = 0;
            Uri uriB = null;
            while (true) {
                if (i8 >= length2) {
                    String[] strArr = strArrSplit;
                    if (uriB != null && uriB.getScheme() != null) {
                        i3 = -1;
                        if (i6 != -1 || j2 != -9223372036854775807L) {
                            a0 a0Var = new a0(i6, j2, uriB);
                            int i9 = i5 + 1;
                            if (objArrCopyOf.length < i9) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i9));
                            }
                            objArrCopyOf[i5] = a0Var;
                            i4 = i7 + 1;
                            i5 = i9;
                            strArrSplit = strArr;
                        }
                    }
                    throw ParserException.b(str2, null);
                }
                String str3 = strArrSplit2[i8];
                try {
                    String[] strArrSplit3 = str3.split("=", 2);
                    String str4 = strArrSplit3[0];
                    String str5 = strArrSplit3[1];
                    int iHashCode = str4.hashCode();
                    String[] strArr2 = strArrSplit;
                    if (iHashCode != 113759) {
                        if (iHashCode != 116079) {
                            if (iHashCode != 1524180539 || !str4.equals("rtptime")) {
                                throw ParserException.b(str4, null);
                            }
                            j2 = Long.parseLong(str5);
                            i8++;
                            strArrSplit = strArr2;
                        } else {
                            if (!str4.equals(PaymentConstants.URL)) {
                                throw ParserException.b(str4, null);
                            }
                            uriB = b(uri, str5);
                            i8++;
                            strArrSplit = strArr2;
                        }
                    } else {
                        if (!str4.equals("seq")) {
                            throw ParserException.b(str4, null);
                        }
                        i6 = Integer.parseInt(str5);
                        i8++;
                        strArrSplit = strArr2;
                    }
                } catch (Exception e2) {
                    throw ParserException.b(str3, e2);
                }
            }
        }
        return ImmutableList.i(i5, objArrCopyOf);
    }

    public static Uri b(Uri uri, String str) {
        String scheme = uri.getScheme();
        scheme.getClass();
        com.google.android.exoplayer2.util.c.e(scheme.equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        String strValueOf = String.valueOf(str);
        Uri uri3 = Uri.parse(strValueOf.length() != 0 ? "rtsp://".concat(strValueOf) : new String("rtsp://"));
        String string = uri.toString();
        String host = uri3.getHost();
        host.getClass();
        if (host.equals(uri.getHost())) {
            return uri3;
        }
        return string.endsWith(RemoteSettings.FORWARD_SLASH_STRING) ? com.google.android.exoplayer2.util.b.p(string, str) : com.google.android.exoplayer2.util.b.p(string.concat(RemoteSettings.FORWARD_SLASH_STRING), str);
    }
}
