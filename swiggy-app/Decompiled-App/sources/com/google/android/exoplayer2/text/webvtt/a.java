package com.google.android.exoplayer2.text.webvtt;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f19194c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f19195d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.a f19196a = new com.bumptech.glide.util.a();
    public final StringBuilder b = new StringBuilder();

    public static String a(com.bumptech.glide.util.a aVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i2 = aVar.b;
        int i3 = aVar.f15603c;
        while (i2 < i3 && !z) {
            char c2 = (char) aVar.f15602a[i2];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i2++;
                sb.append(c2);
            }
        }
        aVar.B(i2 - aVar.b);
        return sb.toString();
    }

    public static String b(com.bumptech.glide.util.a aVar, StringBuilder sb) {
        c(aVar);
        if (aVar.a() == 0) {
            return null;
        }
        String strA = a(aVar, sb);
        if (!"".equals(strA)) {
            return strA;
        }
        char cQ = (char) aVar.q();
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append(cQ);
        return sb2.toString();
    }

    public static void c(com.bumptech.glide.util.a aVar) {
        while (true) {
            for (boolean z = true; aVar.a() > 0 && z; z = false) {
                int i2 = aVar.b;
                byte[] bArr = aVar.f15602a;
                byte b = bArr[i2];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    aVar.B(1);
                } else {
                    int i3 = aVar.f15603c;
                    int i4 = i2 + 2;
                    if (i4 <= i3) {
                        int i5 = i2 + 1;
                        if (b == 47 && bArr[i5] == 42) {
                            while (true) {
                                int i6 = i4 + 1;
                                if (i6 >= i3) {
                                    break;
                                }
                                if (((char) bArr[i4]) == '*' && ((char) bArr[i6]) == '/') {
                                    i4 += 2;
                                    i3 = i4;
                                } else {
                                    i4 = i6;
                                }
                            }
                            aVar.B(i3 - aVar.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
