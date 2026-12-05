package in.swiggy.android.dodigitalmenu.usecase;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46243a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    public /* synthetic */ c(kotlinx.coroutines.flow.g gVar, int i2) {
        this.f46243a = i2;
        this.b = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f46243a;
        kotlinx.coroutines.flow.g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = ((n) gVar).collect(new b(hVar, 0), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = ((n) gVar).collect(new b(hVar, 3), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            case 2:
                Object objCollect3 = ((n) gVar).collect(new b(hVar, 4), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
            default:
                Object objCollect4 = ((coil.compose.h) gVar).collect(new b(hVar, 2), dVar);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : Unit.f87273a;
        }
    }
}
