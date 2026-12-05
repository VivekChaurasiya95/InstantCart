package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.node.c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TextContextMenuGestureNode$1$1 extends FunctionReferenceImpl implements Function1<androidx.compose.ui.geometry.b, Unit> {
    public TextContextMenuGestureNode$1$1(Object obj) {
        super(1, obj, j.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0);
    }

    public final void e(long j2) {
        j jVar = (j) this.receiver;
        jVar.getClass();
        androidx.compose.foundation.text.contextmenu.provider.f fVar = (androidx.compose.foundation.text.contextmenu.provider.f) c0.a(jVar, androidx.compose.foundation.text.contextmenu.provider.g.f4681a);
        if (fVar == null) {
            return;
        }
        kotlinx.coroutines.n.w(jVar.O0(), null, null, new TextContextMenuGestureNode$tryShowContextMenu$1(jVar, j2, fVar, new i(jVar, j2), null), 3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        e(((androidx.compose.ui.geometry.b) obj).f6991a);
        return Unit.f87273a;
    }
}
