package in.swiggy.android.docart.cart;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45497a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f45497a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f45497a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.i();
                break;
            case 1:
                dVar.wipe();
                break;
            default:
                dVar.i();
                break;
        }
        return Unit.f87273a;
    }
}
