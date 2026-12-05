package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p3 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35358a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ p3(int i2, Function1 function1) {
        this.f35358a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35358a;
        Function1 function1 = this.b;
        androidx.compose.ui.unit.m mVar = (androidx.compose.ui.unit.m) obj;
        switch (i2) {
            case 0:
                function1.invoke(Integer.valueOf((int) (mVar.f8737a & 4294967295L)));
                break;
            case 1:
                function1.invoke(Integer.valueOf((int) (mVar.f8737a & 4294967295L)));
                break;
            case 2:
                function1.invoke(Integer.valueOf((int) (mVar.f8737a & 4294967295L)));
                break;
            default:
                function1.invoke(Integer.valueOf((int) (mVar.f8737a & 4294967295L)));
                break;
        }
        return Unit.f87273a;
    }
}
