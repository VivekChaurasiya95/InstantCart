package in.swiggy.android.widget.clustercard.itemwidget.tab;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.view.filtergroup.s;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69391a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f69392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f69393d = LazyKt.lazy(new s(this, 9));

    public b(int i2, int i3, IFeatureFlags iFeatureFlags) {
        this.f69391a = i2;
        this.b = i3;
        this.f69392c = iFeatureFlags;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
