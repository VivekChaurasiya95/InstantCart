package in.swiggy.android.dash.timeline.list.viewModel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41132a;
    public final /* synthetic */ g b;

    public /* synthetic */ e(g gVar, int i2) {
        this.f41132a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41132a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.b(1008);
                break;
            default:
                gVar.b(1009);
                break;
        }
        return Unit.f87273a;
    }
}
