package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l5 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35190a;
    public final /* synthetic */ m5 b;

    public /* synthetic */ l5(m5 m5Var, int i2) {
        this.f35190a = i2;
        this.b = m5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35190a;
        m5 m5Var = this.b;
        switch (i2) {
            case 0:
                m5Var.f();
                break;
            case 1:
                m5Var.f();
                break;
            case 2:
                String str = (String) obj;
                str.getClass();
                m5Var.d("impression-popup", "-", str, true);
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                m5Var.d("click-popup", "no", str2, false);
                break;
        }
        return Unit.f87273a;
    }
}
