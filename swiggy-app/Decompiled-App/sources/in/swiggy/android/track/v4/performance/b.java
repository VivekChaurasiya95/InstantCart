package in.swiggy.android.track.v4.performance;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.g;
import in.swiggy.android.track.v4.network.TrackApis;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f66924a;
    public d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.wibmo.threeds2.sdk.impl.b f66925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f66926d;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f66924a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object a(b bVar, TrackApis trackApis, e eVar, ContinuationImpl continuationImpl) {
        TrackInitialLoadCoordinator$executeRequest$1 trackInitialLoadCoordinator$executeRequest$1;
        if (continuationImpl instanceof TrackInitialLoadCoordinator$executeRequest$1) {
            trackInitialLoadCoordinator$executeRequest$1 = (TrackInitialLoadCoordinator$executeRequest$1) continuationImpl;
            int i2 = trackInitialLoadCoordinator$executeRequest$1.f66914c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackInitialLoadCoordinator$executeRequest$1.f66914c = i2 - Integer.MIN_VALUE;
            } else {
                trackInitialLoadCoordinator$executeRequest$1 = new TrackInitialLoadCoordinator$executeRequest$1(bVar, continuationImpl);
            }
        } else {
            trackInitialLoadCoordinator$executeRequest$1 = new TrackInitialLoadCoordinator$executeRequest$1(bVar, continuationImpl);
        }
        TrackInitialLoadCoordinator$executeRequest$1 trackInitialLoadCoordinator$executeRequest$2 = trackInitialLoadCoordinator$executeRequest$1;
        Object trackOrderData = trackInitialLoadCoordinator$executeRequest$2.f66913a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackInitialLoadCoordinator$executeRequest$2.f66914c;
        try {
            if (i3 == 0) {
                l.b(trackOrderData);
                String str = eVar.f66931a;
                TrackOrderType trackOrderType = eVar.b;
                in.swiggy.android.track.v4.repository.f fVar = eVar.f66932c;
                String str2 = eVar.f66933d;
                trackInitialLoadCoordinator$executeRequest$2.f66914c = 1;
                trackOrderData = trackApis.getTrackOrderData(str, trackOrderType, fVar, str2, trackInitialLoadCoordinator$executeRequest$2);
                if (trackOrderData == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(trackOrderData);
            }
            return (in.swiggy.android.tejas.f) trackOrderData;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("TrackInitialLoadCoordinator", e3);
            String message = e3.getMessage();
            if (message == null) {
                message = "track-initial-load-prefetch-failure";
            }
            return new g(new q(message, null, null, null, null, 30), null, null, 30);
        }
    }

    public final void b(com.wibmo.threeds2.sdk.impl.b bVar) {
        bVar.b = true;
        com.wibmo.threeds2.sdk.impl.b bVar2 = this.f66925c;
        if (bVar2 == null || bVar2.f27223a != bVar.f27223a) {
            return;
        }
        this.f66925c = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00ca -> B:81:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(kotlin.jvm.functions.Function0 r13, boolean r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.track.v4.performance.b.c(kotlin.jvm.functions.Function0, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final com.wibmo.threeds2.sdk.impl.b d(d0 d0Var, e eVar, Long l2) {
        Object obj = this.f66924a.get();
        obj.getClass();
        j0 j0VarE = n.e(d0Var, in.swiggy.android.commons.utils.f.b().R0(), null, new TrackInitialLoadCoordinator$startRequest$response$1(this, (TrackApis) obj, eVar, null), 2);
        f fVar = eVar.f66934e;
        long j2 = this.f66926d + 1;
        this.f66926d = j2;
        return new com.wibmo.threeds2.sdk.impl.b(fVar, j2, j0VarE, l2);
    }
}
