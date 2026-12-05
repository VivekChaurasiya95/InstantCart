package org.apache.commons.io.function;

import java.util.function.Supplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88962a;
    public final /* synthetic */ IOSupplier b;

    public /* synthetic */ t(IOSupplier iOSupplier, int i2) {
        this.f88962a = i2;
        this.b = iOSupplier;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2 = this.f88962a;
        IOSupplier iOSupplier = this.b;
        switch (i2) {
            case 0:
                return Erase.get(iOSupplier);
            default:
                return iOSupplier.lambda$asSupplier$0();
        }
    }
}
