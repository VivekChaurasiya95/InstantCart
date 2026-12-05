package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class y implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88967a;
    public final /* synthetic */ IOIterator b;

    public /* synthetic */ y(IOIterator iOIterator, int i2) {
        this.f88967a = i2;
        this.b = iOIterator;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        int i2 = this.f88967a;
        IOIterator iOIterator = this.b;
        switch (i2) {
            case 0:
                return iOIterator.next();
            default:
                return Boolean.valueOf(iOIterator.hasNext());
        }
    }
}
