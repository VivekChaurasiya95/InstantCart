package in.swiggy.android.mvvm.viewmodels.settings;

import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.composer.feature.settings.ui.state.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.user.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.q0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$onCommunicationSettingChanged$1$1", f = "SettingsActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/user/g;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class SettingsActivityViewModel$onCommunicationSettingChanged$1$1 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58212a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f58214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivityViewModel$onCommunicationSettingChanged$1$1(d dVar, String str, boolean z, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f58213c = str;
        this.f58214d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SettingsActivityViewModel$onCommunicationSettingChanged$1$1 settingsActivityViewModel$onCommunicationSettingChanged$1$1 = new SettingsActivityViewModel$onCommunicationSettingChanged$1$1(this.b, this.f58213c, this.f58214d, dVar);
        settingsActivityViewModel$onCommunicationSettingChanged$1$1.f58212a = obj;
        return settingsActivityViewModel$onCommunicationSettingChanged$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsActivityViewModel$onCommunicationSettingChanged$1$1) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object value;
        e eVar;
        in.swiggy.android.composer.feature.settings.ui.state.d dVar;
        f fVar = (f) this.f58212a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof h;
        d dVar2 = this.b;
        if (z) {
            in.swiggy.android.repositories.interfaces.a aVarD4 = dVar2.d4();
            g gVar = (g) ((in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c()).getData();
            ((in.swiggy.android.repositories.saveablecontexts.f) aVarD4).F = gVar != null ? gVar.getCommunicationSubscriptionData() : null;
            dVar2.O = dVar2.r4(((in.swiggy.android.repositories.saveablecontexts.f) dVar2.d4()).F);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            dVar2.v4((in.swiggy.android.tejas.g) fVar);
        }
        q0 q0Var = dVar2.L;
        do {
            value = q0Var.getValue();
            eVar = (e) value;
            dVar = eVar.b;
        } while (!q0Var.j(value, e.a(eVar, dVar != null ? in.swiggy.android.composer.feature.settings.ui.state.d.a(dVar, dVar2.q4(), z.c("sms"), 3) : null, null, 5)));
        String strValueOf = String.valueOf(this.f58214d);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(this.f58213c, strValueOf);
        jSONObject.put("updated-preference", jSONObject2);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        dVar2.b4().d(dVar2.b4().f(9999, "settings", "click-settings-pref", "-", string));
        return Unit.f87273a;
    }
}
