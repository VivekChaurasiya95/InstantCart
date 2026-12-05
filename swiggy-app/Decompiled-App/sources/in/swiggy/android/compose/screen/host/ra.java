package in.swiggy.android.compose.screen.host;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ra implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35518a;
    public final /* synthetic */ ExecutorService b;

    public /* synthetic */ ra(ExecutorService executorService, int i2) {
        this.f35518a = i2;
        this.b = executorService;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
        switch (this.f35518a) {
            case 0:
                d0Var.getClass();
                return new lb(this.b, 0);
            default:
                d0Var.getClass();
                return new lb(this.b, 1);
        }
    }
}
