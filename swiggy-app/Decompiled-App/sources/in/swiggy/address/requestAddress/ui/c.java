package in.swiggy.address.requestAddress.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28415a;
    public final /* synthetic */ in.swiggy.address.requestAddress.actionHandler.a b;

    public /* synthetic */ c(in.swiggy.address.requestAddress.actionHandler.a aVar, int i2) {
        this.f28415a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28415a;
        in.swiggy.address.requestAddress.actionHandler.a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.o();
                break;
            default:
                aVar.m();
                break;
        }
        return Unit.f87273a;
    }
}
