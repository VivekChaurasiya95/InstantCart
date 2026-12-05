package in.swiggy.address.v5.ui;

import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29027a;
    public final /* synthetic */ in.swiggy.address.v5.actionHandler.b b;

    public /* synthetic */ d(in.swiggy.address.v5.actionHandler.b bVar, int i2) {
        this.f29027a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29027a;
        in.swiggy.address.v5.actionHandler.b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.f28942a.R3(false);
                break;
            case 1:
                bVar.f28942a.R3(false);
                in.swiggy.address.v5.e eVar = bVar.f28942a;
                eVar.f28992l.l(eVar.N3().d(p0.c()), "settings", eVar.P3());
                eVar.K3(in.swiggy.address.v5.ui.externalNavigation.e.f29050a);
                break;
            default:
                bVar.f28942a.X3(bVar.b);
                break;
        }
        return Unit.f87273a;
    }
}
