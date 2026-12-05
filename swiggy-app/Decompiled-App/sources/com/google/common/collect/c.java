package com.google.common.collect;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractIterator$State f23022a = AbstractIterator$State.NOT_READY;
    public Object b;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractIterator$State abstractIterator$State = this.f23022a;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        if (abstractIterator$State == abstractIterator$State2) {
            kotlinx.io.a.z();
            return false;
        }
        int i2 = b.f23020a[abstractIterator$State.ordinal()];
        if (i2 == 1) {
            return false;
        }
        if (i2 != 2) {
            this.f23022a = abstractIterator$State2;
            this.b = a();
            if (this.f23022a == AbstractIterator$State.DONE) {
                return false;
            }
            this.f23022a = AbstractIterator$State.READY;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        this.f23022a = AbstractIterator$State.NOT_READY;
        Object obj = this.b;
        this.b = null;
        return obj;
    }
}
