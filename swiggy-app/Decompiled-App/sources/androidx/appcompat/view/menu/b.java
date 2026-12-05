package androidx.appcompat.view.menu;

import android.view.View;
import androidx.appcompat.widget.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends u1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f432j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f433k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f433k = actionMenuItemView;
    }

    @Override // androidx.appcompat.widget.u1
    public final d0 b() {
        androidx.appcompat.widget.h hVar;
        int i2 = this.f432j;
        View view = this.f433k;
        switch (i2) {
            case 0:
                c cVar = ((ActionMenuItemView) view).f406m;
                if (cVar == null || (hVar = ((androidx.appcompat.widget.i) cVar).f715a.t) == null) {
                    return null;
                }
                return hVar.a();
            default:
                androidx.appcompat.widget.h hVar2 = ((androidx.appcompat.widget.k) view).f726a.s;
                if (hVar2 == null) {
                    return null;
                }
                return hVar2.a();
        }
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean c() {
        d0 d0VarB;
        int i2 = this.f432j;
        View view = this.f433k;
        switch (i2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                m mVar = actionMenuItemView.f404k;
                return mVar != null && mVar.b(actionMenuItemView.f401h) && (d0VarB = b()) != null && d0VarB.a();
            default:
                ((androidx.appcompat.widget.k) view).f726a.l();
                return true;
        }
    }

    @Override // androidx.appcompat.widget.u1
    public boolean d() {
        switch (this.f432j) {
            case 1:
                androidx.appcompat.widget.m mVar = ((androidx.appcompat.widget.k) this.f433k).f726a;
                if (mVar.u != null) {
                    return false;
                }
                mVar.j();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.appcompat.widget.k kVar, androidx.appcompat.widget.k kVar2) {
        super(kVar2);
        this.f433k = kVar;
    }
}
