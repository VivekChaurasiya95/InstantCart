package androidx.compose.ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/f;", "", "T", "Landroidx/compose/ui/semantics/a;", "parentValue", "childValue", "invoke", "(Landroidx/compose/ui/semantics/a;Landroidx/compose/ui/semantics/a;)Landroidx/compose/ui/semantics/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class SemanticsPropertiesKt$ActionPropertyKey$1 extends Lambda implements Function2<a, a, a> {
    public static final SemanticsPropertiesKt$ActionPropertyKey$1 b = new SemanticsPropertiesKt$ActionPropertyKey$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        kotlin.f fVar;
        a aVar = (a) obj;
        a aVar2 = (a) obj2;
        if (aVar == null || (str = aVar.f8214a) == null) {
            str = aVar2.f8214a;
        }
        if (aVar == null || (fVar = aVar.b) == null) {
            fVar = aVar2.b;
        }
        return new a(str, fVar);
    }
}
