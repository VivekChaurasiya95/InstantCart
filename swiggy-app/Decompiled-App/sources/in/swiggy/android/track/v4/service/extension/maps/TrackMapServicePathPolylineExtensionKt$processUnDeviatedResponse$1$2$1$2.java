package in.swiggy.android.track.v4.service.extension.maps;

import com.google.android.gms.maps.model.LatLngBounds;
import in.swiggy.android.swiggylocation.animator.PolyLineAnimator;
import in.swiggy.android.track.v4.service.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.extension.maps.TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$1$2$1$2", f = "TrackMapServicePathPolylineExtension.kt", l = {116}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$1$2$1$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67231a;
    public final /* synthetic */ com.google.android.gms.maps.model.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f67232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f67233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.directions.data.a f67234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LatLngBounds f67235f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$1$2$1$2(com.google.android.gms.maps.model.g gVar, ArrayList arrayList, s sVar, in.swiggy.koordinates.compass.directions.data.a aVar, LatLngBounds latLngBounds, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f67232c = arrayList;
        this.f67233d = sVar;
        this.f67234e = aVar;
        this.f67235f = latLngBounds;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$1$2$1$2(this.b, this.f67232c, this.f67233d, this.f67234e, this.f67235f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$1$2$1$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67231a;
        if (i2 == 0) {
            l.b(obj);
            this.f67231a = 1;
            if (n.l(400L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        com.google.android.gms.maps.model.g gVar = this.b;
        if (gVar != null) {
            PolyLineAnimator polyLineAnimator = new PolyLineAnimator(gVar, (List) this.f67232c.get(0), 1200);
            s sVar = this.f67233d;
            polyLineAnimator.a(new f(sVar, gVar, this.f67234e, this.f67235f, 1));
            sVar.J = gVar;
        }
        return Unit.f87273a;
    }
}
