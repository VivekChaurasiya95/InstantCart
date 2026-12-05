package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57816a;
    public final /* synthetic */ c0 b;

    public /* synthetic */ a0(c0 c0Var, int i2) {
        this.f57816a = i2;
        this.b = c0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f57816a;
        c0 c0Var = this.b;
        switch (i2) {
            case 0:
                c0Var.S3().I.f(((Float) obj).floatValue());
                return Unit.f87273a;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                c0Var.V1.f(false);
                dagger.a aVar = c0Var.T1;
                if (aVar != null) {
                    ((in.swiggy.android.apputils.c0) aVar.get()).f30305i = num;
                    return Unit.f87273a;
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
        }
    }
}
