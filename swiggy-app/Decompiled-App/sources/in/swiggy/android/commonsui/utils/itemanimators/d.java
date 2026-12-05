package in.swiggy.android.commonsui.utils.itemanimators;

import android.view.View;
import androidx.core.view.f1;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends in.swiggy.android.widgetlist.menufooter.di.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f32622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w1 f32623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f1 f32624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f32625i;

    public /* synthetic */ d(a aVar, w1 w1Var, f1 f1Var, int i2) {
        this.f32622f = i2;
        this.f32625i = aVar;
        this.f32623g = w1Var;
        this.f32624h = f1Var;
    }

    @Override // in.swiggy.android.widgetlist.menufooter.di.a, androidx.core.view.g1
    public void onAnimationCancel(View view) {
        switch (this.f32622f) {
            case 1:
                this.f32625i.m(this.f32623g);
                break;
        }
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        int i2 = this.f32622f;
        w1 w1Var = this.f32623g;
        a aVar = this.f32625i;
        f1 f1Var = this.f32624h;
        switch (i2) {
            case 0:
                try {
                    f1Var.e(null);
                    aVar.s(w1Var);
                    aVar.c(w1Var);
                    aVar.q.remove(w1Var);
                    aVar.p();
                } catch (Exception e2) {
                    w.l("BaseItemAnimator", e2);
                    return;
                }
                break;
            default:
                f1Var.e(null);
                aVar.c(w1Var);
                aVar.o.remove(w1Var);
                aVar.p();
                aVar.m(w1Var);
                break;
        }
    }

    @Override // androidx.core.view.g1
    public final void onAnimationStart(View view) {
        int i2 = this.f32622f;
    }

    private final void W(View view) {
    }

    private final void X(View view) {
    }
}
