package in.swiggy.android.widget.searchsuggestion.loading.compose.factory;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.thirdparty.moengage.a f78244a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public b(in.swiggy.android.analytics.thirdparty.moengage.a aVar) {
        this.f78244a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Throwable th = (Throwable) obj;
        th.getClass();
        if (this.b.compareAndSet(false, true)) {
            this.f78244a.invoke(th);
        }
        return Unit.f87273a;
    }
}
