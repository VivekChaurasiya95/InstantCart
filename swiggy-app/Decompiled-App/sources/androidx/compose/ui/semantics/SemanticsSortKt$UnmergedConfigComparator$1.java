package androidx.compose.ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/semantics/t;", "a", "b", "", "invoke", "(Landroidx/compose/ui/semantics/t;Landroidx/compose/ui/semantics/t;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class SemanticsSortKt$UnmergedConfigComparator$1 extends Lambda implements Function2<t, t, Integer> {
    public static final SemanticsSortKt$UnmergedConfigComparator$1 b = new SemanticsSortKt$UnmergedConfigComparator$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        t tVar = (t) obj2;
        n nVar = ((t) obj).f8248d;
        a0 a0Var = w.u;
        Object objG = nVar.f8241a.g(a0Var);
        if (objG == null) {
            objG = objValueOf;
        }
        float fFloatValue = ((Number) objG).floatValue();
        Object objG2 = tVar.f8248d.f8241a.g(a0Var);
        if (objG2 != null) {
            objValueOf = objG2;
        }
        return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
    }
}
