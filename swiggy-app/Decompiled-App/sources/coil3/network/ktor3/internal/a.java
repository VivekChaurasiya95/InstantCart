package coil3.network.ktor3.internal;

import coil3.network.l;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.a f13755a;

    public /* synthetic */ a(io.ktor.client.a aVar) {
        this.f13755a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object a(io.ktor.client.a aVar, l lVar, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        KtorNetworkClient$executeRequest$1 ktorNetworkClient$executeRequest$1;
        Function2 function3;
        if (continuationImpl instanceof KtorNetworkClient$executeRequest$1) {
            ktorNetworkClient$executeRequest$1 = (KtorNetworkClient$executeRequest$1) continuationImpl;
            int i2 = ktorNetworkClient$executeRequest$1.f13740d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ktorNetworkClient$executeRequest$1.f13740d = i2 - Integer.MIN_VALUE;
            } else {
                ktorNetworkClient$executeRequest$1 = new KtorNetworkClient$executeRequest$1(continuationImpl);
            }
        } else {
            ktorNetworkClient$executeRequest$1 = new KtorNetworkClient$executeRequest$1(continuationImpl);
        }
        Object objA = ktorNetworkClient$executeRequest$1.f13739c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ktorNetworkClient$executeRequest$1.f13740d;
        if (i3 == 0) {
            kotlin.l.b(objA);
            ktorNetworkClient$executeRequest$1.f13738a = (SuspendLambda) function2;
            ktorNetworkClient$executeRequest$1.b = aVar;
            ktorNetworkClient$executeRequest$1.f13740d = 1;
            objA = d.a(lVar, ktorNetworkClient$executeRequest$1);
            function3 = function2;
            if (objA != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(objA);
                return objA;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        aVar = ktorNetworkClient$executeRequest$1.b;
        Function2 function4 = (Function2) ktorNetworkClient$executeRequest$1.f13738a;
        kotlin.l.b(objA);
        function3 = function4;
        io.ktor.client.statement.e eVar = new io.ktor.client.statement.e((io.ktor.client.request.c) objA, aVar);
        KtorNetworkClient$executeRequest$2 ktorNetworkClient$executeRequest$2 = new KtorNetworkClient$executeRequest$2(function3, null);
        ktorNetworkClient$executeRequest$1.f13738a = null;
        ktorNetworkClient$executeRequest$1.b = null;
        ktorNetworkClient$executeRequest$1.f13740d = 2;
        Object objB = eVar.b(ktorNetworkClient$executeRequest$2, ktorNetworkClient$executeRequest$1);
        return objB == obj ? obj : objB;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f13755a == ((a) obj).f13755a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13755a.hashCode();
    }

    public final String toString() {
        return "KtorNetworkClient(httpClient=" + this.f13755a + ")";
    }
}
