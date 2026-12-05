package in.swiggy.android.overlays.preSearchOverlay;

import defpackage.e;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import kotlin.Lazy;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.overlays.c f61438a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f61439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f61440d;

    public b(in.swiggy.android.overlays.c cVar, in.swiggy.android.tejas.feature.themeDrop.a aVar, Lazy lazy, in.swiggy.android.differentialapps.b bVar) {
        cVar.getClass();
        lazy.getClass();
        bVar.getClass();
        this.f61438a = cVar;
        this.b = lazy;
        this.f61439c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final l a(ContinuationImpl continuationImpl) {
        PreSearchOverlayStoreImpl$getPreSearchOverlay$1 preSearchOverlayStoreImpl$getPreSearchOverlay$1;
        if (continuationImpl instanceof PreSearchOverlayStoreImpl$getPreSearchOverlay$1) {
            preSearchOverlayStoreImpl$getPreSearchOverlay$1 = (PreSearchOverlayStoreImpl$getPreSearchOverlay$1) continuationImpl;
            int i2 = preSearchOverlayStoreImpl$getPreSearchOverlay$1.f61437c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                preSearchOverlayStoreImpl$getPreSearchOverlay$1.f61437c = i2 - Integer.MIN_VALUE;
            } else {
                preSearchOverlayStoreImpl$getPreSearchOverlay$1 = new PreSearchOverlayStoreImpl$getPreSearchOverlay$1(this, continuationImpl);
            }
        } else {
            preSearchOverlayStoreImpl$getPreSearchOverlay$1 = new PreSearchOverlayStoreImpl$getPreSearchOverlay$1(this, continuationImpl);
        }
        Object obj = preSearchOverlayStoreImpl$getPreSearchOverlay$1.f61436a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = preSearchOverlayStoreImpl$getPreSearchOverlay$1.f61437c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (this.f61440d) {
                return null;
            }
            this.f61439c.getClass();
            return null;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        ((Boolean) obj).getClass();
        return null;
    }
}
