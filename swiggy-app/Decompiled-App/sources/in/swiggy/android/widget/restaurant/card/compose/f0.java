package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76833a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f76834c;

    public /* synthetic */ f0(in.swiggy.android.widget.compose.kit.y yVar, v0 v0Var, int i2) {
        this.f76833a = i2;
        this.b = yVar;
        this.f76834c = v0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f76833a;
        v0 v0Var = this.f76834c;
        in.swiggy.android.widget.compose.kit.y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.f69998a.invoke(new w(v0Var.f77121c));
                break;
            case 1:
                yVar.f69998a.invoke(new z(v0Var.f77121c));
                break;
            default:
                yVar.f69998a.invoke(new y(v0Var.f77121c));
                break;
        }
        return Unit.f87273a;
    }
}
