package io.ktor.http.cio;

import io.ktor.utils.io.i;
import io.ktor.utils.io.o;
import io.ktor.utils.io.t;
import io.ktor.utils.io.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1", f = "Multipart.kt", l = {229, 230}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/w;", "", "<anonymous>", "(Lio/ktor/utils/io/w;)V"}, k = 3, mv = {2, 3, 0})
final class MultipartKt$parseMultipart$1$preambleData$1 extends SuspendLambda implements Function2<w, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86151a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.io.bytestring.a f86152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f86153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1$preambleData$1(kotlinx.io.bytestring.a aVar, t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f86152c = aVar;
        this.f86153d = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MultipartKt$parseMultipart$1$preambleData$1 multipartKt$parseMultipart$1$preambleData$1 = new MultipartKt$parseMultipart$1$preambleData$1(this.f86152c, this.f86153d, dVar);
        multipartKt$parseMultipart$1$preambleData$1.b = obj;
        return multipartKt$parseMultipart$1$preambleData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultipartKt$parseMultipart$1$preambleData$1) create((w) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (r13.d(r12) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        w wVar = (w) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f86151a;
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
        o oVar = wVar.f86425a;
        this.b = wVar;
        this.f86151a = 1;
        kotlinx.io.bytestring.a aVar = h.f86172a;
        if (new i(this.f86153d, this.f86152c, oVar, 8193L).d(true, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
        o oVar2 = wVar.f86425a;
        this.b = null;
        this.f86151a = 2;
    }
}
