package io.ktor.client.plugins.api;

import io.ktor.client.plugins.d0;
import io.ktor.client.plugins.h0;
import io.ktor.client.plugins.n;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements a {
    public static final g b = new g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f85990c = new g(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f85991d = new g(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85992a;

    public /* synthetic */ g(int i2) {
        this.f85992a = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.a
    public final void a(io.ktor.client.a aVar, SuspendLambda suspendLambda) {
        switch (this.f85992a) {
            case 0:
                kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) suspendLambda;
                aVar.getClass();
                h0 h0Var = d0.b;
                io.ktor.util.a aVar2 = n.f86029a;
                io.ktor.util.e eVar = (io.ktor.util.e) aVar.f85797h.d(n.f86029a);
                Object objD = eVar != null ? eVar.d(d0.f86002c) : null;
                if (objD != null) {
                    ((d0) objD).f86003a.add(new Send$install$1(cVar, aVar, null));
                    return;
                }
                StringBuilder sb = new StringBuilder("Plugin ");
                sb.append(h0Var);
                io.ktor.util.a aVar3 = d0.f86002c;
                sb.append(" is not installed. Consider using `install(");
                sb.append(aVar3);
                sb.append(")` in client config first.");
                throw new IllegalStateException(sb.toString());
            case 1:
                aVar.getClass();
                aVar.f85793d.f(io.ktor.client.request.e.f86054g, new SetupRequest$install$1((Function2) suspendLambda, null));
                return;
            default:
                aVar.getClass();
                aVar.f85794e.f(io.ktor.client.statement.b.f86093l, new TransformResponseBodyHook$install$1(null, (kotlin.jvm.functions.e) suspendLambda));
                return;
        }
    }
}
