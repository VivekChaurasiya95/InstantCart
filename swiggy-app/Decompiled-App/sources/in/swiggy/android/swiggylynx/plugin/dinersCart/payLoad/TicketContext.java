package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJX\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b0\u0010.\u001a\u0004\b/\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b2\u0010.\u001a\u0004\b1\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00103\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010+\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010\u001bR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010+\u0012\u0004\b9\u0010.\u001a\u0004\b8\u0010\u001b¨\u0006<"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "", "", "referralCode", "offerId", "orderId", "", "reservationTimestamp", "ticketId", "sourcePage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReferralCode", "getReferralCode$annotations", "()V", "getOfferId", "getOfferId$annotations", "getOrderId", "getOrderId$annotations", "Ljava/lang/Long;", "getReservationTimestamp", "getReservationTimestamp$annotations", "getTicketId", "getTicketId$annotations", "getSourcePage", "getSourcePage$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class TicketContext {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String offerId;
    private final String orderId;
    private final String referralCode;
    private final Long reservationTimestamp;
    private final String sourcePage;
    private final String ticketId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return TicketContext$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TicketContext(int i2, String str, String str2, String str3, Long l2, String str4, String str5, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.referralCode = null;
        } else {
            this.referralCode = str;
        }
        if ((i2 & 2) == 0) {
            this.offerId = null;
        } else {
            this.offerId = str2;
        }
        if ((i2 & 4) == 0) {
            this.orderId = null;
        } else {
            this.orderId = str3;
        }
        if ((i2 & 8) == 0) {
            this.reservationTimestamp = null;
        } else {
            this.reservationTimestamp = l2;
        }
        if ((i2 & 16) == 0) {
            this.ticketId = null;
        } else {
            this.ticketId = str4;
        }
        if ((i2 & 32) == 0) {
            this.sourcePage = null;
        } else {
            this.sourcePage = str5;
        }
    }

    public static /* synthetic */ TicketContext copy$default(TicketContext ticketContext, String str, String str2, String str3, Long l2, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ticketContext.referralCode;
        }
        if ((i2 & 2) != 0) {
            str2 = ticketContext.offerId;
        }
        if ((i2 & 4) != 0) {
            str3 = ticketContext.orderId;
        }
        if ((i2 & 8) != 0) {
            l2 = ticketContext.reservationTimestamp;
        }
        if ((i2 & 16) != 0) {
            str4 = ticketContext.ticketId;
        }
        if ((i2 & 32) != 0) {
            str5 = ticketContext.sourcePage;
        }
        String str6 = str4;
        String str7 = str5;
        return ticketContext.copy(str, str2, str3, l2, str6, str7);
    }

    public static /* synthetic */ void getOfferId$annotations() {
    }

    public static /* synthetic */ void getOrderId$annotations() {
    }

    public static /* synthetic */ void getReferralCode$annotations() {
    }

    public static /* synthetic */ void getReservationTimestamp$annotations() {
    }

    public static /* synthetic */ void getSourcePage$annotations() {
    }

    public static /* synthetic */ void getTicketId$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(TicketContext self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.referralCode != null) {
            output.i(serialDesc, 0, z1.f88597a, self.referralCode);
        }
        if (output.o(serialDesc) || self.offerId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.offerId);
        }
        if (output.o(serialDesc) || self.orderId != null) {
            output.i(serialDesc, 2, z1.f88597a, self.orderId);
        }
        if (output.o(serialDesc) || self.reservationTimestamp != null) {
            output.i(serialDesc, 3, v0.f88578a, self.reservationTimestamp);
        }
        if (output.o(serialDesc) || self.ticketId != null) {
            output.i(serialDesc, 4, z1.f88597a, self.ticketId);
        }
        if (!output.o(serialDesc) && self.sourcePage == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.sourcePage);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferralCode() {
        return this.referralCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getReservationTimestamp() {
        return this.reservationTimestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTicketId() {
        return this.ticketId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSourcePage() {
        return this.sourcePage;
    }

    @NotNull
    public final TicketContext copy(String referralCode, String offerId, String orderId, Long reservationTimestamp, String ticketId, String sourcePage) {
        return new TicketContext(referralCode, offerId, orderId, reservationTimestamp, ticketId, sourcePage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketContext)) {
            return false;
        }
        TicketContext ticketContext = (TicketContext) other;
        return Intrinsics.e(this.referralCode, ticketContext.referralCode) && Intrinsics.e(this.offerId, ticketContext.offerId) && Intrinsics.e(this.orderId, ticketContext.orderId) && Intrinsics.e(this.reservationTimestamp, ticketContext.reservationTimestamp) && Intrinsics.e(this.ticketId, ticketContext.ticketId) && Intrinsics.e(this.sourcePage, ticketContext.sourcePage);
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getReferralCode() {
        return this.referralCode;
    }

    public final Long getReservationTimestamp() {
        return this.reservationTimestamp;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getTicketId() {
        return this.ticketId;
    }

    public int hashCode() {
        String str = this.referralCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.reservationTimestamp;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.ticketId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourcePage;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.referralCode;
        String str2 = this.offerId;
        String str3 = this.orderId;
        Long l2 = this.reservationTimestamp;
        String str4 = this.ticketId;
        String str5 = this.sourcePage;
        StringBuilder sbW = w.w("TicketContext(referralCode=", str, ", offerId=", str2, ", orderId=");
        sbW.append(str3);
        sbW.append(", reservationTimestamp=");
        sbW.append(l2);
        sbW.append(", ticketId=");
        return l.w(sbW, str4, ", sourcePage=", str5, ")");
    }

    public TicketContext() {
        this((String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public TicketContext(String str, String str2, String str3, Long l2, String str4, String str5) {
        this.referralCode = str;
        this.offerId = str2;
        this.orderId = str3;
        this.reservationTimestamp = l2;
        this.ticketId = str4;
        this.sourcePage = str5;
    }

    public /* synthetic */ TicketContext(String str, String str2, String str3, Long l2, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5);
    }
}
