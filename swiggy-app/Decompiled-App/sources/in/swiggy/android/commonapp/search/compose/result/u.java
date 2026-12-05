package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31694a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.m f31695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 f31696d;

    public /* synthetic */ u(Ref$BooleanRef ref$BooleanRef, in.swiggy.android.accounts.components.ui.header.m mVar, in.swiggy.android.widget.compose.kit.h0 h0Var, int i2) {
        this.f31694a = i2;
        this.b = ref$BooleanRef;
        this.f31695c = mVar;
        this.f31696d = h0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f31694a;
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f31696d;
        in.swiggy.android.accounts.components.ui.header.m mVar = this.f31695c;
        Ref$BooleanRef ref$BooleanRef = this.b;
        switch (i2) {
            case 0:
                if (ref$BooleanRef.f87424a && ((Boolean) mVar.invoke()).booleanValue()) {
                    h0Var.u.invoke();
                }
                break;
            default:
                if (!ref$BooleanRef.f87424a && ((Boolean) mVar.invoke()).booleanValue()) {
                    h0Var.u.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}
