package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$handleError$1", f = "DoDigitalMenuViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$handleError$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f46335a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$handleError$1(e0 e0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46335a = e0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$handleError$1(this.f46335a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$handleError$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        e0 e0Var = this.f46335a;
        l lVar = e0Var.h3;
        if (lVar != null) {
            lVar.f46440h.f(false);
        }
        in.swiggy.android.mvvm.services.k kVar = e0Var.f46398h;
        String string = kVar.getString(in.swiggy.dls.dodigitalmenu.f.scene_refresh);
        in.swiggy.android.commons.utils.contextservice.c cVar = e0Var.w;
        if (cVar == null) {
            Intrinsics.l("mContextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
            e0Var.n4().f47375j.f(kVar.getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong));
            e0Var.n4().f47377l.f(kVar.getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong_desc));
            e0Var.n4().q.f(string);
        } else {
            e0Var.n4().f47375j.f(kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_connection_error_title));
            e0Var.n4().f47377l.f(kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_network_not_available_message));
            e0Var.n4().q.f(string);
        }
        ObservableField observableField = e0Var.n4().f47376k;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        observableField.f(textColor);
        e0Var.n4().f47378m.f(textColor);
        e0Var.n4().r.f(ButtonType.Secondary);
        e0Var.m2.f(true);
        e0Var.n4().p.f(true);
        e0Var.q2.f(false);
        e0Var.D4();
        return Unit.f87273a;
    }
}
