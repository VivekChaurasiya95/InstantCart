package in.swiggy.android.feature.home;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.p;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.nux.feature.home.helpers.IdHelper$getLaunchHeaderFromSharedPref$$inlined$fromJson$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.SyncAdIdWorker$doWork$2", f = "SyncAdIdWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class SyncAdIdWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SyncAdIdWorker f48979a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncAdIdWorker$doWork$2(SyncAdIdWorker syncAdIdWorker, d dVar) {
        super(2, dVar);
        this.f48979a = syncAdIdWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new SyncAdIdWorker$doWork$2(this.f48979a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SyncAdIdWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SyncAdIdWorker syncAdIdWorker = this.f48979a;
        SharedPreferences sharedPreferences = syncAdIdWorker.f48976g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            sharedPreferences.getClass();
            String string = sharedPreferences.getString("launch_headers", null);
            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
            cVarT.getClass();
            in.swiggy.android.tejas.feature.launch.model.network.d dVar = (in.swiggy.android.tejas.feature.launch.model.network.d) cVarT.b(string, new IdHelper$getLaunchHeaderFromSharedPref$$inlined$fromJson$1().getType());
            if (dVar == null) {
                return new androidx.work.m();
            }
            Context applicationContext = syncAdIdWorker.getApplicationContext();
            applicationContext.getClass();
            String advertisingId = "";
            try {
                String id = AdvertisingIdClient.getAdvertisingIdInfo(applicationContext).getId();
                if (id != null) {
                    advertisingId = id;
                }
            } catch (Exception e2) {
                w.d(e2.getMessage());
            }
            String appsFlyerId = dVar.getAppsFlyerId();
            if (advertisingId.equals(dVar.getAdvertisingId())) {
                advertisingId = dVar.getAdvertisingId();
            }
            String str = advertisingId;
            String firebaseId = dVar.getFirebaseId();
            String appSetId = dVar.getAppSetId();
            String androidId = dVar.getAndroidId();
            sharedPreferences.getClass();
            appsFlyerId.getClass();
            str.getClass();
            firebaseId.getClass();
            appSetId.getClass();
            androidId.getClass();
            sharedPreferences.edit().putString("launch_headers", m.t().c(new in.swiggy.android.tejas.feature.launch.model.network.d(appsFlyerId, str, firebaseId, appSetId, androidId))).apply();
            return p.b();
        } catch (Exception e3) {
            w.l("SyncAdIdWorker", e3);
            return new androidx.work.m();
        }
    }
}
