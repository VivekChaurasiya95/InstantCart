package io.ktor.client.plugins;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1", f = "DefaultTransformersJvm.kt", l = {33}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "Lio/ktor/client/statement/c;", "Lio/ktor/client/call/a;", "<destruct>", "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Lio/ktor/client/statement/c;)V"}, k = 3, mv = {2, 3, 0})
final class DefaultTransformersJvmKt$platformResponseDefaultTransformers$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85905a;
    public /* synthetic */ io.ktor.util.pipeline.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.statement.c f85906c;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DefaultTransformersJvmKt$platformResponseDefaultTransformers$1 defaultTransformersJvmKt$platformResponseDefaultTransformers$1 = new DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(3, (kotlin.coroutines.d) obj3);
        defaultTransformersJvmKt$platformResponseDefaultTransformers$1.b = (io.ktor.util.pipeline.d) obj;
        defaultTransformersJvmKt$platformResponseDefaultTransformers$1.f85906c = (io.ktor.client.statement.c) obj2;
        return defaultTransformersJvmKt$platformResponseDefaultTransformers$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.util.pipeline.d dVar = this.b;
        io.ktor.client.statement.c cVar = this.f85906c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85905a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            io.ktor.util.reflect.a aVar = cVar.f86097a;
            Object obj2 = cVar.b;
            if (!(obj2 instanceof io.ktor.utils.io.m)) {
                return Unit.f87273a;
            }
            if (aVar.f86303a.equals(kotlin.jvm.internal.q.a(InputStream.class))) {
                io.ktor.client.statement.c cVar2 = new io.ktor.client.statement.c(aVar, new g(new io.ktor.utils.io.jvm.javaio.a((io.ktor.utils.io.m) obj2), 0));
                this.b = null;
                this.f85906c = null;
                this.f85905a = 1;
                if (dVar.d(cVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
