package com.google.common.collect;

/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImmutableList f23053c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ImmutableList immutableList, int i2, int i3) {
        super(i2, i3);
        this.f23053c = immutableList;
    }

    @Override // com.google.common.collect.a
    public final Object a(int i2) {
        return this.f23053c.get(i2);
    }
}
