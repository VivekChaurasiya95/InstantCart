package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34991a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    public /* synthetic */ h1(kotlinx.coroutines.flow.g gVar, int i2) {
        this.f34991a = i2;
        this.b = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        int i2 = this.f34991a;
        kotlinx.coroutines.flow.g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = gVar.collect(new g1(hVar, 0), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = gVar.collect(new g1(hVar, 1), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            case 2:
                Object objCollect3 = gVar.collect(new g1(hVar, 5), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
            case 3:
                Object objCollect4 = gVar.collect(new g1(hVar, 6), dVar);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : Unit.f87273a;
            default:
                Object objCollect5 = ((kotlinx.coroutines.flow.e0) gVar).f87960a.collect(new g1(hVar, 4), dVar);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : Unit.f87273a;
        }
    }
}
