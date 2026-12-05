package in.swiggy.android.track.v4.service.extension.maps;

import com.google.android.gms.maps.model.LatLngBounds;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.track.v4.service.s;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.extension.maps.TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1", f = "TrackMapServicePathPolylineExtension.kt", l = {49}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67229a;
    public final /* synthetic */ in.swiggy.koordinates.compass.directions.data.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f67230c;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.service.extension.maps.TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function1<LatLngBounds, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LatLngBounds latLngBounds = (LatLngBounds) obj;
            latLngBounds.getClass();
            s sVar = (s) this.f87417a;
            sVar.getClass();
            g.b(sVar, latLngBounds, true, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 8);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1(in.swiggy.koordinates.compass.directions.data.a aVar, s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f67230c = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1(this.b, this.f67230c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67229a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
            s sVar = this.f67230c;
            ArrayList arrayList = sVar.K;
            com.google.android.gms.maps.model.e eVar = sVar.o;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1, sVar, g.class, "invokeAnimateGoogleCamera", "invokeAnimateGoogleCamera(Lin/swiggy/android/track/v4/service/TrackMapHandlerService;Lcom/google/android/gms/maps/model/LatLngBounds;I)V", 1);
            this.f67229a = 1;
            if (bVar.f(this.b, 600L, arrayList, eVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
