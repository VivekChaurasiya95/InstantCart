package in.swiggy.android.menu.componentviewmodel.pop;

import in.swiggy.android.analytics.newrelic.h;
import in.swiggy.android.feature.featureFlags.v2.constants.d;
import in.swiggy.android.feature.landing.viewmodel.b0;
import in.swiggy.android.feature.landing.viewmodel.c0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(io.reactivex.disposables.a aVar, c0 c0Var, b0 b0Var, h hVar, b0 b0Var2) {
        super(aVar, c0Var, b0Var, hVar, b0Var2);
        aVar.getClass();
        this.O = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 11));
        this.P = LazyKt.lazy(new d(8));
        this.Q = LazyKt.lazy(new d(9));
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final boolean B4() {
        return false;
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final Function0 o4() {
        return (Function0) this.O.getF87262a();
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final int s4() {
        return ((Number) this.P.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final int w4() {
        return ((Number) this.Q.getF87262a()).intValue();
    }
}
