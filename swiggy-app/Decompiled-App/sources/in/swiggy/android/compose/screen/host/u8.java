package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u8 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35699a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f35700c;

    public /* synthetic */ u8(int i2, String str, Function0 function0) {
        this.f35699a = i2;
        this.b = str;
        this.f35700c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35699a;
        Function0 function0 = this.f35700c;
        String str = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.e(b0Var, str, new z6(3, function0));
                break;
            case 1:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.e(b0Var, str, new z6(2, function0));
                break;
            default:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.e(b0Var, str, new z6(1, function0));
                break;
        }
        return Unit.f87273a;
    }
}
