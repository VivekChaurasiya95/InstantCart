package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.presentation.dinersone.v1.Info;
import com.swiggy.presentation.dinersone.v1.Response;
import com.swiggy.presentation.dinersone.v1.ResponseWithCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.QuickActionResponseTransformer$execute$1", f = "QuickActionResponseTransformer.kt", l = {42}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/dodigitalmenu/model/response/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class QuickActionResponseTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46066a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ResponseWithCta f46067c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickActionResponseTransformer$execute$1(ResponseWithCta responseWithCta, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46067c = responseWithCta;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        QuickActionResponseTransformer$execute$1 quickActionResponseTransformer$execute$1 = new QuickActionResponseTransformer$execute$1(this.f46067c, dVar);
        quickActionResponseTransformer$execute$1.b = obj;
        return quickActionResponseTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickActionResponseTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.dodigitalmenu.model.response.a aVar;
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46066a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar2 = in.swiggy.android.tejas.f.Companion;
            ResponseWithCta responseWithCta = this.f46067c;
            Info info = responseWithCta.getInfo();
            if ((info != null ? info.getQuick_action_response() : null) != null) {
                Response quick_action_response = info.getQuick_action_response();
                Integer num = new Integer(quick_action_response != null ? quick_action_response.getStatus_code() : 0);
                String status_message = quick_action_response != null ? quick_action_response.getStatus_message() : null;
                if (status_message == null) {
                    status_message = "";
                }
                aVar = new in.swiggy.android.dodigitalmenu.model.response.a(num, status_message);
            } else {
                aVar = null;
            }
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar2, new in.swiggy.android.dodigitalmenu.model.response.b(aVar, responseWithCta.getStatus_code(), responseWithCta.getStatus_message(), responseWithCta.getStatus_title(), responseWithCta.getCta_text()), null, 6);
            this.b = null;
            this.f46066a = 1;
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
