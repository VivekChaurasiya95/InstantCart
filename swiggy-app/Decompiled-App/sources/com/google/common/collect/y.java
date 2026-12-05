package com.google.common.collect;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements IntConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23100a;
    public final /* synthetic */ Consumer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IntFunction f23101c;

    public /* synthetic */ y(Consumer consumer, IntFunction intFunction, int i2) {
        this.f23100a = i2;
        this.b = consumer;
        this.f23101c = intFunction;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i2) {
        int i3 = this.f23100a;
        IntFunction intFunction = this.f23101c;
        Consumer consumer = this.b;
        switch (i3) {
            case 0:
                consumer.accept(intFunction.apply(i2));
                break;
            default:
                consumer.accept(intFunction.apply(i2));
                break;
        }
    }
}
