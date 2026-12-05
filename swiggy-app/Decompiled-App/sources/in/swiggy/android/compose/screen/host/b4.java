package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class b4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34665a;
    public final /* synthetic */ kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f34666c;

    public /* synthetic */ b4(kotlin.jvm.functions.c cVar, List list, int i2) {
        this.f34665a = i2;
        this.b = cVar;
        this.f34666c = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f34665a;
        List list = this.f34666c;
        kotlin.jvm.functions.c cVar = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                return new androidx.compose.foundation.lazy.grid.b(((androidx.compose.foundation.lazy.grid.b) ((androidx.compose.animation.graphics.vector.n) cVar).invoke((androidx.compose.foundation.lazy.grid.v) obj, Integer.valueOf(iIntValue), ((kotlinx.collections.immutable.b) list).get(iIntValue))).f3789a);
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                return new androidx.compose.foundation.lazy.grid.b(((androidx.compose.foundation.lazy.grid.b) ((sf) cVar).invoke((androidx.compose.foundation.lazy.grid.v) obj, Integer.valueOf(iIntValue2), list.get(iIntValue2))).f3789a);
        }
    }
}
