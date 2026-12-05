package com.google.android.material.appbar;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends androidx.coordinatorlayout.widget.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f21891a;
    public int b = 0;

    public k() {
    }

    @Override // androidx.coordinatorlayout.widget.b
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
        t(coordinatorLayout, view, i2);
        if (this.f21891a == null) {
            this.f21891a = new l(view);
        }
        l lVar = this.f21891a;
        View view2 = lVar.f21892a;
        lVar.b = view2.getTop();
        lVar.f21893c = view2.getLeft();
        this.f21891a.a();
        int i3 = this.b;
        if (i3 == 0) {
            return true;
        }
        this.f21891a.b(i3);
        this.b = 0;
        return true;
    }

    public final int s() {
        l lVar = this.f21891a;
        if (lVar != null) {
            return lVar.f21894d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, View view, int i2) {
        coordinatorLayout.r(view, i2);
    }

    public k(int i2) {
    }
}
