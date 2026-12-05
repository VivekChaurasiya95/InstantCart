package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ka implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35159a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ ka(int i2, Function2 function2) {
        this.f35159a = i2;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35159a;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                Float f2 = (Float) obj;
                f2.floatValue();
                function2.invoke(f2, new r1(16));
                break;
            case 1:
                function2.invoke(MenuTooltipObstruction.CartFooter, (in.swiggy.android.widget.compose.kit.c) obj);
                break;
            case 2:
                function2.invoke(MenuTooltipObstruction.StickyChrome, (in.swiggy.android.widget.compose.kit.c) obj);
                break;
            case 3:
                function2.invoke(MenuTooltipObstruction.MenuFabScrim, (in.swiggy.android.widget.compose.kit.c) obj);
                break;
            default:
                function2.invoke(MenuTooltipObstruction.MenuFab, (in.swiggy.android.widget.compose.kit.c) obj);
                break;
        }
        return Unit.f87273a;
    }
}
