package com.google.common.collect;

import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23090a;
    public final /* synthetic */ Consumer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function f23091c;

    public /* synthetic */ v(Consumer consumer, Function function, int i2) {
        this.f23090a = i2;
        this.b = consumer;
        this.f23091c = function;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f23090a;
        Function function = this.f23091c;
        Consumer consumer = this.b;
        switch (i2) {
            case 0:
                consumer.accept(function.apply(obj));
                break;
            default:
                consumer.accept(function.apply(obj));
                break;
        }
    }
}
