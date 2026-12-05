package in.swiggy.android.feature.collection.navigation;

import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48095a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CalendarData f48096c;

    public g(long j2, String str, CalendarData calendarData) {
        str.getClass();
        this.f48095a = j2;
        this.b = str;
        this.f48096c = calendarData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f48095a == gVar.f48095a && Intrinsics.e(this.b, gVar.b) && this.f48096c.equals(gVar.f48096c);
    }

    public final int hashCode() {
        return this.f48096c.hashCode() + defpackage.w.b(Long.hashCode(this.f48095a) * 31, 31, this.b);
    }

    public final String toString() {
        return "HandleOccasionCalendar(selectedDate=" + this.f48095a + ", screenName=" + this.b + ", calendarData=" + this.f48096c + ")";
    }
}
