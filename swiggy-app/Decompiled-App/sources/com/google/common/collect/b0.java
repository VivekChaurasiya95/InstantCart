package com.google.common.collect;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23021a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.f23021a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f23021a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) obj2;
                c0Var.f23023a = (Spliterator) c0Var.f23024c.apply(obj);
                break;
            default:
                Map.Entry entry = (Map.Entry) obj;
                ((BiConsumer) obj2).accept(entry.getKey(), entry.getValue());
                break;
        }
    }
}
