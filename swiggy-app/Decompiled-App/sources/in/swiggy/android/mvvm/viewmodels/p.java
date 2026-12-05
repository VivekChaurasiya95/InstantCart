package in.swiggy.android.mvvm.viewmodels;

import androidx.databinding.ObservableFloat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f58191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableFloat f58192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableFloat f58193h;

    public p(int i2, int i3) {
        this.f58189d = i2;
        this.f58190e = i3;
        this.f58192g = new ObservableFloat();
        this.f58193h = new ObservableFloat();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.mvvm.services.k kVar = this.f58191f;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.f58192g.f(kVar.n(this.f58189d));
        in.swiggy.android.mvvm.services.k kVar2 = this.f58191f;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.f58193h.f(kVar2.n(this.f58190e));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p() {
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
        this(i2, i2);
    }
}
