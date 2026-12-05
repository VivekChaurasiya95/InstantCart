package in.swiggy.android.view.snowfall;

import in.swiggy.android.commons.utils.b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.view.snowfall.SnowfallHandler$handleSnowFall$1", f = "SnowfallHandler.kt", l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SnowfallHandler$handleSnowFall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68303a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f68304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f68305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowfallHandler$handleSnowFall$1(b0 b0Var, d dVar, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = str;
        this.f68304c = dVar;
        this.f68305d = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SnowfallHandler$handleSnowFall$1(this.f68305d, this.f68304c, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnowfallHandler$handleSnowFall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68303a;
        if (i2 == 0) {
            l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1 snowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1(this.f68305d, this.f68304c, this.b, null);
            this.f68303a = 1;
            if (n.D(coroutineContextI, snowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
