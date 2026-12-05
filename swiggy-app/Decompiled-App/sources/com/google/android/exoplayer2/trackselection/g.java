package com.google.android.exoplayer2.trackselection;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.source.m1;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends w {
    public static final g O = new g(new h());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final SparseArray M;
    public final SparseBooleanArray N;
    public final int z;

    public g(h hVar) {
        super(hVar);
        this.A = hVar.z;
        this.B = hVar.A;
        this.C = hVar.B;
        this.D = hVar.C;
        this.E = hVar.D;
        this.F = hVar.E;
        this.G = hVar.F;
        this.H = hVar.G;
        this.I = hVar.H;
        this.z = hVar.I;
        this.J = hVar.J;
        this.K = hVar.K;
        this.L = hVar.L;
        this.M = hVar.M;
        this.N = hVar.N;
    }

    @Override // com.google.android.exoplayer2.trackselection.w
    public final v a() {
        return new h(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.w
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (super.equals(gVar) && this.A == gVar.A && this.B == gVar.B && this.C == gVar.C && this.D == gVar.D && this.E == gVar.E && this.F == gVar.F && this.G == gVar.G && this.H == gVar.H && this.I == gVar.I && this.z == gVar.z && this.J == gVar.J && this.K == gVar.K && this.L == gVar.L) {
                SparseBooleanArray sparseBooleanArray = gVar.N;
                SparseBooleanArray sparseBooleanArray2 = this.N;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i2 = 0; i2 < size; i2++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i2)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = gVar.M;
                    SparseArray sparseArray2 = this.M;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i3 = 0; i3 < size2; i3++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i3));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i3);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        m1 m1Var = (m1) entry.getKey();
                                        if (!map2.containsKey(m1Var) || !com.google.android.exoplayer2.util.x.a(entry.getValue(), map2.get(m1Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.trackselection.w
    public final int hashCode() {
        return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + this.z) * 31) + (this.J ? 1 : 0)) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0);
    }
}
