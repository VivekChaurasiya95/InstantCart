package androidx.core.util;

import android.util.SparseBooleanArray;
import kotlin.collections.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9860a;
    final /* synthetic */ SparseBooleanArray b;

    public e(SparseBooleanArray sparseBooleanArray) {
        this.b = sparseBooleanArray;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9860a < this.b.size();
    }

    @Override // kotlin.collections.k0
    public final int nextInt() {
        SparseBooleanArray sparseBooleanArray = this.b;
        int i2 = this.f9860a;
        this.f9860a = i2 + 1;
        return sparseBooleanArray.keyAt(i2);
    }
}
