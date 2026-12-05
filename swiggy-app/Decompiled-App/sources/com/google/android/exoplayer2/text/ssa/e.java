package com.google.android.exoplayer2.text.ssa;

import android.graphics.Color;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19141a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f19142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19147h;

    public e(String str, int i2, Integer num, float f2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f19141a = str;
        this.b = i2;
        this.f19142c = num;
        this.f19143d = f2;
        this.f19144e = z;
        this.f19145f = z2;
        this.f19146g = z3;
        this.f19147h = z4;
    }

    public static int a(String str) {
        boolean z;
        try {
            int i2 = Integer.parseInt(str.trim());
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                return i2;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        LogInstrumentation.w("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i2 = Integer.parseInt(str);
            return i2 == 1 || i2 == -1;
        } catch (NumberFormatException e2) {
            StringBuilder sb = new StringBuilder(k.b(33, str));
            sb.append("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            com.google.android.exoplayer2.util.b.r("SsaStyle", sb.toString(), e2);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j2 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            com.google.android.exoplayer2.util.c.e(j2 <= 4294967295L);
            return Integer.valueOf(Color.argb(com.google.common.primitives.a.b(((j2 >> 24) & 255) ^ 255), com.google.common.primitives.a.b(j2 & 255), com.google.common.primitives.a.b((j2 >> 8) & 255), com.google.common.primitives.a.b((j2 >> 16) & 255)));
        } catch (IllegalArgumentException e2) {
            StringBuilder sb = new StringBuilder(k.b(36, str));
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            com.google.android.exoplayer2.util.b.r("SsaStyle", sb.toString(), e2);
            return null;
        }
    }
}
