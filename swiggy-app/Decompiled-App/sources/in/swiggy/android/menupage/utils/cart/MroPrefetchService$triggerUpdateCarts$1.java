package in.swiggy.android.menupage.utils.cart;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.repositories.cart.services.MroUpdateCartInput;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.MroPrefetchService$triggerUpdateCarts$1", f = "MroPrefetchService.kt", l = {212, 213}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MroPrefetchService$triggerUpdateCarts$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56731a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f56732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f56733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MroUpdateCartInput f56734e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroPrefetchService$triggerUpdateCarts$1(k kVar, String str, MroUpdateCartInput mroUpdateCartInput, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56732c = kVar;
        this.f56733d = str;
        this.f56734e = mroUpdateCartInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MroPrefetchService$triggerUpdateCarts$1 mroPrefetchService$triggerUpdateCarts$1 = new MroPrefetchService$triggerUpdateCarts$1(this.f56732c, this.f56733d, this.f56734e, dVar);
        mroPrefetchService$triggerUpdateCarts$1.b = obj;
        return mroPrefetchService$triggerUpdateCarts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroPrefetchService$triggerUpdateCarts$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        if (r0 == r2) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        in.swiggy.android.repositories.cart.data.e eVar;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56731a;
        b0 b0Var = null;
        String str = this.f56733d;
        k kVar = this.f56732c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k.f(kVar, str, in.swiggy.android.repositories.cart.data.d.f62752a);
            String value = kVar.f56771f.getValue("android_cart_prefetch_config");
            if (value == null) {
                value = "{\"enabled\":\"false\",\"cache_ttl_ms\":\"10000\",\"debounce_ms\":\"300\",\"network_gating_enabled\":\"false\",\"network_gating_speed\":[]}";
            }
            long jB = d.a(kVar, value).b();
            this.b = d0Var;
            this.f56731a = 1;
            if (n.l(jB, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objD = obj;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objD;
        n.o(d0Var);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            String str2 = (String) ((in.swiggy.android.tejas.h) fVar).c();
            String strD = kVar.f56777l.d(c.Companion.serializer(), new c(str2, String.valueOf(System.currentTimeMillis())));
            SharedPreferences.Editor editorEdit = kVar.f56768c.edit();
            editorEdit.putString(k.g(str), strD);
            editorEdit.apply();
            if (MroCartScope.INSTANCE.fromScopeValue(str) == MroCartScope.AIP) {
                try {
                    JsonObject jsonObject = (JsonObject) in.swiggy.android.tejas.commons.utils.a.a().a(str2, JsonObject.class);
                    JsonObject asJsonObject = jsonObject != null ? jsonObject.getAsJsonObject("data") : null;
                    Gson gson = in.swiggy.android.tejas.commons.utils.a.a().f31976a;
                    b0Var = (b0) (gson == null ? gson.fromJson((JsonElement) asJsonObject, b0.class) : GsonInstrumentation.fromJson(gson, (JsonElement) asJsonObject, b0.class));
                } catch (Exception unused) {
                }
                if (b0Var == null) {
                    b0Var = new b0(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -1, 1023);
                }
                eVar = new in.swiggy.android.repositories.cart.data.e(b0Var, str2);
            } else {
                eVar = new in.swiggy.android.repositories.cart.data.e(new b0(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -1, 1023), str2);
            }
            k.f(kVar, str, eVar);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            k.f(kVar, str, in.swiggy.android.repositories.cart.data.b.f62750a);
        }
        return Unit.f87273a;
        l lVar = kVar.f56767a;
        this.b = d0Var;
        this.f56731a = 2;
        objD = n.D(in.swiggy.android.commons.utils.f.b().R0(), new MroUpdateCartUsecase$invoke$2(this.f56734e, lVar, null), this);
    }
}
