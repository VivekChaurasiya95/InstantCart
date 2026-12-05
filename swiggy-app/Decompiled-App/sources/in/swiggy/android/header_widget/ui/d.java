package in.swiggy.android.header_widget.ui;

import androidx.compose.ui.semantics.b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51876a;
    public final /* synthetic */ in.swiggy.android.header_widget.data.a b;

    public /* synthetic */ d(in.swiggy.android.header_widget.data.a aVar, int i2) {
        this.f51876a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f51876a;
        in.swiggy.android.header_widget.data.a aVar = this.b;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                List listJ = kotlin.collections.a0.j(aVar.f51795a, aVar.b);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listJ) {
                    if (!StringsKt.T((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                androidx.compose.ui.semantics.y.h(b0Var, CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                break;
            default:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.graphics.drawscope.d.j(dVar, aVar.f51801h, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                break;
        }
        return Unit.f87273a;
    }
}
