package in.swiggy.android.dovoucher.viewmodels;

import androidx.concurrent.futures.q;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1", f = "VoucherDetailCardViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47498a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f47499c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, p pVar, in.swiggy.android.tejas.f fVar) {
        super(2, dVar);
        this.b = pVar;
        this.f47499c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1 voucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1 = new VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f47499c);
        voucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1.f47498a = obj;
        return voucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        p pVar = this.b;
        String str2 = pVar.f47551f;
        pVar.s.f(false);
        in.swiggy.android.tejas.f fVar = this.f47499c;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            LinkedHashMap linkedHashMapI = p0.i(new Pair("screen_name", str2));
            n nVar = new n(pVar, fVar);
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            if (lVar.i().isEmpty()) {
                linkedHashMapI.put("httpStatusCode", String.valueOf(hVar.b()));
                linkedHashMapI.put("dataCount", String.valueOf(lVar.i().size()));
            } else {
                pVar.t.f(false);
                nVar.invoke();
                pVar.u.f(true);
            }
            str = "success";
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            q qVar = pVar.v;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(qVar, kotlinx.coroutines.internal.m.f88127a, null, new VoucherDetailCardViewModel$handleError$1(pVar, null), 2);
            str = LoggingConstants.FAILURE;
        }
        if (!pVar.x) {
            HashMap mapE = p0.e(new Pair("status", str));
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(str2, (Map) mapE, false));
            pVar.x = true;
        }
        return Unit.f87273a;
    }
}
