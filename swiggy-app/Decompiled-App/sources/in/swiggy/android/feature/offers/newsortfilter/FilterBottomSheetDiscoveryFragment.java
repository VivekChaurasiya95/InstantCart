package in.swiggy.android.feature.offers.newsortfilter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dlsutils.g;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.interfaces.b;
import in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetBehaviour;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.e;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/offers/newsortfilter/FilterBottomSheetDiscoveryFragment;", "Lin/swiggy/android/mvvm/base/MvvmBottomSheetDialogFragment;", "", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "filters"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FilterBottomSheetDiscoveryFragment extends MvvmBottomSheetDialogFragment {
    public static final /* synthetic */ int y1 = 0;
    public String A0;
    public AnalyticsData C0;
    public final c X;
    public final ThemeType Y;
    public in.swiggy.android.feature.offers.newsortfilter.viewmodel.c Z;
    public e c0;
    public BusinessLine c1;
    public String e1;
    public final AppType g1;
    public HashMap p0;
    public a p1;
    public b x1;

    public FilterBottomSheetDiscoveryFragment(c cVar, ThemeType themeType) {
        cVar.getClass();
        themeType.getClass();
        this.X = cVar;
        this.Y = themeType;
        this.g1 = AppType.Swiggy;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
        Context context = getF30397e();
        if (context != null) {
            in.swiggy.android.orderdetails.utils.b.a0(context, str, i2);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        return (AppCompatActivity) fragmentActivityRequireActivity;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
        Context context = getF30397e();
        if (context != null) {
            in.swiggy.android.orderdetails.utils.b.a0(context, str, 1);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
        requireActivity().getWindow().clearFlags(512);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
        View decorView = requireActivity().getWindow().getDecorView();
        decorView.getClass();
        decorView.setSystemUiVisibility(i2 == 103 ? 8192 : 0);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g1(int i2) {
        requireActivity().getWindow().addFlags(Integer.MIN_VALUE);
        requireActivity().getWindow().setStatusBarColor(i2);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void l1() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        this.x1 = applicationContext instanceof b ? (b) applicationContext : null;
    }

    @Override // in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getClass();
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.clearFlags(67108864);
        }
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iF;
        layoutInflater.getClass();
        if (this.p0 == null) {
            dismissAllowingStateLoss();
            return null;
        }
        FragmentActivity activity = getActivity();
        ThemeType themeType = this.Y;
        if (in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
            int i2 = g.b[themeType.ordinal()];
            if (i2 == 1) {
                iF = q.Theme_Swiggy_Storefront_Dark;
            } else if (i2 != 2) {
                iF = i2 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
            } else {
                iF = q.Theme_Swiggy_Dineout_Light;
            }
        } else {
            Object context = getF30397e();
            in.swiggy.android.mxn_common.interfaces.c cVar = context instanceof in.swiggy.android.mxn_common.interfaces.c ? (in.swiggy.android.mxn_common.interfaces.c) context : null;
            String strH0 = cVar != null ? ((DoDigitalMenuActivity) cVar).H0() : "";
            int length = strH0.length();
            AppType appType = this.g1;
            if (length > 0) {
                iF = in.swiggy.android.apputils.c.b(strH0, appType);
            } else {
                BusinessLine businessLine = this.c1;
                if (businessLine != null) {
                    iF = in.swiggy.android.apputils.c.c(businessLine, this.e1, null, appType, null);
                } else {
                    if (businessLine == null) {
                        businessLine = BusinessLine.Food;
                    }
                    iF = in.swiggy.android.apputils.c.f(4, appType, businessLine);
                }
            }
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, iF));
        int i3 = (int) (((double) requireContext().getResources().getDisplayMetrics().heightPixels) * 0.8d);
        in.swiggy.android.mvvm.view.bottomsheet.b bVar = this.Q;
        if (bVar != null) {
            bVar.r = i3;
        }
        if (bVar != null) {
            bVar.s = true;
        }
        View viewOnCreateView = super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar2 = this.Z;
        if (cVar2 != null) {
            b bVar2 = this.x1;
            if (bVar2 != null) {
                bVar2.j(cVar2);
            }
            cVar2.m4(getArguments());
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = this.Z;
        if (cVar != null) {
            cVar.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = this.Z;
        if (cVar != null) {
            cVar.z = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = this.Z;
        if (cVar != null) {
            cVar.P3();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (this.c1 == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(this.Y)) {
            z zVar = this.W;
            zVar.getClass();
            in.swiggy.android.filters.databinding.a aVar = (in.swiggy.android.filters.databinding.a) zVar;
            EditText editText = aVar.E;
            Context context = view.getContext();
            context.getClass();
            int iD = androidx.camera.core.c.D(context, f.textColorMedEmphasis);
            editText.setHintTextColor(iD);
            Context context2 = view.getContext();
            context2.getClass();
            editText.setTextColor(androidx.camera.core.c.D(context2, f.textColorHighestEmphasis));
            aVar.G.setImageTintList(ColorStateList.valueOf(iD));
        }
        w1();
        in.swiggy.android.mvvm.view.bottomsheet.b bVar = this.Q;
        if (bVar != null) {
            bVar.q = true;
            CustomBottomSheetBehaviour customBottomSheetBehaviour = bVar.f57963h;
            if (customBottomSheetBehaviour != null) {
                customBottomSheetBehaviour.D = true;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.m
    public final void q0(Intent intent) {
        intent.getClass();
        startActivity(intent);
    }

    @Override // in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment
    public final void v1() {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setDimAmount(0.6f);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final in.swiggy.android.mvvm.base.a x1() {
        if (this.Z == null) {
            e eVar = this.c0;
            in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = null;
            if (eVar != null) {
                a aVar = this.p1;
                if (aVar == null) {
                    aVar = new a(this);
                    this.p1 = aVar;
                }
                HashMap map = this.p0;
                if (map == null) {
                    Intrinsics.l("selectedFacets");
                    throw null;
                }
                cVar = new in.swiggy.android.feature.offers.newsortfilter.viewmodel.c(eVar, aVar, map, this.A0, this.C0, this.X, this.Y);
            }
            this.Z = cVar;
        }
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar2 = this.Z;
        cVar2.getClass();
        return cVar2;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final int y1() {
        return in.swiggy.android.filters.g.fragment_bottom_sheet_sort_filter_discovery;
    }

    public FilterBottomSheetDiscoveryFragment() {
        this(new androidx.compose.foundation.contextmenu.b(27), ThemeType.DEFAULT);
    }
}
