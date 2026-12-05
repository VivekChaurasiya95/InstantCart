package com.google.android.material.bottomsheet;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.p0;
import androidx.constraintlayout.motion.widget.c0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.google.android.material.h;
import com.google.android.material.k;
import in.swiggy.android.mvvm.home.e1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends p0 {
    public static final /* synthetic */ int r = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BottomSheetBehavior f21958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f21959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CoordinatorLayout f21960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f21961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f21962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21964m;
    public boolean n;
    public f o;
    public final boolean p;
    public final e q;

    public g(Context context, int i2) {
        if (i2 == 0) {
            TypedValue typedValue = new TypedValue();
            i2 = context.getTheme().resolveAttribute(com.google.android.material.b.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : k.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i2);
        this.f21963l = true;
        this.f21964m = true;
        this.q = new e(this, 0);
        f(1);
        this.p = getContext().getTheme().obtainStyledAttributes(new int[]{com.google.android.material.b.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        BottomSheetBehavior bottomSheetBehaviorH = h();
        if (!this.f21962k || bottomSheetBehaviorH.F == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorH.L(5);
        }
    }

    public final void g() {
        if (this.f21959h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), h.design_bottom_sheet_dialog, null);
            this.f21959h = frameLayout;
            this.f21960i = (CoordinatorLayout) frameLayout.findViewById(com.google.android.material.f.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f21959h.findViewById(com.google.android.material.f.design_bottom_sheet);
            this.f21961j = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(frameLayout2);
            this.f21958g = bottomSheetBehaviorY;
            bottomSheetBehaviorY.s(this.q);
            this.f21958g.H(this.f21963l);
        }
    }

    public final BottomSheetBehavior h() {
        if (this.f21958g == null) {
            g();
        }
        return this.f21958g;
    }

    public final boolean i() {
        return this.f21962k;
    }

    public final void j() {
        BottomSheetBehavior bottomSheetBehavior = this.f21958g;
        bottomSheetBehavior.P.remove(this.q);
    }

    public final FrameLayout k(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f21959h.findViewById(com.google.android.material.f.coordinator);
        if (i2 != 0 && view == null) {
            view = getLayoutInflater().inflate(i2, (ViewGroup) coordinatorLayout, false);
        }
        if (this.p) {
            FrameLayout frameLayout = this.f21961j;
            e1 e1Var = new e1(this);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(frameLayout, e1Var);
        }
        this.f21961j.removeAllViews();
        FrameLayout frameLayout2 = this.f21961j;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(com.google.android.material.f.touch_outside).setOnClickListener(new androidx.appcompat.app.c(this, 4));
        x0.o(this.f21961j, new androidx.viewpager.widget.e(this, 1));
        this.f21961j.setOnTouchListener(new c0(1));
        return this.f21959h;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.p && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f21959h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.f21960i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            if (z) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.activity.t, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f21958g;
        if (bottomSheetBehavior == null || bottomSheetBehavior.F != 5) {
            return;
        }
        bottomSheetBehavior.L(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f21963l != z) {
            this.f21963l = z;
            BottomSheetBehavior bottomSheetBehavior = this.f21958g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.H(z);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f21963l) {
            this.f21963l = true;
        }
        this.f21964m = z;
        this.n = true;
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(k(view, 0, null));
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void setContentView(int i2) {
        super.setContentView(k(null, i2, null));
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(k(view, 0, layoutParams));
    }

    public g(AppCompatActivity appCompatActivity) {
        this(appCompatActivity, 0);
        this.p = getContext().getTheme().obtainStyledAttributes(new int[]{com.google.android.material.b.enableEdgeToEdge}).getBoolean(0, false);
    }
}
