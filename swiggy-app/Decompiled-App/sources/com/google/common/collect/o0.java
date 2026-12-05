package com.google.common.collect;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o0 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23069a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o0(Object obj, int i2) {
        this.f23069a = i2;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i2 = this.f23069a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                int i3 = ImmutableMapKeySet.f22955e;
                ((Consumer) obj3).accept(obj);
                break;
            case 1:
                int i4 = ImmutableMapValues.f22957c;
                ((Consumer) obj3).accept(obj2);
                break;
            case 2:
                ((Consumer) obj3).accept(obj);
                break;
            case 3:
                ((Consumer) obj3).accept(obj2);
                break;
            default:
                ((BiConsumer) obj3).accept(obj2, obj);
                break;
        }
    }
}
