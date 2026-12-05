package in.swiggy.android.discovery.pageviewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42273a;
    public final /* synthetic */ in.swiggy.android.mvvm.home.viewmodel.w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.responses.p f42274c;

    public /* synthetic */ p(in.swiggy.android.mvvm.home.viewmodel.w wVar, in.swiggy.android.tejas.oldapi.network.responses.p pVar, int i2) {
        this.f42273a = i2;
        this.b = wVar;
        this.f42274c = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42273a;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar = this.f42274c;
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
                a0VarI5.a().t(pVar);
                a0VarI5.d().t(Boolean.TRUE);
                a0VarI5.f(a0VarI5.k());
                break;
            default:
                in.swiggy.android.mvvm.viewmodels.a0 a0VarI6 = wVar.i5();
                a0VarI6.a().t(pVar);
                a0VarI6.c().t(Boolean.TRUE);
                a0VarI6.e(a0VarI6.j());
                break;
        }
        return Unit.f87273a;
    }
}
