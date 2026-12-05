package in.swiggy.android.feature.fingerprint;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.compose.foundation.w;
import androidx.work.p;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.tns.Location;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.fingerprint.TnsApiWorker$doWork$2", f = "TnsApiWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class TnsApiWorker$doWork$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TnsApiWorker f48808a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TnsApiWorker$doWork$2(TnsApiWorker tnsApiWorker, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f48808a = tnsApiWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TnsApiWorker$doWork$2(this.f48808a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TnsApiWorker$doWork$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        TnsApiWorker tnsApiWorker = this.f48808a;
        IFeatureFlags iFeatureFlags = tnsApiWorker.n;
        in.swiggy.android.repositories.interfaces.a aVar = tnsApiWorker.f48800h;
        SharedPreferences sharedPreferences = tnsApiWorker.f48802j;
        String string = sharedPreferences.getString("API_INTEGRITY", "");
        in.swiggy.android.commons.utils.contextservice.c cVar = tnsApiWorker.f48801i;
        String strValueOf = String.valueOf(m.I(((in.swiggy.android.commons.utils.contextservice.b) cVar).E(), "in.swiggy.deliveryapp"));
        String strW = m.w();
        in.swiggy.koordinates.compass.core.b bVar = tnsApiWorker.f48803k;
        in.swiggy.koordinates.compass.core.dataModels.a aVar2 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
        in.swiggy.koordinates.core.e eVar = aVar2 != null ? aVar2.f84847a : null;
        String strC = m.t().c(eVar != null ? new Location(String.valueOf(eVar.f85061a), String.valueOf(eVar.b)) : new Location("", ""));
        in.swiggy.android.tejas.feature.tns.model.a aVar3 = new in.swiggy.android.tejas.feature.tns.model.a(new Double(((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a), new Double(((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.b));
        String strB = ((in.swiggy.android.commons.utils.contextservice.b) cVar).B();
        String str = strB == null ? "" : strB;
        boolean z2 = tnsApiWorker.getInputData().a("should_update_session_tag") || in.swiggy.android.feature.logout.a.I();
        String strT = ((f) aVar).t();
        String strG = ((f) aVar).G();
        Boolean boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("IS_OTP_AUTO_READ", false));
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        String str4 = str;
        in.swiggy.android.tejas.feature.tns.model.b bVar2 = new in.swiggy.android.tejas.feature.tns.model.b(((f) aVar).u(), new in.swiggy.android.tejas.feature.tns.model.c(string, strValueOf, strC, aVar3, strW, Boolean.valueOf(z2), strT, strG, boolValueOf, str));
        if (!bVar2.equals((in.swiggy.android.tejas.feature.tns.model.b) m.t().a(sharedPreferences.getString("tns_cache", ""), in.swiggy.android.tejas.feature.tns.model.b.class))) {
            tnsApiWorker.f48804l.a("TNS_REQUEST_INTEGRITY", p0.i(new Pair("PLAY_INTEGRITY_RESPONSE", string != null ? string : ""), new Pair("INSTALLER_PACKAGE_NAME", str4), new Pair("INSTANCE", "TnsApiWorker")));
            if (((Response) tnsApiWorker.f48799g.sendTnsSignals(bVar2).c()).isSuccessful()) {
                com.facebook.appevents.internal.e.P(sharedPreferences, "tns_cache", m.t().c(bVar2));
                z = true;
            } else {
                z = false;
            }
            dagger.a aVar4 = tnsApiWorker.f48805m;
            ((in.swiggy.android.analytics.interfaces.a) aVar4.get()).a(((in.swiggy.android.analytics.interfaces.a) aVar4.get()).f(9999, "-", "TNS_LOG_EVENT", z ? "TNS_LOG_EVENT_SUCCESS" : "TNS_LOG_EVENT_FAILURE", "-"));
        }
        String value = iFeatureFlags.getValue("vmos_client_blocking_is_enabled");
        if ((value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && com.facebook.appevents.cloudbridge.c.G(new w(tnsApiWorker, 23), com.bumptech.glide.e.y(iFeatureFlags))) {
            ((f) aVar).p0(10);
        }
        return p.b();
    }
}
