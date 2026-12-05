package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", f = "PlatformSelectionBehaviors.android.kt", l = {369, 380}, m = "classifyText-M8tDOmk", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PlatformSelectionBehaviorsImpl$classifyText$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f5043a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f5044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f5047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5048g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformSelectionBehaviorsImpl$classifyText$1(p pVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f5047f = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5046e = obj;
        this.f5048g |= Integer.MIN_VALUE;
        return p.a(this.f5047f, null, 0L, null, this);
    }
}
