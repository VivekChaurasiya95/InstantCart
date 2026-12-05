package in.swiggy.android.partialcart;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61685a;
    public final /* synthetic */ m b;

    public /* synthetic */ j(m mVar, int i2) {
        this.f61685a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61685a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                a0 a0Var = (a0) obj;
                a0Var.getClass();
                mVar.f61688a.setValue(new in.swiggy.android.commons.utils.l(a0Var));
                break;
            default:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                mVar.f61691e.setValue(new in.swiggy.android.commons.utils.l(b0Var));
                break;
        }
        return Unit.f87273a;
    }
}
