package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.l0;
import com.google.common.collect.t1;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f18821a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");
    public static final Pattern b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f18822c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f18823d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f18824e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f18825f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f18826g = new String(new byte[]{10});

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f18827h = new String(new byte[]{13, 10});

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                kotlinx.io.a.w();
                return 0;
        }
    }

    public static ImmutableList b(String str) {
        if (str == null) {
            return ImmutableList.m();
        }
        Object[] objArrCopyOf = new Object[4];
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String[] strArrSplit = str.split(",\\s?", -1);
        int length = strArrSplit.length;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i3 < length) {
            Integer numValueOf = Integer.valueOf(a(strArrSplit[i3]));
            int i5 = i4 + 1;
            if (objArrCopyOf.length < i5) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i5));
            } else {
                if (z) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
                }
                objArrCopyOf[i4] = numValueOf;
                i3++;
                i4++;
            }
            z = false;
            objArrCopyOf[i4] = numValueOf;
            i3++;
            i4++;
        }
        return ImmutableList.i(i4, objArrCopyOf);
    }

    public static in.swiggy.android.mndutils.n c(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String[] strArrSplit = userInfo.split(":", 2);
        return new in.swiggy.android.mndutils.n(strArrSplit[0], strArrSplit[1], false, 8);
    }

    public static com.google.android.exoplayer2.util.r d(String str) {
        Matcher matcher = f18824e.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(3);
            strGroup2.getClass();
            String strGroup3 = matcher.group(4);
            int i2 = com.google.common.base.l.f22916a;
            return new com.google.android.exoplayer2.util.r(2, strGroup, strGroup2, strGroup3 != null ? strGroup3 : "");
        }
        Matcher matcher2 = f18825f.matcher(str);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(str);
            throw ParserException.b(strValueOf.length() != 0 ? "Invalid WWW-Authenticate header ".concat(strValueOf) : new String("Invalid WWW-Authenticate header "), null);
        }
        String strGroup4 = matcher2.group(1);
        strGroup4.getClass();
        return new com.google.android.exoplayer2.util.r(1, strGroup4, "", "");
    }

    public static Uri e(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String authority = uri.getAuthority();
        authority.getClass();
        com.google.android.exoplayer2.util.c.e(authority.contains("@"));
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return uri.buildUpon().encodedAuthority(authority.split("@", -1)[1]).build();
    }

    public static ImmutableList f(y yVar) {
        n nVar = yVar.f18829c;
        com.google.android.exoplayer2.util.c.e(nVar.b("CSeq") != null);
        l0 l0Var = new l0();
        Object[] objArr = {g(yVar.b), yVar.f18828a, "RTSP/1.0"};
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        l0Var.I(String.format(Locale.US, "%s %s %s", objArr));
        ImmutableListMultimap immutableListMultimap = nVar.f18767a;
        t1 it = immutableListMultimap.e().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ImmutableList immutableListG = immutableListMultimap.g(str);
            for (int i3 = 0; i3 < immutableListG.size(); i3++) {
                l0Var.I(String.format(Locale.US, "%s: %s", str, immutableListG.get(i3)));
            }
        }
        l0Var.I("");
        l0Var.I(yVar.f18830d);
        return l0Var.K();
    }

    public static String g(int i2) {
        switch (i2) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                kotlinx.io.a.z();
                return null;
        }
    }
}
