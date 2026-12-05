package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.camera.camera2.internal.l;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.m;
import androidx.concurrent.futures.o;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static m a(final j0 j0Var) {
        final j jVar = new j();
        jVar.f8881c = new o();
        m mVar = new m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            j0Var.E(new Function1<Throwable, Unit>() { // from class: androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt$asListenableFuture$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Throwable th = (Throwable) obj;
                    j jVar2 = jVar;
                    if (th == null) {
                        jVar2.b(j0Var.G());
                    } else if (th instanceof CancellationException) {
                        jVar2.c();
                    } else {
                        jVar2.d(th);
                    }
                    return Unit.f87273a;
                }
            });
            jVar.f8880a = "Deferred.asListenableFuture";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        return mVar;
    }
}
