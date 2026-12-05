package in.swiggy.android.dataencryption.userdetails;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dataencryption.userdetails.UserDetailsUseCase$updatePhoneNumber$1$1$1", f = "UserDetailsUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lin/swiggy/android/dataencryption/userdetails/d;", "it", "<anonymous>", "(Lin/swiggy/android/dataencryption/userdetails/d;)Lin/swiggy/android/dataencryption/userdetails/d;"}, k = 3, mv = {2, 2, 0})
final class UserDetailsUseCase$updatePhoneNumber$1$1$1 extends SuspendLambda implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f41390a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDetailsUseCase$updatePhoneNumber$1$1$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f41390a = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UserDetailsUseCase$updatePhoneNumber$1$1$1(this.f41390a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserDetailsUseCase$updatePhoneNumber$1$1$1) create((d) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return this.f41390a;
    }
}
