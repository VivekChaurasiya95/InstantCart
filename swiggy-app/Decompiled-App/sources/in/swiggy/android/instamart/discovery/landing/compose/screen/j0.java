package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.appcompat.widget.h3;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53768a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j0(Object obj, int i2) {
        this.f53768a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f53768a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.b(((Number) ((Function0) obj2).invoke()).floatValue());
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                w0Var2.b(0.5f);
                w0Var2.G(((androidx.compose.ui.unit.d) obj2).v0(100.0f));
                return Unit.f87273a;
            case 2:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                atomicBoolean.set(true);
                return new in.swiggy.android.compose.instamart.error.h(atomicBoolean, 1);
            case 3:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new androidx.activity.compose.e((z) obj2, 16);
            case 4:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new androidx.activity.compose.e(((e1) obj2).f53669d, 14);
            case 5:
                ExecutorService executorService = (ExecutorService) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                executorService.getClass();
                return new s1(executorService, 0);
            default:
                String str = (String) obj;
                str.getClass();
                ((h3) obj2).f713f = str;
                return Unit.f87273a;
        }
    }
}
