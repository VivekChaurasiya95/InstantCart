package in.swiggy.android.dataencryption.userdetails;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dataencryption.userdetails.UserDetailsUseCase$updatePhoneNumber$1", f = "UserDetailsUseCase.kt", l = {127}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UserDetailsUseCase$updatePhoneNumber$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41388a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f41389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDetailsUseCase$updatePhoneNumber$1(d dVar, g gVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f41389c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UserDetailsUseCase$updatePhoneNumber$1(this.b, this.f41389c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserDetailsUseCase$updatePhoneNumber$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41388a;
        if (i2 == 0) {
            l.b(obj);
            d dVar = this.b;
            if (dVar != null) {
                g gVar = this.f41389c;
                androidx.datastore.core.f fVarA = g.a(gVar, (Context) gVar.f41404e.getF87262a());
                UserDetailsUseCase$updatePhoneNumber$1$1$1 userDetailsUseCase$updatePhoneNumber$1$1$1 = new UserDetailsUseCase$updatePhoneNumber$1$1$1(dVar, null);
                this.f41388a = 1;
                if (fVarA.a(userDetailsUseCase$updatePhoneNumber$1$1$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
