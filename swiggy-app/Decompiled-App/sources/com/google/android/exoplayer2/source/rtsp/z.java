package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f18831c = new z(0, -9223372036854775807L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f18832d = Pattern.compile("npt=([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18833a;
    public final long b;

    public z(long j2, long j3) {
        this.f18833a = j2;
        this.b = j3;
    }

    public static z a(String str) throws ParserException {
        long j2;
        Matcher matcher = f18832d.matcher(str);
        com.google.android.exoplayer2.util.c.e(matcher.matches());
        String strGroup = matcher.group(1);
        strGroup.getClass();
        long j3 = strGroup.equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j2 = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                com.google.android.exoplayer2.util.c.e(j2 > j3);
            } catch (NumberFormatException e2) {
                throw ParserException.b(strGroup2, e2);
            }
        } else {
            j2 = -9223372036854775807L;
        }
        return new z(j3, j2);
    }
}
