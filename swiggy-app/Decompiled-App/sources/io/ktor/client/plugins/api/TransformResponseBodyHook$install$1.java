package io.ktor.client.plugins.api;

import androidx.core.view.d2;
import io.ktor.utils.io.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", l = {113, 120}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "Lio/ktor/client/statement/c;", "Lio/ktor/client/call/a;", "it", "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Lio/ktor/client/statement/c;)V"}, k = 3, mv = {2, 3, 0})
final class TransformResponseBodyHook$install$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.util.reflect.a f85976a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.util.pipeline.d f85977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.e f85978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformResponseBodyHook$install$1(kotlin.coroutines.d dVar, kotlin.jvm.functions.e eVar) {
        super(3, dVar);
        this.f85978d = eVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1 = new TransformResponseBodyHook$install$1((kotlin.coroutines.d) obj3, this.f85978d);
        transformResponseBodyHook$install$1.f85977c = (io.ktor.util.pipeline.d) obj;
        return transformResponseBodyHook$install$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r0.d(r12, r11) == r1) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1;
        io.ktor.util.reflect.a aVar;
        io.ktor.util.pipeline.d dVar = this.f85977c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                aVar = this.f85976a;
                l.b(obj);
                transformResponseBodyHook$install$1 = this;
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
        io.ktor.client.statement.c cVar = (io.ktor.client.statement.c) dVar.b();
        io.ktor.util.reflect.a aVar2 = cVar.f86097a;
        Object obj2 = cVar.b;
        if (!(obj2 instanceof m)) {
            return Unit.f87273a;
        }
        h hVar = new h();
        io.ktor.client.call.e eVarD = ((io.ktor.client.call.a) dVar.f86292a).d();
        this.f85977c = dVar;
        this.f85976a = aVar2;
        this.b = 1;
        transformResponseBodyHook$install$1 = this;
        obj = this.f85978d.c0(hVar, eVarD, obj2, aVar2, transformResponseBodyHook$install$1);
        if (obj != coroutineSingletons) {
            aVar = aVar2;
        }
        return coroutineSingletons;
        if (obj == null) {
            return Unit.f87273a;
        }
        if (!(obj instanceof io.ktor.http.content.a) && !aVar.f86303a.g(obj)) {
            d2.i("transformResponseBody returned ", obj, " but expected value of type ", aVar);
            return null;
        }
        io.ktor.client.statement.c cVar2 = new io.ktor.client.statement.c(aVar, obj);
        transformResponseBodyHook$install$1.f85977c = null;
        transformResponseBodyHook$install$1.f85976a = null;
        transformResponseBodyHook$install$1.b = 2;
    }
}
