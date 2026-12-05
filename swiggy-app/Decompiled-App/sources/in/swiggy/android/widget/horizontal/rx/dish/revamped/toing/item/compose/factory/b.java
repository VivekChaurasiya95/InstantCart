package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73385a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ b(int i2, Function0 function0) {
        this.f73385a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f73385a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                ((HorizontalRxDishRevampedToingItemComposeViewModel$init$3) function0).invoke();
                break;
            default:
                ((HorizontalRxDishRevampedToingItemComposeViewModel$init$1) function0).invoke();
                break;
        }
        return Unit.f87273a;
    }
}
