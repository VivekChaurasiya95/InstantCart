package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.presentation.dinersone.v1.VerifyPin;
import com.swiggy.presentation.dinersone.v1.VerifyPinResponse;
import in.swiggy.android.dodigitalmenu.model.response.j;
import in.swiggy.android.dodigitalmenu.model.response.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.VerifyPinResponseTransformer$execute$1", f = "VerifyPinResponseTransformer.kt", l = {43}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/dodigitalmenu/model/response/k;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class VerifyPinResponseTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46074a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VerifyPinResponse f46075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyPinResponseTransformer$execute$1(VerifyPinResponse verifyPinResponse, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46075c = verifyPinResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VerifyPinResponseTransformer$execute$1 verifyPinResponseTransformer$execute$1 = new VerifyPinResponseTransformer$execute$1(this.f46075c, dVar);
        verifyPinResponseTransformer$execute$1.b = obj;
        return verifyPinResponseTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VerifyPinResponseTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46074a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            VerifyPinResponse verifyPinResponse = this.f46075c;
            VerifyPin verify_pin = verifyPinResponse.getVerify_pin();
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar, new k(verifyPinResponse.getStatus_code(), verifyPinResponse.getStatus_message(), verify_pin != null ? new j(verify_pin.getStatus(), verify_pin.getParent_order_id()) : null), null, 6);
            this.b = null;
            this.f46074a = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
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
