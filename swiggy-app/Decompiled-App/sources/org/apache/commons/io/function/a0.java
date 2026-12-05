package org.apache.commons.io.function;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a0 implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88941a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i2) {
        this.f88941a = i2;
        this.b = obj;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        int i2 = this.f88941a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Consumer) obj2).accept(obj);
                break;
            default:
                ((IOSpliterator) obj2).forEachRemaining((IOConsumer) obj);
                break;
        }
    }
}
