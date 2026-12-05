package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.BookingDetails;
import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bookingDetailTransformer;

    public a(b bVar) {
        this.bookingDetailTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.commons.reminderWidgetV2.models.a transform(ReminderNudgeWidget.Analytics analytics) {
        analytics.getClass();
        String business_line = analytics.getBusiness_line();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.bookingDetailTransformer;
        BookingDetails booking_details = analytics.getBooking_details();
        if (booking_details == null) {
            booking_details = new BookingDetails(null, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.commons.reminderWidgetV2.models.a(business_line, (in.swiggy.android.tejas.commons.reminderWidgetV2.models.b) cVar.transform(booking_details));
    }
}
