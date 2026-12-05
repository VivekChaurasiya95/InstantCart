package in.swiggy.android.track.viewmodels.v3.directions;

import defpackage.e;
import in.swiggy.koordinates.compass.directions.api.models.b;
import in.swiggy.koordinates.compass.directions.api.models.swiggy.l;
import in.swiggy.koordinates.compass.directions.api.models.swiggy.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.koordinates.compass.directions.dataSource.storage.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f67855a;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(l lVar, ContinuationImpl continuationImpl) {
        DirectionsUtils$provideSwiggyApi$1$getDirections$1 directionsUtils$provideSwiggyApi$1$getDirections$1;
        if (continuationImpl instanceof DirectionsUtils$provideSwiggyApi$1$getDirections$1) {
            directionsUtils$provideSwiggyApi$1$getDirections$1 = (DirectionsUtils$provideSwiggyApi$1$getDirections$1) continuationImpl;
            int i2 = directionsUtils$provideSwiggyApi$1$getDirections$1.f67854c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                directionsUtils$provideSwiggyApi$1$getDirections$1.f67854c = i2 - Integer.MIN_VALUE;
            } else {
                directionsUtils$provideSwiggyApi$1$getDirections$1 = new DirectionsUtils$provideSwiggyApi$1$getDirections$1(this, continuationImpl);
            }
        } else {
            directionsUtils$provideSwiggyApi$1$getDirections$1 = new DirectionsUtils$provideSwiggyApi$1$getDirections$1(this, continuationImpl);
        }
        Object objA = directionsUtils$provideSwiggyApi$1$getDirections$1.f67853a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = directionsUtils$provideSwiggyApi$1$getDirections$1.f67854c;
        try {
            if (i3 == 0) {
                kotlin.l.b(objA);
                in.swiggy.android.track.viewmodels.v3.directions.api.a aVar = (in.swiggy.android.track.viewmodels.v3.directions.api.a) this.f67855a;
                directionsUtils$provideSwiggyApi$1$getDirections$1.f67854c = 1;
                objA = aVar.a(lVar, directionsUtils$provideSwiggyApi$1$getDirections$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objA);
            }
            Response response = (Response) objA;
            o oVar = (o) response.body();
            String strMessage = response.message();
            if (response.isSuccessful() && oVar != null) {
                return new b(oVar);
            }
            strMessage.getClass();
            return new in.swiggy.koordinates.compass.directions.api.models.a(strMessage);
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "API Failure";
            }
            return new in.swiggy.koordinates.compass.directions.api.models.a(message);
        }
    }
}
