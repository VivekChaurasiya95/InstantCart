package in.swiggy.android.mxn.feature.stackedwidget;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59199a;
    public final /* synthetic */ n b;

    public /* synthetic */ m(n nVar, int i2) {
        this.f59199a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59199a;
        n nVar = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                nVar.p1.f(nVar.V3(0, str));
                break;
            default:
                str.getClass();
                nVar.T3(str, true);
                break;
        }
        return Unit.f87273a;
    }
}
