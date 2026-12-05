package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88071a;
    public final /* synthetic */ g b;

    public /* synthetic */ s(g gVar, int i2) {
        this.f88071a = i2;
        this.b = gVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        switch (this.f88071a) {
            case 0:
                Object objCollect = this.b.collect(new p(new Ref$IntRef(), hVar, 2), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            default:
                Object objCollect2 = this.b.collect(new l(hVar, 1), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }
}
