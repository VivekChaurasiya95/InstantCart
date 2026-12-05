package io.ktor.client;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.HttpClient$2", f = "HttpClient.kt", l = {1372, 1374}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "", "Lio/ktor/client/request/c;", "call", "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Ljava/lang/Object;)V"}, k = 3, mv = {2, 3, 0})
final class HttpClient$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85783a;
    public /* synthetic */ io.ktor.util.pipeline.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f85784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f85785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClient$2(a aVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85785d = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpClient$2 httpClient$2 = new HttpClient$2(this.f85785d, (kotlin.coroutines.d) obj3);
        httpClient$2.b = (io.ktor.util.pipeline.d) obj;
        httpClient$2.f85784c = obj2;
        return httpClient$2.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (r0.d(r1, r8) == r2) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        io.ktor.util.pipeline.d dVar = this.b;
        Object obj2 = this.f85784c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85783a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        if (!(obj2 instanceof io.ktor.client.call.a)) {
            StringBuilder sb = new StringBuilder("Error: HttpClientCall expected, but found ");
            sb.append(obj2);
            f fVarA = q.a(obj2.getClass());
            sb.append('(');
            sb.append(fVarA);
            sb.append(").");
            throw new IllegalStateException(sb.toString().toString());
        }
        io.ktor.client.statement.b bVar = this.f85785d.f85796g;
        Unit unit = Unit.f87273a;
        io.ktor.client.call.e eVarD = ((io.ktor.client.call.a) obj2).d();
        this.b = dVar;
        this.f85784c = obj2;
        this.f85783a = 1;
        obj = bVar.a(unit, eVarD, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        io.ktor.client.call.e eVar = (io.ktor.client.call.e) obj;
        io.ktor.client.call.a aVar = (io.ktor.client.call.a) obj2;
        aVar.getClass();
        eVar.getClass();
        aVar.f85816c = eVar;
        this.b = null;
        this.f85784c = null;
        this.f85783a = 2;
    }
}
