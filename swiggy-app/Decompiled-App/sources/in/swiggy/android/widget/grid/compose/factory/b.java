package in.swiggy.android.widget.grid.compose.factory;

import com.google.common.collect.ImmutableSet;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f71587a;

    public b(ImmutableSet immutableSet) {
        immutableSet.getClass();
        this.f71587a = immutableSet;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(GridMediaSection.class), q.a(GridImageSection.class), q.a(in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a.class)});
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, m mVar) {
        Pair pair;
        Object next;
        gridWidgetItem.getClass();
        gridLayout.getClass();
        if (gridWidgetItem instanceof GridMediaSection) {
            GridMediaSection gridMediaSection = (GridMediaSection) gridWidgetItem;
            pair = new Pair(gridMediaSection.getInfo(), gridMediaSection.getStyle());
        } else if (gridWidgetItem instanceof GridImageSection) {
            GridImageSection gridImageSection = (GridImageSection) gridWidgetItem;
            List<GridImageItem> info = gridImageSection.getInfo();
            info.getClass();
            pair = new Pair(info, gridImageSection.getStyle());
        } else {
            if (!(gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a)) {
                return null;
            }
            in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) gridWidgetItem;
            List info2 = aVar.getInfo();
            info2.getClass();
            pair = new Pair(info2, aVar.getItemStyle());
        }
        List list = (List) pair.f87263a;
        ItemStyle itemStyle = (ItemStyle) pair.b;
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(itemStyle.getWidth());
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN1 = in.swiggy.android.orderdetails.utils.b.n0(itemStyle.getHeight());
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            Iterator it = this.f71587a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((n) next).a(obj));
            n nVar = (n) next;
            o oVarB = nVar != null ? nVar.b(obj, aVarN0, aVarN1, new in.swiggy.android.widget.compose.kit.q(mVar, i2)) : null;
            if (oVarB != null) {
                arrayList.add(oVarB);
            }
            i2 = i3;
        }
        return arrayList;
    }
}
