package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import in.swiggy.android.fragments.quickoverlay.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29899a;
    public final /* synthetic */ g b;

    public /* synthetic */ c(g gVar, int i2) {
        this.f29899a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29899a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                v vVar = gVar.b;
                vVar.k3().b();
                vVar.W1 = false;
                break;
            case 1:
                v vVar2 = gVar.b;
                vVar2.k3().d();
                vVar2.W1 = true;
                vVar2.Y5();
                vVar2.X5();
                break;
            default:
                gVar.b.F4().o(new in.swiggy.android.imCart.operations.d(false));
                break;
        }
        return Unit.f87273a;
    }
}
