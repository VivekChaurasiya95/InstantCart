package in.swiggy.android.dash.timeline.list.viewModel.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41077a;
    public final /* synthetic */ o b;

    public /* synthetic */ m(o oVar, int i2) {
        this.f41077a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41077a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                oVar.f(1008);
                break;
            default:
                oVar.f(1009);
                break;
        }
        return Unit.f87273a;
    }
}
