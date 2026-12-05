package androidx.work.impl.model;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12666a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    public /* synthetic */ t(kotlinx.coroutines.flow.g gVar, int i2) {
        this.f12666a = i2;
        this.b = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        int i2 = this.f12666a;
        int i3 = 1;
        int i4 = 8;
        kotlinx.coroutines.flow.g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = ((androidx.room.coroutines.g) gVar).collect(new androidx.navigation3.ui.j(hVar, i3), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = ((e0) gVar).f87960a.collect(new androidx.navigation3.ui.j(hVar, i4), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            case 2:
                Object objCollect3 = ((kotlinx.coroutines.flow.s) gVar).collect(new androidx.navigation3.ui.j(hVar, 29), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
            case 3:
                Object objCollect4 = ((kotlinx.coroutines.flow.z) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 1), dVar);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : Unit.f87273a;
            case 4:
                Object objCollect5 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 4), dVar);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : Unit.f87273a;
            case 5:
                Object objCollect6 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 6), dVar);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : Unit.f87273a;
            case 6:
                Object objCollect7 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 8), dVar);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : Unit.f87273a;
            case 7:
                Object objCollect8 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 11), dVar);
                return objCollect8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect8 : Unit.f87273a;
            case 8:
                Object objCollect9 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 13), dVar);
                return objCollect9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect9 : Unit.f87273a;
            case 9:
                Object objCollect10 = ((kotlinx.coroutines.flow.z) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 16), dVar);
                return objCollect10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect10 : Unit.f87273a;
            case 10:
                Object objCollect11 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 18), dVar);
                return objCollect11 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect11 : Unit.f87273a;
            default:
                Object objCollect12 = ((coil.compose.h) gVar).collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 20), dVar);
                return objCollect12 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect12 : Unit.f87273a;
        }
    }
}
