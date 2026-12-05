package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.q1;
import in.swiggy.android.widget.rig.compose.kit.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77617a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ j(int i2, Function1 function1) {
        this.f77617a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f77617a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(in.swiggy.android.widget.rig.compose.kit.k.f77733a);
                break;
            case 1:
                function1.invoke(in.swiggy.android.widget.rig.compose.kit.a.f77631a);
                break;
            case 2:
                function1.invoke(in.swiggy.android.widget.rig.compose.kit.v.f77825a);
                break;
            case 3:
                function1.invoke(in.swiggy.android.widget.rig.compose.kit.j0.f77731a);
                break;
            case 4:
                function1.invoke(q1.f77785a);
                break;
            default:
                function1.invoke(y1.f77850a);
                break;
        }
        return Unit.f87273a;
    }
}
