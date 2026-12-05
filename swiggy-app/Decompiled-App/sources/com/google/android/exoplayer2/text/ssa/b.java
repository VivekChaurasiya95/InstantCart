package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import com.google.common.base.n;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19126a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19129e;

    public b(int i2, int i3, int i4, int i5, int i6) {
        this.f19126a = i2;
        this.b = i3;
        this.f19127c = i4;
        this.f19128d = i5;
        this.f19129e = i6;
    }

    public static b a(String str) {
        com.google.android.exoplayer2.util.c.e(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            String strF = n.f(strArrSplit[i6].trim());
            strF.getClass();
            switch (strF) {
                case "end":
                    i3 = i6;
                    break;
                case "text":
                    i5 = i6;
                    break;
                case "start":
                    i2 = i6;
                    break;
                case "style":
                    i4 = i6;
                    break;
            }
        }
        if (i2 == -1 || i3 == -1 || i5 == -1) {
            return null;
        }
        return new b(i2, i3, i4, i5, strArrSplit.length);
    }
}
