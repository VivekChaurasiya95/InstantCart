package in.swiggy.android.splashold.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.splashcommon.viewmodels.location.base.b {
    public final ObservableBoolean E;
    public final ObservableInt F;
    public final ObservableInt G;
    public boolean H;
    public boolean I;
    public final a J;
    public final a K;
    public final a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(dagger.a aVar, IFeatureFlags iFeatureFlags) {
        super(aVar, iFeatureFlags);
        aVar.getClass();
        iFeatureFlags.getClass();
        this.E = new ObservableBoolean(false);
        this.F = new ObservableInt();
        this.G = new ObservableInt(8);
        this.J = new a(this, 0);
        this.K = new a(this, 1);
        this.L = new a(this, 2);
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final boolean U3() {
        return true;
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final void W3() {
        this.L.invoke();
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final void X3() {
        this.I = true;
        if (this.H) {
            this.E.f(true);
        }
    }
}
