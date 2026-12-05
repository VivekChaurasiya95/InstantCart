package in.swiggy.android.menucommons.databinding;

import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56038a;
    public in.swiggy.android.menucommons.viewmodel.a b;

    public /* synthetic */ a(int i2) {
        this.f56038a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List phoneNo;
        in.swiggy.android.menucommons.intefaces.a aVar;
        switch (this.f56038a) {
            case 0:
                in.swiggy.android.menucommons.viewmodel.a aVar2 = this.b;
                aVar2.a("click-change-delivery-date-button", false);
                SharedPreferences sharedPreferences = aVar2.f56151f;
                CalendarData calendarDataA = aVar2.f56147a.a();
                if (calendarDataA != null) {
                    in.swiggy.android.menucommons.intefaces.a aVar3 = aVar2.f56150e;
                    if (aVar3 != null) {
                        aVar3.X(0L, calendarDataA);
                    }
                    aVar2.n.f(false);
                    int i2 = sharedPreferences.getInt("occasion_date_tooltip_show_count", 0);
                    if (i2 >= 0) {
                        e.P(sharedPreferences, "occasion_date_tooltip_show_count", Integer.valueOf(i2 + 1));
                    } else {
                        e.P(sharedPreferences, "occasion_date_tooltip_show_count", 0);
                    }
                }
                break;
            default:
                in.swiggy.android.menucommons.viewmodel.a aVar4 = this.b;
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar4.f56149d;
                aVar5.d(aVar5.t("menu", "click-need-help-button", "-", 9999));
                HelpCardWidget helpCardWidgetB = aVar4.f56147a.b();
                if (helpCardWidgetB != null && (phoneNo = helpCardWidgetB.getPhoneNo()) != null && (aVar = aVar4.f56150e) != null) {
                    aVar.m3(phoneNo);
                }
                break;
        }
        return null;
    }
}
