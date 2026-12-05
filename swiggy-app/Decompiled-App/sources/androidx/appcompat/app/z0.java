package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d3;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.y2;
import androidx.core.view.d1;
import androidx.core.view.f1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 extends a implements androidx.appcompat.widget.e {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f342a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i1 f345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y0 f349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y0 f350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.lottie.network.f f351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f353m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public androidx.appcompat.view.l s;
    public boolean t;
    public boolean u;
    public final x0 v;
    public final x0 w;
    public final com.google.android.gms.auth.api.signin.internal.h x;

    public z0(Activity activity, boolean z2) {
        new ArrayList();
        this.f353m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new x0(this, 0);
        this.w = new x0(this, 1);
        this.x = new com.google.android.gms.auth.api.signin.internal.h(this, 2);
        View decorView = activity.getWindow().getDecorView();
        s(decorView);
        if (z2) {
            return;
        }
        this.f347g = decorView.findViewById(R.id.content);
    }

    @Override // androidx.appcompat.app.a
    public final boolean b() {
        y2 y2Var;
        i1 i1Var = this.f345e;
        if (i1Var == null || (y2Var = ((d3) i1Var).f659a.M) == null || y2Var.b == null) {
            return false;
        }
        y2 y2Var2 = ((d3) i1Var).f659a.M;
        androidx.appcompat.view.menu.p pVar = y2Var2 == null ? null : y2Var2.b;
        if (pVar == null) {
            return true;
        }
        pVar.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void c(boolean z2) {
        if (z2 == this.f352l) {
            return;
        }
        this.f352l = z2;
        ArrayList arrayList = this.f353m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        defpackage.e.c();
    }

    @Override // androidx.appcompat.app.a
    public final int d() {
        return ((d3) this.f345e).b;
    }

    @Override // androidx.appcompat.app.a
    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.f342a.getTheme().resolveAttribute(androidx.appcompat.a.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.b = new ContextThemeWrapper(this.f342a, i2);
            } else {
                this.b = this.f342a;
            }
        }
        return this.b;
    }

    @Override // androidx.appcompat.app.a
    public final void g() {
        t(this.f342a.getResources().getBoolean(androidx.appcompat.b.abc_action_bar_embed_tabs));
    }

    @Override // androidx.appcompat.app.a
    public final boolean i(int i2, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.n nVar;
        y0 y0Var = this.f349i;
        if (y0Var == null || (nVar = y0Var.f338d) == null) {
            return false;
        }
        nVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return nVar.performShortcut(i2, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public final void l(boolean z2) {
        if (this.f348h) {
            return;
        }
        int i2 = z2 ? 4 : 0;
        d3 d3Var = (d3) this.f345e;
        int i3 = d3Var.b;
        this.f348h = true;
        d3Var.a((i2 & 4) | (i3 & (-5)));
    }

    @Override // androidx.appcompat.app.a
    public final void m() {
        d3 d3Var = (d3) this.f345e;
        d3Var.a(d3Var.b & (-9));
    }

    @Override // androidx.appcompat.app.a
    public final void n(boolean z2) {
        androidx.appcompat.view.l lVar;
        this.t = z2;
        if (z2 || (lVar = this.s) == null) {
            return;
        }
        lVar.a();
    }

    @Override // androidx.appcompat.app.a
    public final void o(String str) {
        d3 d3Var = (d3) this.f345e;
        d3Var.f664g = true;
        Toolbar toolbar = d3Var.f659a;
        d3Var.f665h = str;
        if ((d3Var.b & 8) != 0) {
            toolbar.setTitle(str);
            if (d3Var.f664g) {
                androidx.core.view.x0.p(toolbar.getRootView(), str);
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public final void p(CharSequence charSequence) {
        d3 d3Var = (d3) this.f345e;
        if (d3Var.f664g) {
            return;
        }
        Toolbar toolbar = d3Var.f659a;
        d3Var.f665h = charSequence;
        if ((d3Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (d3Var.f664g) {
                androidx.core.view.x0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public final androidx.appcompat.view.b q(com.airbnb.lottie.network.f fVar) {
        y0 y0Var = this.f349i;
        if (y0Var != null) {
            y0Var.a();
        }
        this.f343c.setHideOnContentScrollEnabled(false);
        this.f346f.e();
        y0 y0Var2 = new y0(this, this.f346f.getContext(), fVar);
        androidx.appcompat.view.menu.n nVar = y0Var2.f338d;
        nVar.z();
        try {
            boolean zI = ((androidx.appcompat.view.a) y0Var2.f339e.b).i(y0Var2, nVar);
            nVar.y();
            if (!zI) {
                return null;
            }
            this.f349i = y0Var2;
            y0Var2.g();
            this.f346f.c(y0Var2);
            r(true);
            return y0Var2;
        } catch (Throwable th) {
            nVar.y();
            throw th;
        }
    }

    public final void r(boolean z2) {
        f1 f1VarI;
        f1 f1VarI2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f343c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                u(false);
            }
        } else if (z3) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f343c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            u(false);
        }
        boolean zIsLaidOut = this.f344d.isLaidOut();
        i1 i1Var = this.f345e;
        if (!zIsLaidOut) {
            if (z2) {
                ((d3) i1Var).f659a.setVisibility(4);
                this.f346f.setVisibility(0);
                return;
            } else {
                ((d3) i1Var).f659a.setVisibility(0);
                this.f346f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            d3 d3Var = (d3) i1Var;
            f1VarI = androidx.core.view.x0.c(d3Var.f659a);
            f1VarI.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            f1VarI.c(100L);
            f1VarI.e(new androidx.appcompat.view.k(d3Var, 4));
            f1VarI2 = this.f346f.i(0, 200L);
        } else {
            d3 d3Var2 = (d3) i1Var;
            f1 f1VarC = androidx.core.view.x0.c(d3Var2.f659a);
            f1VarC.a(1.0f);
            f1VarC.c(200L);
            f1VarC.e(new androidx.appcompat.view.k(d3Var2, 0));
            f1VarI = this.f346f.i(8, 100L);
            f1VarI2 = f1VarC;
        }
        androidx.appcompat.view.l lVar = new androidx.appcompat.view.l();
        ArrayList arrayList = lVar.f396a;
        arrayList.add(f1VarI);
        View view = (View) f1VarI.f9906a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) f1VarI2.f9906a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(f1VarI2);
        lVar.b();
    }

    public final void s(View view) {
        i1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(androidx.appcompat.f.decor_content_parent);
        this.f343c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(androidx.appcompat.f.action_bar);
        if (callbackFindViewById instanceof i1) {
            wrapper = (i1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f345e = wrapper;
        this.f346f = (ActionBarContextView) view.findViewById(androidx.appcompat.f.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(androidx.appcompat.f.action_bar_container);
        this.f344d = actionBarContainer;
        i1 i1Var = this.f345e;
        if (i1Var == null || this.f346f == null || actionBarContainer == null) {
            defpackage.e.f(z0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((d3) i1Var).f659a.getContext();
        this.f342a = context;
        if ((((d3) this.f345e).b & 4) != 0) {
            this.f348h = true;
        }
        int i2 = context.getApplicationInfo().targetSdkVersion;
        this.f345e.getClass();
        t(context.getResources().getBoolean(androidx.appcompat.b.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f342a.obtainStyledAttributes(null, androidx.appcompat.j.ActionBar, androidx.appcompat.a.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.ActionBar_hideOnContentScroll, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f343c;
            if (!actionBarOverlayLayout2.f546g) {
                defpackage.e.f("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.j.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f344d;
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            androidx.core.view.o0.k(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void t(boolean z2) {
        if (z2) {
            this.f344d.setTabContainer(null);
            ((d3) this.f345e).getClass();
        } else {
            ((d3) this.f345e).getClass();
            this.f344d.setTabContainer(null);
        }
        this.f345e.getClass();
        ((d3) this.f345e).f659a.setCollapsible(false);
        this.f343c.setHasNonEmbeddedTabs(false);
    }

    public final void u(boolean z2) {
        int i2 = 0;
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        com.google.android.gms.auth.api.signin.internal.h hVar = this.x;
        View view = this.f347g;
        if (!z3) {
            if (z4) {
                this.r = false;
                androidx.appcompat.view.l lVar = this.s;
                if (lVar != null) {
                    lVar.a();
                }
                int i3 = this.n;
                x0 x0Var = this.v;
                if (i3 != 0 || (!this.t && !z2)) {
                    x0Var.onAnimationEnd(null);
                    return;
                }
                this.f344d.setAlpha(1.0f);
                this.f344d.setTransitioning(true);
                androidx.appcompat.view.l lVar2 = new androidx.appcompat.view.l();
                float f2 = -this.f344d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.f344d.getLocationInWindow(iArr);
                    f2 -= iArr[1];
                }
                f1 f1VarC = androidx.core.view.x0.c(this.f344d);
                f1VarC.g(f2);
                View view2 = (View) f1VarC.f9906a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(hVar != null ? new d1(i2, hVar, view2) : null);
                }
                boolean z5 = lVar2.f397c;
                ArrayList arrayList = lVar2.f396a;
                if (!z5) {
                    arrayList.add(f1VarC);
                }
                if (this.o && view != null) {
                    f1 f1VarC2 = androidx.core.view.x0.c(view);
                    f1VarC2.g(f2);
                    if (!lVar2.f397c) {
                        arrayList.add(f1VarC2);
                    }
                }
                boolean z6 = lVar2.f397c;
                if (!z6) {
                    lVar2.f398d = y;
                }
                if (!z6) {
                    lVar2.b = 250L;
                }
                if (!z6) {
                    lVar2.f399e = x0Var;
                }
                this.s = lVar2;
                lVar2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        androidx.appcompat.view.l lVar3 = this.s;
        if (lVar3 != null) {
            lVar3.a();
        }
        this.f344d.setVisibility(0);
        int i4 = this.n;
        x0 x0Var2 = this.w;
        if (i4 == 0 && (this.t || z2)) {
            this.f344d.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float f3 = -this.f344d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.f344d.getLocationInWindow(iArr2);
                f3 -= iArr2[1];
            }
            this.f344d.setTranslationY(f3);
            androidx.appcompat.view.l lVar4 = new androidx.appcompat.view.l();
            f1 f1VarC3 = androidx.core.view.x0.c(this.f344d);
            f1VarC3.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            View view3 = (View) f1VarC3.f9906a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(hVar != null ? new d1(i2, hVar, view3) : null);
            }
            boolean z7 = lVar4.f397c;
            ArrayList arrayList2 = lVar4.f396a;
            if (!z7) {
                arrayList2.add(f1VarC3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f3);
                f1 f1VarC4 = androidx.core.view.x0.c(view);
                f1VarC4.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (!lVar4.f397c) {
                    arrayList2.add(f1VarC4);
                }
            }
            boolean z8 = lVar4.f397c;
            if (!z8) {
                lVar4.f398d = z;
            }
            if (!z8) {
                lVar4.b = 250L;
            }
            if (!z8) {
                lVar4.f399e = x0Var2;
            }
            this.s = lVar4;
            lVar4.b();
        } else {
            this.f344d.setAlpha(1.0f);
            this.f344d.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            if (this.o && view != null) {
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            x0Var2.onAnimationEnd(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f343c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            androidx.core.view.m0.c(actionBarOverlayLayout);
        }
    }

    public z0(Dialog dialog) {
        new ArrayList();
        this.f353m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new x0(this, 0);
        this.w = new x0(this, 1);
        this.x = new com.google.android.gms.auth.api.signin.internal.h(this, 2);
        s(dialog.getWindow().getDecorView());
    }
}
