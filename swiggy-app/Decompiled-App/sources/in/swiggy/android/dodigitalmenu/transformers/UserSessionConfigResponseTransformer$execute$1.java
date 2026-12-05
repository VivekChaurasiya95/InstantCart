package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfig;
import com.swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfigResponse;
import com.swiggy.presentation.dinersone.v2.UserSessionConfigState;
import in.swiggy.android.dodigitalmenu.model.response.i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.UserSessionConfigResponseTransformer$execute$1", f = "UserSessionConfigResponseTransformer.kt", l = {40}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/dodigitalmenu/model/response/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class UserSessionConfigResponseTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46072a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DigitalMenuUserSessionConfigResponse f46073c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSessionConfigResponseTransformer$execute$1(DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46073c = digitalMenuUserSessionConfigResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        UserSessionConfigResponseTransformer$execute$1 userSessionConfigResponseTransformer$execute$1 = new UserSessionConfigResponseTransformer$execute$1(this.f46073c, dVar);
        userSessionConfigResponseTransformer$execute$1.b = obj;
        return userSessionConfigResponseTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserSessionConfigResponseTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46072a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = this.f46073c;
            DigitalMenuUserSessionConfig config = digitalMenuUserSessionConfigResponse.getConfig();
            Map<String, UserSessionConfigState> session_configs = config != null ? config.getSession_configs() : null;
            if (session_configs == null) {
                session_configs = p0.c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(session_configs.size()));
            Iterator<T> it = session_configs.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                UserSessionConfigState userSessionConfigState = (UserSessionConfigState) entry.getValue();
                linkedHashMap.put(key, new i(userSessionConfigState.getConsent_value_v2(), userSessionConfigState.getExists()));
            }
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar, new in.swiggy.android.dodigitalmenu.model.response.h(digitalMenuUserSessionConfigResponse.getStatus_code(), digitalMenuUserSessionConfigResponse.getStatus_message(), linkedHashMap), null, 6);
            this.b = null;
            this.f46072a = 1;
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
