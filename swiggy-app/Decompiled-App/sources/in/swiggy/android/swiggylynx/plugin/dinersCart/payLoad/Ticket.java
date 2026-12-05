package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import androidx.activity.a;
import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002A@B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJd\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J'\u0010-\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b+\u0010,R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010\u0013R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010.\u0012\u0004\b3\u00101\u001a\u0004\b2\u0010\u0013R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00104\u0012\u0004\b6\u00101\u001a\u0004\b5\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010.\u0012\u0004\b8\u00101\u001a\u0004\b7\u0010\u0013R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010.\u0012\u0004\b:\u00101\u001a\u0004\b9\u0010\u0013R\"\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00104\u0012\u0004\b<\u00101\u001a\u0004\b;\u0010\u0016R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010=\u0012\u0004\b?\u00101\u001a\u0004\b>\u0010\u001b¨\u0006B"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Ticket;", "", "", "slotId", "availableInventoryCount", "", EntityTileTextContainer.TITLE, "bookingPrice", "discountPercentage", "displayFee", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Subtitle;", "subtitle", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Subtitle;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Subtitle;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Subtitle;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Subtitle;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Ticket;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Ticket;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/Integer;", "getSlotId", "getSlotId$annotations", "()V", "getAvailableInventoryCount", "getAvailableInventoryCount$annotations", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "getBookingPrice", "getBookingPrice$annotations", "getDiscountPercentage", "getDiscountPercentage$annotations", "getDisplayFee", "getDisplayFee$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Subtitle;", "getSubtitle", "getSubtitle$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Ticket {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Integer availableInventoryCount;
    private final Integer bookingPrice;
    private final Integer discountPercentage;
    private final String displayFee;
    private final Integer slotId;
    private final Subtitle subtitle;
    private final String title;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Ticket$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Ticket;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Ticket$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Ticket(int i2, Integer num, Integer num2, String str, Integer num3, Integer num4, String str2, Subtitle subtitle, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.slotId = null;
        } else {
            this.slotId = num;
        }
        if ((i2 & 2) == 0) {
            this.availableInventoryCount = null;
        } else {
            this.availableInventoryCount = num2;
        }
        if ((i2 & 4) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i2 & 8) == 0) {
            this.bookingPrice = null;
        } else {
            this.bookingPrice = num3;
        }
        if ((i2 & 16) == 0) {
            this.discountPercentage = null;
        } else {
            this.discountPercentage = num4;
        }
        if ((i2 & 32) == 0) {
            this.displayFee = null;
        } else {
            this.displayFee = str2;
        }
        if ((i2 & 64) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = subtitle;
        }
    }

    public static /* synthetic */ Ticket copy$default(Ticket ticket, Integer num, Integer num2, String str, Integer num3, Integer num4, String str2, Subtitle subtitle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = ticket.slotId;
        }
        if ((i2 & 2) != 0) {
            num2 = ticket.availableInventoryCount;
        }
        if ((i2 & 4) != 0) {
            str = ticket.title;
        }
        if ((i2 & 8) != 0) {
            num3 = ticket.bookingPrice;
        }
        if ((i2 & 16) != 0) {
            num4 = ticket.discountPercentage;
        }
        if ((i2 & 32) != 0) {
            str2 = ticket.displayFee;
        }
        if ((i2 & 64) != 0) {
            subtitle = ticket.subtitle;
        }
        String str3 = str2;
        Subtitle subtitle2 = subtitle;
        Integer num5 = num4;
        String str4 = str;
        return ticket.copy(num, num2, str4, num3, num5, str3, subtitle2);
    }

    public static /* synthetic */ void getAvailableInventoryCount$annotations() {
    }

    public static /* synthetic */ void getBookingPrice$annotations() {
    }

    public static /* synthetic */ void getDiscountPercentage$annotations() {
    }

    public static /* synthetic */ void getDisplayFee$annotations() {
    }

    public static /* synthetic */ void getSlotId$annotations() {
    }

    public static /* synthetic */ void getSubtitle$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(Ticket self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.slotId != null) {
            output.i(serialDesc, 0, o0.f88561a, self.slotId);
        }
        if (output.o(serialDesc) || self.availableInventoryCount != null) {
            output.i(serialDesc, 1, o0.f88561a, self.availableInventoryCount);
        }
        if (output.o(serialDesc) || self.title != null) {
            output.i(serialDesc, 2, z1.f88597a, self.title);
        }
        if (output.o(serialDesc) || self.bookingPrice != null) {
            output.i(serialDesc, 3, o0.f88561a, self.bookingPrice);
        }
        if (output.o(serialDesc) || self.discountPercentage != null) {
            output.i(serialDesc, 4, o0.f88561a, self.discountPercentage);
        }
        if (output.o(serialDesc) || self.displayFee != null) {
            output.i(serialDesc, 5, z1.f88597a, self.displayFee);
        }
        if (!output.o(serialDesc) && self.subtitle == null) {
            return;
        }
        output.i(serialDesc, 6, Subtitle$$serializer.INSTANCE, self.subtitle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBookingPrice() {
        return this.bookingPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDiscountPercentage() {
        return this.discountPercentage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayFee() {
        return this.displayFee;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Subtitle getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final Ticket copy(Integer slotId, Integer availableInventoryCount, String title, Integer bookingPrice, Integer discountPercentage, String displayFee, Subtitle subtitle) {
        return new Ticket(slotId, availableInventoryCount, title, bookingPrice, discountPercentage, displayFee, subtitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Ticket)) {
            return false;
        }
        Ticket ticket = (Ticket) other;
        return Intrinsics.e(this.slotId, ticket.slotId) && Intrinsics.e(this.availableInventoryCount, ticket.availableInventoryCount) && Intrinsics.e(this.title, ticket.title) && Intrinsics.e(this.bookingPrice, ticket.bookingPrice) && Intrinsics.e(this.discountPercentage, ticket.discountPercentage) && Intrinsics.e(this.displayFee, ticket.displayFee) && Intrinsics.e(this.subtitle, ticket.subtitle);
    }

    public final Integer getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    public final Integer getBookingPrice() {
        return this.bookingPrice;
    }

    public final Integer getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final String getDisplayFee() {
        return this.displayFee;
    }

    public final Integer getSlotId() {
        return this.slotId;
    }

    public final Subtitle getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Integer num = this.slotId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.availableInventoryCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.bookingPrice;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.discountPercentage;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.displayFee;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Subtitle subtitle = this.subtitle;
        return iHashCode6 + (subtitle != null ? subtitle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.slotId;
        Integer num2 = this.availableInventoryCount;
        String str = this.title;
        Integer num3 = this.bookingPrice;
        Integer num4 = this.discountPercentage;
        String str2 = this.displayFee;
        Subtitle subtitle = this.subtitle;
        StringBuilder sb = new StringBuilder("Ticket(slotId=");
        sb.append(num);
        sb.append(", availableInventoryCount=");
        sb.append(num2);
        sb.append(", title=");
        a.y(num3, str, ", bookingPrice=", ", discountPercentage=", sb);
        a1.y(num4, ", displayFee=", str2, ", subtitle=", sb);
        sb.append(subtitle);
        sb.append(")");
        return sb.toString();
    }

    public Ticket() {
        this((Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (Subtitle) null, 127, (DefaultConstructorMarker) null);
    }

    public Ticket(Integer num, Integer num2, String str, Integer num3, Integer num4, String str2, Subtitle subtitle) {
        this.slotId = num;
        this.availableInventoryCount = num2;
        this.title = str;
        this.bookingPrice = num3;
        this.discountPercentage = num4;
        this.displayFee = str2;
        this.subtitle = subtitle;
    }

    public /* synthetic */ Ticket(Integer num, Integer num2, String str, Integer num3, Integer num4, String str2, Subtitle subtitle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num3, (i2 & 16) != 0 ? null : num4, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : subtitle);
    }
}
