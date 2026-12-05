package dev.chrisbanes.snapper;

import androidx.compose.foundation.lazy.v;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LazyListSnapperLayoutInfo$visibleItems$1 extends FunctionReferenceImpl implements Function1<v, c> {
    public static final LazyListSnapperLayoutInfo$visibleItems$1 b = new LazyListSnapperLayoutInfo$visibleItems$1(1, c.class, "<init>", "<init>(Landroidx/compose/foundation/lazy/LazyListItemInfo;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        return new c(vVar);
    }
}
