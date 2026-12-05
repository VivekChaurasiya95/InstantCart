package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\tHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoInternal;", "", "day", "", "date", "time", "", "subtext", "availableInventoryCount", "", "slotGroups", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotGroups;", "displayType", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoDisplayType;", EntityTileTextContainer.MONTH, "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoDisplayType;Ljava/lang/String;)V", "getDay", "()Ljava/lang/String;", "getDate", "getTime", "()J", "getSubtext", "getAvailableInventoryCount", "()I", "getSlotGroups", "()Ljava/util/List;", "getDisplayType", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoDisplayType;", "getMonth", "dateStyles", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "getDateStyles", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "setDateStyles", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealDateInfoInternal {
    private final int availableInventoryCount;

    @NotNull
    private final String date;
    private SlotStylesData dateStyles;

    @NotNull
    private final String day;
    private final DealDateInfoDisplayType displayType;
    private final String month;
    private final List<SlotGroups> slotGroups;

    @NotNull
    private final String subtext;
    private final long time;

    public /* synthetic */ DealDateInfoInternal(String str, String str2, long j2, String str3, int i2, List list, DealDateInfoDisplayType dealDateInfoDisplayType, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j2, str3, i2, list, dealDateInfoDisplayType, (i3 & 128) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DealDateInfoInternal copy$default(DealDateInfoInternal dealDateInfoInternal, String str, String str2, long j2, String str3, int i2, List list, DealDateInfoDisplayType dealDateInfoDisplayType, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = dealDateInfoInternal.day;
        }
        if ((i3 & 2) != 0) {
            str2 = dealDateInfoInternal.date;
        }
        if ((i3 & 4) != 0) {
            j2 = dealDateInfoInternal.time;
        }
        if ((i3 & 8) != 0) {
            str3 = dealDateInfoInternal.subtext;
        }
        if ((i3 & 16) != 0) {
            i2 = dealDateInfoInternal.availableInventoryCount;
        }
        if ((i3 & 32) != 0) {
            list = dealDateInfoInternal.slotGroups;
        }
        if ((i3 & 64) != 0) {
            dealDateInfoDisplayType = dealDateInfoInternal.displayType;
        }
        if ((i3 & 128) != 0) {
            str4 = dealDateInfoInternal.month;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        long j3 = j2;
        return dealDateInfoInternal.copy(str, str2, j3, str6, i2, list2, dealDateInfoDisplayType, str5);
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    public final List<SlotGroups> component6() {
        return this.slotGroups;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DealDateInfoDisplayType getDisplayType() {
        return this.displayType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMonth() {
        return this.month;
    }

    @NotNull
    public final DealDateInfoInternal copy(@NotNull String day, @NotNull String date, long time, @NotNull String subtext, int availableInventoryCount, List<SlotGroups> slotGroups, DealDateInfoDisplayType displayType, String month) {
        day.getClass();
        date.getClass();
        subtext.getClass();
        return new DealDateInfoInternal(day, date, time, subtext, availableInventoryCount, slotGroups, displayType, month);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealDateInfoInternal)) {
            return false;
        }
        DealDateInfoInternal dealDateInfoInternal = (DealDateInfoInternal) other;
        return Intrinsics.e(this.day, dealDateInfoInternal.day) && Intrinsics.e(this.date, dealDateInfoInternal.date) && this.time == dealDateInfoInternal.time && Intrinsics.e(this.subtext, dealDateInfoInternal.subtext) && this.availableInventoryCount == dealDateInfoInternal.availableInventoryCount && Intrinsics.e(this.slotGroups, dealDateInfoInternal.slotGroups) && this.displayType == dealDateInfoInternal.displayType && Intrinsics.e(this.month, dealDateInfoInternal.month);
    }

    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    public final SlotStylesData getDateStyles() {
        return this.dateStyles;
    }

    @NotNull
    public final String getDay() {
        return this.day;
    }

    public final DealDateInfoDisplayType getDisplayType() {
        return this.displayType;
    }

    public final String getMonth() {
        return this.month;
    }

    public final List<SlotGroups> getSlotGroups() {
        return this.slotGroups;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        int iB = l.b(this.availableInventoryCount, w.b(l.c(w.b(this.day.hashCode() * 31, 31, this.date), 31, this.time), 31, this.subtext), 31);
        List<SlotGroups> list = this.slotGroups;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        DealDateInfoDisplayType dealDateInfoDisplayType = this.displayType;
        int iHashCode2 = (iHashCode + (dealDateInfoDisplayType == null ? 0 : dealDateInfoDisplayType.hashCode())) * 31;
        String str = this.month;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setDateStyles(SlotStylesData slotStylesData) {
        this.dateStyles = slotStylesData;
    }

    @NotNull
    public String toString() {
        String str = this.day;
        String str2 = this.date;
        long j2 = this.time;
        String str3 = this.subtext;
        int i2 = this.availableInventoryCount;
        List<SlotGroups> list = this.slotGroups;
        DealDateInfoDisplayType dealDateInfoDisplayType = this.displayType;
        String str4 = this.month;
        StringBuilder sbW = w.w("DealDateInfoInternal(day=", str, ", date=", str2, ", time=");
        sbW.append(j2);
        sbW.append(", subtext=");
        sbW.append(str3);
        sbW.append(", availableInventoryCount=");
        sbW.append(i2);
        sbW.append(", slotGroups=");
        sbW.append(list);
        sbW.append(", displayType=");
        sbW.append(dealDateInfoDisplayType);
        sbW.append(", month=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public DealDateInfoInternal(@NotNull String str, @NotNull String str2, long j2, @NotNull String str3, int i2, List<SlotGroups> list, DealDateInfoDisplayType dealDateInfoDisplayType, String str4) {
        a.u(str, str2, str3);
        this.day = str;
        this.date = str2;
        this.time = j2;
        this.subtext = str3;
        this.availableInventoryCount = i2;
        this.slotGroups = list;
        this.displayType = dealDateInfoDisplayType;
        this.month = str4;
    }
}
