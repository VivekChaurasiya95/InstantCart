package in.swiggy.android.dish.badge;

import android.content.Context;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements in.swiggy.dls.componentkit.slot.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f43338a;
    public final in.swiggy.android.mxn.feature.dynamicwidget.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f43339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43341e;

    public a(List list, in.swiggy.android.mxn.feature.dynamicwidget.g gVar, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2) {
        list.getClass();
        this.f43338a = list;
        this.b = gVar;
        this.f43339c = aVar;
        this.f43340d = str;
        this.f43341e = str2;
    }

    public abstract BadgePosition a(Enum r1);

    @Override // in.swiggy.dls.componentkit.slot.b
    public final void l(BadgeSlotView badgeSlotView, Enum r12) {
        in.swiggy.dls.componentkit.slot.a aVar;
        Object next;
        badgeSlotView.getClass();
        r12.getClass();
        Iterator it = this.f43338a.iterator();
        do {
            aVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) next).b() != a(r12));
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
                int iIntValue = position != null ? position.intValue() : 0;
                String str = this.f43341e;
                Map<String, String> extraData = analyticsDataA.getExtraData();
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f43339c;
                aVar2.a(aVar2.s(this.f43340d, impressionObjectName, value, iIntValue, str, extraData));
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
