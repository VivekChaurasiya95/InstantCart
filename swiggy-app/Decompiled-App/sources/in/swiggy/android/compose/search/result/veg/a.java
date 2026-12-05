package in.swiggy.android.compose.search.result.veg;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.compose.search.core.m0;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37176a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f37178d;

    public /* synthetic */ a(View view, h1 h1Var, h1 h1Var2, int i2) {
        this.f37176a = i2;
        this.b = view;
        this.f37177c = h1Var;
        this.f37178d = h1Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37176a;
        h1 h1Var = this.f37178d;
        h1 h1Var2 = this.f37177c;
        View view = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Neutral);
                    ((Function0) h1Var.getValue()).invoke();
                }
                break;
            default:
                ((Function0) h1Var2.getValue()).invoke();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                ((Function1) h1Var.getValue()).invoke(m0.f36121a);
                break;
        }
        return Unit.f87273a;
    }
}
