package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class MultimapBuilder$ArrayListSupplier<V> implements com.google.common.base.q, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22975a;

    public MultimapBuilder$ArrayListSupplier() {
        com.google.android.play.core.appupdate.b.M(2, "expectedValuesPerKey");
        this.f22975a = 2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return new ArrayList(this.f22975a);
    }
}
