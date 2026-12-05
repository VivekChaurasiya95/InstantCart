package in.swiggy.dls.do_component_kit.floatingProgressWidget.ui;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82926a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f82927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f82928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f82929e;

    public /* synthetic */ c(View view, Haptic haptic, h1 h1Var, h1 h1Var2, int i2) {
        this.f82926a = i2;
        this.b = view;
        this.f82927c = haptic;
        this.f82928d = h1Var;
        this.f82929e = h1Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f82926a;
        h1 h1Var = this.f82929e;
        h1 h1Var2 = this.f82928d;
        Haptic haptic = this.f82927c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                h1Var.setValue(Boolean.TRUE);
                ((Function0) h1Var2.getValue()).invoke();
                break;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                h1Var.setValue(Boolean.TRUE);
                ((Function0) h1Var2.getValue()).invoke();
                break;
        }
        return Unit.f87273a;
    }
}
