package org.apache.commons.io.function;

import java.io.IOException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88949a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f88950c;

    public /* synthetic */ j(IOFunction iOFunction, IOConsumer iOConsumer) {
        this.f88949a = 1;
        this.f88950c = iOFunction;
        this.b = iOConsumer;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        int i2 = this.f88949a;
        Object obj2 = this.f88950c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((IOConsumer) obj3).lambda$andThen$1((IOConsumer) obj2, obj);
                break;
            case 1:
                ((IOFunction) obj2).lambda$andThen$2((IOConsumer) obj3, obj);
                break;
            default:
                ((IOFunction) obj3).lambda$andThen$0((Consumer) obj2, obj);
                break;
        }
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f88949a = i2;
        this.b = obj;
        this.f88950c = obj2;
    }
}
