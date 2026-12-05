package in.swiggy.android.feature.ozone;

import androidx.navigation3.ui.j;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49679a;
    public final /* synthetic */ n b;

    public /* synthetic */ b(n nVar, int i2) {
        this.f49679a = i2;
        this.b = nVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, d dVar) throws Throwable {
        int i2 = this.f49679a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = nVar.collect(new j(hVar, 22), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            default:
                Object objCollect2 = nVar.collect(new j(hVar, 23), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }
}
