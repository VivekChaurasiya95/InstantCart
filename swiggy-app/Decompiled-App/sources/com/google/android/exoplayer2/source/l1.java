package com.google.android.exoplayer2.source;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.exoplayer2.extractor.mp3.d f18628e = new com.google.android.exoplayer2.extractor.mp3.d(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18629a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.o0[] f18630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18631d;

    public l1(String str, com.google.android.exoplayer2.o0... o0VarArr) {
        com.google.android.exoplayer2.util.c.e(o0VarArr.length > 0);
        this.b = str;
        this.f18630c = o0VarArr;
        this.f18629a = o0VarArr.length;
        String str2 = o0VarArr[0].f18080c;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i2 = o0VarArr[0].f18082e | 16384;
        for (int i3 = 1; i3 < o0VarArr.length; i3++) {
            String str3 = o0VarArr[i3].f18080c;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                b(i3, "languages", o0VarArr[0].f18080c, o0VarArr[i3].f18080c);
                return;
            } else {
                if (i2 != (o0VarArr[i3].f18082e | 16384)) {
                    b(i3, "role flags", Integer.toBinaryString(o0VarArr[0].f18082e), Integer.toBinaryString(o0VarArr[i3].f18082e));
                    return;
                }
            }
        }
    }

    public static void b(int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(str.length() + 78, str2), str3));
        sb.append("Different ");
        sb.append(str);
        sb.append(" combined in one TrackGroup: '");
        sb.append(str2);
        sb.append("' (track 0) and '");
        sb.append(str3);
        sb.append("' (track ");
        sb.append(i2);
        sb.append(")");
        com.google.android.exoplayer2.util.b.d("TrackGroup", "", new IllegalStateException(sb.toString()));
    }

    public final int a(com.google.android.exoplayer2.o0 o0Var) {
        int i2 = 0;
        while (true) {
            com.google.android.exoplayer2.o0[] o0VarArr = this.f18630c;
            if (i2 >= o0VarArr.length) {
                return -1;
            }
            if (o0Var == o0VarArr[i2]) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l1.class == obj.getClass()) {
            l1 l1Var = (l1) obj;
            if (this.f18629a == l1Var.f18629a && this.b.equals(l1Var.b) && Arrays.equals(this.f18630c, l1Var.f18630c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f18631d == 0) {
            this.f18631d = defpackage.w.b(527, 31, this.b) + Arrays.hashCode(this.f18630c);
        }
        return this.f18631d;
    }
}
