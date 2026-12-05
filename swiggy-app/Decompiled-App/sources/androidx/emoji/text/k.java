package androidx.emoji.text;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f10555a;
    public e b;

    public k(int i2) {
        this.f10555a = new SparseArray(i2);
    }

    public final void a(e eVar, int i2, int i3) {
        int iA = eVar.a(i2);
        SparseArray sparseArray = this.f10555a;
        k kVar = sparseArray == null ? null : (k) sparseArray.get(iA);
        if (kVar == null) {
            kVar = new k(1);
            sparseArray.put(eVar.a(i2), kVar);
        }
        if (i3 > i2) {
            kVar.a(eVar, i2 + 1, i3);
        } else {
            kVar.b = eVar;
        }
    }
}
