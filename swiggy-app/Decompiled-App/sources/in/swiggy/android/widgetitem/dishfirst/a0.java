package in.swiggy.android.widgetitem.dishfirst;

import android.content.Context;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemDataModel$BadgePosition;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements in.swiggy.dls.componentkit.slot.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f79428a;
    public final in.swiggy.android.mxn.feature.dynamicwidget.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f79429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f79430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79431e;

    public a0(List list, in.swiggy.android.mxn.feature.dynamicwidget.g gVar, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2) {
        list.getClass();
        gVar.getClass();
        aVar.getClass();
        str.getClass();
        this.f79428a = list;
        this.b = gVar;
        this.f79429c = aVar;
        this.f79430d = str;
        this.f79431e = str2;
    }

    @Override // in.swiggy.dls.componentkit.slot.b
    public final void l(BadgeSlotView badgeSlotView, Enum r12) {
        in.swiggy.dls.componentkit.slot.a aVar;
        Object next;
        BadgePosition badgePositionB;
        BadgePosition badgePosition;
        RecommendedMenuItemDataModel$BadgePosition recommendedMenuItemDataModel$BadgePosition = (RecommendedMenuItemDataModel$BadgePosition) r12;
        badgeSlotView.getClass();
        recommendedMenuItemDataModel$BadgePosition.getClass();
        Iterator it = this.f79428a.iterator();
        do {
            aVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            badgePositionB = ((in.swiggy.android.tejas.commons.oldapi.models.menu.d) next).b();
            int i2 = z.f79518a[recommendedMenuItemDataModel$BadgePosition.ordinal()];
            if (i2 == 1) {
                badgePosition = BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME;
            } else if (i2 == 2) {
                badgePosition = BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT;
            } else if (i2 == 3) {
                badgePosition = BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT;
            } else if (i2 == 4) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE;
            } else {
                if (i2 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION;
            }
        } while (badgePositionB != badgePosition);
        in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) next;
        if (dVar != null && !dVar.a().isEmpty()) {
            aVar = new in.swiggy.dls.componentkit.slot.a(dVar.a(), dVar.c(), dVar.d());
        }
        if (aVar == null) {
            badgeSlotView.setVisibility(8);
            return;
        }
        List<in.swiggy.android.tejas.commons.oldapi.models.menu.e> list = aVar.f82046a;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AnalyticsData analyticsDataA = ((in.swiggy.android.tejas.commons.oldapi.models.menu.e) it2.next()).a();
            if (analyticsDataA != null) {
                String impressionObjectName = analyticsDataA.getImpressionObjectName();
                String value = analyticsDataA.getValue();
                Integer position = analyticsDataA.getPosition();
                this.f79429c.a(this.f79429c.s(this.f79430d, impressionObjectName, value, position != null ? position.intValue() : 0, this.f79431e, analyticsDataA.getExtraData()));
            }
        }
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar : list) {
            Context context = badgeSlotView.getContext();
            context.getClass();
            in.swiggy.android.mxn.feature.dynamicwidget.f fVarA = this.b.a(context, eVar.b());
            fVarA.a();
            arrayList.add(fVarA.b);
        }
        in.swiggy.android.dovoucher.di.a.y(badgeSlotView, arrayList, aVar.b, aVar.f82047c);
    }
}
