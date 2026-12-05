package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.x;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f19231a = Pattern.compile("^NOTE([ \t].*)?$");

    public static float a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long b(String str) {
        int i2 = x.f19759a;
        String[] strArrSplit = str.split("\\.", 2);
        long j2 = 0;
        for (String str2 : strArrSplit[0].split(":", -1)) {
            j2 = (j2 * 60) + Long.parseLong(str2);
        }
        long j3 = j2 * 1000;
        if (strArrSplit.length == 2) {
            j3 += Long.parseLong(strArrSplit[1]);
        }
        return j3 * 1000;
    }

    public static void c(com.bumptech.glide.util.a aVar) throws ParserException {
        int i2 = aVar.b;
        String strE = aVar.e();
        if (strE == null || !strE.startsWith("WEBVTT")) {
            aVar.A(i2);
            String strValueOf = String.valueOf(aVar.e());
            throw ParserException.a(strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "), null);
        }
    }
}
