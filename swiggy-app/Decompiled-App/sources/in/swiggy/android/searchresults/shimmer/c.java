package in.swiggy.android.searchresults.shimmer;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.mvvm.base.a, in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64113a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f64114c = new ObservableField(Boolean.FALSE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f64115d = LazyKt.lazy(new a(this, 1));

    public c(int i2, IFeatureFlags iFeatureFlags) {
        this.f64113a = i2;
        this.b = iFeatureFlags;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f64114c.f(Boolean.TRUE);
    }
}
