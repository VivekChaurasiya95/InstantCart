package in.swiggy.android.imCart.customisation.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.dls.q;
import in.swiggy.android.dogallery.ui.a;
import in.swiggy.android.imCart.customisation.viewModel.b;
import in.swiggy.android.imCart.databinding.f;
import in.swiggy.android.imCart.n0;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/imCart/customisation/ui/BaseIMVariantSelectionFragment;", "Lin/swiggy/android/imCart/customisation/viewModel/b;", "VM", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imCart/databinding/f;", "instamart-cart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseIMVariantSelectionFragment<VM extends b> extends BaseBottomSheetDialogFragment<VM, f> {
    public static final /* synthetic */ int a2 = 0;
    public QuickOverlayActivity Z1;

    public BaseIMVariantSelectionFragment(kotlin.jvm.internal.f fVar) {
        super(n0.instamart_variant_selection_layout, fVar);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        super.F1();
        in.swiggy.android.imCart.customisation.b.b();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        com.google.android.gms.dynamite.f.t0(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, this.Z1 != null ? o.OverlappingDialogStyle : o.DialogStyle);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IMProductWithAnalytics iMProductWithAnalytics;
        IMProductWithAnalytics iMProductWithAnalytics2;
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), (arguments == null || !arguments.getBoolean("IS_GIFTING")) ? q.Theme_Swiggy_Instamart_Light : q.Theme_Swiggy_Storefront_Light));
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                iMProductWithAnalytics = (IMProductWithAnalytics) arguments2.getParcelable("IM_PRODUCT", IMProductWithAnalytics.class);
                iMProductWithAnalytics2 = iMProductWithAnalytics;
            } else {
                iMProductWithAnalytics2 = null;
            }
        } else {
            Bundle arguments3 = getArguments();
            iMProductWithAnalytics = arguments3 != null ? (IMProductWithAnalytics) arguments3.getParcelable("IM_PRODUCT") : null;
            if (iMProductWithAnalytics != null) {
                iMProductWithAnalytics2 = iMProductWithAnalytics;
            } else {
                iMProductWithAnalytics2 = null;
            }
        }
        Bundle arguments4 = getArguments();
        String string = arguments4 != null ? arguments4.getString("SCREEN_NAME") : null;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            arguments5.getString("STORE_ID");
        }
        Bundle arguments6 = getArguments();
        Boolean boolValueOf = arguments6 != null ? Boolean.valueOf(arguments6.getBoolean("SHOW_CROSS_SELL", false)) : null;
        Bundle arguments7 = getArguments();
        Object obj = arguments7 != null ? arguments7.get("PARENT_DATA") : null;
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        Bundle arguments8 = getArguments();
        Object obj2 = arguments8 != null ? arguments8.get("PARENT_WIDGET_DATA") : null;
        HashMap map = obj2 instanceof HashMap ? (HashMap) obj2 : null;
        if (iMProductWithAnalytics2 != null) {
            ((b) E1()).V3(iMProductWithAnalytics2, boolValueOf, string, arrayList, map);
        }
        if (getActivity() instanceof QuickOverlayActivity) {
            FragmentActivity activity = getActivity();
            this.Z1 = activity instanceof QuickOverlayActivity ? (QuickOverlayActivity) activity : null;
        }
        QuickOverlayActivity quickOverlayActivity = this.Z1;
        if (quickOverlayActivity != null) {
            quickOverlayActivity.W0().g();
        }
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        QuickOverlayActivity quickOverlayActivity = this.Z1;
        if (quickOverlayActivity != null) {
            quickOverlayActivity.W0().f();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        in.swiggy.android.imCart.customisation.b.a();
        super.onStop();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((f) D1()).w.setOnClickListener(new a(this, 10));
    }
}
