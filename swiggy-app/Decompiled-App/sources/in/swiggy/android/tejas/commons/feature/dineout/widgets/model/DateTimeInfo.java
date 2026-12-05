package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DateTimeInfo;", "", "day", "", "date", "timeString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDay", "()Ljava/lang/String;", "getDate", "getTimeString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DateTimeInfo {

    @NotNull
    private final String date;

    @NotNull
    private final String day;

    @NotNull
    private final String timeString;

    public DateTimeInfo(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.day = str;
        this.date = str2;
        this.timeString = str3;
    }

    public static /* synthetic */ DateTimeInfo copy$default(DateTimeInfo dateTimeInfo, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dateTimeInfo.day;
        }
        if ((i2 & 2) != 0) {
            str2 = dateTimeInfo.date;
        }
        if ((i2 & 4) != 0) {
            str3 = dateTimeInfo.timeString;
        }
        return dateTimeInfo.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimeString() {
        return this.timeString;
    }

    @NotNull
    public final DateTimeInfo copy(@NotNull String day, @NotNull String date, @NotNull String timeString) {
        day.getClass();
        date.getClass();
        timeString.getClass();
        return new DateTimeInfo(day, date, timeString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateTimeInfo)) {
            return false;
        }
        DateTimeInfo dateTimeInfo = (DateTimeInfo) other;
        return Intrinsics.e(this.day, dateTimeInfo.day) && Intrinsics.e(this.date, dateTimeInfo.date) && Intrinsics.e(this.timeString, dateTimeInfo.timeString);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getDay() {
        return this.day;
    }

    @NotNull
    public final String getTimeString() {
        return this.timeString;
    }

    public int hashCode() {
        return this.timeString.hashCode() + w.b(this.day.hashCode() * 31, 31, this.date);
    }

    @NotNull
    public String toString() {
        String str = this.day;
        String str2 = this.date;
        return l.v(w.w("DateTimeInfo(day=", str, ", date=", str2, ", timeString="), this.timeString, ")");
    }
}
