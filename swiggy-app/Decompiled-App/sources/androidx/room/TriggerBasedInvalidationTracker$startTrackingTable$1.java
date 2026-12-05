package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {323, 328}, m = "startTrackingTable")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TriggerBasedInvalidationTracker$startTrackingTable$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g0 f11645a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f11647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f11651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g0 f11652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11653j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$startTrackingTable$1(g0 g0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11652i = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11651h = obj;
        this.f11653j |= Integer.MIN_VALUE;
        return g0.c(this.f11652i, null, 0, this);
    }
}
