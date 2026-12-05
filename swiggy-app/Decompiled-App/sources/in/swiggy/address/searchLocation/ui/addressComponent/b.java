package in.swiggy.address.searchLocation.ui.addressComponent;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28644a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f28645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f28646d;

    public /* synthetic */ b(Function0 function0, View view, h1 h1Var) {
        this.f28644a = 3;
        this.f28645c = function0;
        this.b = view;
        this.f28646d = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28644a;
        h1 h1Var = this.f28646d;
        View view = this.b;
        Function0 function0 = this.f28645c;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                h1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                h1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 2:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                h1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            default:
                if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    function0.invoke();
                }
                h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(View view, Function0 function0, h1 h1Var, int i2) {
        this.f28644a = i2;
        this.b = view;
        this.f28645c = function0;
        this.f28646d = h1Var;
    }
}
