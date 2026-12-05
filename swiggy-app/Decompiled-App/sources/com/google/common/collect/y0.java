package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23102c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f23103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f23104e;

    public y0(n1 n1Var) {
        this.f23104e = n1Var;
        this.f23103d = n1Var.b.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.common.collect.c
    public final Object a() {
        int i2 = this.f23102c;
        Object obj = this.f23104e;
        Iterator it = this.f23103d;
        switch (i2) {
            case 0:
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((com.google.common.base.m) obj).apply(next)) {
                        return next;
                    }
                }
                this.f23022a = AbstractIterator$State.DONE;
                return null;
            default:
                while (it.hasNext()) {
                    Object next2 = it.next();
                    if (((n1) obj).f23067c.contains(next2)) {
                        return next2;
                    }
                }
                this.f23022a = AbstractIterator$State.DONE;
                return null;
        }
    }

    public y0(Iterator it, com.google.common.base.m mVar) {
        this.f23103d = it;
        this.f23104e = mVar;
    }
}
