package io.ktor.client.plugins;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2$result$channel$1", f = "DefaultTransform.kt", l = {PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/w;", "", "<anonymous>", "(Lio/ktor/utils/io/w;)V"}, k = 3, mv = {2, 3, 0})
final class DefaultTransformKt$defaultTransformers$2$result$channel$1 extends SuspendLambda implements Function2<io.ktor.utils.io.w, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85902a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f85903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.call.e f85904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$defaultTransformers$2$result$channel$1(Object obj, io.ktor.client.call.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f85903c = obj;
        this.f85904d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DefaultTransformKt$defaultTransformers$2$result$channel$1 defaultTransformKt$defaultTransformers$2$result$channel$1 = new DefaultTransformKt$defaultTransformers$2$result$channel$1(this.f85903c, this.f85904d, dVar);
        defaultTransformKt$defaultTransformers$2$result$channel$1.b = obj;
        return defaultTransformKt$defaultTransformers$2$result$channel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultTransformKt$defaultTransformers$2$result$channel$1) create((io.ktor.utils.io.w) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.utils.io.w wVar = (io.ktor.utils.io.w) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85902a;
        io.ktor.client.call.e eVar = this.f85904d;
        Object obj2 = this.f85903c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                io.ktor.utils.io.o oVar = wVar.f86425a;
                this.b = null;
                this.f85902a = 1;
                if (io.ktor.utils.io.j.b((io.ktor.utils.io.m) obj2, oVar, Long.MAX_VALUE, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            io.ktor.utils.io.m mVar = (io.ktor.utils.io.m) obj2;
            mVar.getClass();
            Throwable thC = mVar.c();
            if (thC == null) {
                return Unit.f87273a;
            }
            throw thC;
        } catch (CancellationException e2) {
            kotlinx.coroutines.n.h(eVar, e2);
            throw e2;
        } catch (Throwable th) {
            kotlinx.coroutines.n.h(eVar, kotlinx.coroutines.f.a("Receive failed", th));
            throw th;
        }
    }
}
