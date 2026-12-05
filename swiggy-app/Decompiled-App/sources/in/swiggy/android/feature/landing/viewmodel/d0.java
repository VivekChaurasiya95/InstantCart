package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends in.swiggy.android.base.a {
    public final in.swiggy.android.interfaces.b D;
    public final f0 E;
    public final ObservableField F;
    public final ObservableInt G;
    public final ObservableBoolean H;
    public final Lazy I;

    public d0(in.swiggy.android.feature.menuv2.service.menuclickservice.a aVar, in.swiggy.android.interfaces.b bVar, f0 f0Var) {
        bVar.getClass();
        this.D = bVar;
        this.E = f0Var;
        this.F = new ObservableField("");
        this.G = new ObservableInt();
        this.H = new ObservableBoolean(false);
        this.I = LazyKt.lazy(new b0(this, 0));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.menu.componentviewmodel.pop.c cVarP4 = p4();
        if (cVarP4 != null) {
            this.D.j(cVarP4);
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.v.dispose();
    }

    public final in.swiggy.android.menu.componentviewmodel.pop.c p4() {
        return (in.swiggy.android.menu.componentviewmodel.pop.c) this.I.getF87262a();
    }
}
