package in.swiggy.android.feature.landing.navigation;

import defpackage.w;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f49277a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CalendarData f49278c;

    public j(long j2, String str, CalendarData calendarData) {
        str.getClass();
        this.f49277a = j2;
        this.b = str;
        this.f49278c = calendarData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f49277a == jVar.f49277a && Intrinsics.e(this.b, jVar.b) && this.f49278c.equals(jVar.f49278c);
    }

    public final int hashCode() {
        return this.f49278c.hashCode() + w.b(Long.hashCode(this.f49277a) * 31, 31, this.b);
    }

    public final String toString() {
        return "HandleOccasionCalendar(selectedDate=" + this.f49277a + ", screenName=" + this.b + ", calendarData=" + this.f49278c + ")";
    }
}
