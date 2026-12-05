package com.airbnb.lottie.compose;

import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.t f14253a = new kotlinx.coroutines.t();
    public final h1 b = androidx.compose.runtime.t.p(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f14254c = androidx.compose.runtime.t.p(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f14255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f14256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f14257f;

    public l() {
        androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isLoading$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                l lVar = this.b;
                return Boolean.valueOf(lVar.getValue() == null && lVar.b() == null);
            }
        });
        this.f14255d = androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isComplete$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                l lVar = this.b;
                return Boolean.valueOf((lVar.getValue() == null && lVar.b() == null) ? false : true);
            }
        });
        this.f14256e = androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isFailure$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.b.b() != null);
            }
        });
        this.f14257f = androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isSuccess$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.b.getValue() != null);
            }
        });
    }

    public final Throwable b() {
        return (Throwable) ((w2) this.f14254c).getValue();
    }

    @Override // androidx.compose.runtime.y2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final com.airbnb.lottie.j getValue() {
        return (com.airbnb.lottie.j) ((w2) this.b).getValue();
    }

    public final boolean d() {
        return ((Boolean) this.f14256e.getValue()).booleanValue();
    }

    public final boolean f() {
        return ((Boolean) this.f14257f.getValue()).booleanValue();
    }
}
