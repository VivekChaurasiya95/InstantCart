package in.swiggy.android.tejas.feature.userConsent.repository;

import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.userConsent.api.IUserConsentResultApi;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.userConsent.repository.UserConsentRepository$updateUserConsentDetails$1", f = "UserConsentRepository.kt", l = {34, 36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/userConsent/model/e;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class UserConsentRepository$updateUserConsentDetails$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ boolean $consent;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserConsentRepository$updateUserConsentDetails$1(a aVar, boolean z, d dVar) {
        super(2, dVar);
        this.this$0 = aVar;
        this.$consent = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        UserConsentRepository$updateUserConsentDetails$1 userConsentRepository$updateUserConsentDetails$1 = new UserConsentRepository$updateUserConsentDetails$1(this.this$0, this.$consent, dVar);
        userConsentRepository$updateUserConsentDetails$1.L$0 = obj;
        return userConsentRepository$updateUserConsentDetails$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserConsentRepository$updateUserConsentDetails$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
    
        if (r0.emit(r7, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            IUserConsentResultApi iUserConsentResultApi = this.this$0.api;
            boolean z = this.$consent;
            this.L$0 = hVar;
            this.label = 1;
            obj = iUserConsentResultApi.updateUserConsent(z, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        f fVarC = r.INSTANCE.c((Response) obj, this.this$0.updateUserConsentDetailsTransformer);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
    }
}
