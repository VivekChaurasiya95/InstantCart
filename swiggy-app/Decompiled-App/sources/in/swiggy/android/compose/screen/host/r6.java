package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r6 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35515a;
    public final /* synthetic */ androidx.compose.runtime.y2 b;

    public /* synthetic */ r6(androidx.compose.runtime.y2 y2Var, int i2) {
        this.f35515a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f35515a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.compose.runtime.y2 y2Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) y2Var.getValue();
                bool.booleanValue();
                return androidx.compose.runtime.t.p(bool);
            case 1:
                m8 m8Var = (m8) y2Var.getValue();
                List list = m8Var.f35242a;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(c8.a((c8) it.next(), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 639));
                }
                return m8.a(m8Var, arrayList, 0, false, false, 0, 0, 62);
            case 2:
                m8 m8Var2 = (m8) y2Var.getValue();
                c8 c8Var = (c8) CollectionsKt.W(m8Var2.b, m8Var2.f35242a);
                if (c8Var != null) {
                    f2 = c8Var.f34744i;
                }
                return Float.valueOf(f2);
            case 3:
                int iC = (int) ((1.0f - kotlin.ranges.r.c(((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f)) * 100.0f);
                if (90 <= iC && iC < 101) {
                    f2 = 1.0f;
                } else if (82 <= iC && iC < 90) {
                    f2 = (iC - 82) / 8.0f;
                }
                return Float.valueOf(f2);
            case 4:
                Boolean bool2 = (Boolean) y2Var.getValue();
                bool2.booleanValue();
                return androidx.compose.runtime.t.p(bool2);
            default:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
        }
    }
}
