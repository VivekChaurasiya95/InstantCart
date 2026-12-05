package io.ktor.client.plugins;

import com.newrelic.agent.android.util.Constants;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", l = {64}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "", "Lio/ktor/client/request/c;", Constants.SessionReplay.OFFLINE_KEY_BODY, "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Ljava/lang/Object;)V"}, k = 3, mv = {2, 3, 0})
final class DefaultTransformKt$defaultTransformers$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85894a;
    public /* synthetic */ io.ktor.util.pipeline.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f85895c;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DefaultTransformKt$defaultTransformers$1 defaultTransformKt$defaultTransformers$1 = new DefaultTransformKt$defaultTransformers$1(3, (kotlin.coroutines.d) obj3);
        defaultTransformKt$defaultTransformers$1.b = (io.ktor.util.pipeline.d) obj;
        defaultTransformKt$defaultTransformers$1.f85895c = obj2;
        return defaultTransformKt$defaultTransformers$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.http.content.c eVar;
        io.ktor.util.pipeline.d dVar = this.b;
        Object obj2 = this.f85895c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85894a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Object obj3 = dVar.f86292a;
            if (((io.ktor.client.request.c) obj3).f86049c.z("Accept") == null) {
                ((io.ktor.client.request.c) obj3).f86049c.k("Accept", "*/*");
            }
            io.ktor.client.request.c cVar = (io.ktor.client.request.c) obj3;
            io.ktor.http.e eVarT = in.swiggy.android.listingkit.e.t(cVar);
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if (eVarT == null) {
                    eVarT = io.ktor.http.d.f86189a;
                }
                eVar = new io.ktor.http.content.d(str, eVarT);
            } else if (obj2 instanceof byte[]) {
                eVar = new d(eVarT, obj2);
            } else if (obj2 instanceof io.ktor.utils.io.m) {
                eVar = new e(dVar, eVarT, obj2);
            } else if (obj2 instanceof io.ktor.http.content.c) {
                eVar = (io.ktor.http.content.c) obj2;
            } else {
                cVar.getClass();
                obj2.getClass();
                eVar = obj2 instanceof InputStream ? new e(cVar, eVarT, obj2) : null;
            }
            if ((eVar != null ? eVar.b() : null) != null) {
                io.ktor.http.n nVar = cVar.f86049c;
                nVar.getClass();
                ((Map) nVar.b).remove(Constants.Network.CONTENT_TYPE_HEADER);
                f.f86008a.e("Transformed with default transformers request body for " + cVar.f86048a + " from " + kotlin.jvm.internal.q.a(obj2.getClass()));
                this.b = null;
                this.f85895c = null;
                this.f85894a = 1;
                if (dVar.d(eVar, this) == coroutineSingletons) {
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
