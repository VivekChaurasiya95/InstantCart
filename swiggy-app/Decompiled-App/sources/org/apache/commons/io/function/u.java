package org.apache.commons.io.function;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88963a;
    public final /* synthetic */ IOConsumer b;

    public /* synthetic */ u(IOConsumer iOConsumer, int i2) {
        this.f88963a = i2;
        this.b = iOConsumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f88963a;
        IOConsumer iOConsumer = this.b;
        switch (i2) {
            case 0:
                Erase.accept(iOConsumer, obj);
                break;
            case 1:
                iOConsumer.lambda$asConsumer$2(obj);
                break;
            case 2:
                Erase.accept(iOConsumer, obj);
                break;
            case 3:
                Erase.accept(iOConsumer, obj);
                break;
            default:
                Erase.accept(iOConsumer, obj);
                break;
        }
    }
}
