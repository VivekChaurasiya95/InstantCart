package androidx.work.impl.workers;

import androidx.navigation3.ui.j;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12819a;
    public final /* synthetic */ q b;

    public /* synthetic */ a(q qVar, int i2) {
        this.f12819a = i2;
        this.b = qVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, d dVar) {
        int i2 = this.f12819a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = qVar.collect(new j(hVar, 2), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            default:
                Object objCollect2 = qVar.collect(new in.swiggy.android.imCart.crouton.compose.g(hVar, 24), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }
}
