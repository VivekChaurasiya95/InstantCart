package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.collection.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15605g;

    @Override // androidx.collection.z0, java.util.Map
    public final void clear() {
        this.f15605g = 0;
        super.clear();
    }

    @Override // androidx.collection.z0
    public final void h(androidx.collection.g gVar) {
        this.f15605g = 0;
        super.h(gVar);
    }

    @Override // androidx.collection.z0, java.util.Map
    public final int hashCode() {
        if (this.f15605g == 0) {
            this.f15605g = super.hashCode();
        }
        return this.f15605g;
    }

    @Override // androidx.collection.z0
    public final Object i(int i2) {
        this.f15605g = 0;
        return super.i(i2);
    }

    @Override // androidx.collection.z0
    public final Object j(int i2, Object obj) {
        this.f15605g = 0;
        return super.j(i2, obj);
    }

    @Override // androidx.collection.z0, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f15605g = 0;
        return super.put(obj, obj2);
    }
}
