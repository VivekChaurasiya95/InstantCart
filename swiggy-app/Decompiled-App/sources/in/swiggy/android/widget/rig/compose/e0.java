package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77440a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ e0(int i2, Function1 function1) {
        this.f77440a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77440a;
        Function1 function1 = this.b;
        androidx.compose.ui.unit.m mVar = (androidx.compose.ui.unit.m) obj;
        switch (i2) {
            case 0:
                function1.invoke(Integer.valueOf((int) (mVar.f8737a >> 32)));
                break;
            default:
                long j2 = mVar.f8737a;
                function1.invoke(Boolean.valueOf(((int) (j2 >> 32)) > 0 && ((int) (4294967295L & j2)) > 0));
                break;
        }
        return Unit.f87273a;
    }
}
