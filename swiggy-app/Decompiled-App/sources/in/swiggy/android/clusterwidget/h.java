package in.swiggy.android.clusterwidget;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31190a;
    public final /* synthetic */ k b;

    public /* synthetic */ h(k kVar, int i2) {
        this.f31190a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String screenName;
        String value;
        String context;
        Integer position;
        in.swiggy.android.listingkit.handlers.c cVar;
        int i2 = this.f31190a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = kVar.n2;
                in.swiggy.android.clusterwidget.datamodel.d dVar = hVar instanceof in.swiggy.android.clusterwidget.datamodel.d ? (in.swiggy.android.clusterwidget.datamodel.d) hVar : null;
                AnalyticsData analyticsData = dVar != null ? dVar.f31149c : null;
                LinkedHashMap linkedHashMapM0 = kVar.M0(analyticsData);
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.putAll(linkedHashMapM0);
                mapBuilder.put("animation_index", fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? "15" : "-15");
                mapBuilder.put("banner_platform", "rive");
                MapBuilder mapBuilderB = mapBuilder.b();
                in.swiggy.android.analytics.interfaces.a aVar = kVar.f31197f;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = kVar.f31199h;
                }
                String str = screenName;
                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                    value = kVar.x1;
                }
                String str2 = value;
                int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? kVar.f31198g : position.intValue();
                if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                    context = "-";
                }
                kVar.f31197f.a(aVar.s(str, "banner-motion-sensor-impression", str2, iIntValue, context, mapBuilderB));
                return Unit.f87273a;
            case 1:
                kVar.A = ((Boolean) obj).booleanValue();
                if (!kVar.d2) {
                    kVar.d2 = true;
                    kVar.n();
                    kVar.p1();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.viewmodelfactoryutils.model.c cVar2 = (in.swiggy.android.viewmodelfactoryutils.model.c) obj;
                cVar2.getClass();
                if (cVar2 instanceof in.swiggy.android.viewmodelfactoryutils.model.a) {
                    kVar.K.f(true);
                    kVar.R.f(false);
                } else {
                    if (!(cVar2 instanceof in.swiggy.android.viewmodelfactoryutils.model.b)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    kVar.f31200i.r3(kVar.x1, ((in.swiggy.android.viewmodelfactoryutils.model.b) cVar2).f68443a);
                }
                return Unit.f87273a;
            case 3:
                kVar.V.f(((Integer) obj).intValue());
                kVar.c0.f(Integer.valueOf(kVar.d1()));
                return Unit.f87273a;
            case 4:
                kVar.W.f(((Integer) obj).intValue());
                return Unit.f87273a;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                if (a0.j(CardListType.MASTHEAD, CardListType.STORIES).contains(kVar.C) && (cVar = kVar.f31200i) != null) {
                    cVar.z2(iIntValue2);
                }
                return Unit.f87273a;
        }
    }
}
