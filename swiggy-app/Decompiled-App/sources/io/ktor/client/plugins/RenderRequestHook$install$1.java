package io.ktor.client.plugins;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.RenderRequestHook$install$1", f = "HttpPlainText.kt", l = {159, 160}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "", "Lio/ktor/client/request/c;", FirebaseAnalytics.Param.CONTENT, "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Ljava/lang/Object;)V"}, k = 3, mv = {2, 3, 0})
final class RenderRequestHook$install$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85961a;
    public /* synthetic */ io.ktor.util.pipeline.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f85962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f85963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderRequestHook$install$1(kotlin.jvm.functions.c cVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85963d = cVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RenderRequestHook$install$1 renderRequestHook$install$1 = new RenderRequestHook$install$1(this.f85963d, (kotlin.coroutines.d) obj3);
        renderRequestHook$install$1.b = (io.ktor.util.pipeline.d) obj;
        renderRequestHook$install$1.f85962c = obj2;
        return renderRequestHook$install$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r0.d(r8, r7) == r2) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        io.ktor.util.pipeline.d dVar = this.b;
        Object obj2 = this.f85962c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85961a;
        if (i2 != 0) {
            if (i2 == 1) {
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
        Object obj3 = dVar.f86292a;
        this.b = dVar;
        this.f85962c = null;
        this.f85961a = 1;
        obj = this.f85963d.invoke(obj3, obj2, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        io.ktor.http.content.c cVar = (io.ktor.http.content.c) obj;
        if (cVar != null) {
            this.b = null;
            this.f85962c = null;
            this.f85961a = 2;
        }
        return Unit.f87273a;
    }
}
