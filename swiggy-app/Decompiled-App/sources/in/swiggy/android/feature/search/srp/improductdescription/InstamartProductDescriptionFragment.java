package in.swiggy.android.feature.search.srp.improductdescription;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.databinding.t1;
import in.swiggy.android.foodcartcommons.fragment.ComponentCartFragment;
import in.swiggy.android.t;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/search/srp/improductdescription/InstamartProductDescriptionFragment;", "Lin/swiggy/android/foodcartcommons/fragment/ComponentCartFragment;", "Lin/swiggy/android/feature/search/srp/improductdescription/b;", "Lin/swiggy/android/databinding/t1;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartProductDescriptionFragment extends ComponentCartFragment<b, t1> {
    public InstamartProductDescriptionFragment() {
        super(t.layout_im_product_description, q.a(b.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "InstamartProductDescriptionFragment";
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        View view2 = ((t1) t1()).z.f10142e;
        view2.getClass();
        in.swiggy.android.feature.logout.a.c(view2);
        FrameLayout frameLayout = ((t1) t1()).H;
        frameLayout.getClass();
        in.swiggy.android.feature.logout.a.c(frameLayout);
    }
}
