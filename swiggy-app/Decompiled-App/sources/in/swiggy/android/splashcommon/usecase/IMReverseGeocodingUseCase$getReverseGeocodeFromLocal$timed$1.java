package in.swiggy.android.splashcommon.usecase;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.koordinates.core.e;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.usecase.IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1", f = "IMReverseGeocodingUseCase.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/splashcommon/usecase/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/splashcommon/usecase/c;"}, k = 3, mv = {2, 2, 0})
final class IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64549a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f64550c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1(b bVar, LatLng latLng, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f64550c = latLng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1(this.b, this.f64550c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        e eVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64549a;
        b bVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f64549a = 1;
            Type type = b.f64562h;
            obj = bVar.d(this);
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
        List list = (List) obj;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            eVar = ((d) next).b.f85047a;
        } while (b0.D(this.f64550c, new LatLng(eVar.f85061a, eVar.b)) > ((Number) bVar.f64568g.getF87262a()).intValue());
        d dVar = (d) next;
        return new c(dVar != null ? dVar.b : null, list.size(), true);
    }
}
