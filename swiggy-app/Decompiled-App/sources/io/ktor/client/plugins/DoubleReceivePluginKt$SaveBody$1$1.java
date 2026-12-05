package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DoubleReceivePluginKt$SaveBody$1$1", f = "SaveBody.kt", l = {45, 52}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/util/pipeline/d;", "Lio/ktor/client/call/e;", "", "response", "<anonymous>", "(Lio/ktor/util/pipeline/d;Lio/ktor/client/call/e;)V"}, k = 3, mv = {2, 3, 0})
final class DoubleReceivePluginKt$SaveBody$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.util.e f85907a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.util.pipeline.d f85908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.call.e f85909d;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DoubleReceivePluginKt$SaveBody$1$1 doubleReceivePluginKt$SaveBody$1$1 = new DoubleReceivePluginKt$SaveBody$1$1(3, (kotlin.coroutines.d) obj3);
        doubleReceivePluginKt$SaveBody$1$1.f85908c = (io.ktor.util.pipeline.d) obj;
        doubleReceivePluginKt$SaveBody$1$1.f85909d = (io.ktor.client.call.e) obj2;
        return doubleReceivePluginKt$SaveBody$1$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00df, code lost:
    
        if (r1.d(r12, r11) == r3) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object failure;
        io.ktor.util.e eVar;
        Object failure2;
        io.ktor.util.pipeline.d dVar = this.f85908c;
        io.ktor.client.call.e eVar2 = this.f85909d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        eVar = this.f85907a;
                        kotlin.l.b(obj);
                    } else {
                        if (i2 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                    return Unit.f87273a;
                }
                kotlin.l.b(obj);
                io.ktor.client.call.a aVarJ2 = eVar2.J2();
                io.ktor.util.e attributes = aVarJ2.getAttributes();
                io.ktor.util.a aVar = i.f86019a;
                attributes.getClass();
                aVar.getClass();
                if (attributes.c().containsKey(aVar)) {
                    org.slf4j.b bVarA = i.a();
                    bVarA.getClass();
                    if (bVarA.isTraceEnabled()) {
                        bVarA.e("Skipping body saving for " + aVarJ2.c().getUrl());
                    }
                    return Unit.f87273a;
                }
                org.slf4j.b bVarA2 = i.a();
                bVarA2.getClass();
                if (bVarA2.isTraceEnabled()) {
                    bVarA2.e("Saving body for " + aVarJ2.c().getUrl());
                }
                this.f85908c = dVar;
                this.f85909d = eVar2;
                this.f85907a = attributes;
                this.b = 1;
                obj = io.ktor.client.call.b.a(aVarJ2, this);
                if (obj != coroutineSingletons) {
                    eVar = attributes;
                }
                return coroutineSingletons;
                kotlin.k kVar = Result.b;
                io.ktor.utils.io.n.a(eVar2.a());
                failure2 = Unit.f87273a;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure2 = new Result.Failure(th);
            }
            io.ktor.client.call.e eVarD = ((io.ktor.client.call.a) obj).d();
            Throwable thA = Result.a(failure2);
            if (thA != null) {
                i.a().d("Failed to cancel response body", thA);
            }
            eVar.e(i.b, Unit.f87273a);
            this.f85908c = null;
            this.f85909d = null;
            this.f85907a = null;
            this.b = 2;
        } catch (Throwable th2) {
            try {
                kotlin.k kVar3 = Result.b;
                io.ktor.utils.io.n.a(eVar2.a());
                failure = Unit.f87273a;
            } catch (Throwable th3) {
                kotlin.k kVar4 = Result.b;
                failure = new Result.Failure(th3);
            }
            Throwable thA2 = Result.a(failure);
            if (thA2 == null) {
                throw th2;
            }
            i.a().d("Failed to cancel response body", thA2);
            throw th2;
        }
    }
}
