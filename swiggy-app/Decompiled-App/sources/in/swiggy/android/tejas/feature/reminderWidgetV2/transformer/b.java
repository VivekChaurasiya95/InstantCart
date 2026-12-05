package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.BookingDetails;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BookingDetails bookingDetails = (BookingDetails) obj;
        bookingDetails.getClass();
        return new in.swiggy.android.tejas.commons.reminderWidgetV2.models.b(bookingDetails.getId(), bookingDetails.getType());
    }
}
