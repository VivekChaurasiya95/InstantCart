package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.layout.c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 extends FunctionReferenceImpl implements Function1<n0, Unit> {
    public final /* synthetic */ p b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1(p pVar) {
        super(1, kotlin.jvm.internal.m.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr = ((n0) obj).f7197a;
        c0 c0Var = (c0) ((w2) this.b.r).getValue();
        if (c0Var != null) {
            if (!c0Var.f()) {
                c0Var = null;
            }
            if (c0Var != null) {
                c0Var.F(fArr);
            }
        }
        return Unit.f87273a;
    }
}
