package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {342}, m = "stopTrackingTable")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TriggerBasedInvalidationTracker$stopTrackingTable$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f11654a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f11655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f11658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f11659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11660h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$stopTrackingTable$1(g0 g0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11659g = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11658f = obj;
        this.f11660h |= Integer.MIN_VALUE;
        return g0.d(this.f11659g, null, 0, this);
    }
}
