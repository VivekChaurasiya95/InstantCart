package in.swiggy.android.dinersone.dineoutHalfCard;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.l;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.databinding.d0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.interfaces.q;
import in.swiggy.android.t;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/dinersone/dineoutHalfCard/DineoutHalfCardDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/dinersone/dineoutHalfCard/h;", "Lin/swiggy/android/databinding/d0;", "Lin/swiggy/android/mndutils/interfaces/q;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutHalfCardDialogFragment extends BaseBottomSheetDialogFragment<h, d0> implements q {
    public in.swiggy.android.discovery.services.a Z1;
    public final in.swiggy.android.commonapp.navigator.e a2;
    public final in.swiggy.android.commonapp.navigator.e b2;
    public final in.swiggy.android.commonapp.navigator.e c2;
    public in.swiggy.android.apputils.d0 d2;
    public static final /* synthetic */ k[] f2 = {new MutablePropertyReference1Impl(DineoutHalfCardDialogFragment.class, "dataHolder", "getDataHolder()Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/AdditionalInfo;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(kotlin.jvm.internal.q.f87457a, DineoutHalfCardDialogFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DineoutHalfCardDialogFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0)};
    public static final in.swiggy.android.commonapp.navigator.a e2 = new in.swiggy.android.commonapp.navigator.a(5);
    public static final String g2 = "DineoutHalfCardDialogFragment";

    public DineoutHalfCardDialogFragment() {
        super(t.fragment_dineout_half_card, kotlin.jvm.internal.q.a(h.class));
        int i2 = 27;
        this.a2 = new in.swiggy.android.commonapp.navigator.e(i2);
        this.b2 = new in.swiggy.android.commonapp.navigator.e(i2);
        this.c2 = new in.swiggy.android.commonapp.navigator.e(i2);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        super.F1();
        if (L1() == BusinessLine.Events) {
            in.swiggy.android.apputils.d0 d0Var = this.d2;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            J1(d0Var.e(L1(), null, (String) this.b2.getValue(this, f2[1])));
        }
    }

    public final BusinessLine L1() {
        return (BusinessLine) this.c2.getValue(this, f2[2]);
    }

    public final AdditionalInfo M1() {
        return (AdditionalInfo) this.a2.getValue(this, f2[0]);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getClass();
        super.onClick(view);
        if (view.getId() == in.swiggy.android.dls.k.close_halfcard) {
            ((h) E1()).T3();
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        in.swiggy.android.apputils.d0 d0Var = this.d2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(L1(), null, (String) this.b2.getValue(this, f2[1]));
        if (s.w(themeTypeE)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (in.swiggy.android.foodcartcommons.services.c.F(themeTypeE)) {
            int i3 = in.swiggy.android.dlsutils.c.f45336a[themeTypeE.ordinal()];
            if (i3 != 1) {
                i2 = i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i2;
        float fApplyDimension;
        Resources resources;
        String str;
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.apputils.d0 d0Var = this.d2;
        DisplayMetrics displayMetrics = null;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(L1(), null, (String) this.b2.getValue(this, f2[1]));
        h hVar = (h) E1();
        hVar.getClass();
        themeTypeE.getClass();
        if (themeTypeE == ThemeType.DARK) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (in.swiggy.android.foodcartcommons.services.c.F(themeTypeE)) {
            int i3 = in.swiggy.android.dlsutils.c.f45336a[themeTypeE.ordinal()];
            if (i3 != 1) {
                i2 = i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        ObservableField observableField = hVar.f41551f;
        in.swiggy.android.mvvm.services.k kVar = hVar.f41550e;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        observableField.f(Integer.valueOf(kVar.t(in.swiggy.android.dls.f.colorBackgroundTertiary, i2)));
        DlsTextView dlsTextView = ((d0) D1()).z;
        DoTextInfoV2 doTextInfoV2 = M1().f81583a;
        dlsTextView.setText(doTextInfoV2 != null ? doTextInfoV2.f79601a : null);
        ((h) E1()).f41554i = M1().f81587f;
        ((h) E1()).f41555j = M1().f81585d;
        h hVar2 = (h) E1();
        AnalyticsDataModel analyticsDataModel = hVar2.f41554i;
        String str2 = analyticsDataModel != null ? analyticsDataModel.f81592d : null;
        if (str2 != null && !StringsKt.T(str2)) {
            AnalyticsDataModel analyticsDataModel2 = hVar2.f41554i;
            String str3 = analyticsDataModel2 != null ? analyticsDataModel2.b : null;
            if (str3 != null && !StringsKt.T(str3)) {
                in.swiggy.android.analytics.interfaces.a aVarS3 = hVar2.S3();
                String strR3 = hVar2.R3();
                AnalyticsDataModel analyticsDataModel3 = hVar2.f41554i;
                String str4 = analyticsDataModel3 != null ? analyticsDataModel3.b : null;
                String str5 = analyticsDataModel3 != null ? analyticsDataModel3.f81592d : null;
                if (analyticsDataModel3 == null || (str = analyticsDataModel3.f81593e) == null) {
                    str = "-";
                }
                hVar2.S3().a(aVarS3.f(9999, strR3, str4, str5, str));
            }
        }
        List list = M1().f81584c;
        if (list != null) {
            HalfCardDisplayType halfCardDisplayType = M1().f81585d;
            RecyclerView recyclerView = ((d0) D1()).y;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.h(new in.swiggy.dls.componentkit.util.c(recyclerView.getContext().getResources().getDimensionPixelSize(in.swiggy.android.q.margin_large), (byte) 0, 1));
            recyclerView.setAdapter(new e(list, halfCardDisplayType, new in.swiggy.android.commonsui.ui.view.quickfilter.d(this, 28)));
        }
        ((h) E1()).f41553h.observe(getViewLifecycleOwner(), new l(5, new in.swiggy.android.commonsui.ui.arch.c(this, 29)));
        if (this.P) {
            fApplyDimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            Context context = getF30397e();
            if (context != null && (resources = context.getResources()) != null) {
                displayMetrics = resources.getDisplayMetrics();
            }
            fApplyDimension = TypedValue.applyDimension(1, 24.0f, displayMetrics);
        }
        ((d0) D1()).x.setOutlineProvider(new f(fApplyDimension, 0));
        ((d0) D1()).x.setClipToOutline(true);
        if (this.P) {
            ((d0) D1()).w.setVisibility(4);
        }
    }
}
