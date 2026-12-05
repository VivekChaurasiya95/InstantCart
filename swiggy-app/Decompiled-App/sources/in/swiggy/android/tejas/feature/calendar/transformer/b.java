package in.swiggy.android.tejas.feature.calendar.transformer;

import com.swiggy.gandalf.widgets.v2.CalendarDetails;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.calendar.model.CalendarDetail;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CalendarDetails calendarDetails = (CalendarDetails) obj;
        calendarDetails.getClass();
        if (!calendarDetails.equals(new CalendarDetails(0L, 0L, null, 7, null)) || calendarDetails.getStart_date() <= 0 || calendarDetails.getEnd_date() <= 0) {
            return new CalendarDetail(calendarDetails.getStart_date() * 1000, calendarDetails.getEnd_date() * 1000);
        }
        return null;
    }
}
