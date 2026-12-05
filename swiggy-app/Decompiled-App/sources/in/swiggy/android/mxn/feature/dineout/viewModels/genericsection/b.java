package in.swiggy.android.mxn.feature.dineout.viewModels.genericsection;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2Entity;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.e;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.f;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f58651a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f58652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridLayout f58654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f58655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f58656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f58657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.b f58658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f58659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f58660k;

    public b(e eVar, String str, BusinessLine businessLine, int i2, GridLayout gridLayout, in.swiggy.android.mvvm.e eVar2) {
        str.getClass();
        businessLine.getClass();
        gridLayout.getClass();
        eVar2.getClass();
        this.f58651a = eVar;
        this.b = str;
        this.f58652c = businessLine;
        this.f58653d = i2;
        this.f58654e = gridLayout;
        this.f58655f = eVar2;
        this.f58660k = new ArrayList();
    }

    public final void a() {
        String requestId;
        String strA;
        String strB;
        e eVar = this.f58651a;
        d dVar = new d(this.f58654e, eVar.getStyle().getWidth(), eVar.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        this.f58655f.g(dVar);
        this.f58656g = dVar.e();
        this.f58657h = dVar.d();
        a aVar = new a(this.b, this.f58656g, this.f58652c);
        this.f58659j = aVar;
        dagger.b bVar = this.f58658i;
        if (bVar == null) {
            Intrinsics.l("itemViewModelFactoryMemberInjector");
            throw null;
        }
        bVar.injectMembers(aVar);
        int i2 = 0;
        for (Object obj : eVar.a()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ReminderWidgetV2Entity reminderWidgetV2Entity = (ReminderWidgetV2Entity) obj;
            a aVar2 = this.f58659j;
            if (aVar2 == null) {
                Intrinsics.l("factory");
                throw null;
            }
            reminderWidgetV2Entity.getClass();
            RequestContextMetadata contextMetadata = reminderWidgetV2Entity.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.b bVarA = reminderWidgetV2Entity.getData().a().a();
            if (bVarA == null || (strA = bVarA.a()) == null) {
                strA = "null";
            }
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.b bVarA2 = reminderWidgetV2Entity.getData().a().a();
            if (bVarA2 == null || (strB = bVarA2.b()) == null) {
                strB = "null";
            }
            AnalyticsData analyticsData = new AnalyticsData(aVar2.f58647a, null, null, "impression-nba-v2-widget", "click-nba-v2-widget", null, null, p0.g(new Pair("requestId", requestId), new Pair("widgetId", reminderWidgetV2Entity.getWidgetId()), new Pair("booking_id", strA), new Pair("bookingType", strB)), 36, null);
            f data = reminderWidgetV2Entity.getData();
            int i4 = aVar2.b;
            RequestContextMetadata contextMetadata2 = reminderWidgetV2Entity.getContextMetadata();
            String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
            String widgetId = reminderWidgetV2Entity.getWidgetId();
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null || extraData.isEmpty()) {
                if (requestId2 == null) {
                    requestId2 = "null";
                }
                analyticsData = analyticsData.copyWithExtraParams(requestId2, widgetId != null ? widgetId : "null");
            }
            AnalyticsData analyticsData2 = analyticsData;
            k kVar = aVar2.f58650e;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b bVar2 = new in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b(data, i4, analyticsData2, kVar, reminderWidgetV2Entity.getWidgetId(), Intrinsics.e(aVar2.f58647a, "DO-Detail"), aVar2.f58647a, aVar2.f58648c);
            dagger.b bVar3 = aVar2.f58649d;
            if (bVar3 == null) {
                Intrinsics.l("reminderWidgetV2ViewModelInjector");
                throw null;
            }
            bVar3.injectMembers(bVar2);
            this.f58660k.add(bVar2);
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f58656g;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f58657h;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f58660k;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return this.f58653d == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
