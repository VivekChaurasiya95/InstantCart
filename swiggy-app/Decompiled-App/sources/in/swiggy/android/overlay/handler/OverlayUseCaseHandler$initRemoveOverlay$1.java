package in.swiggy.android.overlay.handler;

import in.swiggy.android.overlay.data.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCaseHandler", f = "OverlayUseCaseHandler.kt", l = {311, 343}, m = "initRemoveOverlay", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayUseCaseHandler$initRemoveOverlay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f61299a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$IntRef f61300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f61301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f61302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f61308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f61309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f61310m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCaseHandler$initRemoveOverlay$1(e eVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61309l = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61308k = obj;
        this.f61310m |= Integer.MIN_VALUE;
        return e.c(this.f61309l, null, this);
    }
}
