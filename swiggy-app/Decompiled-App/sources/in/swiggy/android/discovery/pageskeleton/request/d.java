package in.swiggy.android.discovery.pageskeleton.request;

import androidx.compose.animation.n;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42055a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42057d;

    public /* synthetic */ d(kotlinx.coroutines.flow.g gVar, Object obj, Object obj2, int i2) {
        this.f42055a = i2;
        this.b = gVar;
        this.f42056c = obj;
        this.f42057d = obj2;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f42055a;
        Object obj = this.f42057d;
        Object obj2 = this.f42056c;
        kotlinx.coroutines.flow.g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = ((q) gVar).collect(new n(5, hVar, (f) obj2, (c) obj), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            default:
                Object objCollect2 = ((f0) gVar).collect(new n(9, hVar, (org.mobilenativefoundation.store.store5.impl.a) obj2, obj), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }
}
