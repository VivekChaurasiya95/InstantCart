package com.google.android.play.integrity.internal;

import in.swiggy.android.discovery.services.b0;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class at extends ar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ar f22864d = new at(new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f22865c;

    public at(Object[] objArr) {
        this.f22865c = objArr;
    }

    @Override // com.google.android.play.integrity.internal.ar, com.google.android.play.integrity.internal.ao
    public final int a(Object[] objArr) {
        System.arraycopy(this.f22865c, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int c() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final Object[] d() {
        return this.f22865c;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        b0.m(i2, 0);
        Object obj = this.f22865c[i2];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
