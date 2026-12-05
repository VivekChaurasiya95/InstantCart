package in.swiggy.android.menu.header;

import android.content.Context;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements in.swiggy.dls.componentkit.slot.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f55912a;
    public final in.swiggy.android.mxn.feature.dynamicwidget.g b;

    public l(List list, in.swiggy.android.mxn.feature.dynamicwidget.g gVar) {
        list.getClass();
        gVar.getClass();
        this.f55912a = list;
        this.b = gVar;
    }

    @Override // in.swiggy.dls.componentkit.slot.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void l(BadgeSlotView badgeSlotView, MenuHeaderViewModelV5$BadgesPosition menuHeaderViewModelV5$BadgesPosition) {
        badgeSlotView.getClass();
        menuHeaderViewModelV5$BadgesPosition.getClass();
        badgeSlotView.removeAllViews();
        int i2 = k.f55910a[menuHeaderViewModelV5$BadgesPosition.ordinal()];
        in.swiggy.dls.componentkit.slot.a aVar = null;
        BadgePosition badgePosition = i2 != 1 ? i2 != 2 ? null : BadgePosition.BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING : BadgePosition.BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING;
        if (badgePosition != null) {
            List list = this.f55912a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj).b() == badgePosition) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next()).a());
            }
            List list2 = (List) CollectionsKt.firstOrNull(arrayList2);
            if (list2 != null) {
                if (list2.isEmpty()) {
                    list2 = null;
                }
                if (list2 != null) {
                    aVar = new in.swiggy.dls.componentkit.slot.a(list2, null, null);
                }
            }
        }
        if (aVar == null) {
            badgeSlotView.setVisibility(8);
            return;
        }
        for (in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar : aVar.f82046a) {
            Context context = badgeSlotView.getContext();
            context.getClass();
            in.swiggy.android.mxn.feature.dynamicwidget.f fVarA = this.b.a(context, eVar.b());
            fVarA.a();
            badgeSlotView.addView(fVarA.b);
        }
        badgeSlotView.setVisibility(0);
    }
}
