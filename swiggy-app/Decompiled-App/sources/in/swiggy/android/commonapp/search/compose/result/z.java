package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31728a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.m f31729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 f31730d;

    public /* synthetic */ z(Ref$BooleanRef ref$BooleanRef, in.swiggy.android.accounts.components.ui.header.m mVar, in.swiggy.android.widget.compose.kit.h0 h0Var, int i2) {
        this.f31728a = i2;
        this.b = ref$BooleanRef;
        this.f31729c = mVar;
        this.f31730d = h0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f31728a;
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f31730d;
        in.swiggy.android.accounts.components.ui.header.m mVar = this.f31729c;
        Ref$BooleanRef ref$BooleanRef = this.b;
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        switch (i2) {
            case 0:
                bVar.getClass();
                if (ref$BooleanRef.f87424a && ((Boolean) mVar.invoke()).booleanValue()) {
                    h0Var.t.invoke(bVar);
                }
                break;
            default:
                bVar.getClass();
                if (!ref$BooleanRef.f87424a && ((Boolean) mVar.invoke()).booleanValue()) {
                    h0Var.t.invoke(bVar);
                }
                break;
        }
        return Unit.f87273a;
    }
}
