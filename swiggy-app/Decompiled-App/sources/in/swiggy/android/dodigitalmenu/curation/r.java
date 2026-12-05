package in.swiggy.android.dodigitalmenu.curation;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.Collection;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.u1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f45887a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.ondevicellm.food.i f45888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f45889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f45890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f45891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile u1 f45892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile t f45893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f45894i;

    public r(o oVar, l lVar, in.swiggy.android.ondevicellm.food.i iVar, q qVar, in.swiggy.android.repositories.interfaces.a aVar, IFeatureFlags iFeatureFlags) {
        oVar.getClass();
        lVar.getClass();
        iVar.getClass();
        qVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f45887a = oVar;
        this.b = lVar;
        this.f45888c = iVar;
        this.f45889d = qVar;
        this.f45890e = aVar;
        this.f45891f = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(r rVar, in.swiggy.android.ondevicellm.food.g gVar, ContinuationImpl continuationImpl) {
        TasteProfileUseCase$enrichProfileWithLlm$1 tasteProfileUseCase$enrichProfileWithLlm$1;
        if (continuationImpl instanceof TasteProfileUseCase$enrichProfileWithLlm$1) {
            tasteProfileUseCase$enrichProfileWithLlm$1 = (TasteProfileUseCase$enrichProfileWithLlm$1) continuationImpl;
            int i2 = tasteProfileUseCase$enrichProfileWithLlm$1.f45855d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tasteProfileUseCase$enrichProfileWithLlm$1.f45855d = i2 - Integer.MIN_VALUE;
            } else {
                tasteProfileUseCase$enrichProfileWithLlm$1 = new TasteProfileUseCase$enrichProfileWithLlm$1(rVar, continuationImpl);
            }
        } else {
            tasteProfileUseCase$enrichProfileWithLlm$1 = new TasteProfileUseCase$enrichProfileWithLlm$1(rVar, continuationImpl);
        }
        Object obj = tasteProfileUseCase$enrichProfileWithLlm$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tasteProfileUseCase$enrichProfileWithLlm$1.f45855d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.ondevicellm.core.a aVar = in.swiggy.android.ondevicellm.core.a.f61098a;
            tasteProfileUseCase$enrichProfileWithLlm$1.f45853a = gVar;
            tasteProfileUseCase$enrichProfileWithLlm$1.f45855d = 1;
            if (aVar.c(tasteProfileUseCase$enrichProfileWithLlm$1) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        gVar = tasteProfileUseCase$enrichProfileWithLlm$1.f45853a;
        kotlin.l.b(obj);
        in.swiggy.android.ondevicellm.food.h hVar = in.swiggy.android.ondevicellm.food.h.f61145a;
        in.swiggy.android.ondevicellm.core.c cVarA = in.swiggy.android.ondevicellm.core.a.f61098a.a();
        tasteProfileUseCase$enrichProfileWithLlm$1.f45853a = null;
        tasteProfileUseCase$enrichProfileWithLlm$1.f45855d = 2;
        Object objA = hVar.a(gVar, cVarA, tasteProfileUseCase$enrichProfileWithLlm$1);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    public static final void b(r rVar, String str, in.swiggy.android.ondevicellm.food.g gVar) throws JSONException {
        in.swiggy.android.ondevicellm.food.i iVar = rVar.f45888c;
        iVar.getClass();
        str.getClass();
        gVar.getClass();
        iVar.b = str;
        iVar.f61147a = gVar;
        q qVar = rVar.f45889d;
        qVar.getClass();
        int i2 = gVar.b;
        if (i2 <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cacheVersion", 2);
        jSONObject.put("owner", str);
        jSONObject.put("generatedAt", gVar.f61137a);
        jSONObject.put("orderCount", i2);
        jSONObject.put("topDishes", new JSONArray((Collection) gVar.f61138c));
        jSONObject.put("topCuisines", new JSONArray((Collection) gVar.f61139d));
        Float f2 = gVar.f61140e;
        if (f2 != null) {
            jSONObject.put("vegRatio", f2.floatValue());
        }
        String str2 = gVar.f61141f;
        if (str2 != null) {
            jSONObject.put("priceBand", str2);
        }
        String str3 = gVar.f61142g;
        if (str3 != null) {
            jSONObject.put("spice", str3);
        }
        String str4 = gVar.f61143h;
        if (str4 != null) {
            jSONObject.put(in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, str4);
        }
        jSONObject.put("source", gVar.f61144i.name());
        SharedPreferences.Editor editorEdit = qVar.f45886a.edit();
        editorEdit.putString("dm_taste_profile_cache", JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum c(ContinuationImpl continuationImpl) {
        TasteProfileUseCase$awaitProfile$1 tasteProfileUseCase$awaitProfile$1;
        if (continuationImpl instanceof TasteProfileUseCase$awaitProfile$1) {
            tasteProfileUseCase$awaitProfile$1 = (TasteProfileUseCase$awaitProfile$1) continuationImpl;
            int i2 = tasteProfileUseCase$awaitProfile$1.f45852c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tasteProfileUseCase$awaitProfile$1.f45852c = i2 - Integer.MIN_VALUE;
            } else {
                tasteProfileUseCase$awaitProfile$1 = new TasteProfileUseCase$awaitProfile$1(this, continuationImpl);
            }
        } else {
            tasteProfileUseCase$awaitProfile$1 = new TasteProfileUseCase$awaitProfile$1(this, continuationImpl);
        }
        Object obj = tasteProfileUseCase$awaitProfile$1.f45851a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tasteProfileUseCase$awaitProfile$1.f45852c;
        in.swiggy.android.ondevicellm.food.g gVar = null;
        if (i3 == 0) {
            kotlin.l.b(obj);
            t tVar = this.f45893h;
            if (tVar != null) {
                tasteProfileUseCase$awaitProfile$1.f45852c = 1;
                if (tVar.w(tasteProfileUseCase$awaitProfile$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        String strD = d();
        if (strD != null) {
            in.swiggy.android.ondevicellm.food.i iVar = this.f45888c;
            in.swiggy.android.ondevicellm.food.g gVar2 = iVar.f61147a;
            if (Intrinsics.e(iVar.b, strD)) {
                gVar = gVar2;
            }
        }
        boolean z = this.f45894i != null && Intrinsics.e(this.f45894i, d());
        if (gVar != null || z) {
            return (gVar == null || gVar.b == 0) ? TasteProfileOutcome.UNAVAILABLE : TasteProfileOutcome.USABLE;
        }
        return TasteProfileOutcome.PENDING;
    }

    public final String d() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f45890e;
        Object obj = null;
        if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
            return null;
        }
        for (Object obj2 : a0.j(((in.swiggy.android.repositories.saveablecontexts.f) aVar).t(), ((in.swiggy.android.repositories.saveablecontexts.f) aVar).J(), ((in.swiggy.android.repositories.saveablecontexts.f) aVar).K(), ((in.swiggy.android.repositories.saveablecontexts.f) aVar).D())) {
            String str = (String) obj2;
            if (!(str == null || StringsKt.T(str))) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    public final void e(d0 d0Var) {
        String strD;
        Object failure;
        d0Var.getClass();
        i iVar = j.Companion;
        IFeatureFlags iFeatureFlags = this.f45891f;
        iVar.getClass();
        if (i.a(iFeatureFlags) && (strD = d()) != null) {
            String string = this.f45889d.f45886a.getString("dm_taste_profile_cache", null);
            if (string != null) {
                try {
                    kotlin.k kVar = Result.b;
                    failure = Integer.valueOf(new JSONObject(string).optInt("cacheVersion", 0));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = 0;
                }
                if (((Number) failure).intValue() != 2) {
                    this.f45888c.a();
                    this.f45889d.a();
                }
            }
            in.swiggy.android.ondevicellm.food.i iVar2 = this.f45888c;
            in.swiggy.android.ondevicellm.food.g gVar = iVar2.f61147a;
            if (!Intrinsics.e(iVar2.b, strD)) {
                gVar = null;
            }
            if (gVar == null && !Intrinsics.e(this.f45894i, strD)) {
                u1 u1Var = this.f45892g;
                if (u1Var == null || !u1Var.a()) {
                    t tVar = new t();
                    this.f45893h = tVar;
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    this.f45892g = kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new TasteProfileUseCase$ensureProfileStarted$1(this, strD, tVar, null), 2);
                }
            }
        }
    }
}
