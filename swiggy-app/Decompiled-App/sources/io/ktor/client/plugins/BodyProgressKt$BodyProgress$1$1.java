package io.ktor.client.plugins;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.BodyProgressKt$BodyProgress$1$1", f = "BodyProgress.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/request/c;", "request", "Lio/ktor/http/content/c;", FirebaseAnalytics.Param.CONTENT, "<anonymous>", "(Lio/ktor/client/request/c;Lio/ktor/http/content/c;)Lio/ktor/http/content/c;"}, k = 3, mv = {2, 3, 0})
final class BodyProgressKt$BodyProgress$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.c f85887a;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BodyProgressKt$BodyProgress$1$1 bodyProgressKt$BodyProgress$1$1 = new BodyProgressKt$BodyProgress$1$1(3, (kotlin.coroutines.d) obj3);
        bodyProgressKt$BodyProgress$1$1.f85887a = (io.ktor.client.request.c) obj;
        bodyProgressKt$BodyProgress$1$1.invokeSuspend(Unit.f87273a);
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.client.request.c cVar = this.f85887a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (cVar.f86052f.d(b.f85993a) == null) {
            return null;
        }
        defpackage.e.c();
        return null;
    }
}
