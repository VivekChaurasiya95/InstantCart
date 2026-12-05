package in.swiggy.android.mvvm.view.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.p0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.x0;
import com.google.android.material.bottomsheet.e;
import com.google.android.material.k;
import com.google.gson.internal.c;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.mvvm.j;
import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.CustomIntentBottomSheetFragment;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragmentV2;
import in.swiggy.android.web.intentChooser.d;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends p0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f57962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CustomBottomSheetBehaviour f57963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f57964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f57965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f57966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f57967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f57968m;
    public in.swiggy.android.tejas.payment.manager.b n;
    public FrameLayout o;
    public final int p;
    public boolean q;
    public int r;
    public boolean s;
    public final e t;
    public final /* synthetic */ CustomBottomSheetDialogFragment u;

    public b(CustomBottomSheetDialogFragment customBottomSheetDialogFragment, Context context, int i2, boolean z, boolean z2, boolean z3) {
        Window window;
        this.u = customBottomSheetDialogFragment;
        if (i2 == 0) {
            TypedValue typedValue = new TypedValue();
            i2 = context.getTheme().resolveAttribute(com.google.android.material.b.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : k.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i2);
        this.f57962g = false;
        this.f57964i = true;
        this.f57965j = true;
        this.o = null;
        this.p = -1;
        this.q = false;
        this.r = -1;
        this.s = false;
        this.t = new e(this, 5);
        f(1);
        if (z2 && (window = getWindow()) != null) {
            window.setDimAmount(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        this.f57967l = z;
        this.f57968m = z3;
    }

    public final CoordinatorLayout g(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) View.inflate(getContext(), in.swiggy.android.mvvm.k.custom_bottomsheet_layout, null);
        if (i2 != 0 && view == null) {
            view = getLayoutInflater().inflate(i2, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout = (FrameLayout) coordinatorLayout.findViewById(j.design_bottom_sheet);
        this.o = frameLayout;
        int i3 = CustomBottomSheetBehaviour.d0;
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        if (!(layoutParams2 instanceof androidx.coordinatorlayout.widget.e)) {
            c.t("The view is not a child of CoordinatorLayout");
            return null;
        }
        androidx.coordinatorlayout.widget.b bVar = ((androidx.coordinatorlayout.widget.e) layoutParams2).f9567a;
        if (!(bVar instanceof CustomBottomSheetBehaviour)) {
            c.t("The view is not associated with BottomSheetBehavior");
            return null;
        }
        CustomBottomSheetBehaviour customBottomSheetBehaviour = (CustomBottomSheetBehaviour) bVar;
        this.f57963h = customBottomSheetBehaviour;
        customBottomSheetBehaviour.Y = this.f57967l;
        customBottomSheetBehaviour.D(this.t);
        this.f57963h.H(this.f57964i);
        CustomBottomSheetBehaviour customBottomSheetBehaviour2 = this.f57963h;
        customBottomSheetBehaviour2.D = this.q;
        customBottomSheetBehaviour2.a0 = this.s;
        int i4 = this.p;
        if (i4 >= 0) {
            customBottomSheetBehaviour2.I(i4);
        }
        this.o.getLayoutParams().height = -2;
        int i5 = this.r;
        if (i5 >= 0) {
            this.f57963h.Z = i5;
        }
        FrameLayout frameLayout2 = this.o;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(j.touch_outside).setOnClickListener(new androidx.appcompat.app.c(this, 7));
        x0.o(this.o, new androidx.viewpager.widget.e(this, 11));
        return coordinatorLayout;
    }

    @Override // androidx.activity.t, android.app.Dialog
    public final void onBackPressed() {
        CustomBottomSheetDialogFragment customBottomSheetDialogFragment = this.u;
        if (customBottomSheetDialogFragment.P) {
            super.onBackPressed();
            in.swiggy.android.tejas.payment.manager.b bVar = this.n;
            if (bVar != null) {
                try {
                    d dVar = ((CustomIntentChooserBottomSheetFragmentV2) bVar.b).Z;
                    if (dVar != null) {
                        dVar.f68564c.a(2, -1, null);
                        ((CustomIntentChooserBottomSheetFragmentV2) dVar.b.b).dismiss();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        l lVar = customBottomSheetDialogFragment.R;
        if (lVar != null) {
            CustomIntentBottomSheetFragment customIntentBottomSheetFragment = (CustomIntentBottomSheetFragment) lVar.b;
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.b bVar2 = CustomIntentBottomSheetFragment.Companion;
            customIntentBottomSheetFragment.dismiss();
        }
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.activity.t, android.app.Dialog
    public final void onStart() {
        boolean zE;
        Integer numV;
        CustomBottomSheetBehaviour customBottomSheetBehaviour;
        super.onStart();
        if (this.f57962g && (customBottomSheetBehaviour = this.f57963h) != null) {
            customBottomSheetBehaviour.L(3);
        }
        boolean z = false;
        try {
            zE = com.facebook.appevents.c.E(getContext());
        } catch (Exception unused) {
            zE = false;
        }
        if (zE) {
            if (this.f57963h == null || (numV = b0.V(getContext().getResources().getDisplayMetrics().widthPixels)) == null) {
                return;
            }
            this.f57963h.f21942j = numV.intValue();
            return;
        }
        CustomBottomSheetDialogFragment customBottomSheetDialogFragment = this.u;
        String str = CustomBottomSheetDialogFragment.T;
        try {
            Object applicationContext = customBottomSheetDialogFragment.getF30397e() != null ? customBottomSheetDialogFragment.getF30397e().getApplicationContext() : null;
            if (applicationContext instanceof in.swiggy.android.dls.bottomhalfcards.l) {
                ((in.swiggy.android.dls.bottomhalfcards.l) applicationContext).getClass();
                z = true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (z && this.f57963h != null && in.swiggy.android.discovery.viewmodels.l.z(getContext().getResources().getConfiguration().smallestScreenWidthDp)) {
            this.f57963h.f21942j = in.swiggy.android.discovery.viewmodels.l.t(getContext());
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f57964i != z) {
            this.f57964i = z;
            CustomBottomSheetBehaviour customBottomSheetBehaviour = this.f57963h;
            if (customBottomSheetBehaviour != null) {
                customBottomSheetBehaviour.H(z);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f57964i) {
            this.f57964i = true;
        }
        this.f57965j = z;
        this.f57966k = true;
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(g(view, 0, null));
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void setContentView(int i2) {
        super.setContentView(g(null, i2, null));
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(g(view, 0, layoutParams));
    }
}
