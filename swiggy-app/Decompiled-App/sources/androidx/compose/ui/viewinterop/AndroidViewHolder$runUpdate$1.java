package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.q1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AndroidViewHolder$runUpdate$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$runUpdate$1(c cVar) {
        super(0);
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c cVar = this.b;
        if (cVar.f8779e && cVar.isAttachedToWindow() && cVar.getView().getParent() == cVar) {
            q1 snapshotObserver = cVar.getSnapshotObserver();
            snapshotObserver.f7864a.d(cVar.getUpdate(), cVar, AndroidViewHolder$Companion$OnCommitAffectingUpdate$1.b);
        }
        return Unit.f87273a;
    }
}
