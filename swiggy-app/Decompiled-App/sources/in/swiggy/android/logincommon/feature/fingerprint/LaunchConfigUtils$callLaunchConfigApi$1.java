package in.swiggy.android.logincommon.feature.fingerprint;

import android.app.Activity;
import androidx.work.impl.model.p;
import com.bureau.base.Environment;
import com.bureau.base.models.BureauConfig;
import com.bureau.devicefingerprint.BureauAPI;
import com.facebook.appevents.j;
import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.logincommon.feature.fingerprint.LaunchConfigUtils$callLaunchConfigApi$1", f = "LaunchConfigUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/home/launchconfig/model/c;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class LaunchConfigUtils$callLaunchConfigApi$1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55578a;
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IFeatureFlags f55579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.fingerprint.bureau.a f55580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f55581e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchConfigUtils$callLaunchConfigApi$1(in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.feature.fingerprint.bureau.a aVar2, b bVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f55579c = iFeatureFlags;
        this.f55580d = aVar2;
        this.f55581e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        LaunchConfigUtils$callLaunchConfigApi$1 launchConfigUtils$callLaunchConfigApi$1 = new LaunchConfigUtils$callLaunchConfigApi$1(this.b, this.f55579c, this.f55580d, this.f55581e, dVar);
        launchConfigUtils$callLaunchConfigApi$1.f55578a = obj;
        return launchConfigUtils$callLaunchConfigApi$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LaunchConfigUtils$callLaunchConfigApi$1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar = (f) this.f55578a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (fVar instanceof g) {
            this.b.a(this.b.v(9999, "-", "launch-config-api-call-status", LoggingConstants.FAILURE, androidx.compose.ui.unit.a.q(LogCategory.CONTEXT, w.k("error-message: ", ((g) fVar).b()))));
        } else {
            if (!(fVar instanceof h)) {
                p.j();
                return null;
            }
            this.b.a(this.b.f(9999, "-", "launch-config-api-call-status", "success", "-"));
        }
        if (j.O(this.f55579c.getValue("bureau_sdk_v1_enable"), false)) {
            in.swiggy.android.feature.fingerprint.bureau.a aVar = this.f55580d;
            b bVar = this.f55581e;
            aVar.getClass();
            bVar.getClass();
            fVar.getClass();
            if (fVar instanceof h) {
                if (((in.swiggy.android.tejas.feature.home.launchconfig.model.c) ((h) fVar).c()).getFna().getEnableBureau()) {
                    if (!j.O(aVar.f48832d.getValue("bureau_sdk_submit_guard_enable"), false) || aVar.f48833e.compareAndSet(false, true)) {
                        synchronized (aVar) {
                            Environment environment = Environment.ENV_PRODUCTION;
                            BureauAPI bureauAPI = BureauAPI.INSTANCE;
                            bureauAPI.init(new BureauConfig("a6e49359-d66c-4881-a91a-0147e3779b9c", environment, aVar.f48830a, false, 8, null), (Activity) null);
                            bureauAPI.setMetaInfo(p0.g(new Pair("swiggySessionId", ((in.swiggy.android.repositories.saveablecontexts.f) aVar.b).G()), new Pair("userType", "cx")));
                            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar.b).t();
                            strT.getClass();
                            bureauAPI.setUserId(strT);
                            bureauAPI.submit(aVar.f48834f);
                        }
                    }
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.D(bVar, "true");
                } else {
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.D(bVar, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                }
            } else {
                if (!(fVar instanceof g)) {
                    p.j();
                    return null;
                }
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.D(bVar, ((g) fVar).a().getClass().getSimpleName());
            }
        }
        return Unit.f87273a;
    }
}
