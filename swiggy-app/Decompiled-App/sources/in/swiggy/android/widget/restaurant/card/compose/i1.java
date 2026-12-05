package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76962a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x1 f76963c;

    public /* synthetic */ i1(in.swiggy.android.widget.compose.kit.y yVar, x1 x1Var, int i2) {
        this.f76962a = i2;
        this.b = yVar;
        this.f76963c = x1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f76962a;
        x1 x1Var = this.f76963c;
        in.swiggy.android.widget.compose.kit.y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.f69998a.invoke(new z0(x1Var.f77143c));
                break;
            case 1:
                yVar.f69998a.invoke(new c1(x1Var.f77143c));
                break;
            case 2:
                yVar.f69998a.invoke(new b1(x1Var.f77143c));
                break;
            default:
                yVar.f69998a.invoke(new d1(x1Var.f77143c));
                break;
        }
        return Unit.f87273a;
    }
}
