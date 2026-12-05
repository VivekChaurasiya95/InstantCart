package in.swiggy.android.accounts.toing;

import android.view.View;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.toing.ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2", f = "ToingShellAccountFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f29690a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.g f29691c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2(kotlin.coroutines.d dVar, i iVar, in.swiggy.android.tejas.g gVar) {
        super(2, dVar);
        this.b = iVar;
        this.f29691c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2 toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2 = new ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2(dVar, this.b, this.f29691c);
        toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2.f29690a = obj;
        return toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        String strValueOf = String.valueOf(this.f29691c.b());
        int i2 = i.X3;
        i iVar = this.b;
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) iVar.d4();
        fVar.n0("");
        fVar.j0("");
        fVar.o0("");
        fVar.b0(EmptyList.f87280a);
        iVar.K5(false);
        EventType eventType = EventType.IMPRESSION;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, strValueOf);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        iVar.J5(eventType, "error-nudge", string);
        in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = iVar.D3;
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(iVar.f4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_plz_try_again), (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(iVar.f4().f(in.swiggy.android.nux_kit.b.ic_error_info_filed), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 84);
        in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = fVar2.J;
        if (eVar != null) {
            eVar.b();
        }
        if (gVar.f82057c == null) {
            gVar = in.swiggy.dls.componentkit.snackbar.datamodels.g.a(gVar, new in.swiggy.dls.componentkit.snackbar.datamodels.b(fVar2.S().f(in.swiggy.android.commonsui.ui.h.ic_close_icon_explicit_signal), new in.swiggy.android.accounts.fragmentservices.impl.a(fVar2, 0)), null, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        }
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar2 = gVar;
        try {
            View viewI0 = fVar2.f29601l.i0();
            viewI0.getClass();
            fVar2.J = in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewI0, gVar2, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
        } catch (Throwable th) {
            in.swiggy.dls.componentkit.snackbar.helpers.e eVar2 = fVar2.J;
            if (eVar2 != null) {
                eVar2.b();
            }
            w.h("f", th.getMessage());
        }
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar3 = fVar2.J;
        if (eVar3 != null) {
            eVar3.c();
        }
        return Unit.f87273a;
    }
}
