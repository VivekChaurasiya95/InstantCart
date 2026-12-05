package arrow.typeclasses;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "arrow.typeclasses.MonadFx$monad$wrapReturn$1", f = "Monad.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"A", "F", "Larrow/typeclasses/c;", "Larrow/a;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class MonadFx$monad$wrapReturn$1 extends RestrictedSuspendLambda implements Function2<c, kotlin.coroutines.d<? super arrow.a>, Object> {
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f12920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f12922e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonadFx$monad$wrapReturn$1(Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f12922e = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        dVar.getClass();
        MonadFx$monad$wrapReturn$1 monadFx$monad$wrapReturn$1 = new MonadFx$monad$wrapReturn$1(this.f12922e, dVar);
        monadFx$monad$wrapReturn$1.b = (c) obj;
        return monadFx$monad$wrapReturn$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MonadFx$monad$wrapReturn$1) create(obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        c cVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12921d;
        if (i2 == 0) {
            l.b(obj);
            c cVar2 = this.b;
            this.f12920c = cVar2;
            this.f12921d = 1;
            Object objInvoke = this.f12922e.invoke(cVar2, this);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objInvoke;
            cVar = cVar2;
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = this.f12920c;
            l.b(obj);
        }
        cVar.getClass();
        return new arrow.core.b(obj);
    }
}
