package in.swiggy.android.dls.compose.filterchip.dropdown;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44230a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f44231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f44232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Haptic f44233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f44234f;

    public /* synthetic */ j(h1 h1Var, h1 h1Var2, View view, Haptic haptic, h hVar, int i2) {
        this.f44230a = i2;
        this.b = h1Var;
        this.f44231c = h1Var2;
        this.f44232d = view;
        this.f44233e = haptic;
        this.f44234f = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f44230a;
        h hVar = this.f44234f;
        Haptic haptic = this.f44233e;
        View view = this.f44232d;
        h1 h1Var = this.f44231c;
        h1 h1Var2 = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                    return Unit.f87273a;
                }
                h1Var.setValue(0);
                h1Var2.setValue(Boolean.TRUE);
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                hVar.f44229c.b();
                return Unit.f87273a;
            default:
                if (!((Boolean) h1Var2.getValue()).booleanValue()) {
                    h1Var.setValue(0);
                    h1Var2.setValue(Boolean.TRUE);
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                    hVar.f44229c.b();
                }
                return Boolean.TRUE;
        }
    }
}
