package com.google.android.exoplayer2.source.chunk;

import android.util.SparseArray;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.google.android.exoplayer2.extractor.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.exoplayer2.extractor.m f18200j = new com.google.android.exoplayer2.extractor.m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.j f18201a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f18202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f18203d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f18205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f18207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o0[] f18208i;

    public d(com.google.android.exoplayer2.extractor.j jVar, int i2, o0 o0Var) {
        this.f18201a = jVar;
        this.b = i2;
        this.f18202c = o0Var;
    }

    public final void a(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, long j2, long j3) {
        this.f18205f = aVar;
        this.f18206g = j3;
        boolean z = this.f18204e;
        com.google.android.exoplayer2.extractor.j jVar = this.f18201a;
        if (!z) {
            jVar.d(this);
            if (j2 != -9223372036854775807L) {
                jVar.a(0L, j2);
            }
            this.f18204e = true;
            return;
        }
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        jVar.a(0L, j2);
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f18203d;
            if (i2 >= sparseArray.size()) {
                return;
            }
            c cVar = (c) sparseArray.valueAt(i2);
            if (aVar == null) {
                cVar.f18198e = cVar.f18196c;
            } else {
                cVar.f18199f = j3;
                v vVarO = aVar.O(cVar.f18195a);
                cVar.f18198e = vVarO;
                o0 o0Var = cVar.f18197d;
                if (o0Var != null) {
                    vVarO.b(o0Var);
                }
            }
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final void v(s sVar) {
        this.f18207h = sVar;
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final void x() {
        SparseArray sparseArray = this.f18203d;
        o0[] o0VarArr = new o0[sparseArray.size()];
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            o0 o0Var = ((c) sparseArray.valueAt(i2)).f18197d;
            com.google.android.exoplayer2.util.c.j(o0Var);
            o0VarArr[i2] = o0Var;
        }
        this.f18208i = o0VarArr;
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final v y(int i2, int i3) {
        SparseArray sparseArray = this.f18203d;
        c cVar = (c) sparseArray.get(i2);
        if (cVar == null) {
            com.google.android.exoplayer2.util.c.i(this.f18208i == null);
            cVar = new c(i2, i3, i3 == this.b ? this.f18202c : null);
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = this.f18205f;
            long j2 = this.f18206g;
            if (aVar == null) {
                cVar.f18198e = cVar.f18196c;
            } else {
                cVar.f18199f = j2;
                v vVarO = aVar.O(i3);
                cVar.f18198e = vVarO;
                o0 o0Var = cVar.f18197d;
                if (o0Var != null) {
                    vVarO.b(o0Var);
                }
            }
            sparseArray.put(i2, cVar);
        }
        return cVar;
    }
}
