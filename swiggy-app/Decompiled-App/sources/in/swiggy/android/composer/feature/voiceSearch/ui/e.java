package in.swiggy.android.composer.feature.voiceSearch.ui;

import androidx.compose.runtime.y2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38990a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f38991c;

    public /* synthetic */ e(Function1 function1, y2 y2Var, int i2) {
        this.f38990a = i2;
        this.b = function1;
        this.f38991c = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38990a;
        y2 y2Var = this.f38991c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(y2Var.getValue());
                break;
            case 1:
                function1.invoke(((Number) y2Var.getValue()).intValue() == 0 ? in.swiggy.android.widget.compact.item.v2.compose.kit.a.f69793a : in.swiggy.android.widget.compact.item.v2.compose.kit.e.f69797a);
                break;
            case 2:
                function1.invoke(((Number) y2Var.getValue()).intValue() == 0 ? in.swiggy.android.widget.horizontal.menu.item.compose.kit.a.f73174a : in.swiggy.android.widget.horizontal.menu.item.compose.kit.e.f73178a);
                break;
            default:
                function1.invoke(((Number) y2Var.getValue()).intValue() == 0 ? in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.a.f73304a : in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.e.f73308a);
                break;
        }
        return Unit.f87273a;
    }
}
