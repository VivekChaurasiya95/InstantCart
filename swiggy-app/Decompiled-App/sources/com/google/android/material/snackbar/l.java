package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f22416a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f22417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f22418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f22420f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f22423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f22426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22427m;
    public int n;
    public final AccessibilityManager o;
    public static final int[] r = {com.google.android.material.b.snackbarStyle};
    public static final String s = l.class.getSimpleName();
    public static final Handler q = new Handler(Looper.getMainLooper(), new com.bumptech.glide.request.target.g(1));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f22421g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f22422h = new a(this, 1);
    public final f p = new f(this);

    public l(Context context, ViewGroup viewGroup, View view, m mVar) {
        if (view == null) {
            com.google.gson.internal.c.t("Transient bottom bar must have non-null content");
            throw null;
        }
        if (mVar == null) {
            com.google.gson.internal.c.t("Transient bottom bar must have non-null callback");
            throw null;
        }
        this.f22416a = viewGroup;
        this.f22418d = mVar;
        this.b = context;
        com.google.android.material.internal.k.c(context, com.google.android.material.internal.k.f22196a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(r);
        int i2 = 0;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        k kVar = (k) layoutInflaterFrom.inflate(resourceId != -1 ? com.google.android.material.h.mtrl_layout_snackbar : com.google.android.material.h.design_layout_snackbar, viewGroup, false);
        this.f22417c = kVar;
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = kVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.b.setTextColor(u.N(actionTextColorAlpha, u.y(snackbarContentLayout, com.google.android.material.b.colorSurface), snackbarContentLayout.b.getCurrentTextColor()));
            }
        }
        kVar.addView(view);
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.f22423i = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        WeakHashMap weakHashMap = x0.f10008a;
        kVar.setAccessibilityLiveRegion(1);
        kVar.setImportantForAccessibility(1);
        kVar.setFitsSystemWindows(true);
        o0.m(kVar, new e(this, i2));
        x0.o(kVar, new androidx.viewpager.widget.e(this, 6));
        this.o = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public void a() {
        b(3);
    }

    public final void b(int i2) {
        androidx.appcompat.view.f fVarH = androidx.appcompat.view.f.H();
        f fVar = this.p;
        synchronized (fVarH.b) {
            try {
                if (fVarH.P(fVar)) {
                    fVarH.v((o) fVarH.f370d, i2);
                } else {
                    o oVar = (o) fVarH.f371e;
                    if ((oVar == null || fVar == null || oVar.f22428a.get() != fVar) ? false : true) {
                        fVarH.v((o) fVarH.f371e, i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c() {
        return this.f22419e;
    }

    public final k d() {
        return this.f22417c;
    }

    public final boolean e() {
        boolean z;
        androidx.appcompat.view.f fVarH = androidx.appcompat.view.f.H();
        f fVar = this.p;
        synchronized (fVarH.b) {
            z = true;
            if (!fVarH.P(fVar)) {
                o oVar = (o) fVarH.f371e;
                if (!((oVar == null || fVar == null || oVar.f22428a.get() != fVar) ? false : true)) {
                    z = false;
                }
            }
        }
        return z;
    }

    public final void f() {
        androidx.appcompat.view.f fVarH = androidx.appcompat.view.f.H();
        f fVar = this.p;
        synchronized (fVarH.b) {
            try {
                if (fVarH.P(fVar)) {
                    fVarH.f370d = null;
                    if (((o) fVarH.f371e) != null) {
                        fVarH.h0();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.f22417c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f22417c);
        }
    }

    public final void g() {
        androidx.appcompat.view.f fVarH = androidx.appcompat.view.f.H();
        f fVar = this.p;
        synchronized (fVarH.b) {
            try {
                if (fVarH.P(fVar)) {
                    fVarH.Y((o) fVarH.f370d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        androidx.appcompat.view.f fVarH = androidx.appcompat.view.f.H();
        int iC = c();
        f fVar = this.p;
        synchronized (fVarH.b) {
            try {
                if (fVarH.P(fVar)) {
                    o oVar = (o) fVarH.f370d;
                    oVar.b = iC;
                    ((Handler) fVarH.f369c).removeCallbacksAndMessages(oVar);
                    fVarH.Y((o) fVarH.f370d);
                    return;
                }
                o oVar2 = (o) fVarH.f371e;
                if ((oVar2 == null || fVar == null || oVar2.f22428a.get() != fVar) ? false : true) {
                    ((o) fVarH.f371e).b = iC;
                } else {
                    fVarH.f371e = new o(iC, fVar);
                }
                o oVar3 = (o) fVarH.f370d;
                if (oVar3 == null || !fVarH.v(oVar3, 4)) {
                    fVarH.f370d = null;
                    fVarH.h0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i2 = 0;
        boolean z = true;
        AccessibilityManager accessibilityManager = this.o;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z = false;
        }
        k kVar = this.f22417c;
        if (z) {
            kVar.post(new a(this, i2));
            return;
        }
        if (kVar.getParent() != null) {
            kVar.setVisibility(0);
        }
        g();
    }

    public final void j() {
        Rect rect;
        k kVar = this.f22417c;
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.f22423i) == null) {
            LogInstrumentation.w(s, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.f22420f != null ? this.n : this.f22424j);
        marginLayoutParams.leftMargin = rect.left + this.f22425k;
        marginLayoutParams.rightMargin = rect.right + this.f22426l;
        kVar.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || this.f22427m <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = kVar.getLayoutParams();
        if ((layoutParams2 instanceof androidx.coordinatorlayout.widget.e) && (((androidx.coordinatorlayout.widget.e) layoutParams2).f9567a instanceof SwipeDismissBehavior)) {
            a aVar = this.f22422h;
            kVar.removeCallbacks(aVar);
            kVar.post(aVar);
        }
    }
}
