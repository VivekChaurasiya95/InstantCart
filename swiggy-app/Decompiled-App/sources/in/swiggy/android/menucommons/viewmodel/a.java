package in.swiggy.android.menucommons.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import in.swiggy.android.tejas.feature.calendar.model.CalendarDetail;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.calendar.model.a f56147a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.menucommons.intefaces.a f56150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f56151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f56152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f56153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f56154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f56155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f56156k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f56157l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f56158m;
    public final ObservableBoolean n;
    public final String o;
    public final String p;
    public boolean q;

    public a(in.swiggy.android.tejas.feature.calendar.model.a aVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.menucommons.intefaces.a aVar3, SharedPreferences sharedPreferences) {
        String str;
        String subTitle;
        CalendarDetail calendarDetail;
        CalendarDetail calendarDetail2;
        String str2 = "";
        this.f56147a = aVar;
        this.b = kVar;
        this.f56148c = cVar;
        this.f56149d = aVar2;
        this.f56150e = aVar3;
        this.f56151f = sharedPreferences;
        CalendarData calendarDataA = aVar.a();
        long startDate = 0;
        this.f56152g = ((calendarDataA == null || (calendarDetail2 = calendarDataA.getCalendarDetail()) == null) ? 0L : calendarDetail2.getStartDate()) > 0;
        this.f56153h = aVar.c();
        CalendarData calendarDataA2 = aVar.a();
        if (calendarDataA2 != null && (calendarDetail = calendarDataA2.getCalendarDetail()) != null) {
            startDate = calendarDetail.getStartDate();
        }
        Long lValueOf = Long.valueOf(startDate);
        this.f56154i = lValueOf;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(lValueOf.longValue());
        int i2 = calendar.get(5);
        String str3 = "th";
        if (11 > i2 || i2 >= 14) {
            int i3 = i2 % 10;
            if (i3 == 1) {
                str3 = "st";
            } else if (i3 == 2) {
                str3 = "nd";
            } else if (i3 == 3) {
                str3 = "rd";
            }
        }
        String str4 = i2 + str3;
        try {
            Date date = new Date(lValueOf.longValue());
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM");
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
            str = simpleDateFormat.format(date);
        } catch (Throwable th) {
            w.l("h", th);
            str = "";
        }
        this.f56155j = defpackage.w.m(str4, " ", str);
        HelpCardWidget helpCardWidgetB = this.f56147a.b();
        String title = (helpCardWidgetB == null || (title = helpCardWidgetB.getTitle()) == null) ? "" : title;
        this.f56156k = title;
        HelpCardWidget helpCardWidgetB2 = this.f56147a.b();
        if (helpCardWidgetB2 != null && (subTitle = helpCardWidgetB2.getSubTitle()) != null) {
            str2 = subTitle;
        }
        this.f56157l = str2;
        this.f56158m = !StringsKt.T(title);
        this.n = new ObservableBoolean(false);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f56148c;
        int iN = this.b.n(g.dimen_44dp);
        int iN2 = this.b.n(g.dimen_44dp);
        HelpCardWidget helpCardWidgetB3 = this.f56147a.b();
        this.o = in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN2, helpCardWidgetB3 != null ? helpCardWidgetB3.getImage() : null, null, 56);
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f56148c;
        int iN3 = this.b.n(g.dimen_16dp);
        int iN4 = this.b.n(g.dimen_16dp);
        HelpCardWidget helpCardWidgetB4 = this.f56147a.b();
        this.p = in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN3, iN4, helpCardWidgetB4 != null ? helpCardWidgetB4.getCallImage() : null, null, 56);
    }

    public final void a(String str, boolean z) {
        String strValueOf = String.valueOf(this.f56154i);
        in.swiggy.android.analytics.interfaces.a aVar = this.f56149d;
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "menu", str, "-", strValueOf);
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.q) {
            return;
        }
        this.q = true;
        in.swiggy.android.analytics.interfaces.a aVar = this.f56149d;
        aVar.a(aVar.t("menu", "impression-need-help-button", "-", 9999));
        if (this.f56152g) {
            a("impression-change-delivery-date-button", true);
        }
    }
}
