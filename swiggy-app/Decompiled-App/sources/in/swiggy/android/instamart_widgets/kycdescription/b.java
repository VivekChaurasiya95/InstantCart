package in.swiggy.android.instamart_widgets.kycdescription;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.dls.span.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f54687a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f54689d;

    public b(IFeatureFlags iFeatureFlags, i iVar) {
        iVar.getClass();
        this.f54687a = iFeatureFlags;
        this.b = new ObservableField(new e(""));
        this.f54688c = "https://instamart-media-assets.swiggy.com/LPG%20assets/Frame.png";
        this.f54689d = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new a(iVar, 0));
    }
}
