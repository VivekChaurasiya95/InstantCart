package in.swiggy.android.dataencryption.userdetails;

import android.content.Context;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dataencryption.userdetails.UserDetailsUseCase$updateUserDetails$1", f = "UserDetailsUseCase.kt", l = {146}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UserDetailsUseCase$updateUserDetails$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41391a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f41392c;

    /* JADX INFO: renamed from: in.swiggy.android.dataencryption.userdetails.UserDetailsUseCase$updateUserDetails$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dataencryption.userdetails.UserDetailsUseCase$updateUserDetails$1$1", f = "UserDetailsUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lin/swiggy/android/dataencryption/userdetails/d;", "it", "<anonymous>", "(Lin/swiggy/android/dataencryption/userdetails/d;)Lin/swiggy/android/dataencryption/userdetails/d;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m0 f41393a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(m0 m0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f41393a = m0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f41393a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            m0 m0Var = this.f41393a;
            return new d(m0Var != null ? m0Var.mName : null, m0Var != null ? m0Var.mPhoneNumber : null, m0Var != null ? m0Var.mEmail : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDetailsUseCase$updateUserDetails$1(g gVar, m0 m0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f41392c = m0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UserDetailsUseCase$updateUserDetails$1(this.b, this.f41392c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserDetailsUseCase$updateUserDetails$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41391a;
        if (i2 == 0) {
            l.b(obj);
            g gVar = this.b;
            androidx.datastore.core.f fVarA = g.a(gVar, (Context) gVar.f41404e.getF87262a());
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f41392c, null);
            this.f41391a = 1;
            if (fVarA.a(anonymousClass1, this) == coroutineSingletons) {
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
