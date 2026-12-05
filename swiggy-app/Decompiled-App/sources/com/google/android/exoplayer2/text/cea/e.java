package com.google.android.exoplayer2.text.cea;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final int[] A;
    public static final boolean[] B;
    public static final int[] C;
    public static final int[] D;
    public static final int[] E;
    public static final int[] F;
    public static final int w = c(2, 2, 2, 0);
    public static final int x;
    public static final int[] y;
    public static final int[] z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19026a = new ArrayList();
    public final SpannableStringBuilder b = new SpannableStringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19037m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;

    static {
        int iC = c(0, 0, 0, 0);
        x = iC;
        int iC2 = c(0, 0, 0, 3);
        y = new int[]{0, 0, 0, 0, 0, 2, 0};
        z = new int[]{0, 0, 0, 0, 0, 0, 2};
        A = new int[]{3, 3, 3, 3, 3, 3, 1};
        B = new boolean[]{false, false, false, true, true, true, false};
        C = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        D = new int[]{0, 1, 2, 3, 4, 3, 4};
        E = new int[]{0, 0, 0, 0, 0, 3, 3};
        F = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public static int c(int i2, int i3, int i4, int i5) {
        int i6;
        com.google.android.exoplayer2.util.c.h(i2, 4);
        com.google.android.exoplayer2.util.c.h(i3, 4);
        com.google.android.exoplayer2.util.c.h(i4, 4);
        com.google.android.exoplayer2.util.c.h(i5, 4);
        if (i5 == 0 || i5 == 1) {
            i6 = 255;
        } else if (i5 == 2) {
            i6 = 127;
        } else if (i5 != 3) {
            i6 = 255;
        } else {
            i6 = 0;
        }
        return Color.argb(i6, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0, i4 <= 1 ? 0 : 255);
    }

    public final void a(char c2) {
        SpannableStringBuilder spannableStringBuilder = this.b;
        if (c2 != '\n') {
            spannableStringBuilder.append(c2);
            return;
        }
        SpannableString spannableStringB = b();
        ArrayList arrayList = this.f19026a;
        arrayList.add(spannableStringB);
        spannableStringBuilder.clear();
        if (this.p != -1) {
            this.p = 0;
        }
        if (this.q != -1) {
            this.q = 0;
        }
        if (this.r != -1) {
            this.r = 0;
        }
        if (this.t != -1) {
            this.t = 0;
        }
        while (true) {
            if ((!this.f19035k || arrayList.size() < this.f19034j) && arrayList.size() < 15) {
                return;
            } else {
                arrayList.remove(0);
            }
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.p != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.p, length, 33);
            }
            if (this.q != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.q, length, 33);
            }
            if (this.r != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, length, 33);
            }
            if (this.t != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f19026a.clear();
        this.b.clear();
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.t = -1;
        this.v = 0;
        this.f19027c = false;
        this.f19028d = false;
        this.f19029e = 4;
        this.f19030f = false;
        this.f19031g = 0;
        this.f19032h = 0;
        this.f19033i = 0;
        this.f19034j = 15;
        this.f19035k = true;
        this.f19036l = 0;
        this.f19037m = 0;
        this.n = 0;
        int i2 = x;
        this.o = i2;
        this.s = w;
        this.u = i2;
    }

    public final void e(boolean z2, boolean z3) {
        int i2 = this.p;
        SpannableStringBuilder spannableStringBuilder = this.b;
        if (i2 != -1) {
            if (!z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.p, spannableStringBuilder.length(), 33);
                this.p = -1;
            }
        } else if (z2) {
            this.p = spannableStringBuilder.length();
        }
        if (this.q == -1) {
            if (z3) {
                this.q = spannableStringBuilder.length();
            }
        } else {
            if (z3) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.q, spannableStringBuilder.length(), 33);
            this.q = -1;
        }
    }

    public final void f(int i2, int i3) {
        int i4 = this.r;
        SpannableStringBuilder spannableStringBuilder = this.b;
        if (i4 != -1 && this.s != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, spannableStringBuilder.length(), 33);
        }
        if (i2 != w) {
            this.r = spannableStringBuilder.length();
            this.s = i2;
        }
        if (this.t != -1 && this.u != i3) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, spannableStringBuilder.length(), 33);
        }
        if (i3 != x) {
            this.t = spannableStringBuilder.length();
            this.u = i3;
        }
    }
}
