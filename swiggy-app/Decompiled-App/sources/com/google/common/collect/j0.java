package com.google.common.collect;

import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23051a;
    public final /* synthetic */ ImmutableCollection b;

    public /* synthetic */ j0(ImmutableCollection immutableCollection, int i2) {
        this.f23051a = i2;
        this.b = immutableCollection;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i2) {
        int i3 = this.f23051a;
        ImmutableCollection immutableCollection = this.b;
        switch (i3) {
            case 0:
                return ((ImmutableList) immutableCollection).get(i2);
            case 1:
                return ((ImmutableList) immutableCollection).get(i2);
            default:
                return ((IndexedImmutableSet) immutableCollection).get(i2);
        }
    }
}
