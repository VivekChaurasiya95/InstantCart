package in.swiggy.android.instamartcommons.blockingloader;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55058a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f55058a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55058a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = ImBlockingLoaderActivity.y;
                String value = ((IFeatureFlags) ((ImBlockingLoaderActivity) obj).N0().get()).getValue("item_pass_loader_lottie_url");
                return value == null ? "https://instamart-media-assets.swiggy.com/IM-PD-Assets/Item%20Pass/saver_pass_loader.lottie" : value;
            default:
                k kVar = ((c) obj).f55060e;
                long jB = i0.b(kVar.a(f.primary_blue_im));
                return new in.swiggy.android.composer.dls.a((int) kVar.s(g.dimen_48dp), (int) kVar.s(g.dimen_5dp), jB, a0.c(0.2f, jB, 14));
        }
    }
}
