package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class m1 extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f23060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f23061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f23062e;

    public m1(n1 n1Var) {
        this.f23062e = n1Var;
        this.f23060c = n1Var.b.iterator();
        this.f23061d = n1Var.f23067c.iterator();
    }

    @Override // com.google.common.collect.c
    public final Object a() {
        Object next;
        Iterator it = this.f23060c;
        if (it.hasNext()) {
            return it.next();
        }
        do {
            Iterator it2 = this.f23061d;
            if (!it2.hasNext()) {
                this.f23022a = AbstractIterator$State.DONE;
                return null;
            }
            next = it2.next();
        } while (this.f23062e.b.contains(next));
        return next;
    }
}
