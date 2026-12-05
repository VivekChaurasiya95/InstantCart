package in.swiggy.android.nux.login;

import com.facebook.appevents.j;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.login.LoginFragmentViewModel$loadAllCountryCodes$1", f = "LoginFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginFragmentViewModel$loadAllCountryCodes$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f60599a;
    public final /* synthetic */ in.swiggy.android.mvvm.viewmodels.address.e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFragmentViewModel$loadAllCountryCodes$1(f fVar, in.swiggy.android.mvvm.viewmodels.address.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f60599a = fVar;
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LoginFragmentViewModel$loadAllCountryCodes$1(this.f60599a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginFragmentViewModel$loadAllCountryCodes$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ArrayList arrayList = new ArrayList();
        f fVar = this.f60599a;
        String value = fVar.H.getValue("internationally_supported_countries");
        if (value == null || StringsKt.T(value)) {
            value = "\n            {\n        \"AU\":\n        {\n            \"name\": \"Australia\",\n            \"code\": \"61\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"AT\":\n        {\n            \"name\": \"Austria\",\n            \"code\": \"43\",\n            \"minLength\": 10,\n            \"maxLength\": 10\n        },\n        \"BG\":\n        {\n            \"name\": \"Bulgaria\",\n            \"code\": \"359\",\n            \"minLength\": 8,\n            \"maxLength\": 9\n        },\n        \"CA\":\n        {\n            \"name\": \"Canada\",\n            \"code\": \"1\",\n            \"minLength\": 10,\n            \"maxLength\": 10\n        },\n        \"DK\":\n        {\n            \"name\": \"Denmark\",\n            \"code\": \"45\",\n            \"minLength\": 8,\n            \"maxLength\": 8\n        },\n        \"FI\":\n        {\n            \"name\": \"Finland\",\n            \"code\": \"358\",\n            \"minLength\": 9,\n            \"maxLength\": 12\n        },\n        \"FR\":\n        {\n            \"name\": \"France\",\n            \"code\": \"33\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"DE\":\n        {\n            \"name\": \"Germany\",\n            \"code\": \"49\",\n            \"minLength\": 5,\n            \"maxLength\": 13\n        },\n        \"HK\":\n        {\n            \"name\": \"Hong Kong\",\n            \"code\": \"852\",\n            \"minLength\": 8,\n            \"maxLength\": 8\n        },\n        \"HU\":\n        {\n            \"name\": \"Hungary\",\n            \"code\": \"36\",\n            \"minLength\": 8,\n            \"maxLength\": 9\n        },\n        \"IN\":\n        {\n            \"name\": \"India\",\n            \"code\": \"91\",\n            \"minLength\": 10,\n            \"maxLength\": 10\n        },\n        \"ID\":\n        {\n            \"name\": \"Indonesia\",\n            \"code\": \"62\",\n            \"minLength\": 9,\n            \"maxLength\": 11\n        },\n        \"IE\":\n        {\n            \"name\": \"Ireland\",\n            \"code\": \"353\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"IL\":\n        {\n            \"name\": \"Israel\",\n            \"code\": \"972\",\n            \"minLength\": 8,\n            \"maxLength\": 9\n        },\n        \"IT\":\n        {\n            \"name\": \"Italy\",\n            \"code\": \"39\",\n            \"minLength\": 6,\n            \"maxLength\": 10\n        },\n        \"JP\":\n        {\n            \"name\": \"Japan\",\n            \"code\": \"81\",\n            \"minLength\": 10,\n            \"maxLength\": 10\n        },\n        \"NZ\":\n        {\n            \"name\": \"New Zealand\",\n            \"code\": \"64\",\n            \"minLength\": 8,\n            \"maxLength\": 10\n        },\n        \"NO\":\n        {\n            \"name\": \"Norway\",\n            \"code\": \"47\",\n            \"minLength\": 8,\n            \"maxLength\": 8\n        },\n        \"RU\":\n        {\n            \"name\": \"Russia\",\n            \"code\": \"7\",\n            \"minLength\": 10,\n            \"maxLength\": 10\n        },\n        \"SG\":\n        {\n            \"name\": \"Singapore\",\n            \"code\": \"65\",\n            \"minLength\": 8,\n            \"maxLength\": 8\n        },\n        \"ZA\":\n        {\n            \"name\": \"South Africa\",\n            \"code\": \"27\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"ES\":\n        {\n            \"name\": \"Spain\",\n            \"code\": \"34\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"SE\":\n        {\n            \"name\": \"Sweden\",\n            \"code\": \"46\",\n            \"minLength\": 7,\n            \"maxLength\": 13\n        },\n        \"CH\":\n        {\n            \"name\": \"Switzerland\",\n            \"code\": \"41\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"AE\":\n        {\n            \"name\": \"United Arab Emirates\",\n            \"code\": \"971\",\n            \"minLength\": 9,\n            \"maxLength\": 9\n        },\n        \"GB\":\n        {\n            \"name\": \"United Kingdom\",\n            \"code\": \"44\",\n            \"minLength\": 7,\n            \"maxLength\": 10\n        },\n        \"US\":\n        {\n            \"name\": \"United States\",\n            \"code\": \"1\",\n            \"minLength\": 10,\n            \"maxLength\": 10\n        }\n    }\n    ";
        }
        Map map = (Map) s.a(new in.swiggy.android.mxn.feature.reels.analytics.a(14)).b(value, new r0(z1.f88597a, in.swiggy.android.nux.onboarding.d.Companion.serializer()));
        fVar.x1 = map;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            arrayList.add(new in.swiggy.android.nux.onboarding.a(j.u(str), (in.swiggy.android.nux.onboarding.d) entry.getValue(), str, this.b));
        }
        if (arrayList.size() > 1) {
            e0.t(arrayList, new in.swiggy.android.feature.address.a(6));
        }
        fVar.y1 = arrayList;
        fVar.p1.addAll(arrayList);
        return Unit.f87273a;
    }
}
