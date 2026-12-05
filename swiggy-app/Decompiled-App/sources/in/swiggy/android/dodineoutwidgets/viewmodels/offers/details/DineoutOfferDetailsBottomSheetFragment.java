package in.swiggy.android.dodineoutwidgets.viewmodels.offers.details;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableField;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.g;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodineoutwidgets.d;
import in.swiggy.android.dodineoutwidgets.databinding.e;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dodineoutwidgets/viewmodels/offers/details/DineoutOfferDetailsBottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/dodineoutwidgets/viewmodels/offers/details/c;", "Lin/swiggy/android/dodineoutwidgets/databinding/e;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "do-dineout-widgets"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutOfferDetailsBottomSheetFragment extends BaseBottomSheetDialogFragment<c, e> {
    public static final in.swiggy.android.commonapp.navigator.a f2;
    public static final /* synthetic */ k[] g2;
    public final in.swiggy.android.commonapp.navigator.e Z1;
    public p a2;
    public in.swiggy.android.discovery.services.a b2;
    public in.swiggy.android.repositories.interfaces.a c2;
    public in.swiggy.android.dodineoutwidgets.viewmodels.offers.a d2;
    public d0 e2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DineoutOfferDetailsBottomSheetFragment.class, PaymentConstants.Category.CONFIG, "getConfig()Lin/swiggy/android/dodineoutwidgets/viewmodels/offers/details/DineoutOfferDetailsBottomSheetConfig;", 0);
        q.f87457a.getClass();
        g2 = new k[]{mutablePropertyReference1Impl};
        f2 = new in.swiggy.android.commonapp.navigator.a(10);
    }

    public DineoutOfferDetailsBottomSheetFragment() {
        super(in.swiggy.android.dodineoutwidgets.e.dineout_offer_details_bottom_sheet, q.a(c.class));
        this.Z1 = new in.swiggy.android.commonapp.navigator.e(27);
    }

    public final DineoutOfferDetailsBottomSheetConfig L1() {
        return (DineoutOfferDetailsBottomSheetConfig) this.Z1.getValue(this, g2[0]);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        this.X = false;
        this.Y = false;
        ((c) E1()).p.f(Integer.valueOf(this.P ? 4 : 0));
        d0 d0Var = this.e2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(L1().f46835i, null, L1().f46834h);
        if (L1().f46835i == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeTypeE)) {
            int i3 = in.swiggy.android.dlsutils.c.f45336a[themeTypeE.ordinal()];
            if (i3 != 1) {
                i2 = i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
        } else {
            i2 = s.w(themeTypeE) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i2;
        view.getClass();
        super.onViewCreated(view, bundle);
        d0 d0Var = this.e2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(L1().f46835i, null, L1().f46834h);
        c cVar = (c) E1();
        cVar.getClass();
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
        ObservableField observableField = cVar.f46846k;
        in.swiggy.android.mvvm.services.k kVar = cVar.f46840e;
        BusinessLine businessLine = cVar.R3().f46835i;
        BusinessLine businessLine2 = BusinessLine.Dineout;
        observableField.f(Integer.valueOf(kVar.t(businessLine == businessLine2 ? f.canvasSecondary : f.colorBackgroundSecondary, i2)));
        if (L1().f46835i == businessLine2) {
            CardView cardView = ((e) D1()).x;
            Context context = ((e) D1()).x.getContext();
            context.getClass();
            cardView.setCardBackgroundColor(in.swiggy.android.widget.instamart.grid.di.a.l(context, f.canvasSecondary));
            CardView cardView2 = ((e) D1()).H;
            Context context2 = ((e) D1()).H.getContext();
            context2.getClass();
            cardView2.setCardBackgroundColor(in.swiggy.android.widget.instamart.grid.di.a.l(context2, f.colorBackgroundSecondary));
        }
        if (this.P) {
            ((e) D1()).w.setVisibility(4);
            ((e) D1()).x.setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(view.findViewById(d.container));
        if (this.P) {
            bottomSheetBehaviorY.L(3);
            bottomSheetBehaviorY.E = false;
            H1(true, false, true, true);
        } else {
            bottomSheetBehaviorY.I(getResources().getDimensionPixelSize(in.swiggy.android.dodineoutwidgets.b.dineout_offer_half_card_collapsed_height));
            bottomSheetBehaviorY.L(4);
        }
        ((c) E1()).f46844i.observe(getViewLifecycleOwner(), new l(17, new a(this, 0)));
        p pVar = this.a2;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        pVar.f().observe(getViewLifecycleOwner(), new m(new a(this, 1)));
        AnalyticsData analyticsData = L1().f46836j;
        if (analyticsData != null) {
            in.swiggy.android.dodineoutwidgets.viewmodels.offers.a aVar = this.d2;
            if (aVar == null) {
                Intrinsics.l("analyticsHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarB = aVar.b.b(AnalyticsData.copy$default(analyticsData, null, null, null, "offer_halfcard", null, null, null, null, 247, null));
            if (cVarB == null) {
                return;
            }
            aVar.f46813a.a(cVarB);
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        if (L1().f46835i == BusinessLine.Dineout) {
            return null;
        }
        return Integer.valueOf(g.slate05);
    }
}
