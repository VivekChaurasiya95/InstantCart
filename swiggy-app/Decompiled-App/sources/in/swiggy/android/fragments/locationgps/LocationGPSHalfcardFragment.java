package in.swiggy.android.fragments.locationgps;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.c;
import in.swiggy.android.commonapp.databinding.x1;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import in.swiggy.android.mvvm.viewmodels.u;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/locationgps/LocationGPSHalfcardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/viewmodels/u;", "Lin/swiggy/android/commonapp/databinding/x1;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationGPSHalfcardFragment extends BaseBottomSheetDialogFragment<u, x1> {
    public final e Z1;
    public final e a2;
    public final in.swiggy.android.commonapp.navigator.a b2;
    public static final /* synthetic */ k[] d2 = {new MutablePropertyReference1Impl(LocationGPSHalfcardFragment.class, "dataHolder", "getDataHolder()Lin/swiggy/android/mndutils/locationhalfcard/LocationGPSFragmentDataHolder;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, LocationGPSHalfcardFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0), new MutablePropertyReference1Impl(LocationGPSHalfcardFragment.class, "fragmentType", "getFragmentType()Ljava/lang/String;", 0)};
    public static final e c2 = new e(20);

    public LocationGPSHalfcardFragment() {
        super(i.fragment_gps_off_two_step, q.a(u.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.a2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.b2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    public static Unit L1(LocationGPSHalfcardFragment locationGPSHalfcardFragment, Boolean bool) {
        if (bool.booleanValue()) {
            super.dismissAllowingStateLoss();
        }
        return Unit.f87273a;
    }

    public final LocationGPSFragmentDataHolder M1() {
        return (LocationGPSFragmentDataHolder) this.Z1.getValue(this, d2[0]);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final boolean isCancelable() {
        return M1().getF57180f();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((u) E1()).T3(new a(this, 0), new a(this, 1));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), c.f(4, ((d) ((u) E1()).R3()).a(), (BusinessLine) this.a2.getValue(this, d2[1]))));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        n.G(com.facebook.appevents.cloudbridge.c.g(new Pair("ACTION_TYPE", "ACTION_DISMISS")), "LocationGPSHalfcardFragment", this);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ((u) E1()).getClass();
        super.onPause();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ((u) E1()).getClass();
        super.onResume();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        setCancelable(M1().getF57180f());
        ((x1) D1()).y.setVisibility(!StringsKt.T(M1().getF57178d()) ? 0 : 8);
        ((x1) D1()).x.setVisibility(StringsKt.T(M1().getF57179e()) ? 8 : 0);
        ((u) E1()).S3().observe(getViewLifecycleOwner(), new l(27, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 5)));
    }
}
