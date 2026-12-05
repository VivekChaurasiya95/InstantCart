package in.swiggy.android.tejas.feature.calendar.transformer;

import com.swiggy.gandalf.widgets.v2.CalendarDetails;
import com.swiggy.gandalf.widgets.v2.CalendarPopUp;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import in.swiggy.android.tejas.feature.calendar.model.CalendarDetail;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c calendarDetailTransformer;

    @NotNull
    private final c ctaTransformer;

    public a(c cVar, b bVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
        this.calendarDetailTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CalendarPopUp calendarPopUp = (CalendarPopUp) obj;
        calendarPopUp.getClass();
        if (calendarPopUp.equals(new CalendarPopUp(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null))) {
            return null;
        }
        c cVar = this.calendarDetailTransformer;
        CalendarDetails details = calendarPopUp.getDetails();
        if (details == null) {
            details = new CalendarDetails(0L, 0L, null, 7, null);
        }
        CalendarDetail calendarDetail = (CalendarDetail) cVar.transform(details);
        if (calendarDetail == null) {
            return null;
        }
        String title = calendarPopUp.getTitle();
        String subtitle = calendarPopUp.getSubtitle();
        String button_text = calendarPopUp.getButton_text();
        c cVar2 = this.ctaTransformer;
        Cta cta = calendarPopUp.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        c cVar3 = this.ctaTransformer;
        Cta current_day_cta = calendarPopUp.getCurrent_day_cta();
        if (current_day_cta == null) {
            current_day_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new CalendarData(title, subtitle, button_text, cta2, calendarDetail, (CTA) cVar3.transform(current_day_cta));
    }
}
