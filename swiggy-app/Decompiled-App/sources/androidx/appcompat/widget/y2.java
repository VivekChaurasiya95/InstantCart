package androidx.appcompat.widget;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class y2 implements androidx.appcompat.view.menu.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.view.menu.n f858a;
    public androidx.appcompat.view.menu.p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f859c;

    public y2(Toolbar toolbar) {
        this.f859c = toolbar;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void b(androidx.appcompat.view.menu.n nVar, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean d(androidx.appcompat.view.menu.p pVar) {
        Toolbar toolbar = this.f859c;
        KeyEvent.Callback callback = toolbar.f621i;
        if (callback instanceof androidx.appcompat.view.c) {
            ((androidx.appcompat.view.menu.r) ((androidx.appcompat.view.c) callback)).f504a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f621i);
        toolbar.removeView(toolbar.f620h);
        toolbar.f621i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        pVar.C = false;
        pVar.n.q(false);
        toolbar.w();
        return true;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void e() {
        if (this.b != null) {
            androidx.appcompat.view.menu.n nVar = this.f858a;
            if (nVar != null) {
                int size = nVar.f481f.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.f858a.getItem(i2) == this.b) {
                        return;
                    }
                }
            }
            d(this.b);
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean f(androidx.appcompat.view.menu.f0 f0Var) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean g(androidx.appcompat.view.menu.p pVar) {
        Toolbar toolbar = this.f859c;
        toolbar.c();
        ViewParent parent = toolbar.f620h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f620h);
            }
            toolbar.addView(toolbar.f620h);
        }
        View actionView = pVar.getActionView();
        toolbar.f621i = actionView;
        this.b = pVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f621i);
            }
            z2 z2VarH = Toolbar.h();
            z2VarH.f864a = (toolbar.n & 112) | 8388611;
            z2VarH.b = 2;
            toolbar.f621i.setLayoutParams(z2VarH);
            toolbar.addView(toolbar.f621i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((z2) childAt.getLayoutParams()).b != 2 && childAt != toolbar.f614a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        pVar.C = true;
        pVar.n.q(false);
        KeyEvent.Callback callback = toolbar.f621i;
        if (callback instanceof androidx.appcompat.view.c) {
            ((androidx.appcompat.view.menu.r) ((androidx.appcompat.view.c) callback)).f504a.onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void i(Context context, androidx.appcompat.view.menu.n nVar) {
        androidx.appcompat.view.menu.p pVar;
        androidx.appcompat.view.menu.n nVar2 = this.f858a;
        if (nVar2 != null && (pVar = this.b) != null) {
            nVar2.e(pVar);
        }
        this.f858a = nVar;
    }
}
