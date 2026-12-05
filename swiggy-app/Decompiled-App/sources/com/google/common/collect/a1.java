package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1 f23018d = new a1(new Object[0], 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f23019c;

    public a1(Object[] objArr, int i2, int i3) {
        super(i2, i3);
        this.f23019c = objArr;
    }

    @Override // com.google.common.collect.a
    public final Object a(int i2) {
        return this.f23019c[i2];
    }
}
