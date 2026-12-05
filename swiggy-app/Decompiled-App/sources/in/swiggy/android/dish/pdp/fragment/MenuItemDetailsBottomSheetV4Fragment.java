package in.swiggy.android.dish.pdp.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.e;
import com.google.android.gms.ads.internal.client.r;
import in.swiggy.android.commonsFeature.interfaces.a;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.dish.databinding.m0;
import in.swiggy.android.dish.pdp.viewmodels.h;
import in.swiggy.android.dls.bottomhalfcards.UnfoldedHalfCardLayout;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widgetitem.dishfirst.kit.c;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dish/pdp/fragment/MenuItemDetailsBottomSheetV4Fragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/dish/pdp/viewmodels/h;", "Lin/swiggy/android/dish/databinding/m0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuItemDetailsBottomSheetV4Fragment extends MenuNavEntryBottomSheetDialogFragment<h, m0> {
    public static final /* synthetic */ int j2 = 0;
    public c Z1;
    public b a2;
    public Bundle b2;
    public k c2;
    public a d2;
    public Function0 e2;
    public String f2;
    public Function0 g2;
    public in.swiggy.android.menupage.menuclickservice.a h2;
    public in.swiggy.android.dish.impl.c i2;

    static {
        new in.swiggy.android.commonapp.navigator.a(8);
    }

    public MenuItemDetailsBottomSheetV4Fragment() {
        super(in.swiggy.android.dish.h.menu_item_details_v4, q.a(h.class));
        this.f2 = MenuItem.NON_VEG;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        Window window;
        super.F1();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            window.setNavigationBarColor(-16777216);
        } else {
            window.setNavigationBarColor(-16777216);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        UnfoldedHalfCardLayout unfoldedHalfCardLayout = this.R ? UnfoldedHalfCardLayout.RIGHT_PANE : UnfoldedHalfCardLayout.CENTERED;
        unfoldedHalfCardLayout.getClass();
        this.S = unfoldedHalfCardLayout;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iB;
        layoutInflater.getClass();
        Object context = getF30397e();
        in.swiggy.android.mxn_common.interfaces.c cVar = context instanceof in.swiggy.android.mxn_common.interfaces.c ? (in.swiggy.android.mxn_common.interfaces.c) context : null;
        String strH0 = cVar != null ? ((DoDigitalMenuActivity) cVar).H0() : "";
        if (!StringsKt.T(strH0)) {
            iB = in.swiggy.android.apputils.c.b(strH0, ((d) ((h) E1()).R3()).a());
        } else {
            if (this.a2 == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            iB = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new androidx.appcompat.view.d(getActivity(), iB));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        Function0 function0 = this.e2;
        if (function0 != null) {
        }
        ((h) E1()).l4(true);
        in.swiggy.android.dish.impl.c cVar = this.i2;
        if (cVar != null) {
            cVar.b();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ((h) E1()).e4();
        super.onPause();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        in.swiggy.android.dish.impl.c cVar = this.i2;
        if (cVar != null) {
            cVar.c();
        }
        super.onResume();
        ((h) E1()).f4();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        view.getClass();
        if (this.b2 == null) {
            g.i(this, "MenuItemDetailsBottomSheetV4Fragment");
            return;
        }
        ((h) E1()).h4(this.b2);
        if (this.d2 != null) {
            Bundle bundle2 = this.b2;
            Serializable serializable = bundle2 != null ? bundle2.getSerializable("restaurant") : null;
            Restaurant restaurant = serializable instanceof Restaurant ? (Restaurant) serializable : null;
            a aVar = this.d2;
            if (aVar == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            ICartService iCartServiceB = aVar.B(restaurant);
            h hVar = (h) E1();
            iCartServiceB.getClass();
            hVar.j4(iCartServiceB);
            h hVar2 = (h) E1();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceB.getCart();
            cart.getClass();
            hVar2.i4(cart);
            a aVar2 = this.d2;
            if (aVar2 == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            in.swiggy.android.dish.impl.c cVar = this.i2;
            in.swiggy.android.menupage.menuclickservice.a aVar3 = this.h2;
            if (aVar3 == null) {
                Intrinsics.l("dishParentNavigator");
                throw null;
            }
            new r(this, this, aVar2, cVar, aVar3, this.f2, this.g2).b(((h) E1()).V3().b());
            super.onViewCreated(view, bundle);
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            if (com.facebook.appevents.c.E(contextRequireContext)) {
                ((m0) D1()).F.setCardElevation(getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            }
            if (z1()) {
                CardView cardView = ((m0) D1()).F;
                cardView.getClass();
                ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.height = -1;
                    cardView.setLayoutParams(layoutParams);
                }
            }
            Context context = getF30397e();
            FragmentActivity activity = getActivity();
            e.E(context, activity != null ? activity.getCurrentFocus() : null);
            if (!z1()) {
                View view2 = ((m0) D1()).f10142e;
                view2.getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.h(view2);
            }
            Object context2 = getF30397e();
            in.swiggy.android.mxn_common.interfaces.c cVar2 = context2 instanceof in.swiggy.android.mxn_common.interfaces.c ? (in.swiggy.android.mxn_common.interfaces.c) context2 : null;
            String strH0 = cVar2 != null ? ((DoDigitalMenuActivity) cVar2).H0() : "";
            if (this.a2 == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            ThemeType themeType = ThemeType.DEFAULT;
            themeType.getClass();
            if (strH0.length() != 0) {
                String upperCase = strH0.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                switch (upperCase.hashCode()) {
                    case -1646729372:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLACK")) {
                            themeType = ThemeType.DO_DIGITAL_MENU_BRAND_BLACK;
                        }
                        break;
                    case -1641929112:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_GREEN")) {
                            themeType = ThemeType.DO_DIGITAL_MENU_BRAND_GREEN;
                        }
                        break;
                    case -330214347:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLUE")) {
                            themeType = ThemeType.DO_DIGITAL_MENU_BRAND_BLUE;
                        }
                        break;
                    case 868727625:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_ORANGE")) {
                            themeType = ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE;
                        }
                        break;
                }
            }
            ThemeType themeType2 = themeType;
            in.swiggy.android.dls.addbutton.g gVarX3 = ((h) E1()).X3();
            ((m0) D1()).x.setDataModel(new in.swiggy.android.dls.addbutton.g(gVarX3.b(), gVarX3.j(), gVarX3.i(), gVarX3.h(), gVarX3.f(), gVarX3.g(), null, null, null, null, themeType2, gVarX3.c(), gVarX3.d(), gVarX3.e(), null, null, null, 231360));
        } else {
            dismiss();
        }
        Context context3 = getF30397e();
        if (context3 != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(context3.getColor(f.transparent));
        }
        if (this.P) {
            ((m0) D1()).E.setVisibility(8);
            ((m0) D1()).F.setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        h hVar3 = (h) E1();
        c cVar3 = this.Z1;
        if (cVar3 == null) {
            Intrinsics.l("crossSellSharedViewModel");
            throw null;
        }
        hVar3.k4(cVar3.J3());
    }
}
