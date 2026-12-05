package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57846a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ h(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f57846a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f57846a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                w wVar = (w) aVar;
                wVar.l3 = true;
                new g(wVar).run();
                break;
            case 1:
                ((w) aVar).P5();
                break;
            default:
                c0 c0Var = (c0) aVar;
                c0Var.B.b();
                c0Var.p.f(0);
                c0Var.s.f(1.0f);
                c0Var.r.f(1.0f);
                if (!((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) c0Var.Y3().get())).D()) {
                    c0Var.u.f(0);
                }
                break;
        }
        return Unit.f87273a;
    }
}
