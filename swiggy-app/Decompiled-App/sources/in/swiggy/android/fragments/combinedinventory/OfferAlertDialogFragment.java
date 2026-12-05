package in.swiggy.android.fragments.combinedinventory;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.databinding.l0;
import in.swiggy.android.dls.f;
import in.swiggy.android.fragments.j;
import in.swiggy.android.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/combinedinventory/OfferAlertDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/fragments/combinedinventory/b;", "Lin/swiggy/android/databinding/l0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferAlertDialogFragment extends BaseBottomSheetDialogFragment<b, l0> {
    public static final in.swiggy.android.commonapp.navigator.a c2;
    public static final /* synthetic */ k[] d2;
    public final e Z1;
    public d0 a2;
    public in.swiggy.android.mvvm.services.k b2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(OfferAlertDialogFragment.class, "dataHolder", "getDataHolder()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/offer/dialog/OfferAlertConfig;", 0);
        q.f87457a.getClass();
        d2 = new k[]{mutablePropertyReference1Impl};
        c2 = new in.swiggy.android.commonapp.navigator.a(20);
    }

    public OfferAlertDialogFragment() {
        super(t.fragment_offer_alert, q.a(b.class));
        this.Z1 = new e(27);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        d0 d0Var = this.a2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, d0Var.b()));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        view.getClass();
        super.onViewCreated(view, bundle);
        ConstraintLayout constraintLayout = ((l0) D1()).z;
        in.swiggy.android.mvvm.services.k kVar = this.b2;
        DisplayMetrics displayMetrics = null;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int i2 = f.colorBackgroundPrimary;
        d0 d0Var = this.a2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        constraintLayout.setBackgroundColor(kVar.t(i2, d0Var.b()));
        setCancelable(false);
        ((b) E1()).f51377f.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(27, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 4)));
        Context f30397e = getF30397e();
        if (f30397e != null && (resources = f30397e.getResources()) != null) {
            displayMetrics = resources.getDisplayMetrics();
        }
        ((l0) D1()).z.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(TypedValue.applyDimension(1, 24.0f, displayMetrics), 5));
        ((l0) D1()).z.setClipToOutline(true);
        ((b) E1()).f51376e.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(27, new j(1)));
    }
}
