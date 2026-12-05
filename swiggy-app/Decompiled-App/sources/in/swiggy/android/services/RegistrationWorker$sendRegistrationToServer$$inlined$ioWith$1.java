package in.swiggy.android.services;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.apiinterface.ISpnsApi;
import in.swiggy.android.tejas.oldapi.network.requests.j;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1", f = "RegistrationWorker.kt", l = {67}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64307a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RegistrationWorker f64308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f64309d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1(kotlin.coroutines.d dVar, RegistrationWorker registrationWorker, j jVar) {
        super(2, dVar);
        this.f64308c = registrationWorker;
        this.f64309d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1 registrationWorker$sendRegistrationToServer$$inlined$ioWith$1 = new RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1(dVar, this.f64308c, this.f64309d);
        registrationWorker$sendRegistrationToServer$$inlined$ioWith$1.b = obj;
        return registrationWorker$sendRegistrationToServer$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RegistrationWorker$sendRegistrationToServer$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String statusMessage;
        Integer statusCode;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64307a;
        RegistrationWorker registrationWorker = this.f64308c;
        try {
            if (i2 == 0) {
                l.b(obj);
                ISpnsApi iSpnsApi = registrationWorker.f64302k;
                j jVar = this.f64309d;
                this.b = null;
                this.f64307a = 1;
                obj = iSpnsApi.registerDeviceSPNS(jVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            Response response = (Response) obj;
            if (!response.isSuccessful()) {
                in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                HashMap map = new HashMap();
                if (bVar != null && (statusCode = bVar.getStatusCode()) != null) {
                    map.put("status_code", new Integer(statusCode.intValue()));
                }
                if (bVar != null && (statusMessage = bVar.getStatusMessage()) != null) {
                    map.put("status_message", statusMessage);
                }
                registrationWorker.f64301j.i(map, "registration_worker_trace", "fcm_token_update_failed");
            }
        } catch (Exception e2) {
            w.l("RegIntentService", e2);
        }
        return Unit.f87273a;
    }
}
