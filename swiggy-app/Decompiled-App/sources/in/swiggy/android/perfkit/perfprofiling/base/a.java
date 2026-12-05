package in.swiggy.android.perfkit.perfprofiling.base;

import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f61962a;
    public volatile PerformanceLevel b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f61963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f61964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f61965e;

    public a(j jVar) {
        this.f61962a = jVar;
        PerformanceLevel performanceLevel = PerformanceLevel.UNKNOWN;
        this.b = performanceLevel;
        this.f61963c = i.a(performanceLevel);
        this.f61964d = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 12));
    }

    public abstract float a();

    public final in.swiggy.android.perfkit.perfprofiling.utils.a b() {
        return (in.swiggy.android.perfkit.perfprofiling.utils.a) this.f61964d.getF87262a();
    }

    public abstract int c();

    public abstract b d();
}
