package in.swiggy.android.mxn.feature.floatingwidget;

import com.google.android.gms.ads.internal.client.r;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f58831a;
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f58832c;

    public c(r rVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar2) {
        this.f58831a = rVar;
        this.b = bVar;
        this.f58832c = bVar2;
    }

    public final void a() {
        r rVar = this.f58831a;
        in.swiggy.android.mxn.feature.floatingwidget.capping.a aVar = (in.swiggy.android.mxn.feature.floatingwidget.capping.a) rVar.f20127g;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar = this.b;
        bVar.getClass();
        in.swiggy.android.cappingsdk.periodic.b bVar2 = aVar.b;
        in.swiggy.android.cappingsdk.periodic.a aVarD = k.a.D(bVar);
        if (v.t(bVar2.f30968c, "enable_periodic_frequency_capping", "true")) {
            in.swiggy.android.cappingsdk.periodic.sdk.a aVar2 = bVar2.b;
            String strA = ((f) bVar2.f30967a).A();
            strA.getClass();
            aVar2.c(in.swiggy.android.widget.instamart.grid.di.a.r(aVarD, strA));
        }
        n.w((d0) rVar.f20123c, null, null, new FloatyWidgetProvider$getDataModel$1$3$crossClick$1(rVar, this.f58832c, bVar, null), 3);
    }

    public final void b() {
        r rVar = this.f58831a;
        n.w((d0) rVar.f20123c, null, null, new FloatyWidgetProvider$getDataModel$1$3$widgetClick$1(rVar, this.f58832c, this.b, null), 3);
    }

    public final void c() {
        r rVar = this.f58831a;
        in.swiggy.android.mxn.feature.floatingwidget.capping.a aVar = (in.swiggy.android.mxn.feature.floatingwidget.capping.a) rVar.f20127g;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar = this.b;
        bVar.getClass();
        in.swiggy.android.cappingsdk.b bVar2 = aVar.f58833a;
        CappingMode cappingMode = CappingMode.VIEW;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoJ = bVar.j();
        FrequencyCappingInfo frequencyCappingInfo = periodicFrequencyCappingInfoJ != null ? periodicFrequencyCappingInfoJ.getFrequencyCappingInfo() : null;
        String entityId = frequencyCappingInfo != null ? frequencyCappingInfo.getEntityId() : null;
        if (entityId == null) {
            entityId = "";
        }
        String entityType = frequencyCappingInfo != null ? frequencyCappingInfo.getEntityType() : null;
        bVar2.c(cappingMode, new in.swiggy.android.cappingsdk.a(entityId, entityType != null ? entityType : "", frequencyCappingInfo != null ? frequencyCappingInfo.getFrequencyCapping() : null, false));
        in.swiggy.android.cappingsdk.periodic.b bVar3 = aVar.b;
        in.swiggy.android.cappingsdk.periodic.a aVarD = k.a.D(bVar);
        if (v.t(bVar3.f30968c, "enable_periodic_frequency_capping", "true")) {
            in.swiggy.android.cappingsdk.periodic.sdk.a aVar2 = bVar3.b;
            String strA = ((f) bVar3.f30967a).A();
            strA.getClass();
            aVar2.b(in.swiggy.android.widget.instamart.grid.di.a.r(aVarD, strA));
        }
        n.w((d0) rVar.f20123c, null, null, new FloatyWidgetProvider$getDataModel$1$3$widgetImpression$1(rVar, this.f58832c, bVar, null), 3);
    }
}
