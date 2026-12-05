package coil.compose;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13089a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    public /* synthetic */ h(kotlinx.coroutines.flow.g gVar, int i2) {
        this.f13089a = i2;
        this.b = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        switch (this.f13089a) {
            case 0:
                Object objCollect = this.b.collect(new androidx.navigation3.ui.j(hVar, 3), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = this.b.collect(new androidx.navigation3.ui.j(hVar, 4), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            case 2:
                Object objCollect3 = this.b.collect(new androidx.navigation3.ui.j(hVar, 10), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
            case 3:
                Object objCollect4 = this.b.collect(new androidx.navigation3.ui.j(hVar, 12), dVar);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : Unit.f87273a;
            case 4:
                Object objCollect5 = this.b.collect(new androidx.navigation3.ui.j(hVar, 13), dVar);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : Unit.f87273a;
            case 5:
                Object objCollect6 = this.b.collect(new androidx.navigation3.ui.j(hVar, 14), dVar);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : Unit.f87273a;
            case 6:
                Object objCollect7 = this.b.collect(new androidx.navigation3.ui.j(hVar, 16), dVar);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : Unit.f87273a;
            case 7:
                Object objCollect8 = this.b.collect(new androidx.navigation3.ui.j(hVar, 18), dVar);
                return objCollect8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect8 : Unit.f87273a;
            case 8:
                Object objCollect9 = this.b.collect(new androidx.navigation3.ui.j(hVar, 19), dVar);
                return objCollect9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect9 : Unit.f87273a;
            case 9:
                Object objCollect10 = this.b.collect(new androidx.navigation3.ui.j(hVar, 20), dVar);
                return objCollect10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect10 : Unit.f87273a;
            case 10:
                Object objCollect11 = this.b.collect(new androidx.navigation3.ui.j(hVar, 21), dVar);
                return objCollect11 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect11 : Unit.f87273a;
            case 11:
                Object objCollect12 = this.b.collect(new androidx.navigation3.ui.j(hVar, 25), dVar);
                return objCollect12 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect12 : Unit.f87273a;
            case 12:
                Object objCollect13 = this.b.collect(new androidx.navigation3.ui.j(hVar, 26), dVar);
                return objCollect13 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect13 : Unit.f87273a;
            case 13:
                Object objCollect14 = this.b.collect(new androidx.navigation3.ui.j(hVar, 27), dVar);
                return objCollect14 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect14 : Unit.f87273a;
            case 14:
                Object objCollect15 = this.b.collect(new androidx.navigation3.ui.j(hVar, 28), dVar);
                return objCollect15 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect15 : Unit.f87273a;
            case 15:
                Object objCollect16 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 0), dVar);
                return objCollect16 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect16 : Unit.f87273a;
            case 16:
                Object objCollect17 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 3), dVar);
                return objCollect17 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect17 : Unit.f87273a;
            case 17:
                Object objCollect18 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 5), dVar);
                return objCollect18 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect18 : Unit.f87273a;
            case 18:
                Object objCollect19 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 7), dVar);
                return objCollect19 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect19 : Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object objCollect20 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 10), dVar);
                return objCollect20 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect20 : Unit.f87273a;
            case 20:
                Object objCollect21 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 12), dVar);
                return objCollect21 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect21 : Unit.f87273a;
            case 21:
                Object objCollect22 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 15), dVar);
                return objCollect22 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect22 : Unit.f87273a;
            case 22:
                Object objCollect23 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 17), dVar);
                return objCollect23 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect23 : Unit.f87273a;
            case 23:
                Object objCollect24 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 19), dVar);
                return objCollect24 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect24 : Unit.f87273a;
            case 24:
                Object objCollect25 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 21), dVar);
                return objCollect25 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect25 : Unit.f87273a;
            default:
                Object objCollect26 = this.b.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 23), dVar);
                return objCollect26 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect26 : Unit.f87273a;
        }
    }
}
