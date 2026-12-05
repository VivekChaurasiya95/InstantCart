package com.google.android.play.integrity.internal;

import in.swiggy.android.discovery.services.b0;

/* JADX INFO: loaded from: classes4.dex */
final class aq extends ar {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f22861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f22862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ar f22863e;

    public aq(ar arVar, int i2, int i3) {
        this.f22863e = arVar;
        this.f22861c = i2;
        this.f22862d = i3;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int b() {
        return this.f22863e.c() + this.f22861c + this.f22862d;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int c() {
        return this.f22863e.c() + this.f22861c;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final Object[] d() {
        return this.f22863e.d();
    }

    @Override // com.google.android.play.integrity.internal.ar, java.util.List
    /* JADX INFO: renamed from: f */
    public final ar subList(int i2, int i3) {
        b0.u(i2, i3, this.f22862d);
        int i4 = this.f22861c;
        return this.f22863e.subList(i2 + i4, i3 + i4);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        b0.m(i2, this.f22862d);
        return this.f22863e.get(i2 + this.f22861c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22862d;
    }
}
