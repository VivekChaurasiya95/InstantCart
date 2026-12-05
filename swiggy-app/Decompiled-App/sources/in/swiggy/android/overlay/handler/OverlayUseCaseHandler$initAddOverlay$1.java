package in.swiggy.android.overlay.handler;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCaseHandler", f = "OverlayUseCaseHandler.kt", l = {225, 230, 232}, m = "initAddOverlay", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayUseCaseHandler$initAddOverlay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.overlay.data.c f61276a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f61280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f61281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61282h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCaseHandler$initAddOverlay$1(e eVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61281g = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61280f = obj;
        this.f61282h |= Integer.MIN_VALUE;
        return e.a(this.f61281g, null, this);
    }
}
