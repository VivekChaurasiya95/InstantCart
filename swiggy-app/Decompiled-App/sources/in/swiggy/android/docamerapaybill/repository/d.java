package in.swiggy.android.docamerapaybill.repository;

import com.swiggy.presentation.dinersone.v1.GenerateBillState;
import com.swiggy.presentation.dinersone.v1.GetBillPayload;
import com.swiggy.presentation.dinersone.v1.GetBillResponse;
import defpackage.e;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dineout.api.d f45397a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.donetwork.transformers.c f45398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f45399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.donetwork.transformers.a f45400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f45401f;

    public d(in.swiggy.android.dineout.api.d dVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.donetwork.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.donetwork.transformers.a aVar2, in.swiggy.android.dodigitalmenu.transformers.c cVar3) {
        dVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        this.f45397a = dVar;
        this.b = aVar;
        this.f45398c = cVar;
        this.f45399d = cVar2;
        this.f45400e = aVar2;
        this.f45401f = cVar3;
    }

    public static c b(Response response) {
        GenerateBillWidgetState generateBillWidgetState;
        GetBillResponse getBillResponse = (GetBillResponse) response.body();
        GetBillPayload get_bill = getBillResponse != null ? getBillResponse.getGet_bill() : null;
        if (!response.isSuccessful() || getBillResponse == null || getBillResponse.getStatus_code() != 0 || get_bill == null) {
            return a.f45395a;
        }
        GenerateBillState state = get_bill.getState();
        if (Intrinsics.e(state, GenerateBillState.GENERATE_BILL_STATE_DEFAULT.INSTANCE)) {
            generateBillWidgetState = GenerateBillWidgetState.Default;
        } else if (Intrinsics.e(state, GenerateBillState.GENERATE_BILL_STATE_GENERATE.INSTANCE)) {
            generateBillWidgetState = GenerateBillWidgetState.Generate;
        } else if (Intrinsics.e(state, GenerateBillState.GENERATE_BILL_STATE_PENDING.INSTANCE)) {
            generateBillWidgetState = GenerateBillWidgetState.Pending;
        } else if (Intrinsics.e(state, GenerateBillState.GENERATE_BILL_STATE_TAKING_LONGER.INSTANCE)) {
            generateBillWidgetState = GenerateBillWidgetState.TakingLonger;
        } else if (Intrinsics.e(state, GenerateBillState.GENERATE_BILL_STATE_RETRY.INSTANCE)) {
            generateBillWidgetState = GenerateBillWidgetState.Retry;
        } else {
            generateBillWidgetState = Intrinsics.e(state, GenerateBillState.GENERATE_BILL_STATE_RECEIVED.INSTANCE) ? GenerateBillWidgetState.Received : GenerateBillWidgetState.Invalid;
        }
        String parent_order_id = get_bill.getParent_order_id();
        return new b(generateBillWidgetState, StringsKt.T(parent_order_id) ? null : parent_order_id);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, String str3, boolean z, ContinuationImpl continuationImpl) {
        PayBillDineoutRepository$getBill$1 payBillDineoutRepository$getBill$1;
        if (continuationImpl instanceof PayBillDineoutRepository$getBill$1) {
            payBillDineoutRepository$getBill$1 = (PayBillDineoutRepository$getBill$1) continuationImpl;
            int i2 = payBillDineoutRepository$getBill$1.f45394d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                payBillDineoutRepository$getBill$1.f45394d = i2 - Integer.MIN_VALUE;
            } else {
                payBillDineoutRepository$getBill$1 = new PayBillDineoutRepository$getBill$1(this, continuationImpl);
            }
        } else {
            payBillDineoutRepository$getBill$1 = new PayBillDineoutRepository$getBill$1(this, continuationImpl);
        }
        Object objK = payBillDineoutRepository$getBill$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = payBillDineoutRepository$getBill$1.f45394d;
        try {
            if (i3 == 0) {
                l.b(objK);
                in.swiggy.android.dineout.api.a aVar = new in.swiggy.android.dineout.api.a(str, str2, str3);
                boolean zG = ((in.swiggy.android.dependencyconfig.d) this.b).g();
                in.swiggy.android.dineout.api.d dVar = this.f45397a;
                g<Response<GetBillResponse>> gVarA = zG ? dVar.a(z, aVar) : dVar.d(z, aVar);
                payBillDineoutRepository$getBill$1.f45392a = this;
                payBillDineoutRepository$getBill$1.f45394d = 1;
                objK = i.k(gVarA, payBillDineoutRepository$getBill$1);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = payBillDineoutRepository$getBill$1.f45392a;
                l.b(objK);
            }
            this.getClass();
            return b((Response) objK);
        } catch (Exception unused) {
            return a.f45395a;
        }
    }
}
