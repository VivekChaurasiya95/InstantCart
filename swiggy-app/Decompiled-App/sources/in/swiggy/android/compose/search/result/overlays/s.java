package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37130a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37131c;

    public /* synthetic */ s(h1 h1Var, Function0 function0, int i2) {
        this.f37130a = i2;
        this.f37131c = h1Var;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37130a;
        h1 h1Var = this.f37131c;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) function0.invoke()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                break;
            case 1:
                if (((Boolean) function0.invoke()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                break;
            case 2:
                h1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 3:
                h1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 4:
                if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    function0.invoke();
                    h1Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                function0.invoke();
                h1Var.setValue(Boolean.FALSE);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ s(Function0 function0, h1 h1Var, int i2) {
        this.f37130a = i2;
        this.b = function0;
        this.f37131c = h1Var;
    }
}
