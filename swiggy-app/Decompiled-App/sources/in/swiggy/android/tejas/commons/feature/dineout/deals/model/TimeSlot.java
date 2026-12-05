package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\u0015\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u0012HÆ\u0003Jy\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u0010/\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010#¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TimeSlot;", "", "id", "", "time", "", "groupName", "slotTime", "subText", "availableInventoryCount", "slotStyles", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "primeTag", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "ticketIdCtx", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketIdCtx;", "isDefaultSelected", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Ljava/util/Map;Z)V", "getId", "()I", "getTime", "()Ljava/lang/String;", "getGroupName", "getSlotTime", "getSubText", "getAvailableInventoryCount", "getSlotStyles", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "getPrimeTag", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "getTicketIdCtx", "()Ljava/util/Map;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TimeSlot {
    private final int availableInventoryCount;

    @NotNull
    private final String groupName;
    private final int id;
    private final boolean isDefaultSelected;

    @NotNull
    private final InventoryTextInfo primeTag;

    @NotNull
    private final SlotStylesData slotStyles;

    @NotNull
    private final String slotTime;

    @NotNull
    private final String subText;

    @NotNull
    private final Map<String, TicketIdCtx> ticketIdCtx;

    @NotNull
    private final String time;

    public TimeSlot(int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i3, @NotNull SlotStylesData slotStylesData, @NotNull InventoryTextInfo inventoryTextInfo, @NotNull Map<String, TicketIdCtx> map, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        slotStylesData.getClass();
        inventoryTextInfo.getClass();
        map.getClass();
        this.id = i2;
        this.time = str;
        this.groupName = str2;
        this.slotTime = str3;
        this.subText = str4;
        this.availableInventoryCount = i3;
        this.slotStyles = slotStylesData;
        this.primeTag = inventoryTextInfo;
        this.ticketIdCtx = map;
        this.isDefaultSelected = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeSlot copy$default(TimeSlot timeSlot, int i2, String str, String str2, String str3, String str4, int i3, SlotStylesData slotStylesData, InventoryTextInfo inventoryTextInfo, Map map, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = timeSlot.id;
        }
        if ((i4 & 2) != 0) {
            str = timeSlot.time;
        }
        if ((i4 & 4) != 0) {
            str2 = timeSlot.groupName;
        }
        if ((i4 & 8) != 0) {
            str3 = timeSlot.slotTime;
        }
        if ((i4 & 16) != 0) {
            str4 = timeSlot.subText;
        }
        if ((i4 & 32) != 0) {
            i3 = timeSlot.availableInventoryCount;
        }
        if ((i4 & 64) != 0) {
            slotStylesData = timeSlot.slotStyles;
        }
        if ((i4 & 128) != 0) {
            inventoryTextInfo = timeSlot.primeTag;
        }
        if ((i4 & 256) != 0) {
            map = timeSlot.ticketIdCtx;
        }
        if ((i4 & 512) != 0) {
            z = timeSlot.isDefaultSelected;
        }
        Map map2 = map;
        boolean z2 = z;
        SlotStylesData slotStylesData2 = slotStylesData;
        InventoryTextInfo inventoryTextInfo2 = inventoryTextInfo;
        String str5 = str4;
        int i5 = i3;
        return timeSlot.copy(i2, str, str2, str3, str5, i5, slotStylesData2, inventoryTextInfo2, map2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsDefaultSelected() {
        return this.isDefaultSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSlotTime() {
        return this.slotTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SlotStylesData getSlotStyles() {
        return this.slotStyles;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final InventoryTextInfo getPrimeTag() {
        return this.primeTag;
    }

    @NotNull
    public final Map<String, TicketIdCtx> component9() {
        return this.ticketIdCtx;
    }

    @NotNull
    public final TimeSlot copy(int id, @NotNull String time, @NotNull String groupName, @NotNull String slotTime, @NotNull String subText, int availableInventoryCount, @NotNull SlotStylesData slotStyles, @NotNull InventoryTextInfo primeTag, @NotNull Map<String, TicketIdCtx> ticketIdCtx, boolean isDefaultSelected) {
        time.getClass();
        groupName.getClass();
        slotTime.getClass();
        subText.getClass();
        slotStyles.getClass();
        primeTag.getClass();
        ticketIdCtx.getClass();
        return new TimeSlot(id, time, groupName, slotTime, subText, availableInventoryCount, slotStyles, primeTag, ticketIdCtx, isDefaultSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSlot)) {
            return false;
        }
        TimeSlot timeSlot = (TimeSlot) other;
        return this.id == timeSlot.id && Intrinsics.e(this.time, timeSlot.time) && Intrinsics.e(this.groupName, timeSlot.groupName) && Intrinsics.e(this.slotTime, timeSlot.slotTime) && Intrinsics.e(this.subText, timeSlot.subText) && this.availableInventoryCount == timeSlot.availableInventoryCount && Intrinsics.e(this.slotStyles, timeSlot.slotStyles) && Intrinsics.e(this.primeTag, timeSlot.primeTag) && Intrinsics.e(this.ticketIdCtx, timeSlot.ticketIdCtx) && this.isDefaultSelected == timeSlot.isDefaultSelected;
    }

    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    @NotNull
    public final String getGroupName() {
        return this.groupName;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final InventoryTextInfo getPrimeTag() {
        return this.primeTag;
    }

    @NotNull
    public final SlotStylesData getSlotStyles() {
        return this.slotStyles;
    }

    @NotNull
    public final String getSlotTime() {
        return this.slotTime;
    }

    @NotNull
    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    public final Map<String, TicketIdCtx> getTicketIdCtx() {
        return this.ticketIdCtx;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isDefaultSelected) + a.d(this.ticketIdCtx, (this.primeTag.hashCode() + ((this.slotStyles.hashCode() + l.b(this.availableInventoryCount, w.b(w.b(w.b(w.b(Integer.hashCode(this.id) * 31, 31, this.time), 31, this.groupName), 31, this.slotTime), 31, this.subText), 31)) * 31)) * 31, 31);
    }

    public final boolean isDefaultSelected() {
        return this.isDefaultSelected;
    }

    @NotNull
    public String toString() {
        int i2 = this.id;
        String str = this.time;
        String str2 = this.groupName;
        String str3 = this.slotTime;
        String str4 = this.subText;
        int i3 = this.availableInventoryCount;
        SlotStylesData slotStylesData = this.slotStyles;
        InventoryTextInfo inventoryTextInfo = this.primeTag;
        Map<String, TicketIdCtx> map = this.ticketIdCtx;
        boolean z = this.isDefaultSelected;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "TimeSlot(id=", ", time=", str, ", groupName=");
        androidx.compose.ui.unit.a.z(sbN, str2, ", slotTime=", str3, ", subText=");
        androidx.compose.ui.unit.a.y(sbN, str4, ", availableInventoryCount=", i3, ", slotStyles=");
        sbN.append(slotStylesData);
        sbN.append(", primeTag=");
        sbN.append(inventoryTextInfo);
        sbN.append(", ticketIdCtx=");
        sbN.append(map);
        sbN.append(", isDefaultSelected=");
        sbN.append(z);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ TimeSlot(int i2, String str, String str2, String str3, String str4, int i3, SlotStylesData slotStylesData, InventoryTextInfo inventoryTextInfo, Map map, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, str2, str3, str4, i3, slotStylesData, inventoryTextInfo, map, (i4 & 512) != 0 ? false : z);
    }
}
