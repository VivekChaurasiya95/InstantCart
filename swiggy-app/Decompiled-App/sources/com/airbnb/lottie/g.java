package com.airbnb.lottie;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends in.swiggy.android.widget.compact.item.v2.compose.factory.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14287e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, int i2) {
        super(5);
        this.f14286d = i2;
        this.f14287e = obj;
    }

    @Override // in.swiggy.android.widget.compact.item.v2.compose.factory.j
    public final Object w(com.airbnb.lottie.value.b bVar) {
        int i2 = this.f14286d;
        Object obj = this.f14287e;
        switch (i2) {
            case 0:
                return ((com.airbnb.lottie.value.d) obj).e(bVar);
            case 1:
                Float f2 = (Float) ((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj).w(bVar);
                if (f2 == null) {
                    return null;
                }
                return Float.valueOf(f2.floatValue() * 2.55f);
            default:
                return ((Function1) obj).invoke(bVar);
        }
    }
}
