package in.swiggy.android.accounts.servicelines;

import in.swiggy.android.accounts.viewmodel.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29654a = 0;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f29655c;

    public /* synthetic */ q(s sVar, Function1 function1) {
        this.f29655c = sVar;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29654a;
        s sVar = this.f29655c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return new f0(sVar.j(), false, new q(function1, sVar));
            default:
                function1.invoke(sVar);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ q(Function1 function1, s sVar) {
        this.b = function1;
        this.f29655c = sVar;
    }
}
