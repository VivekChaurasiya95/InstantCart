package in.swiggy.android.customisationsheets.sheets.ui;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.v;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import in.swiggy.android.dls.bottomhalfcards.UnfoldedHalfCardLayout;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/customisationsheets/sheets/ui/IndividualItemsBottomSheet;", "Lin/swiggy/android/dls/bottomhalfcards/DlsBottomHalfCard;", "Lin/swiggy/android/customisationsheets/databinding/e;", "Lin/swiggy/android/mvvm/injection/a;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "customisationsheets"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IndividualItemsBottomSheet extends DlsBottomHalfCard<in.swiggy.android.customisationsheets.databinding.e> implements in.swiggy.android.mvvm.injection.a {
    public final in.swiggy.android.commonapp.navigator.e A1;
    public final in.swiggy.android.commonapp.navigator.e C1;
    public final in.swiggy.android.commonapp.navigator.e T1;
    public final in.swiggy.android.commonapp.navigator.e U1;
    public MenuItemInCart V1;
    public String W1;
    public com.bureau.backendconfig.di.c X1;
    public in.swiggy.android.differentialapps.b Y1;
    public final Lazy Z1;
    public in.swiggy.android.commonsFeature.interfaces.a a2;
    public in.swiggy.android.commonsFeature.interfaces.a b2;
    public in.swiggy.android.dochatbot.databinding.b c2;
    public in.swiggy.android.customisationsheets.utils.b d2;
    public final Lazy e2;
    public j9 x1;
    public final in.swiggy.android.commonapp.navigator.e y1;
    public static final /* synthetic */ k[] g2 = {new MutablePropertyReference1Impl(IndividualItemsBottomSheet.class, "screenName", "getScreenName()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, IndividualItemsBottomSheet.class, "menuItem", "getMenuItem()Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItem;", 0), new MutablePropertyReference1Impl(IndividualItemsBottomSheet.class, "restaurant", "getRestaurant()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", 0), new MutablePropertyReference1Impl(IndividualItemsBottomSheet.class, "personalisedCustomisation", "getPersonalisedCustomisation()Z", 0), new MutablePropertyReference1Impl(IndividualItemsBottomSheet.class, "isAddQuantityPopup", "isAddQuantityPopup()Z", 0)};
    public static final in.swiggy.android.commonapp.navigator.e f2 = new in.swiggy.android.commonapp.navigator.e(3);

    public IndividualItemsBottomSheet() {
        super(in.swiggy.android.customisationsheets.e.individual_items_half_card_host);
        this.y1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.A1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.C1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.T1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.U1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.W1 = MenuItem.NON_VEG;
        h hVar = new h(this, q.a(in.swiggy.android.customisationsheets.sheets.viewmodels.k.class), this);
        Lazy lazy = p.f32020a;
        this.Z1 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) hVar);
        this.e2 = LazyKt.lazy(new e(this, 1));
    }

    public static Unit D1(IndividualItemsBottomSheet individualItemsBottomSheet) {
        Dialog dialog;
        Window window;
        com.facebook.appevents.cloudbridge.c m2Var;
        super.onStart();
        int i2 = g.f39222a[((ThemeType) individualItemsBottomSheet.e2.getF87262a()).ordinal()];
        if ((i2 == 1 || i2 == 2 || i2 == 3) && (dialog = individualItemsBottomSheet.getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(individualItemsBottomSheet.requireContext().getColor(R.color.black));
            if (Build.VERSION.SDK_INT >= 28) {
                window.setNavigationBarDividerColor(0);
            }
            v vVar = new v(window.getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i3 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i3 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Z(false);
            m2Var.Y(false);
        }
        return Unit.f87273a;
    }

    public final in.swiggy.android.customisationsheets.sheets.viewmodels.k E1() {
        return (in.swiggy.android.customisationsheets.sheets.viewmodels.k) this.Z1.getF87262a();
    }

    public final void F1(in.swiggy.android.commonsFeature.interfaces.a aVar, in.swiggy.android.commonsFeature.interfaces.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.a2 = aVar;
        this.b2 = aVar2;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getN() {
        return this.x1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        dismissAllowingStateLoss();
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.x1 = j9Var;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.x1;
        if (j9Var == null || !j9Var.a(this)) {
            com.google.android.gms.dynamite.f.t0(this);
        }
        super.onAttach(context);
        this.R = com.facebook.appevents.c.E(context);
        UnfoldedHalfCardLayout unfoldedHalfCardLayout = UnfoldedHalfCardLayout.RIGHT_PANE;
        unfoldedHalfCardLayout.getClass();
        this.S = unfoldedHalfCardLayout;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.X = true;
        this.W = true;
        this.Y = true;
        this.T = false;
        Dialog dialog = getDialog();
        if (dialog != null) {
            setCancelable(this.W);
            dialog.setCanceledOnTouchOutside(this.W);
        }
        BottomSheetBehavior bottomSheetBehavior = this.e1;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.E(this.Y && !z1());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Integer num;
        layoutInflater.getClass();
        in.swiggy.android.customisationsheets.sheets.viewmodels.k kVarE1 = E1();
        Lazy lazy = this.e2;
        kVarE1.g4((ThemeType) lazy.getF87262a());
        int iJ0 = u.j0((ThemeType) lazy.getF87262a());
        in.swiggy.android.customisationsheets.sheets.viewmodels.k kVarE2 = E1();
        k[] kVarArr = g2;
        kVarE2.f4((String) this.y1.getValue(this, kVarArr[0]));
        E1().h4(Intrinsics.e(this.W1, MenuItem.VEG));
        E1().a4((MenuItem) this.A1.getValue(this, kVarArr[1]));
        E1().Y3(this.a2);
        E1().Z3(this.b2);
        E1().e4((Restaurant) this.C1.getValue(this, kVarArr[2]));
        E1().d4(((Boolean) this.T1.getValue(this, kVarArr[3])).booleanValue());
        E1().b4(this.V1);
        in.swiggy.android.customisationsheets.sheets.viewmodels.k kVarE3 = E1();
        kVarE3.getClass();
        E1().init();
        E1().i4();
        E1().S3();
        E1().W3();
        E1().X3(this.d2);
        MutableLiveData mutableLiveDataL3 = E1().L3();
        mutableLiveDataL3.getClass();
        mutableLiveDataL3.observe(getViewLifecycleOwner(), new m(new in.swiggy.android.commonsui.ui.arch.c(this, 19)));
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), iJ0));
        layoutInflaterCloneInContext.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
        if (viewOnCreateView == null) {
            return null;
        }
        View view = this.U;
        if (view == null) {
            view = viewOnCreateView;
        }
        z zVarA = androidx.databinding.h.a(view);
        if (zVarA == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        FrameLayout frameLayout = ((in.swiggy.android.customisationsheets.databinding.e) zVarA).w;
        frameLayout.getClass();
        int i2 = z1() ? -1 : -2;
        in.swiggy.android.customisationsheets.databinding.d dVar = (in.swiggy.android.customisationsheets.databinding.d) androidx.databinding.h.d(layoutInflaterCloneInContext, in.swiggy.android.customisationsheets.e.individual_item_customisation_bottom_sheet_layout, frameLayout, false, null);
        dVar.Z(E1());
        ConstraintLayout constraintLayout = dVar.A;
        if (z1()) {
            constraintLayout.setBackgroundResource(in.swiggy.android.customisationsheets.c.customisation_sheet_bg_grey_border_no_corners);
        }
        frameLayout.addView(dVar.f10142e, new FrameLayout.LayoutParams(-1, i2));
        int iIntValue = Integer.MAX_VALUE;
        if (!z1() && (num = (Integer) E1().P3().getValue()) != null) {
            iIntValue = num.intValue();
        }
        constraintLayout.setMaxHeight(iIntValue);
        if (z1()) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return null;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).height = 0;
            eVar.X = false;
            eVar.M = 0;
            constraintLayout.setLayoutParams(eVar);
            RecyclerView recyclerView = dVar.y;
            recyclerView.getClass();
            ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return null;
            }
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
            ((ViewGroup.MarginLayoutParams) eVar2).height = 0;
            eVar2.X = false;
            eVar2.M = 0;
            recyclerView.setLayoutParams(eVar2);
        }
        in.swiggy.android.widget.grid.meals.view.di.a.C(viewOnCreateView, Haptic.Strong);
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        E1().V3();
        in.swiggy.android.dochatbot.databinding.b bVar = this.c2;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new e(this, 0));
    }
}
