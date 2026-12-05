package coil.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil/compose/g;", "state", "", "invoke", "(Lcoil/compose/g;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class UtilsKt$onStateOf$1 extends Lambda implements Function1<g, Unit> {
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f13081c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$onStateOf$1(Function1 function1, Function1 function2) {
        super(1);
        this.b = function1;
        this.f13081c = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        g gVar = (g) obj;
        if (!(gVar instanceof e)) {
            if (gVar instanceof f) {
                Function1 function2 = this.b;
                if (function2 != null) {
                    function2.invoke(gVar);
                }
            } else if ((gVar instanceof d) && (function1 = this.f13081c) != null) {
                function1.invoke(gVar);
            }
        }
        return Unit.f87273a;
    }
}
