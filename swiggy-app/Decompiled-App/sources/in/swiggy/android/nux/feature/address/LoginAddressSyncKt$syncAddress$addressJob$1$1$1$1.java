package in.swiggy.android.nux.feature.address;

import in.swiggy.android.tejas.feature.address.model.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.feature.address.LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1", f = "LoginAddressSync.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f60580a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f60581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f60582d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1(Ref$BooleanRef ref$BooleanRef, Function0 function0, Function1 function1, f fVar, d dVar) {
        super(2, dVar);
        this.f60580a = ref$BooleanRef;
        this.b = function0;
        this.f60581c = function1;
        this.f60582d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1(this.f60580a, this.b, this.f60581c, this.f60582d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginAddressSyncKt$syncAddress$addressJob$1$1$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Ref$BooleanRef ref$BooleanRef = this.f60580a;
        if (!ref$BooleanRef.f87424a) {
            ref$BooleanRef.f87424a = true;
            this.b.invoke();
        }
        this.f60581c.invoke(this.f60582d.getAddresses());
        return Unit.f87273a;
    }
}
