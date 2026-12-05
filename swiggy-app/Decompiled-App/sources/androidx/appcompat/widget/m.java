package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements androidx.appcompat.view.menu.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f741a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.view.menu.n f742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.view.menu.y f744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.view.menu.b0 f747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f752m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public final SparseBooleanArray r;
    public h s;
    public h t;
    public j u;
    public i v;
    public final in.swiggy.android.mvvm.home.e1 w;

    public m(Context context) {
        int i2 = androidx.appcompat.g.abc_action_menu_layout;
        int i3 = androidx.appcompat.g.abc_action_menu_item_layout;
        this.f741a = context;
        this.f743d = LayoutInflater.from(context);
        this.f745f = i2;
        this.f746g = i3;
        this.r = new SparseBooleanArray();
        this.w = new in.swiggy.android.mvvm.home.e1(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(androidx.appcompat.view.menu.p pVar, View view, ViewGroup viewGroup) {
        View actionView = pVar.getActionView();
        if (actionView == null || pVar.e()) {
            androidx.appcompat.view.menu.a0 a0Var = view instanceof androidx.appcompat.view.menu.a0 ? (androidx.appcompat.view.menu.a0) view : (androidx.appcompat.view.menu.a0) this.f743d.inflate(this.f746g, viewGroup, false);
            a0Var.c(pVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) a0Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f747h);
            if (this.v == null) {
                this.v = new i(this);
            }
            actionMenuItemView.setPopupCallback(this.v);
            actionView = (View) a0Var;
        }
        actionView.setVisibility(pVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof p)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void b(androidx.appcompat.view.menu.n nVar, boolean z) {
        j();
        h hVar = this.t;
        if (hVar != null && hVar.b()) {
            hVar.f518i.dismiss();
        }
        androidx.appcompat.view.menu.y yVar = this.f744e;
        if (yVar != null) {
            yVar.b(nVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final void c(androidx.appcompat.view.menu.y yVar) {
        throw null;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean d(androidx.appcompat.view.menu.p pVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.z
    public final void e() {
        int i2;
        ViewGroup viewGroup = (ViewGroup) this.f747h;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.n nVar = this.f742c;
            if (nVar != null) {
                nVar.j();
                ArrayList arrayListM = this.f742c.m();
                int size = arrayListM.size();
                i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    androidx.appcompat.view.menu.p pVar = (androidx.appcompat.view.menu.p) arrayListM.get(i3);
                    if ((pVar.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i2);
                        androidx.appcompat.view.menu.p itemData = childAt instanceof androidx.appcompat.view.menu.a0 ? ((androidx.appcompat.view.menu.a0) childAt).getItemData() : null;
                        View viewA = a(pVar, childAt, viewGroup);
                        if (pVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.f747h).addView(viewA, i2);
                        }
                        i2++;
                    }
                }
            } else {
                i2 = 0;
            }
            while (i2 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i2) == this.f748i) {
                    i2++;
                } else {
                    viewGroup.removeViewAt(i2);
                }
            }
        }
        ((View) this.f747h).requestLayout();
        androidx.appcompat.view.menu.n nVar2 = this.f742c;
        if (nVar2 != null) {
            nVar2.j();
            ArrayList arrayList2 = nVar2.f484i;
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                androidx.appcompat.view.menu.q qVar = ((androidx.appcompat.view.menu.p) arrayList2.get(i4)).A;
            }
        }
        androidx.appcompat.view.menu.n nVar3 = this.f742c;
        if (nVar3 != null) {
            nVar3.j();
            arrayList = nVar3.f485j;
        }
        if (this.f751l && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((androidx.appcompat.view.menu.p) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        k kVar = this.f748i;
        if (z) {
            if (kVar == null) {
                this.f748i = new k(this, this.f741a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f748i.getParent();
            if (viewGroup3 != this.f747h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f748i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f747h;
                k kVar2 = this.f748i;
                actionMenuView.getClass();
                p pVarJ = ActionMenuView.j();
                pVarJ.f764a = true;
                actionMenuView.addView(kVar2, pVarJ);
            }
        } else if (kVar != null) {
            Object parent = kVar.getParent();
            Object obj = this.f747h;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f748i);
            }
        }
        ((ActionMenuView) this.f747h).setOverflowReserved(this.f751l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.z
    public final boolean f(androidx.appcompat.view.menu.f0 f0Var) {
        boolean z;
        if (f0Var.hasVisibleItems()) {
            androidx.appcompat.view.menu.f0 f0Var2 = f0Var;
            while (true) {
                androidx.appcompat.view.menu.n nVar = f0Var2.z;
                if (nVar == this.f742c) {
                    break;
                }
                f0Var2 = (androidx.appcompat.view.menu.f0) nVar;
            }
            androidx.appcompat.view.menu.p pVar = f0Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.f747h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if ((childAt instanceof androidx.appcompat.view.menu.a0) && ((androidx.appcompat.view.menu.a0) childAt).getItemData() == pVar) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                f0Var.A.getClass();
                int size = f0Var.f481f.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = f0Var.getItem(i3);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i3++;
                }
                h hVar = new h(this, this.b, f0Var, view);
                this.t = hVar;
                hVar.f516g = z;
                androidx.appcompat.view.menu.v vVar = hVar.f518i;
                if (vVar != null) {
                    vVar.n(z);
                }
                h hVar2 = this.t;
                if (!hVar2.b()) {
                    if (hVar2.f514e == null) {
                        defpackage.e.f("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    hVar2.d(0, 0, false, false);
                }
                androidx.appcompat.view.menu.y yVar = this.f744e;
                if (yVar != null) {
                    yVar.u(f0Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean g(androidx.appcompat.view.menu.p pVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean h() {
        int size;
        ArrayList arrayListM;
        int i2;
        boolean z;
        m mVar = this;
        androidx.appcompat.view.menu.n nVar = mVar.f742c;
        if (nVar != null) {
            arrayListM = nVar.m();
            size = arrayListM.size();
        } else {
            size = 0;
            arrayListM = null;
        }
        int i3 = mVar.p;
        int i4 = mVar.o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) mVar.f747h;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= size) {
                break;
            }
            androidx.appcompat.view.menu.p pVar = (androidx.appcompat.view.menu.p) arrayListM.get(i5);
            int i8 = pVar.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (mVar.q && pVar.C) {
                i3 = 0;
            }
            i5++;
        }
        if (mVar.f751l && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = mVar.r;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            androidx.appcompat.view.menu.p pVar2 = (androidx.appcompat.view.menu.p) arrayListM.get(i10);
            int i12 = pVar2.y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = pVar2.b;
            if (z3) {
                View viewA = mVar.a(pVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                pVar2.f(z);
            } else {
                if ((i12 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i13);
                    boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = mVar.a(pVar2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i4 -= measuredWidth2;
                        if (i11 == 0) {
                            i11 = measuredWidth2;
                        }
                        z5 &= i4 + i11 > 0;
                    }
                    if (z5 && i13 != 0) {
                        sparseBooleanArray.put(i13, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i13, false);
                        for (int i14 = 0; i14 < i10; i14++) {
                            androidx.appcompat.view.menu.p pVar3 = (androidx.appcompat.view.menu.p) arrayListM.get(i14);
                            if (pVar3.b == i13) {
                                if ((pVar3.x & 32) == 32) {
                                    i9++;
                                }
                                pVar3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i9--;
                    }
                    pVar2.f(z5);
                } else {
                    pVar2.f(false);
                }
                i10++;
                i2 = 2;
                mVar = this;
                z = true;
            }
            i10++;
            i2 = 2;
            mVar = this;
            z = true;
        }
        return z;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void i(Context context, androidx.appcompat.view.menu.n nVar) {
        this.b = context;
        LayoutInflater.from(context);
        this.f742c = nVar;
        Resources resources = context.getResources();
        if (!this.f752m) {
            this.f751l = true;
        }
        int i2 = 2;
        this.n = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
            i2 = 5;
        } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
            i2 = 4;
        } else if (i3 >= 360) {
            i2 = 3;
        }
        this.p = i2;
        int measuredWidth = this.n;
        if (this.f751l) {
            if (this.f748i == null) {
                k kVar = new k(this, this.f741a);
                this.f748i = kVar;
                if (this.f750k) {
                    kVar.setImageDrawable(this.f749j);
                    this.f749j = null;
                    this.f750k = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f748i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f748i.getMeasuredWidth();
        } else {
            this.f748i = null;
        }
        this.o = measuredWidth;
        float f2 = resources.getDisplayMetrics().density;
    }

    public final boolean j() {
        Object obj;
        j jVar = this.u;
        if (jVar != null && (obj = this.f747h) != null) {
            ((View) obj).removeCallbacks(jVar);
            this.u = null;
            return true;
        }
        h hVar = this.s;
        if (hVar == null) {
            return false;
        }
        if (hVar.b()) {
            hVar.f518i.dismiss();
        }
        return true;
    }

    public final boolean k() {
        h hVar = this.s;
        return hVar != null && hVar.b();
    }

    public final boolean l() {
        androidx.appcompat.view.menu.n nVar;
        if (!this.f751l || k() || (nVar = this.f742c) == null || this.f747h == null || this.u != null) {
            return false;
        }
        nVar.j();
        if (nVar.f485j.isEmpty()) {
            return false;
        }
        j jVar = new j(this, new h(this, this.b, this.f742c, this.f748i));
        this.u = jVar;
        ((View) this.f747h).post(jVar);
        return true;
    }
}
