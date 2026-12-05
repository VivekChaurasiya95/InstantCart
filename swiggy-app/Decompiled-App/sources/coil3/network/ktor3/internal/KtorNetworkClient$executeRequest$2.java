package coil3.network.ktor3.internal;

import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.ktor3.internal.KtorNetworkClient$executeRequest$2", f = "utils.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888, InputImage.IMAGE_FORMAT_YUV_420_888}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"T", "Lio/ktor/client/call/e;", "response", "<anonymous>"}, k = 3, mv = {2, 2, 0})
final class KtorNetworkClient$executeRequest$2 extends SuspendLambda implements Function2<io.ktor.client.call.e, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function2 f13741a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f13743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtorNetworkClient$executeRequest$2(Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f13743d = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        KtorNetworkClient$executeRequest$2 ktorNetworkClient$executeRequest$2 = new KtorNetworkClient$executeRequest$2(this.f13743d, dVar);
        ktorNetworkClient$executeRequest$2.f13742c = obj;
        return ktorNetworkClient$executeRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KtorNetworkClient$executeRequest$2) create((io.ktor.client.call.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function2 function2;
        io.ktor.client.call.e eVar = (io.ktor.client.call.e) this.f13742c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f13742c = null;
            Function2 function3 = this.f13743d;
            this.f13741a = function3;
            this.b = 1;
            Object objB = d.b(eVar, this);
            if (objB != coroutineSingletons) {
                function2 = function3;
                obj = objB;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function2 = this.f13741a;
        l.b(obj);
        this.f13742c = null;
        this.f13741a = null;
        this.b = 2;
        Object objInvoke = function2.invoke(obj, this);
        return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
    }
}
