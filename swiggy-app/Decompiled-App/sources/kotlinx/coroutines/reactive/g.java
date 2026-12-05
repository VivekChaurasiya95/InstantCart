package kotlinx.coroutines.reactive;

import java.util.Arrays;
import java.util.ServiceConfigurationError;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.sequences.q;
import kotlin.sequences.s;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a[] f88202a;

    static {
        try {
            f88202a = (a[]) s.o(q.b(Arrays.asList(new a[0]).iterator())).toArray(new a[0]);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final f a(io.reactivex.d dVar) {
        return new f(dVar, EmptyCoroutineContext.f87364a, -2, BufferOverflow.SUSPEND);
    }
}
