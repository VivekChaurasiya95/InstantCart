package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23072a = 0;
    public final t1 b;

    public p0(ImmutableMapValues immutableMapValues) {
        this.b = immutableMapValues.b.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f23072a) {
            case 0:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f23072a) {
            case 0:
                return ((Map.Entry) this.b.next()).getValue();
            default:
                return ((Map.Entry) this.b.next()).getKey();
        }
    }

    public p0(t1 t1Var) {
        this.b = t1Var;
    }
}
