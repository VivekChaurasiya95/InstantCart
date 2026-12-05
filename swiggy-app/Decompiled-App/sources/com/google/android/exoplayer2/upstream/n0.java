package com.google.android.exoplayer2.upstream;

import androidx.camera.camera2.internal.d2;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d2 f19627h = new d2(22);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d2 f19628i = new d2(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19629a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19634g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0[] f19630c = new m0[5];
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19631d = -1;

    public n0(int i2) {
        this.f19629a = i2;
    }

    public final void a(float f2, int i2) {
        m0 m0Var;
        int i3 = this.f19631d;
        ArrayList arrayList = this.b;
        if (i3 != 1) {
            Collections.sort(arrayList, f19627h);
            this.f19631d = 1;
        }
        int i4 = this.f19634g;
        m0[] m0VarArr = this.f19630c;
        if (i4 > 0) {
            int i5 = i4 - 1;
            this.f19634g = i5;
            m0Var = m0VarArr[i5];
        } else {
            m0Var = new m0();
        }
        int i6 = this.f19632e;
        this.f19632e = i6 + 1;
        m0Var.f19620a = i6;
        m0Var.b = i2;
        m0Var.f19621c = f2;
        arrayList.add(m0Var);
        this.f19633f += i2;
        while (true) {
            int i7 = this.f19633f;
            int i8 = this.f19629a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            m0 m0Var2 = (m0) arrayList.get(0);
            int i10 = m0Var2.b;
            if (i10 <= i9) {
                this.f19633f -= i10;
                arrayList.remove(0);
                int i11 = this.f19634g;
                if (i11 < 5) {
                    this.f19634g = i11 + 1;
                    m0VarArr[i11] = m0Var2;
                }
            } else {
                m0Var2.b = i10 - i9;
                this.f19633f -= i9;
            }
        }
    }

    public final float b() {
        int i2 = this.f19631d;
        ArrayList arrayList = this.b;
        if (i2 != 0) {
            Collections.sort(arrayList, f19628i);
            this.f19631d = 0;
        }
        float f2 = 0.5f * this.f19633f;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            m0 m0Var = (m0) arrayList.get(i4);
            i3 += m0Var.b;
            if (i3 >= f2) {
                return m0Var.f19621c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((m0) androidx.camera.camera2.internal.l.g(1, arrayList)).f19621c;
    }
}
