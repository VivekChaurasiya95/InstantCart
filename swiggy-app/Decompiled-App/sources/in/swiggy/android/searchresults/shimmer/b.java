package in.swiggy.android.searchresults.shimmer;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.mvvm.base.a, in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64109a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f64110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f64111d = new ObservableField(Boolean.FALSE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f64112e = LazyKt.lazy(new a(this, 0));

    public b(boolean z, int i2, IFeatureFlags iFeatureFlags) {
        this.f64109a = z;
        this.b = i2;
        this.f64110c = iFeatureFlags;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f64111d.f(Boolean.TRUE);
    }
}
