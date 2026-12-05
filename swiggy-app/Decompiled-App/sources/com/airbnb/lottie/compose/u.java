package com.airbnb.lottie.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14270a;
    public final com.airbnb.lottie.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f14271c;

    public u(Object obj, com.airbnb.lottie.model.e eVar, Function1 function1) {
        eVar.getClass();
        this.f14270a = obj;
        this.b = eVar;
        this.f14271c = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(Object obj, com.airbnb.lottie.model.e eVar, final Object obj2) {
        this(obj, eVar, (Function1) new Function1<com.airbnb.lottie.value.b, Object>() { // from class: com.airbnb.lottie.compose.LottieDynamicProperty$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                ((com.airbnb.lottie.value.b) obj3).getClass();
                return obj2;
            }
        });
        eVar.getClass();
    }
}
