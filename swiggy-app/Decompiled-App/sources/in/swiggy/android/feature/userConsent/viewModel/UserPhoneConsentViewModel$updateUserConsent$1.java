package in.swiggy.android.feature.userConsent.viewModel;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.userConsent.viewModel.UserPhoneConsentViewModel$updateUserConsent$1", f = "UserPhoneConsentViewModel.kt", l = {168}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UserPhoneConsentViewModel$updateUserConsent$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50559a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50560c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPhoneConsentViewModel$updateUserConsent$1(c cVar, boolean z, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f50560c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new UserPhoneConsentViewModel$updateUserConsent$1(this.b, this.f50560c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserPhoneConsentViewModel$updateUserConsent$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50559a;
        if (i2 == 0) {
            l.b(obj);
            c cVar = this.b;
            in.swiggy.android.tejas.feature.userConsent.repository.a aVar = cVar.f50563d;
            boolean z = this.f50560c;
            g gVarE = aVar.e(z);
            b bVar = new b(cVar, z);
            this.f50559a = 1;
            if (gVarE.collect(bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
