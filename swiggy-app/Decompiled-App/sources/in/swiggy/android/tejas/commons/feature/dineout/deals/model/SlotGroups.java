package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010(\u001a\u00020\u0010HÆ\u0003Ji\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0007HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotGroups;", "", EntityTileTextContainer.TITLE, "", "subtitle", "iconUrl", "id", "", "isSlotGroupExpanded", "", "availableInventoryCount", "availableInventoryText", "slots", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TimeSlot;", "limiter", "Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZILjava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIconUrl", "getId", "()I", "()Z", "getAvailableInventoryCount", "getAvailableInventoryText", "getSlots", "()Ljava/util/List;", "getLimiter", "()Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SlotGroups {
    private final int availableInventoryCount;

    @NotNull
    private final String availableInventoryText;

    @NotNull
    private final String iconUrl;
    private final int id;
    private final boolean isSlotGroupExpanded;

    @NotNull
    private final TextLimiterInternal limiter;

    @NotNull
    private final List<TimeSlot> slots;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public SlotGroups(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, boolean z, int i3, @NotNull String str4, @NotNull List<TimeSlot> list, @NotNull TextLimiterInternal textLimiterInternal) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        textLimiterInternal.getClass();
        this.title = str;
        this.subtitle = str2;
        this.iconUrl = str3;
        this.id = i2;
        this.isSlotGroupExpanded = z;
        this.availableInventoryCount = i3;
        this.availableInventoryText = str4;
        this.slots = list;
        this.limiter = textLimiterInternal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SlotGroups copy$default(SlotGroups slotGroups, String str, String str2, String str3, int i2, boolean z, int i3, String str4, List list, TextLimiterInternal textLimiterInternal, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = slotGroups.title;
        }
        if ((i4 & 2) != 0) {
            str2 = slotGroups.subtitle;
        }
        if ((i4 & 4) != 0) {
            str3 = slotGroups.iconUrl;
        }
        if ((i4 & 8) != 0) {
            i2 = slotGroups.id;
        }
        if ((i4 & 16) != 0) {
            z = slotGroups.isSlotGroupExpanded;
        }
        if ((i4 & 32) != 0) {
            i3 = slotGroups.availableInventoryCount;
        }
        if ((i4 & 64) != 0) {
            str4 = slotGroups.availableInventoryText;
        }
        if ((i4 & 128) != 0) {
            list = slotGroups.slots;
        }
        if ((i4 & 256) != 0) {
            textLimiterInternal = slotGroups.limiter;
        }
        List list2 = list;
        TextLimiterInternal textLimiterInternal2 = textLimiterInternal;
        int i5 = i3;
        String str5 = str4;
        boolean z2 = z;
        String str6 = str3;
        return slotGroups.copy(str, str2, str6, i2, z2, i5, str5, list2, textLimiterInternal2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSlotGroupExpanded() {
        return this.isSlotGroupExpanded;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAvailableInventoryText() {
        return this.availableInventoryText;
    }

    @NotNull
    public final List<TimeSlot> component8() {
        return this.slots;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextLimiterInternal getLimiter() {
        return this.limiter;
    }

    @NotNull
    public final SlotGroups copy(@NotNull String title, @NotNull String subtitle, @NotNull String iconUrl, int id, boolean isSlotGroupExpanded, int availableInventoryCount, @NotNull String availableInventoryText, @NotNull List<TimeSlot> slots, @NotNull TextLimiterInternal limiter) {
        title.getClass();
        subtitle.getClass();
        iconUrl.getClass();
        availableInventoryText.getClass();
        slots.getClass();
        limiter.getClass();
        return new SlotGroups(title, subtitle, iconUrl, id, isSlotGroupExpanded, availableInventoryCount, availableInventoryText, slots, limiter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlotGroups)) {
            return false;
        }
        SlotGroups slotGroups = (SlotGroups) other;
        return Intrinsics.e(this.title, slotGroups.title) && Intrinsics.e(this.subtitle, slotGroups.subtitle) && Intrinsics.e(this.iconUrl, slotGroups.iconUrl) && this.id == slotGroups.id && this.isSlotGroupExpanded == slotGroups.isSlotGroupExpanded && this.availableInventoryCount == slotGroups.availableInventoryCount && Intrinsics.e(this.availableInventoryText, slotGroups.availableInventoryText) && Intrinsics.e(this.slots, slotGroups.slots) && Intrinsics.e(this.limiter, slotGroups.limiter);
    }

    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    @NotNull
    public final String getAvailableInventoryText() {
        return this.availableInventoryText;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final TextLimiterInternal getLimiter() {
        return this.limiter;
    }

    @NotNull
    public final List<TimeSlot> getSlots() {
        return this.slots;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.limiter.hashCode() + l.d(w.b(l.b(this.availableInventoryCount, w.c(l.b(this.id, w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.iconUrl), 31), 31, this.isSlotGroupExpanded), 31), 31, this.availableInventoryText), 31, this.slots);
    }

    public final boolean isSlotGroupExpanded() {
        return this.isSlotGroupExpanded;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.iconUrl;
        int i2 = this.id;
        boolean z = this.isSlotGroupExpanded;
        int i3 = this.availableInventoryCount;
        String str4 = this.availableInventoryText;
        List<TimeSlot> list = this.slots;
        TextLimiterInternal textLimiterInternal = this.limiter;
        StringBuilder sbW = w.w("SlotGroups(title=", str, ", subtitle=", str2, ", iconUrl=");
        a.y(sbW, str3, ", id=", i2, ", isSlotGroupExpanded=");
        h.C(sbW, z, ", availableInventoryCount=", i3, ", availableInventoryText=");
        androidx.activity.a.A(sbW, str4, ", slots=", list, ", limiter=");
        sbW.append(textLimiterInternal);
        sbW.append(")");
        return sbW.toString();
    }
}
