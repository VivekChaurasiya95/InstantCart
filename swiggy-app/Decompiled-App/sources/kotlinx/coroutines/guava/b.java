package kotlinx.coroutines.guava;

import com.facebook.appevents.f;
import com.google.common.util.concurrent.j;
import com.google.common.util.concurrent.o;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f88091a;
    public final o b = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f88092c;

    public b(c cVar) {
        this.f88091a = cVar;
    }

    @Override // com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        this.b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        if (!this.b.cancel(z)) {
            return false;
        }
        this.f88091a.e(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws Throwable {
        Object obj = this.b.get();
        if (obj instanceof a) {
            throw new CancellationException().initCause(((a) obj).f88090a);
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        boolean z;
        o oVar = this.b;
        if (oVar.isCancelled()) {
            return true;
        }
        if (oVar.isDone() && !this.f88092c) {
            try {
                z = f.F(oVar) instanceof a;
            } catch (CancellationException unused) {
                z = true;
            } catch (ExecutionException unused2) {
                this.f88092c = true;
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        o oVar = this.b;
        if (oVar.isDone()) {
            try {
                Object objF = f.F(oVar);
                if (objF instanceof a) {
                    sb.append("CANCELLED, cause=[" + ((a) objF).f88090a + ']');
                } else {
                    sb.append("SUCCESS, result=[" + objF + ']');
                }
            } catch (CancellationException unused) {
                sb.append("CANCELLED");
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[" + e2.getCause() + ']');
            } catch (Throwable th) {
                sb.append("UNKNOWN, cause=[" + th.getClass() + " thrown from get()]");
            }
        } else {
            sb.append("PENDING, delegate=[" + oVar + ']');
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws Throwable {
        Object obj = this.b.get(j2, timeUnit);
        if (obj instanceof a) {
            throw new CancellationException().initCause(((a) obj).f88090a);
        }
        return obj;
    }
}
