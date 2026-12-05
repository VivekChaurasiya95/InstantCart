package in.swiggy.android.compose.mrocart;

import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33800a;
    public final /* synthetic */ List b;

    public /* synthetic */ n(int i2, int i3, List list) {
        this.f33800a = i3;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2;
        Function2 function3;
        int i2 = this.f33800a;
        List list = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                s.e(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.common.g.b(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(391));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.swiggylynx.utils.f.a(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                AutoScrollRecyclerView.SwipeDirection swipeDirection = (AutoScrollRecyclerView.SwipeDirection) obj;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                int i3 = EdpEntityMastHeadWidgetItem.f58499j;
                swipeDirection.getClass();
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar = (in.swiggy.dls.componentkit.rdpmasthead.datamodels.c) CollectionsKt.W(iIntValue, list);
                if (cVar != null && (function2 = cVar.f81629f) != null) {
                    function2.invoke(swipeDirection, num);
                }
                break;
            case 4:
                AutoScrollRecyclerView.SwipeDirection swipeDirection2 = (AutoScrollRecyclerView.SwipeDirection) obj;
                Integer num2 = (Integer) obj2;
                int iIntValue2 = num2.intValue();
                int i4 = EntityMastHeadWidgetItem.C;
                swipeDirection2.getClass();
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar2 = (in.swiggy.dls.componentkit.rdpmasthead.datamodels.c) CollectionsKt.W(iIntValue2, list);
                if (cVar2 != null && (function3 = cVar2.f81629f) != null) {
                    function3.invoke(swipeDirection2, num2);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.f(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.t(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.j.e(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.j.e(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                coil3.network.g.l(list, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n(List list, int i2) {
        this.f33800a = i2;
        this.b = list;
    }
}
