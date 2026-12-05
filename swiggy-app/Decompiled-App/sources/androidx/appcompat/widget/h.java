package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.appcompat.view.menu.x {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f704l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f705m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context, androidx.appcompat.view.menu.f0 f0Var, View view) {
        super(context, f0Var, view, false, androidx.appcompat.a.actionOverflowMenuStyle, 0);
        this.f705m = mVar;
        if ((f0Var.A.x & 32) != 32) {
            View view2 = mVar.f748i;
            this.f514e = view2 == null ? (View) mVar.f747h : view2;
        }
        in.swiggy.android.mvvm.home.e1 e1Var = mVar.w;
        this.f517h = e1Var;
        androidx.appcompat.view.menu.v vVar = this.f518i;
        if (vVar != null) {
            vVar.c(e1Var);
        }
    }

    @Override // androidx.appcompat.view.menu.x
    public final void c() {
        int i2 = this.f704l;
        m mVar = this.f705m;
        switch (i2) {
            case 0:
                mVar.t = null;
                super.c();
                break;
            default:
                androidx.appcompat.view.menu.n nVar = mVar.f742c;
                if (nVar != null) {
                    nVar.d(true);
                }
                mVar.s = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context, androidx.appcompat.view.menu.n nVar, View view) {
        super(context, nVar, view, true, androidx.appcompat.a.actionOverflowMenuStyle, 0);
        this.f705m = mVar;
        this.f515f = 8388613;
        in.swiggy.android.mvvm.home.e1 e1Var = mVar.w;
        this.f517h = e1Var;
        androidx.appcompat.view.menu.v vVar = this.f518i;
        if (vVar != null) {
            vVar.c(e1Var);
        }
    }
}
