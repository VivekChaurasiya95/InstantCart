package in.swiggy.android.compass.reverseGeocode;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f33099a;

    public q(d dVar) {
        this.f33099a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(in.swiggy.koordinates.core.e eVar, String str, ContinuationImpl continuationImpl) {
        ReverseGeocodeManager$getReverseGeocode$1 reverseGeocodeManager$getReverseGeocode$1;
        List list;
        if (continuationImpl instanceof ReverseGeocodeManager$getReverseGeocode$1) {
            reverseGeocodeManager$getReverseGeocode$1 = (ReverseGeocodeManager$getReverseGeocode$1) continuationImpl;
            int i2 = reverseGeocodeManager$getReverseGeocode$1.f33076c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reverseGeocodeManager$getReverseGeocode$1.f33076c = i2 - Integer.MIN_VALUE;
            } else {
                reverseGeocodeManager$getReverseGeocode$1 = new ReverseGeocodeManager$getReverseGeocode$1(this, continuationImpl);
            }
        } else {
            reverseGeocodeManager$getReverseGeocode$1 = new ReverseGeocodeManager$getReverseGeocode$1(this, continuationImpl);
        }
        ReverseGeocodeManager$getReverseGeocode$1 reverseGeocodeManager$getReverseGeocode$2 = reverseGeocodeManager$getReverseGeocode$1;
        Object objB = reverseGeocodeManager$getReverseGeocode$2.f33075a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = reverseGeocodeManager$getReverseGeocode$2.f33076c;
        if (i3 == 0) {
            kotlin.l.b(objB);
            String str2 = eVar.f85061a + "," + eVar.b;
            reverseGeocodeManager$getReverseGeocode$2.f33076c = 1;
            objB = this.f33099a.b(str2, str, "swiggy-consumer-android", true, reverseGeocodeManager$getReverseGeocode$2);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objB);
        }
        t tVar = (t) ((Response) objB).body();
        return (tVar == null || (list = tVar.f33103c) == null) ? EmptyList.f87280a : list;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(String str, c0 c0Var, ContinuationImpl continuationImpl) {
        ReverseGeocodeManager$getReverseGeocode$2 reverseGeocodeManager$getReverseGeocode$2;
        List list;
        if (continuationImpl instanceof ReverseGeocodeManager$getReverseGeocode$2) {
            reverseGeocodeManager$getReverseGeocode$2 = (ReverseGeocodeManager$getReverseGeocode$2) continuationImpl;
            int i2 = reverseGeocodeManager$getReverseGeocode$2.f33078c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reverseGeocodeManager$getReverseGeocode$2.f33078c = i2 - Integer.MIN_VALUE;
            } else {
                reverseGeocodeManager$getReverseGeocode$2 = new ReverseGeocodeManager$getReverseGeocode$2(this, continuationImpl);
            }
        } else {
            reverseGeocodeManager$getReverseGeocode$2 = new ReverseGeocodeManager$getReverseGeocode$2(this, continuationImpl);
        }
        ReverseGeocodeManager$getReverseGeocode$2 reverseGeocodeManager$getReverseGeocode$3 = reverseGeocodeManager$getReverseGeocode$2;
        Object objA = reverseGeocodeManager$getReverseGeocode$3.f33077a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = reverseGeocodeManager$getReverseGeocode$3.f33078c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            String str2 = c0Var.f33084c;
            reverseGeocodeManager$getReverseGeocode$3.f33078c = 1;
            objA = this.f33099a.a(str, str2, "swiggy-consumer-android", true, reverseGeocodeManager$getReverseGeocode$3);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        t tVar = (t) ((Response) objA).body();
        return (tVar == null || (list = tVar.f33103c) == null) ? EmptyList.f87280a : list;
    }
}
