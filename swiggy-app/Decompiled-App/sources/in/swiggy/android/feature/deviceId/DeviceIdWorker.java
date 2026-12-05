package in.swiggy.android.feature.deviceId;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.n;
import androidx.work.p;
import com.swiggy.app.core.deviceid.lib.info.h1;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.interfaces.a;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.tns.IFnaApi;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.core.e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/feature/deviceId/DeviceIdWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/tejas/feature/tns/IFnaApi;", "iFnaApi", "Lin/swiggy/android/commons/utils/contextservice/c;", "contextService", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/koordinates/compass/core/b;", "locationContext", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/tejas/feature/tns/IFnaApi;Lin/swiggy/android/commons/utils/contextservice/c;Landroid/content/SharedPreferences;Lin/swiggy/koordinates/compass/core/b;Lin/swiggy/android/repositories/interfaces/a;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeviceIdWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f48502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFnaApi f48503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f48504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f48505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f48506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f48507l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceIdWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull IFnaApi iFnaApi, @NotNull c cVar, @NotNull SharedPreferences sharedPreferences, @NotNull b bVar, @NotNull a aVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        iFnaApi.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        aVar.getClass();
        this.f48502g = context;
        this.f48503h = iFnaApi;
        this.f48504i = cVar;
        this.f48505j = sharedPreferences;
        this.f48506k = bVar;
        this.f48507l = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
    
        if (e((java.lang.String) r15, r1) == r2) goto L49;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(d dVar) throws Throwable {
        DeviceIdWorker$doWork$1 deviceIdWorker$doWork$1;
        e eVar;
        e eVar2;
        b bVar = this.f48506k;
        if (dVar instanceof DeviceIdWorker$doWork$1) {
            deviceIdWorker$doWork$1 = (DeviceIdWorker$doWork$1) dVar;
            int i2 = deviceIdWorker$doWork$1.f48509c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceIdWorker$doWork$1.f48509c = i2 - Integer.MIN_VALUE;
            } else {
                deviceIdWorker$doWork$1 = new DeviceIdWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            deviceIdWorker$doWork$1 = new DeviceIdWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objA = deviceIdWorker$doWork$1.f48508a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = deviceIdWorker$doWork$1.f48509c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(objA);
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(objA);
                }
                return p.b();
            }
            l.b(objA);
            Map mapD = d();
            CharSequence charSequence = (CharSequence) mapD.get("sessionId");
            if (charSequence != null && charSequence.length() != 0) {
                j jVar = (j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue();
                in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
                com.swiggy.app.core.deviceid.lib.j jVar2 = new com.swiggy.app.core.deviceid.lib.j(this.f48502g, new h1((jVar == null || (eVar2 = jVar.f84864a) == null) ? null : String.valueOf(eVar2.f85061a), (jVar == null || (eVar = jVar.f84864a) == null) ? null : String.valueOf(eVar.b), null), new h1(aVar != null ? String.valueOf(aVar.f84847a.f85061a) : null, aVar != null ? String.valueOf(aVar.f84847a.b) : null, String.valueOf(aVar != null ? new Double(aVar.b) : null)));
                Map mapC = p0.c();
                deviceIdWorker$doWork$1.f48509c = 1;
                objA = jVar2.a(mapD, mapC, deviceIdWorker$doWork$1);
                if (objA == obj) {
                }
                return obj;
            }
            return getRunAttemptCount() >= 3 ? new m() : new n();
            deviceIdWorker$doWork$1.f48509c = 2;
        } catch (Exception e2) {
            w.l("DeviceIdWorker", e2);
            return new m();
        }
    }

    public final Map d() {
        String string = this.f48505j.getString("API_INTEGRITY", "");
        String strValueOf = String.valueOf(kotlin.jvm.internal.m.I(((in.swiggy.android.commons.utils.contextservice.b) this.f48504i).E(), "in.swiggy.deliveryapp"));
        a aVar = this.f48507l;
        return p0.g(new Pair("sessionId", ((f) aVar).G()), new Pair(CLConstants.SALT_FIELD_DEVICE_ID, ((f) aVar).u()), new Pair("customerId", ((f) aVar).t()), new Pair("googlePlayIntegrity", string != null ? string : ""), new Pair("isDxAppInstalled", strValueOf));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0048 -> B:20:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.lang.String r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof in.swiggy.android.feature.deviceId.DeviceIdWorker$retryRequests$1
            if (r0 == 0) goto L13
            r0 = r7
            in.swiggy.android.feature.deviceId.DeviceIdWorker$retryRequests$1 r0 = (in.swiggy.android.feature.deviceId.DeviceIdWorker$retryRequests$1) r0
            int r1 = r0.f48513e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48513e = r1
            goto L18
        L13:
            in.swiggy.android.feature.deviceId.DeviceIdWorker$retryRequests$1 r0 = new in.swiggy.android.feature.deviceId.DeviceIdWorker$retryRequests$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f48511c
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f48513e
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2b
            int r6 = r0.b
            java.lang.String r2 = r0.f48510a
            kotlin.l.b(r7)
            goto L4b
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L32:
            kotlin.l.b(r7)
            r7 = 0
            r4 = r7
            r7 = r6
            r6 = r4
        L39:
            if (r6 >= r3) goto L57
            r0.f48510a = r7
            r0.b = r6
            r0.f48513e = r3
            java.lang.Object r2 = r5.g(r7, r0)
            if (r2 != r1) goto L48
            return r1
        L48:
            r4 = r2
            r2 = r7
            r7 = r4
        L4b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L54
            goto L57
        L54:
            int r6 = r6 + r3
            r7 = r2
            goto L39
        L57:
            kotlin.Unit r5 = kotlin.Unit.f87273a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.deviceId.DeviceIdWorker.e(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, ContinuationImpl continuationImpl) {
        DeviceIdWorker$sendDataToServer$1 deviceIdWorker$sendDataToServer$1;
        if (continuationImpl instanceof DeviceIdWorker$sendDataToServer$1) {
            deviceIdWorker$sendDataToServer$1 = (DeviceIdWorker$sendDataToServer$1) continuationImpl;
            int i2 = deviceIdWorker$sendDataToServer$1.f48515c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceIdWorker$sendDataToServer$1.f48515c = i2 - Integer.MIN_VALUE;
            } else {
                deviceIdWorker$sendDataToServer$1 = new DeviceIdWorker$sendDataToServer$1(this, continuationImpl);
            }
        } else {
            deviceIdWorker$sendDataToServer$1 = new DeviceIdWorker$sendDataToServer$1(this, continuationImpl);
        }
        Object objSendDeviceIdSignals = deviceIdWorker$sendDataToServer$1.f48514a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = deviceIdWorker$sendDataToServer$1.f48515c;
        if (i3 == 0) {
            l.b(objSendDeviceIdSignals);
            if (!kotlin.jvm.internal.m.J(this.f48502g)) {
                return Boolean.FALSE;
            }
            RequestBody requestBodyCreate = RequestBody.INSTANCE.create(str, MediaType.INSTANCE.parse("application/json; charset=utf-8"));
            deviceIdWorker$sendDataToServer$1.f48515c = 1;
            objSendDeviceIdSignals = this.f48503h.sendDeviceIdSignals(requestBodyCreate, deviceIdWorker$sendDataToServer$1);
            if (objSendDeviceIdSignals == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objSendDeviceIdSignals);
        }
        return Boolean.valueOf(((Response) objSendDeviceIdSignals).isSuccessful());
    }
}
