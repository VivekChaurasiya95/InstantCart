package in.swiggy.android.overlay.handler;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCaseHandler", f = "OverlayUseCaseHandler.kt", l = {162}, m = "initHandlePreviousScreenOverlays", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f61287a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f61290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f61291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61292g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61291f = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61290e = obj;
        this.f61292g |= Integer.MIN_VALUE;
        return this.f61291f.e(null, null, this);
    }
}
