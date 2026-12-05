package in.swiggy.android.widget.reminder.nudge.v2.compose.factory;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2Entity;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.b;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.f;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76729a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f76730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f76731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f76733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f76734g;

    public a(String str, d0 d0Var, j jVar, i iVar, in.swiggy.android.analytics.interfaces.a aVar, k kVar, b2 b2Var) {
        str.getClass();
        d0Var.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        kVar.getClass();
        b2Var.getClass();
        this.f76729a = str;
        this.b = d0Var;
        this.f76730c = jVar;
        this.f76731d = iVar;
        this.f76732e = aVar;
        this.f76733f = kVar;
        this.f76734g = b2Var;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        obj.getClass();
        return obj instanceof ReminderWidgetV2Entity;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        String requestId;
        String strA;
        String strB;
        obj.getClass();
        ReminderWidgetV2Entity reminderWidgetV2Entity = (ReminderWidgetV2Entity) obj;
        GridEntity gridEntity = qVar.f69942a.b;
        RequestContextMetadata contextMetadata = reminderWidgetV2Entity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        b bVarA = reminderWidgetV2Entity.getData().a().a();
        if (bVarA == null || (strA = bVarA.a()) == null) {
            strA = "null";
        }
        b bVarA2 = reminderWidgetV2Entity.getData().a().a();
        if (bVarA2 == null || (strB = bVarA2.b()) == null) {
            strB = "null";
        }
        String widgetId = reminderWidgetV2Entity.getWidgetId();
        if (Intrinsics.e(widgetId, "null")) {
            widgetId = null;
        }
        if (widgetId == null) {
            widgetId = gridEntity.getWidgetId();
        }
        String str = widgetId;
        AnalyticsData analyticsData = new AnalyticsData(this.f76729a, null, null, "impression-nba-v2-widget", "click-nba-v2-widget", null, null, p0.g(new Pair("requestId", requestId), new Pair("widgetId", str), new Pair("booking_id", strA), new Pair("bookingType", strB)), 36, null);
        f data = reminderWidgetV2Entity.getData();
        boolean zE = Intrinsics.e(this.f76729a, "DO-Detail");
        BusinessLine businessLine = BusinessLine.Dineout;
        StringBuilder sbR = androidx.activity.a.r(qVar.b, "reminder_nudge_v2_", str, "_", "_");
        sbR.append(requestId);
        return new in.swiggy.android.widget.reminder.nudge.v2.compose.b(data, aVar, aVar2, analyticsData, str, zE, this.f76729a, businessLine, sbR.toString(), this.b, this.f76730c, this.f76731d, this.f76732e, this.f76733f, this.f76734g);
    }
}
