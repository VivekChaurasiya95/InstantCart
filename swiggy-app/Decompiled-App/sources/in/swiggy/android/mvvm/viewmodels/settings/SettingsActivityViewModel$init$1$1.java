package in.swiggy.android.mvvm.viewmodels.settings;

import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.user.CommunicationChannelPreference;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$init$1$1", f = "SettingsActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/m0;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class SettingsActivityViewModel$init$1$1 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58206a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivityViewModel$init$1$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SettingsActivityViewModel$init$1$1 settingsActivityViewModel$init$1$1 = new SettingsActivityViewModel$init$1$1(this.b, dVar);
        settingsActivityViewModel$init$1$1.f58206a = obj;
        return settingsActivityViewModel$init$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsActivityViewModel$init$1$1) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        f fVar = (f) this.f58206a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof h;
        d dVar = this.b;
        if (z) {
            in.swiggy.android.repositories.interfaces.a aVarD4 = dVar.d4();
            m0 m0Var = (m0) ((in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c()).getData();
            ((in.swiggy.android.repositories.saveablecontexts.f) aVarD4).F = m0Var != null ? m0Var.communicationSubscriptionData : null;
            dVar.O = dVar.r4(((in.swiggy.android.repositories.saveablecontexts.f) dVar.d4()).F);
        }
        dVar.t4();
        in.swiggy.android.analytics.interfaces.a aVarB4 = dVar.b4();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : dVar.O.entrySet()) {
            jSONObject2.put((String) entry.getKey(), String.valueOf(((CommunicationChannelPreference) entry.getValue()).getEnabled()));
        }
        jSONObject.put("current-preference", jSONObject2);
        dVar.b4().a(aVarB4.f(9999, "settings", "impression-settings-pref", "-", v.q(jSONObject)));
        return Unit.f87273a;
    }
}
