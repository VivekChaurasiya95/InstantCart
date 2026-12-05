package org.apache.commons.io.function;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88943a;
    public final /* synthetic */ IOBiConsumer b;

    public /* synthetic */ d(IOBiConsumer iOBiConsumer, int i2) {
        this.f88943a = i2;
        this.b = iOBiConsumer;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i2 = this.f88943a;
        IOBiConsumer iOBiConsumer = this.b;
        switch (i2) {
            case 0:
                iOBiConsumer.lambda$asBiConsumer$1(obj, obj2);
                break;
            case 1:
                Erase.accept(iOBiConsumer, obj, obj2);
                break;
            default:
                Erase.accept(iOBiConsumer, obj, obj2);
                break;
        }
    }
}
