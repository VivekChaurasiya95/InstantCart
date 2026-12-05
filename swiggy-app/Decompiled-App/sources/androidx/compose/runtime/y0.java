package androidx.compose.runtime;

import com.newrelic.agent.android.util.Constants;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6836a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ y0(int i2, Function1 function1) {
        this.f6836a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j2;
        switch (this.f6836a) {
            case 0:
                return this.b.invoke(Long.valueOf(((Number) obj).longValue() / Constants.Network.MAX_PAYLOAD_SIZE));
            default:
                androidx.compose.runtime.snapshots.j jVar = (androidx.compose.runtime.snapshots.j) obj;
                synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                    j2 = androidx.compose.runtime.snapshots.m.f6751e;
                    androidx.compose.runtime.snapshots.m.f6751e = 1 + j2;
                }
                return new androidx.compose.runtime.snapshots.e(j2, jVar, this.b);
        }
    }
}
