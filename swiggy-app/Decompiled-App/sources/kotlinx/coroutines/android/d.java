package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.y;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends z implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f87712a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f87713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f87714d;

    public d(Handler handler, String str, boolean z) {
        this.f87712a = handler;
        this.b = str;
        this.f87713c = z;
        this.f87714d = z ? this : new d(handler, str, true);
    }

    @Override // kotlinx.coroutines.k0
    public final q0 G(long j2, final Runnable runnable, CoroutineContext coroutineContext) {
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.f87712a.postDelayed(runnable, j2)) {
            return new q0() { // from class: kotlinx.coroutines.android.c
                @Override // kotlinx.coroutines.q0
                public final void dispose() {
                    this.f87711a.f87712a.removeCallbacks(runnable);
                }
            };
        }
        U(coroutineContext, runnable);
        return r1.f88184a;
    }

    @Override // kotlinx.coroutines.k0
    public final void P(long j2, m mVar) {
        androidx.activity.d dVar = new androidx.activity.d(20, mVar, this);
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.f87712a.postDelayed(dVar, j2)) {
            mVar.v(new y(15, this, dVar));
        } else {
            U(mVar.f88160e, dVar);
        }
    }

    public final void U(CoroutineContext coroutineContext, Runnable runnable) {
        n.g(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.scheduling.d.f88225a.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f87712a.post(runnable)) {
            return;
        }
        U(coroutineContext, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f87712a == this.f87712a && dVar.f87713c == this.f87713c;
    }

    public final int hashCode() {
        return (this.f87713c ? 1231 : 1237) ^ System.identityHashCode(this.f87712a);
    }

    @Override // kotlinx.coroutines.z
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return (this.f87713c && Intrinsics.e(Looper.myLooper(), this.f87712a.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        f.a(i2);
        return str != null ? new kotlinx.coroutines.internal.n(this, str) : this;
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        d dVar;
        String str;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        d dVar2 = kotlinx.coroutines.internal.m.f88127a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f87714d;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.b;
        if (string == null) {
            string = this.f87712a.toString();
        }
        return this.f87713c ? l.o(string, ".immediate") : string;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
