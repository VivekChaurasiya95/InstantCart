package in.swiggy.android.widget.menu.reorder.compose;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75829a;
    public final /* synthetic */ kotlin.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f75830c;

    public v(List list) {
        this.f75829a = 0;
        this.b = MenuReorderRendererKt$MenuReorder$10$5$1$1.b;
        this.f75830c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75829a;
        Object obj2 = this.f75830c;
        kotlin.f fVar = this.b;
        switch (i2) {
            case 0:
                return ((Function1) fVar).invoke(((List) obj2).get(((Number) obj).intValue()));
            default:
                ((Function2) fVar).invoke(((j) obj2).f75775a, (in.swiggy.android.widget.compose.kit.c) obj);
                return Unit.f87273a;
        }
    }

    public v(Function2 function2, j jVar) {
        this.f75829a = 1;
        this.b = function2;
        this.f75830c = jVar;
    }
}
