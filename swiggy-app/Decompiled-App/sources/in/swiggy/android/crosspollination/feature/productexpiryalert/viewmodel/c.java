package in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel;

import android.content.Context;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.ReminderAnalyticsEventHandler$ReminderType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a f39187a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f39188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f39189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f39190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableLong f39191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f39192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f39193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f39194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f39195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f39196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f39197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f39198m;
    public final ObservableField n;
    public final a o;

    /* JADX WARN: Type inference failed for: r11v5, types: [in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a] */
    /* JADX WARN: Type inference failed for: r11v8, types: [in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a] */
    public c(Context context, in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar) {
        context.getClass();
        aVar.getClass();
        CrossButton crossButton = aVar.b;
        this.f39187a = aVar;
        g gVar = aVar.f39176f;
        this.b = new ObservableField(gVar.a());
        this.f39188c = new ObservableInt(in.swiggy.android.commons.utils.b.a(gVar.b().a()));
        g gVar2 = aVar.f39177g;
        this.f39189d = new ObservableField(gVar2.a());
        this.f39190e = new ObservableInt(in.swiggy.android.commons.utils.b.a(gVar2.b().a()));
        long j2 = aVar.f39175e;
        this.f39191f = new ObservableLong(j2);
        this.f39192g = new ObservableInt(in.swiggy.android.commons.utils.b.a(aVar.f39178h.a()));
        int i2 = 8;
        final int i3 = 0;
        this.f39193h = new ObservableInt(j2 >= 0 ? 0 : 8);
        if (!StringsKt.T(crossButton.getImageId()) && crossButton.getPosition() != CrossButtonPosition.Invalid && crossButton.getPosition() != CrossButtonPosition.None) {
            i2 = 0;
        }
        this.f39195j = new ObservableInt(i2);
        int dimension = (int) context.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        this.f39196k = new ObservableField(aVar.f39173c.b.b(dimension, dimension, crossButton.getImageId()));
        this.f39197l = new View.OnClickListener(this) { // from class: in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String engagementId;
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        cVar.f39194i = true;
                        in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar2 = cVar.f39187a;
                        aVar2.f39180j.invoke();
                        e eVar = aVar2.f39182l;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar2 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar.f29600e;
                        in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar = (in.swiggy.android.crosspollination.feature.productexpiryalert.b) eVar.b;
                        in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39171h.f39164a;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar3 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar.f29598c;
                        String widgetId = eVar3.getWidgetId();
                        String strI = eVar3.i();
                        String str = (String) eVar.f29599d;
                        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = eVar3.e();
                        engagementId = bVarE != null ? bVarE.getEngagementId() : null;
                        String strJ = eVar2.j();
                        ReminderAnalyticsEventHandler$ReminderType reminderAnalyticsEventHandler$ReminderTypeA = in.swiggy.android.crosspollination.feature.productexpiryalert.b.a(bVar, eVar2);
                        reminderAnalyticsEventHandler$ReminderTypeA.getClass();
                        String string = new z(p0.g(new Pair("engagementId", m.c(engagementId)), new Pair("Event_type", m.c("Click_cross")), new Pair("Banner_type", m.c(in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b.c(reminderAnalyticsEventHandler$ReminderTypeA))))).toString();
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        aVar3.d(aVar3.s(strJ, "click-banner-cta", str, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(strI, widgetId)));
                        break;
                    default:
                        in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar4 = cVar.f39187a;
                        aVar4.f39179i.invoke();
                        e eVar4 = aVar4.f39182l;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar5 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar4.f29600e;
                        in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar2 = (in.swiggy.android.crosspollination.feature.productexpiryalert.b) eVar4.b;
                        in.swiggy.android.analytics.interfaces.a aVar5 = bVar2.f39171h.f39164a;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar6 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar4.f29598c;
                        String widgetId2 = eVar6.getWidgetId();
                        String strI2 = eVar6.i();
                        String str2 = (String) eVar4.f29599d;
                        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE2 = eVar6.e();
                        engagementId = bVarE2 != null ? bVarE2.getEngagementId() : null;
                        String strJ2 = eVar5.j();
                        ReminderAnalyticsEventHandler$ReminderType reminderAnalyticsEventHandler$ReminderTypeA2 = in.swiggy.android.crosspollination.feature.productexpiryalert.b.a(bVar2, eVar5);
                        reminderAnalyticsEventHandler$ReminderTypeA2.getClass();
                        String string2 = new z(p0.g(new Pair("engagementId", m.c(engagementId)), new Pair("Event_type", m.c("Click_CTA")), new Pair("Banner_type", m.c(in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b.c(reminderAnalyticsEventHandler$ReminderTypeA2))))).toString();
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        aVar5.d(aVar5.s(strJ2, "click-banner-cta", str2, 9999, string2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(strI2, widgetId2)));
                        break;
                }
            }
        };
        final int i4 = 1;
        this.f39198m = new ObservableInt(j2 >= 0 ? 1 : 2);
        this.n = new ObservableField(new in.swiggy.android.commonsui.view.b() { // from class: in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.b
            @Override // in.swiggy.android.commonsui.view.b
            public final void a() {
                c cVar = this.f39186a;
                if (cVar.f39194i) {
                    return;
                }
                in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar2 = cVar.f39187a;
                if (aVar2.f39175e >= 0) {
                    aVar2.f39181k.invoke();
                }
            }
        });
        this.o = new View.OnClickListener(this) { // from class: in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String engagementId;
                int i5 = i4;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        cVar.f39194i = true;
                        in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar2 = cVar.f39187a;
                        aVar2.f39180j.invoke();
                        e eVar = aVar2.f39182l;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar2 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar.f29600e;
                        in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar = (in.swiggy.android.crosspollination.feature.productexpiryalert.b) eVar.b;
                        in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39171h.f39164a;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar3 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar.f29598c;
                        String widgetId = eVar3.getWidgetId();
                        String strI = eVar3.i();
                        String str = (String) eVar.f29599d;
                        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = eVar3.e();
                        engagementId = bVarE != null ? bVarE.getEngagementId() : null;
                        String strJ = eVar2.j();
                        ReminderAnalyticsEventHandler$ReminderType reminderAnalyticsEventHandler$ReminderTypeA = in.swiggy.android.crosspollination.feature.productexpiryalert.b.a(bVar, eVar2);
                        reminderAnalyticsEventHandler$ReminderTypeA.getClass();
                        String string = new z(p0.g(new Pair("engagementId", m.c(engagementId)), new Pair("Event_type", m.c("Click_cross")), new Pair("Banner_type", m.c(in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b.c(reminderAnalyticsEventHandler$ReminderTypeA))))).toString();
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        aVar3.d(aVar3.s(strJ, "click-banner-cta", str, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(strI, widgetId)));
                        break;
                    default:
                        in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar4 = cVar.f39187a;
                        aVar4.f39179i.invoke();
                        e eVar4 = aVar4.f39182l;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar5 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar4.f29600e;
                        in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar2 = (in.swiggy.android.crosspollination.feature.productexpiryalert.b) eVar4.b;
                        in.swiggy.android.analytics.interfaces.a aVar5 = bVar2.f39171h.f39164a;
                        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar6 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar4.f29598c;
                        String widgetId2 = eVar6.getWidgetId();
                        String strI2 = eVar6.i();
                        String str2 = (String) eVar4.f29599d;
                        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE2 = eVar6.e();
                        engagementId = bVarE2 != null ? bVarE2.getEngagementId() : null;
                        String strJ2 = eVar5.j();
                        ReminderAnalyticsEventHandler$ReminderType reminderAnalyticsEventHandler$ReminderTypeA2 = in.swiggy.android.crosspollination.feature.productexpiryalert.b.a(bVar2, eVar5);
                        reminderAnalyticsEventHandler$ReminderTypeA2.getClass();
                        String string2 = new z(p0.g(new Pair("engagementId", m.c(engagementId)), new Pair("Event_type", m.c("Click_CTA")), new Pair("Banner_type", m.c(in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b.c(reminderAnalyticsEventHandler$ReminderTypeA2))))).toString();
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        aVar5.d(aVar5.s(strJ2, "click-banner-cta", str2, 9999, string2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(strI2, widgetId2)));
                        break;
                }
            }
        };
    }
}
