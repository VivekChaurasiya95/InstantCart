package in.swiggy.android.dovoucher.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherDetailCardViewModel$handleError$1", f = "VoucherDetailCardViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherDetailCardViewModel$handleError$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f47503a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherDetailCardViewModel$handleError$1(p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47503a = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherDetailCardViewModel$handleError$1(this.f47503a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherDetailCardViewModel$handleError$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        kotlin.reflect.k[] kVarArr = p.U;
        p pVar = this.f47503a;
        String string = pVar.Z3().getString(in.swiggy.android.dovoucher.d.scene_refresh);
        in.swiggy.android.commons.utils.contextservice.c cVar = pVar.D;
        if (cVar == null) {
            Intrinsics.l("mContextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
            pVar.U3().o.f(in.swiggy.android.commonsui.ui.h.error_descriptive);
            pVar.U3().f47375j.f(pVar.Z3().getString(in.swiggy.dls.componentkit.l.dls_ck_steal_deal_connection_error_title));
            pVar.U3().f47377l.f(pVar.Z3().getString(in.swiggy.android.dovoucher.d.something_went_wrong_desc2));
            pVar.U3().q.f(string);
        } else {
            pVar.U3().o.f(in.swiggy.android.commonsui.ui.h.error_descriptive);
            pVar.U3().f47375j.f(pVar.Z3().getString(in.swiggy.dls.componentkit.l.dls_ck_steal_deal_connection_error_title));
            pVar.U3().f47377l.f(pVar.Z3().getString(in.swiggy.dls.componentkit.l.dls_ck_network_not_available_message3));
            pVar.U3().q.f(string);
        }
        ObservableField observableField = pVar.U3().f47376k;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        observableField.f(textColor);
        pVar.U3().f47378m.f(textColor);
        pVar.U3().r.f(ButtonType.Tertiary);
        pVar.t.f(true);
        pVar.U3().p.f(true);
        pVar.u.f(false);
        pVar.q.f(true);
        return Unit.f87273a;
    }
}
