package in.swiggy.android.instamart_tooltip_kit;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.ToolTipPageLevelHandler", f = "ToolTipPageLevelHandler.kt", l = {65, 66, 68}, m = "collectCandidates", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ToolTipPageLevelHandler$collectCandidates$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f54303a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f54305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f54306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54307f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolTipPageLevelHandler$collectCandidates$1(e1 e1Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54306e = e1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54305d = obj;
        this.f54307f |= Integer.MIN_VALUE;
        return e1.a(this.f54306e, 0L, null, this);
    }
}
