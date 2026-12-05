package in.swiggy.android.dls.bottomhalfcards;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.camera.core.impl.utils.p;
import androidx.cardview.widget.CardView;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.x;
import androidx.core.view.x0;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.z;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.q;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dls/bottomhalfcards/DlsBottomHalfCard;", "Landroidx/databinding/z;", "VB", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DlsBottomHalfCard<VB extends z> extends BottomSheetDialogFragment implements View.OnClickListener {
    public final int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean T;
    public View U;
    public int V;
    public BottomSheetBehavior e1;
    public UnfoldedHalfCardLayout S = UnfoldedHalfCardLayout.CENTERED;
    public boolean W = true;
    public boolean X = true;
    public boolean Y = true;
    public final float Z = 0.8f;
    public final float c0 = 150.0f;
    public final float p0 = 0.8f;
    public final float A0 = 250.0f;
    public final double C0 = 0.01d;
    public final int c1 = 3;
    public final Lazy g1 = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 17));
    public final Lazy p1 = LazyKt.lazy(new i(this));

    public DlsBottomHalfCard(int i2) {
        this.O = i2;
    }

    public static void C1(View view, float f2, float f3, float f4, float f5) {
        androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i();
        iVar.b(f2);
        iVar.c(f5);
        iVar.a(f4);
        androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h(view, androidx.dynamicanimation.animation.h.o);
        hVar.g(f3);
        hVar.f(iVar);
        hVar.h();
    }

    public void A1() {
    }

    public final void B1(View view) {
        Integer numX1 = x1();
        if (numX1 != null) {
            view.setBackgroundColor(requireContext().getColor(numX1.intValue()));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return q.DlsBottomHalfCardStyle;
    }

    public void onClick(View view) {
        View view2;
        view.getClass();
        if (view.getId() == in.swiggy.android.dls.k.close_halfcard) {
            if (!z1() && (view2 = getView()) != null) {
                C1(view2, view2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.p0, this.A0);
            }
            dismissAllowingStateLoss();
            in.swiggy.android.discovery.viewmodels.l.x(getContext(), view);
            A1();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean zO;
        Window window;
        Window window2;
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        l lVar = applicationContext instanceof l ? (l) applicationContext : null;
        int i2 = 0;
        if (lVar != null) {
            Object obj = ((CommonAppApplication) lVar).n().get();
            obj.getClass();
            String value = ((IFeatureFlags) obj).getValue("enable_dls_halfcard_v5");
            if (value == null) {
                value = "true";
            }
            zO = com.facebook.appevents.j.O(value, false);
        } else {
            zO = false;
        }
        this.P = zO && w1();
        Context context2 = getContext();
        Context applicationContext2 = context2 != null ? context2.getApplicationContext() : null;
        this.Q = (applicationContext2 instanceof l ? (l) applicationContext2 : null) != null;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnDismissListener(new e(this, i2));
        Dialog dialog = getDialog();
        if (dialog != null) {
            setCancelable(this.W);
            dialog.setCanceledOnTouchOutside(this.W);
        }
        dialogOnCreateDialog.setOnShowListener(new f(this));
        if (this.T && (window2 = dialogOnCreateDialog.getWindow()) != null) {
            window2.setDimAmount(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (z1() && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setWindowAnimations(q.DlsRightPaneWindowAnimation);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k kVarR;
        layoutInflater.getClass();
        boolean z = this.P;
        Lazy lazy = this.p1;
        int i2 = this.O;
        int i3 = 0;
        if (!z) {
            View view = androidx.databinding.h.d(layoutInflater, i2, viewGroup, false, (androidx.databinding.g) lazy.getF87262a()).f10142e;
            view.getClass();
            view.setTag(in.swiggy.android.dls.k.tag_data_binding, (androidx.databinding.g) lazy.getF87262a());
            B1(view);
            final int paddingLeft = view.getPaddingLeft();
            final int paddingTop = view.getPaddingTop();
            final int paddingRight = view.getPaddingRight();
            final int paddingBottom = view.getPaddingBottom();
            final boolean z2 = false;
            x xVar = new x() { // from class: in.swiggy.android.dls.bottomhalfcards.d
                @Override // androidx.core.view.x
                public final k2 h(View view2, k2 k2Var) {
                    Integer num;
                    view2.getClass();
                    h2 h2Var = k2Var.f9964a;
                    androidx.core.graphics.c cVarG = h2Var.g(8);
                    androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 519);
                    int iMax = Math.max(cVarG.f9753d, cVarD.f9753d);
                    if (z2) {
                        view2.setPadding(paddingLeft + cVarD.f9751a, paddingTop, paddingRight + cVarD.f9752c, paddingBottom + iMax);
                        return k2Var;
                    }
                    if (!(view2 instanceof CardView)) {
                        Object tag = view2.getTag();
                        num = tag instanceof Integer ? (Integer) tag : null;
                        if (num == null) {
                            view2.setTag(Integer.valueOf(view2.getPaddingBottom()));
                        }
                        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), (num != null ? num.intValue() : view2.getPaddingBottom()) + iMax);
                        return k2Var;
                    }
                    CardView cardView = (CardView) view2;
                    Object tag2 = cardView.getTag();
                    num = tag2 instanceof Integer ? (Integer) tag2 : null;
                    if (num == null) {
                        cardView.setTag(Integer.valueOf(cardView.getContentPaddingBottom()));
                    }
                    cardView.b(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), (num != null ? num.intValue() : cardView.getContentPaddingBottom()) + iMax);
                    return k2Var;
                }
            };
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(view, xVar);
            return view;
        }
        Lazy lazy2 = this.g1;
        this.V = (int) (((double) ((Number) lazy2.getF87262a()).intValue()) * FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        boolean zZ1 = z1();
        if (zZ1) {
            kVarR = androidx.camera.core.impl.utils.executor.i.s(in.swiggy.android.dls.databinding.e.b(layoutInflater, viewGroup));
        } else {
            in.swiggy.android.dls.databinding.c cVarZ = in.swiggy.android.dls.databinding.c.Z(layoutInflater, viewGroup);
            cVarZ.getClass();
            kVarR = androidx.camera.core.impl.utils.executor.i.r(cVarZ);
        }
        kVarR.a().setVisibility(isCancelable() ? 0 : 8);
        kVarR.a().setOnClickListener(this);
        kVarR.b().setMinimumHeight(this.V);
        View view2 = androidx.databinding.h.d(layoutInflater, i2, viewGroup, false, (androidx.databinding.g) lazy.getF87262a()).f10142e;
        this.U = view2;
        if (z1()) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? new FrameLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            layoutParams2.gravity = 8388659;
            kVarR.c().addView(view2, layoutParams2);
        } else {
            kVarR.c().addView(view2);
        }
        try {
            kotlin.k kVar = Result.b;
            kVarR.f().setOnTouchListener(new c(i3, kVarR, this));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        if (y1()) {
            NestedScrollView nestedScrollViewD = kVarR.d();
            int i4 = in.swiggy.android.dls.k.bottom_sheet_content;
            nestedScrollViewD.getClass();
            View viewFindViewById = nestedScrollViewD.findViewById(i4);
            ViewParent parent = nestedScrollViewD.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                int iIndexOfChild = viewGroup2.indexOfChild(nestedScrollViewD);
                viewGroup2.removeViewAt(iIndexOfChild);
                ViewParent parent2 = viewFindViewById.getParent();
                ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup3 != null) {
                    viewGroup3.removeView(viewFindViewById);
                }
                viewGroup2.addView(viewFindViewById, iIndexOfChild);
            }
        }
        if (zZ1) {
            B1(kVarR.e());
            FrameLayout frameLayoutC = kVarR.c();
            final int paddingLeft2 = frameLayoutC.getPaddingLeft();
            final int paddingTop2 = frameLayoutC.getPaddingTop();
            final int paddingRight2 = frameLayoutC.getPaddingRight();
            final int paddingBottom2 = frameLayoutC.getPaddingBottom();
            final boolean z3 = true;
            x xVar2 = new x() { // from class: in.swiggy.android.dls.bottomhalfcards.d
                @Override // androidx.core.view.x
                public final k2 h(View view3, k2 k2Var) {
                    Integer num;
                    view3.getClass();
                    h2 h2Var = k2Var.f9964a;
                    androidx.core.graphics.c cVarG = h2Var.g(8);
                    androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 519);
                    int iMax = Math.max(cVarG.f9753d, cVarD.f9753d);
                    if (z3) {
                        view3.setPadding(paddingLeft2 + cVarD.f9751a, paddingTop2, paddingRight2 + cVarD.f9752c, paddingBottom2 + iMax);
                        return k2Var;
                    }
                    if (!(view3 instanceof CardView)) {
                        Object tag = view3.getTag();
                        num = tag instanceof Integer ? (Integer) tag : null;
                        if (num == null) {
                            view3.setTag(Integer.valueOf(view3.getPaddingBottom()));
                        }
                        view3.setPadding(view3.getPaddingLeft(), view3.getPaddingTop(), view3.getPaddingRight(), (num != null ? num.intValue() : view3.getPaddingBottom()) + iMax);
                        return k2Var;
                    }
                    CardView cardView = (CardView) view3;
                    Object tag2 = cardView.getTag();
                    num = tag2 instanceof Integer ? (Integer) tag2 : null;
                    if (num == null) {
                        cardView.setTag(Integer.valueOf(cardView.getContentPaddingBottom()));
                    }
                    cardView.b(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), (num != null ? num.intValue() : cardView.getContentPaddingBottom()) + iMax);
                    return k2Var;
                }
            };
            WeakHashMap weakHashMap2 = x0.f10008a;
            o0.m(frameLayoutC, xVar2);
        } else {
            ViewGroup.LayoutParams layoutParams3 = kVarR.e().getLayoutParams();
            layoutParams3.getClass();
            int iIntValue = (int) (((double) ((Number) lazy2.getF87262a()).intValue()) * this.C0);
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = p.j(contextRequireContext) + iIntValue;
            View view3 = this.U;
            if (view3 != null) {
                final int paddingLeft3 = view3.getPaddingLeft();
                final int paddingTop3 = view3.getPaddingTop();
                final int paddingRight3 = view3.getPaddingRight();
                final int paddingBottom3 = view3.getPaddingBottom();
                final boolean z4 = false;
                x xVar3 = new x() { // from class: in.swiggy.android.dls.bottomhalfcards.d
                    @Override // androidx.core.view.x
                    public final k2 h(View view4, k2 k2Var) {
                        Integer num;
                        view4.getClass();
                        h2 h2Var = k2Var.f9964a;
                        androidx.core.graphics.c cVarG = h2Var.g(8);
                        androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 519);
                        int iMax = Math.max(cVarG.f9753d, cVarD.f9753d);
                        if (z4) {
                            view4.setPadding(paddingLeft3 + cVarD.f9751a, paddingTop3, paddingRight3 + cVarD.f9752c, paddingBottom3 + iMax);
                            return k2Var;
                        }
                        if (!(view4 instanceof CardView)) {
                            Object tag = view4.getTag();
                            num = tag instanceof Integer ? (Integer) tag : null;
                            if (num == null) {
                                view4.setTag(Integer.valueOf(view4.getPaddingBottom()));
                            }
                            view4.setPadding(view4.getPaddingLeft(), view4.getPaddingTop(), view4.getPaddingRight(), (num != null ? num.intValue() : view4.getPaddingBottom()) + iMax);
                            return k2Var;
                        }
                        CardView cardView = (CardView) view4;
                        Object tag2 = cardView.getTag();
                        num = tag2 instanceof Integer ? (Integer) tag2 : null;
                        if (num == null) {
                            cardView.setTag(Integer.valueOf(cardView.getContentPaddingBottom()));
                        }
                        cardView.b(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), (num != null ? num.intValue() : cardView.getContentPaddingBottom()) + iMax);
                        return k2Var;
                    }
                };
                WeakHashMap weakHashMap3 = x0.f10008a;
                o0.m(view3, xVar3);
            }
        }
        View view4 = this.U;
        if (view4 != null) {
            B1(view4);
        }
        return kVarR.f();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        View view = getView();
        if (view != null) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        BottomSheetBehavior bottomSheetBehaviorH;
        Window window2;
        boolean zZ1 = z1();
        if (zZ1) {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setLayout(-1, -1);
            }
            Dialog dialog2 = getDialog();
            com.google.android.material.bottomsheet.g gVar = dialog2 instanceof com.google.android.material.bottomsheet.g ? (com.google.android.material.bottomsheet.g) dialog2 : null;
            if (gVar != null && (bottomSheetBehaviorH = gVar.h()) != null) {
                bottomSheetBehaviorH.E(false);
                bottomSheetBehaviorH.F(true);
                bottomSheetBehaviorH.K();
                bottomSheetBehaviorH.L(this.c1);
            }
        }
        super.onStart();
        if (this.R) {
            Dialog dialog3 = getDialog();
            com.google.android.material.bottomsheet.g gVar2 = dialog3 instanceof com.google.android.material.bottomsheet.g ? (com.google.android.material.bottomsheet.g) dialog3 : null;
            if (gVar2 == null) {
                return;
            }
            View viewFindViewById = gVar2.findViewById(com.google.android.material.f.design_bottom_sheet);
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            if (zZ1) {
                p.m(frameLayout);
                return;
            }
            Context context = getContext();
            if (context != null) {
                int i2 = context.getResources().getDisplayMetrics().widthPixels;
                Integer numValueOf = i2 <= 0 ? null : Integer.valueOf(in.swiggy.android.restaurantlistingpage.repeatitems.e.E(i2, this.R));
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    Dialog dialog4 = getDialog();
                    if (dialog4 != null && (window = dialog4.getWindow()) != null) {
                        window.setLayout(iIntValue, -1);
                    }
                    if (frameLayout.getChildCount() == 0) {
                        return;
                    }
                    View childAt = frameLayout.getChildAt(0);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 == null) {
                        return;
                    }
                    layoutParams2.width = iIntValue;
                    layoutParams2.gravity = 1;
                    childAt.setLayoutParams(layoutParams2);
                    View childAt2 = frameLayout.getChildAt(0);
                    if (childAt2 == null) {
                        return;
                    }
                    frameLayout.setOnTouchListener(new c(this, childAt2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        if (this.P && !z1()) {
            C1(view, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_10dp), ((Number) this.g1.getF87262a()).intValue(), this.Z, this.c0);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getResources().getDimension(in.swiggy.android.dls.h.dimen_1dp) * 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            View viewFindViewById = view.findViewById(in.swiggy.android.dls.k.parent_container);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setStartDelay(550L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(viewFindViewById, 6));
            valueAnimatorOfFloat.start();
        }
        super.onViewCreated(view, bundle);
    }

    public boolean w1() {
        return !(this instanceof PCFilterSeeAllBottomSheet);
    }

    public Integer x1() {
        return Integer.valueOf(R.color.white);
    }

    public boolean y1() {
        return this instanceof IndividualItemsBottomSheet;
    }

    public final boolean z1() {
        return this.P && this.R && this.S == UnfoldedHalfCardLayout.RIGHT_PANE;
    }
}
