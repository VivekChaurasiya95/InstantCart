package in.swiggy.android.services;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.apiinterface.ISpnsApi;
import in.swiggy.android.tejas.oldapi.network.requests.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/services/RegistrationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "Lin/swiggy/android/analytics/newrelic/b;", "newrelicPerformanceUtils", "Lin/swiggy/android/tejas/apiinterface/ISpnsApi;", "iSpnsApi", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/repositories/interfaces/a;Landroid/content/SharedPreferences;Lin/swiggy/android/commons/utils/a;Lin/swiggy/android/analytics/newrelic/b;Lin/swiggy/android/tejas/apiinterface/ISpnsApi;)V", "com/facebook/appevents/internal/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RegistrationWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f64298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f64299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f64301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ISpnsApi f64302k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.commons.utils.a aVar2, @NotNull in.swiggy.android.analytics.newrelic.b bVar, @NotNull ISpnsApi iSpnsApi) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        bVar.getClass();
        iSpnsApi.getClass();
        this.f64298g = aVar;
        this.f64299h = sharedPreferences;
        this.f64300i = aVar2;
        this.f64301j = bVar;
        this.f64302k = iSpnsApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        RegistrationWorker$doWork$1 registrationWorker$doWork$1;
        String str;
        String str2;
        if (dVar instanceof RegistrationWorker$doWork$1) {
            registrationWorker$doWork$1 = (RegistrationWorker$doWork$1) dVar;
            int i2 = registrationWorker$doWork$1.f64305d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                registrationWorker$doWork$1.f64305d = i2 - Integer.MIN_VALUE;
            } else {
                registrationWorker$doWork$1 = new RegistrationWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            registrationWorker$doWork$1 = new RegistrationWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = registrationWorker$doWork$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = registrationWorker$doWork$1.f64305d;
        try {
            if (i3 == 0) {
                l.b(obj);
                String strT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f64298g).t();
                strT.getClass();
                if (StringsKt.T(strT)) {
                    w.e("RegIntentService", "onHandleIntent: Skipping, user not logged in");
                    return p.b();
                }
                w.e("RegIntentService", "onHandleIntent: getting token");
                Task<String> token = FirebaseMessaging.getInstance().getToken();
                token.getClass();
                com.bumptech.glide.d.v(token);
                if (!token.q() || !token.r()) {
                    return new m();
                }
                str = (String) token.n();
                if (str == null) {
                    str = "";
                }
                if (com.bumptech.glide.d.e0(str)) {
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    n.w(n.a(kotlinx.coroutines.internal.m.f88127a), null, null, new RegistrationWorker$saveToken$1(this, str, null), 3);
                    registrationWorker$doWork$1.f64303a = str;
                    registrationWorker$doWork$1.f64305d = 1;
                    if (d(str, registrationWorker$doWork$1) == obj2) {
                        return obj2;
                    }
                    str2 = str;
                }
                w.e("RegIntentService", str);
                return p.b();
            }
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = registrationWorker$doWork$1.f64303a;
            l.b(obj);
            str = str2;
            w.e("RegIntentService", str);
            return p.b();
        } catch (Throwable th) {
            w.l("RegIntentService", th);
            return new m();
        }
    }

    public final Object d(String str, kotlin.coroutines.d dVar) throws Throwable {
        w.e("RegIntentService", "sendRegistrationToServer: token : ".concat(str));
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commons.utils.d dVar2 = new in.swiggy.android.commons.utils.d((CommonAppApplication) applicationContext);
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f64298g;
        j jVar = new j(fVar.t(), dVar2.b(this.f64300i, str, fVar.u()));
        if (!kotlin.jvm.internal.m.J(getApplicationContext())) {
            return Unit.f87273a;
        }
        Object objD = n.D(com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), new RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1(null, this, jVar), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
