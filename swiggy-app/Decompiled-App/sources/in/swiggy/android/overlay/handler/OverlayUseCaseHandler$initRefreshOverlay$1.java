package in.swiggy.android.overlay.handler;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCaseHandler", f = "OverlayUseCaseHandler.kt", l = {404}, m = "initRefreshOverlay", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayUseCaseHandler$initRefreshOverlay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f61293a;
    public Map.Entry b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f61294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f61296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f61297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61298g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCaseHandler$initRefreshOverlay$1(e eVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61297f = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61296e = obj;
        this.f61298g |= Integer.MIN_VALUE;
        return e.b(this.f61297f, this);
    }
}
