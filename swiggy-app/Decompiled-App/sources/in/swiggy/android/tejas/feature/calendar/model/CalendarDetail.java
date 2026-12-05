package in.swiggy.android.tejas.feature.calendar.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/calendar/model/CalendarDetail;", "Ljava/io/Serializable;", "", "startDate", "J", "b", "()J", "endDate", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CalendarDetail implements Serializable {

    @SerializedName("endDate")
    private final long endDate;

    @SerializedName("startDate")
    private final long startDate;

    public CalendarDetail(long j2, long j3) {
        this.startDate = j2;
        this.endDate = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarDetail)) {
            return false;
        }
        CalendarDetail calendarDetail = (CalendarDetail) obj;
        return this.startDate == calendarDetail.startDate && this.endDate == calendarDetail.endDate;
    }

    public final int hashCode() {
        return Long.hashCode(this.endDate) + (Long.hashCode(this.startDate) * 31);
    }

    public final String toString() {
        return w.i(this.endDate, ")", w.s(this.startDate, "CalendarDetail(startDate=", ", endDate="));
    }
}
