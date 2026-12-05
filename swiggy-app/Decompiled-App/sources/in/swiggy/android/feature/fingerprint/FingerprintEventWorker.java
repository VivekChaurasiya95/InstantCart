package in.swiggy.android.feature.fingerprint;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.gson.reflect.TypeToken;
import com.moengage.pushbase.internal.r;
import com.newrelic.agent.android.harvest.AgentHealth;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.tns.ApiIntegrityError;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B]\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/feature/fingerprint/FingerprintEventWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/feature/fingerprint/c;", "fingerprintMessageHelper", "Lin/swiggy/android/feature/fingerprint/b;", "fingerprintHeaderHelper", "Lin/swiggy/android/tejas/feature/dataplatform/b;", "dataPlatformManager", "Lin/swiggy/android/commons/utils/contextservice/c;", "contextService", "Lin/swiggy/android/analytics/newrelic/b;", "newRelic", "Lin/swiggy/android/feature/fingerprint/a;", "appIntegrityApiStore", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/feature/fingerprint/c;Lin/swiggy/android/feature/fingerprint/b;Lin/swiggy/android/tejas/feature/dataplatform/b;Lin/swiggy/android/commons/utils/contextservice/c;Lin/swiggy/android/analytics/newrelic/b;Lin/swiggy/android/feature/fingerprint/a;Landroid/content/SharedPreferences;)V", "in/swiggy/android/feature/home/bookinghud/f", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FingerprintEventWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f48790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f48791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f48792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f48793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dataplatform.b f48794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f48796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f48797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f48798m;
    public final Lazy n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprintEventWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull c cVar, @NotNull b bVar, @NotNull in.swiggy.android.tejas.feature.dataplatform.b bVar2, @NotNull in.swiggy.android.commons.utils.contextservice.c cVar2, @NotNull in.swiggy.android.analytics.newrelic.b bVar3, @NotNull a aVar2, @NotNull SharedPreferences sharedPreferences) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        aVar.getClass();
        cVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        cVar2.getClass();
        bVar3.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f48790e = context;
        this.f48791f = aVar;
        this.f48792g = cVar;
        this.f48793h = bVar;
        this.f48794i = bVar2;
        this.f48795j = cVar2;
        this.f48796k = bVar3;
        this.f48797l = aVar2;
        this.f48798m = sharedPreferences;
        this.n = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 23));
    }

    public final void a(in.swiggy.android.tejas.feature.dataplatform.model.a aVar, int i2, Throwable th) {
        if (th instanceof IOException) {
            if (((in.swiggy.android.commons.utils.contextservice.b) this.f48795j).J()) {
                w.i("FingerprintEventWorker", "IOException", th);
                r rVar = new r(this, th, i2, 13);
                if (i2 < 3) {
                    d(aVar, i2 + 1);
                    rVar.invoke();
                    return;
                }
                return;
            }
            return;
        }
        if (!(th instanceof RuntimeException)) {
            w.i("FingerprintEventWorker", AgentHealth.DEFAULT_KEY, th);
            b(1, LogLevel.EXCEPTION, th.toString(), false);
        } else {
            Throwable cause = th.getCause();
            if (cause != null) {
                a(aVar, i2, cause);
            }
        }
    }

    public final void b(int i2, String str, String str2, boolean z) {
        str2.getClass();
        HashMap map = new HashMap();
        map.put("type", str);
        map.put("message", str2);
        map.put("is_retry", Boolean.valueOf(z));
        map.put("try_no", Integer.valueOf(i2));
        this.f48796k.a("retry_strategy_fingerprint", map);
    }

    public final void d(in.swiggy.android.tejas.feature.dataplatform.model.a aVar, int i2) {
        try {
            Response response = (Response) this.f48794i.a(z.c(aVar)).a();
            if (response.isSuccessful()) {
                this.f48793h.a();
                return;
            }
            int iCode = response.code();
            if (iCode != 403 && iCode != 503) {
                b(1, "code", String.valueOf(iCode), false);
            } else if (i2 < 3) {
                d(aVar, i2 + 1);
                b(i2, "code", String.valueOf(iCode), true);
            }
        } catch (Throwable th) {
            a(aVar, i2, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    @Override // androidx.work.Worker
    public final p doWork() {
        String string;
        d dVar;
        f fVar = (f) this.f48791f;
        boolean zT = fVar.T();
        c cVar = this.f48792g;
        SharedPreferences sharedPreferences = this.f48798m;
        if (zT) {
            String string2 = sharedPreferences.getString("API_INTEGRITY", "");
            if (string2 != null && string2.length() != 0) {
                try {
                    ApiIntegrityError apiIntegrityError = (ApiIntegrityError) in.swiggy.android.tejas.commons.utils.a.a().b(string2, new TypeToken<ApiIntegrityError>() { // from class: in.swiggy.android.feature.fingerprint.FingerprintEventWorker$doesPlayIntegrityExist$$inlined$fromJson$1
                    }.getType());
                    if (apiIntegrityError != null) {
                        String errorMessage = apiIntegrityError.getErrorMessage();
                        if (errorMessage == null || errorMessage.length() == 0) {
                            if (apiIntegrityError.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.FIELD_ERROR_CODE java.lang.String() == null) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    w.l("FingerprintEventWorker", e2);
                }
                if (fVar.T()) {
                    string = sharedPreferences.getString("API_INTEGRITY", "");
                    if (string == null) {
                        string = "";
                    }
                    d(cVar.a(new d(string, "")), 1);
                }
            }
            boolean zA = getInputData().a("get_play_integrity_response");
            String strB = getInputData().b("integrity_decrypt_key");
            if (strB == null) {
                strB = "";
            }
            String strB2 = getInputData().b("integrity_verify_key");
            if (strB2 == null) {
                strB2 = "";
            }
            if (zA) {
                String strK = fVar.K();
                strK.getClass();
                IntegrityManager integrityManager = (IntegrityManager) this.n.getF87262a();
                a aVar = this.f48797l;
                aVar.a(integrityManager, strK, strB, strB2);
                String strD = aVar.d();
                dVar = new d(strD != null ? strD : "", aVar.c());
            } else {
                dVar = null;
            }
            d(cVar.a(dVar), 1);
        } else if (fVar.T()) {
            string = sharedPreferences.getString("API_INTEGRITY", "");
            if (string == null) {
                string = "";
            }
            d(cVar.a(new d(string, "")), 1);
        }
        return p.b();
    }
}
