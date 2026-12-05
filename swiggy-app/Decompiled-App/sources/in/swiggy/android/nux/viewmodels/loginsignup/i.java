package in.swiggy.android.nux.viewmodels.loginsignup;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61066a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    public /* synthetic */ i(kotlinx.coroutines.flow.g gVar, int i2) {
        this.f61066a = i2;
        this.b = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        int i2 = this.f61066a;
        kotlinx.coroutines.flow.g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = gVar.collect(new h(hVar, 0), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            default:
                Object objCollect2 = ((i) gVar).collect(new h(hVar, 1), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }
}
