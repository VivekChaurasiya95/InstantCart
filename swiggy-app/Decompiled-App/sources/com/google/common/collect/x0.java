package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23099a;
    public final /* synthetic */ Iterator b;

    public /* synthetic */ x0(Iterator it, int i2) {
        this.f23099a = i2;
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f23099a) {
            case 0:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f23099a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                return it.next();
            default:
                Map.Entry entry = (Map.Entry) it.next();
                entry.getClass();
                return new d1(entry);
        }
    }
}
