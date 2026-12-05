package io.ktor.client.engine;

import androidx.compose.ui.input.pointer.b0;
import com.google.android.gms.ads.internal.client.r;
import java.io.Closeable;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends d0, Closeable {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Object u2(a aVar, r rVar, ContinuationImpl continuationImpl) throws Throwable {
        HttpClientEngine$executeWithinCallContext$1 httpClientEngine$executeWithinCallContext$1;
        if (continuationImpl instanceof HttpClientEngine$executeWithinCallContext$1) {
            httpClientEngine$executeWithinCallContext$1 = (HttpClientEngine$executeWithinCallContext$1) continuationImpl;
            int i2 = httpClientEngine$executeWithinCallContext$1.f85830d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpClientEngine$executeWithinCallContext$1.f85830d = i2 - Integer.MIN_VALUE;
            } else {
                httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(aVar, continuationImpl);
            }
        } else {
            httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(aVar, continuationImpl);
        }
        Object objPlus = httpClientEngine$executeWithinCallContext$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpClientEngine$executeWithinCallContext$1.f85830d;
        if (i3 == 0) {
            l.b(objPlus);
            g1 g1Var = (g1) rVar.f20126f;
            httpClientEngine$executeWithinCallContext$1.f85828a = rVar;
            httpClientEngine$executeWithinCallContext$1.f85830d = 1;
            c0 c0Var = g.f85843a;
            h1 h1Var = new h1(g1Var);
            objPlus = aVar.getCoroutineContext().plus(h1Var).plus(g.f85843a);
            g1 g1Var2 = (g1) httpClientEngine$executeWithinCallContext$1.getContext().get(a0.b);
            if (g1Var2 != null) {
                h1Var.E(new b0(g1Var2.Q(new b0(h1Var, 11), true, true), 10));
            }
            if (objPlus != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(objPlus);
                return objPlus;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        rVar = httpClientEngine$executeWithinCallContext$1.f85828a;
        l.b(objPlus);
        CoroutineContext coroutineContext = (CoroutineContext) objPlus;
        j0 j0VarE = n.e(aVar, coroutineContext.plus(new h(coroutineContext)), null, new HttpClientEngine$executeWithinCallContext$2(aVar, rVar, null), 2);
        httpClientEngine$executeWithinCallContext$1.f85828a = null;
        httpClientEngine$executeWithinCallContext$1.f85830d = 2;
        Object objW = j0VarE.w(httpClientEngine$executeWithinCallContext$1);
        return objW == obj ? obj : objW;
    }

    default Set S1() {
        return EmptySet.f87282a;
    }

    default void u3(io.ktor.client.a aVar) {
        aVar.f85795f.f(io.ktor.client.request.e.o, new HttpClientEngine$install$1(aVar, this, null));
    }
}
