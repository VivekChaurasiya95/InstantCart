package androidx.compose.ui.viewinterop;

import androidx.compose.ui.layout.r1;
import androidx.compose.ui.node.c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FocusTargetInteropNode$retrievePinnableContainer$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f8772c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusTargetInteropNode$retrievePinnableContainer$1(Ref$ObjectRef ref$ObjectRef, m mVar) {
        super(0);
        this.b = ref$ObjectRef;
        this.f8772c = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.b.f87429a = c0.a(this.f8772c, r1.f7694a);
        return Unit.f87273a;
    }
}
