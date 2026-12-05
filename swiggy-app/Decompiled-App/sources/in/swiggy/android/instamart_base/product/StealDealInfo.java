package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0002ZYBi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0010\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b+\u0010)J\u0012\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b.\u0010)J\u0010\u0010/\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b1\u0010\u001dJ\u0010\u00102\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b4\u00105J\u0084\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b8\u0010%J\u0010\u00109\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b9\u0010\u001dJ\u001a\u0010<\u001a\u00020\u00142\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=J'\u0010E\u001a\u00020!2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0001¢\u0006\u0004\bC\u0010DR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010F\u001a\u0004\bG\u0010%R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010H\u001a\u0004\bI\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010J\u001a\u0004\bK\u0010)R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bL\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bM\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010N\u001a\u0004\bO\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bP\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010Q\u001a\u0004\bR\u00100R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010S\u001a\u0004\bT\u0010\u001dR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bV\u00103R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010W\u001a\u0004\bX\u00105¨\u0006["}, d2 = {"Lin/swiggy/android/instamart_base/product/StealDealInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "offerId", "Lin/swiggy/android/instamart_base/product/StealDealStatus;", "status", "Lin/swiggy/android/instamart_base/product/StealDealComm;", "statusComm", "disabledToastMsg", "limitBreachToastMsg", "Lin/swiggy/android/instamart_base/product/ProgressBarStyle;", "progressBarStyle", "readyToOrderToastMsg", "Lin/swiggy/android/instamart_base/product/PreselectStatus;", "preselectStatus", "", "maxAllowedCampaignQuantity", "", "campaignMov", "", "rnrThresholdCrossed", "<init>", "(Ljava/lang/String;Lin/swiggy/android/instamart_base/product/StealDealStatus;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/ProgressBarStyle;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/PreselectStatus;IJZ)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Lin/swiggy/android/instamart_base/product/StealDealStatus;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/ProgressBarStyle;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/PreselectStatus;IJZLkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/instamart_base/product/StealDealStatus;", "component3", "()Lin/swiggy/android/instamart_base/product/StealDealComm;", "component4", "component5", "component6", "()Lin/swiggy/android/instamart_base/product/ProgressBarStyle;", "component7", "component8", "()Lin/swiggy/android/instamart_base/product/PreselectStatus;", "component9", "component10", "()J", "component11", "()Z", "copy", "(Ljava/lang/String;Lin/swiggy/android/instamart_base/product/StealDealStatus;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/ProgressBarStyle;Lin/swiggy/android/instamart_base/product/StealDealComm;Lin/swiggy/android/instamart_base/product/PreselectStatus;IJZ)Lin/swiggy/android/instamart_base/product/StealDealInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/StealDealInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getOfferId", "Lin/swiggy/android/instamart_base/product/StealDealStatus;", "getStatus", "Lin/swiggy/android/instamart_base/product/StealDealComm;", "getStatusComm", "getDisabledToastMsg", "getLimitBreachToastMsg", "Lin/swiggy/android/instamart_base/product/ProgressBarStyle;", "getProgressBarStyle", "getReadyToOrderToastMsg", "Lin/swiggy/android/instamart_base/product/PreselectStatus;", "getPreselectStatus", "I", "getMaxAllowedCampaignQuantity", "J", "getCampaignMov", "Z", "getRnrThresholdCrossed", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StealDealInfo implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;
    private final long campaignMov;

    @NotNull
    private final StealDealComm disabledToastMsg;
    private final StealDealComm limitBreachToastMsg;
    private final int maxAllowedCampaignQuantity;

    @NotNull
    private final String offerId;

    @NotNull
    private final PreselectStatus preselectStatus;
    private final ProgressBarStyle progressBarStyle;
    private final StealDealComm readyToOrderToastMsg;
    private final boolean rnrThresholdCrossed;

    @NotNull
    private final StealDealStatus status;

    @NotNull
    private final StealDealComm statusComm;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<StealDealInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/StealDealInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/StealDealInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return StealDealInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<StealDealInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StealDealInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            StealDealStatus stealDealStatusCreateFromParcel = StealDealStatus.CREATOR.createFromParcel(parcel);
            Parcelable.Creator<StealDealComm> creator = StealDealComm.CREATOR;
            return new StealDealInfo(string, stealDealStatusCreateFromParcel, creator.createFromParcel(parcel), creator.createFromParcel(parcel), parcel.readInt() == 0 ? null : creator.createFromParcel(parcel), parcel.readInt() == 0 ? null : ProgressBarStyle.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null, PreselectStatus.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readLong(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StealDealInfo[] newArray(int i2) {
            return new StealDealInfo[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(5)), null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(6)), null, null, null};
    }

    public /* synthetic */ StealDealInfo(int i2, String str, StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, PreselectStatus preselectStatus, int i3, long j2, boolean z, u1 u1Var) {
        if (1999 != (i2 & 1999)) {
            a2.b(i2, 1999, StealDealInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.offerId = str;
        this.status = stealDealStatus;
        this.statusComm = stealDealComm;
        this.disabledToastMsg = stealDealComm2;
        if ((i2 & 16) == 0) {
            this.limitBreachToastMsg = null;
        } else {
            this.limitBreachToastMsg = stealDealComm3;
        }
        if ((i2 & 32) == 0) {
            this.progressBarStyle = null;
        } else {
            this.progressBarStyle = progressBarStyle;
        }
        this.readyToOrderToastMsg = stealDealComm4;
        this.preselectStatus = preselectStatus;
        this.maxAllowedCampaignQuantity = i3;
        this.campaignMov = j2;
        this.rnrThresholdCrossed = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        StealDealStatus[] stealDealStatusArrValues = StealDealStatus.values();
        stealDealStatusArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.StealDealStatus", stealDealStatusArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_$0() {
        PreselectStatus[] preselectStatusArrValues = PreselectStatus.values();
        preselectStatusArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.PreselectStatus", preselectStatusArrValues);
    }

    public static /* synthetic */ StealDealInfo copy$default(StealDealInfo stealDealInfo, String str, StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, PreselectStatus preselectStatus, int i2, long j2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = stealDealInfo.offerId;
        }
        if ((i3 & 2) != 0) {
            stealDealStatus = stealDealInfo.status;
        }
        if ((i3 & 4) != 0) {
            stealDealComm = stealDealInfo.statusComm;
        }
        if ((i3 & 8) != 0) {
            stealDealComm2 = stealDealInfo.disabledToastMsg;
        }
        if ((i3 & 16) != 0) {
            stealDealComm3 = stealDealInfo.limitBreachToastMsg;
        }
        if ((i3 & 32) != 0) {
            progressBarStyle = stealDealInfo.progressBarStyle;
        }
        if ((i3 & 64) != 0) {
            stealDealComm4 = stealDealInfo.readyToOrderToastMsg;
        }
        if ((i3 & 128) != 0) {
            preselectStatus = stealDealInfo.preselectStatus;
        }
        if ((i3 & 256) != 0) {
            i2 = stealDealInfo.maxAllowedCampaignQuantity;
        }
        if ((i3 & 512) != 0) {
            j2 = stealDealInfo.campaignMov;
        }
        if ((i3 & 1024) != 0) {
            z = stealDealInfo.rnrThresholdCrossed;
        }
        boolean z2 = z;
        long j3 = j2;
        PreselectStatus preselectStatus2 = preselectStatus;
        int i4 = i2;
        ProgressBarStyle progressBarStyle2 = progressBarStyle;
        StealDealComm stealDealComm5 = stealDealComm4;
        StealDealComm stealDealComm6 = stealDealComm3;
        StealDealComm stealDealComm7 = stealDealComm;
        return stealDealInfo.copy(str, stealDealStatus, stealDealComm7, stealDealComm2, stealDealComm6, progressBarStyle2, stealDealComm5, preselectStatus2, i4, j3, z2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(StealDealInfo self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.offerId);
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.status);
        StealDealComm$$serializer stealDealComm$$serializer = StealDealComm$$serializer.INSTANCE;
        output.C(serialDesc, 2, stealDealComm$$serializer, self.statusComm);
        output.C(serialDesc, 3, stealDealComm$$serializer, self.disabledToastMsg);
        if (output.o(serialDesc) || self.limitBreachToastMsg != null) {
            output.i(serialDesc, 4, stealDealComm$$serializer, self.limitBreachToastMsg);
        }
        if (output.o(serialDesc) || self.progressBarStyle != null) {
            output.i(serialDesc, 5, ProgressBarStyle$$serializer.INSTANCE, self.progressBarStyle);
        }
        output.i(serialDesc, 6, stealDealComm$$serializer, self.readyToOrderToastMsg);
        output.C(serialDesc, 7, lazyArr[7].getF87262a(), self.preselectStatus);
        output.u(8, self.maxAllowedCampaignQuantity, serialDesc);
        output.F(serialDesc, 9, self.campaignMov);
        output.y(serialDesc, 10, self.rnrThresholdCrossed);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getCampaignMov() {
        return this.campaignMov;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getRnrThresholdCrossed() {
        return this.rnrThresholdCrossed;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StealDealStatus getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StealDealComm getStatusComm() {
        return this.statusComm;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StealDealComm getDisabledToastMsg() {
        return this.disabledToastMsg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StealDealComm getLimitBreachToastMsg() {
        return this.limitBreachToastMsg;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ProgressBarStyle getProgressBarStyle() {
        return this.progressBarStyle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StealDealComm getReadyToOrderToastMsg() {
        return this.readyToOrderToastMsg;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PreselectStatus getPreselectStatus() {
        return this.preselectStatus;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMaxAllowedCampaignQuantity() {
        return this.maxAllowedCampaignQuantity;
    }

    @NotNull
    public final StealDealInfo copy(@NotNull String offerId, @NotNull StealDealStatus status, @NotNull StealDealComm statusComm, @NotNull StealDealComm disabledToastMsg, StealDealComm limitBreachToastMsg, ProgressBarStyle progressBarStyle, StealDealComm readyToOrderToastMsg, @NotNull PreselectStatus preselectStatus, int maxAllowedCampaignQuantity, long campaignMov, boolean rnrThresholdCrossed) {
        offerId.getClass();
        status.getClass();
        statusComm.getClass();
        disabledToastMsg.getClass();
        preselectStatus.getClass();
        return new StealDealInfo(offerId, status, statusComm, disabledToastMsg, limitBreachToastMsg, progressBarStyle, readyToOrderToastMsg, preselectStatus, maxAllowedCampaignQuantity, campaignMov, rnrThresholdCrossed);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StealDealInfo)) {
            return false;
        }
        StealDealInfo stealDealInfo = (StealDealInfo) other;
        return Intrinsics.e(this.offerId, stealDealInfo.offerId) && this.status == stealDealInfo.status && Intrinsics.e(this.statusComm, stealDealInfo.statusComm) && Intrinsics.e(this.disabledToastMsg, stealDealInfo.disabledToastMsg) && Intrinsics.e(this.limitBreachToastMsg, stealDealInfo.limitBreachToastMsg) && Intrinsics.e(this.progressBarStyle, stealDealInfo.progressBarStyle) && Intrinsics.e(this.readyToOrderToastMsg, stealDealInfo.readyToOrderToastMsg) && this.preselectStatus == stealDealInfo.preselectStatus && this.maxAllowedCampaignQuantity == stealDealInfo.maxAllowedCampaignQuantity && this.campaignMov == stealDealInfo.campaignMov && this.rnrThresholdCrossed == stealDealInfo.rnrThresholdCrossed;
    }

    public final long getCampaignMov() {
        return this.campaignMov;
    }

    @NotNull
    public final StealDealComm getDisabledToastMsg() {
        return this.disabledToastMsg;
    }

    public final StealDealComm getLimitBreachToastMsg() {
        return this.limitBreachToastMsg;
    }

    public final int getMaxAllowedCampaignQuantity() {
        return this.maxAllowedCampaignQuantity;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final PreselectStatus getPreselectStatus() {
        return this.preselectStatus;
    }

    public final ProgressBarStyle getProgressBarStyle() {
        return this.progressBarStyle;
    }

    public final StealDealComm getReadyToOrderToastMsg() {
        return this.readyToOrderToastMsg;
    }

    public final boolean getRnrThresholdCrossed() {
        return this.rnrThresholdCrossed;
    }

    @NotNull
    public final StealDealStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final StealDealComm getStatusComm() {
        return this.statusComm;
    }

    public int hashCode() {
        int iHashCode = (this.disabledToastMsg.hashCode() + ((this.statusComm.hashCode() + ((this.status.hashCode() + (this.offerId.hashCode() * 31)) * 31)) * 31)) * 31;
        StealDealComm stealDealComm = this.limitBreachToastMsg;
        int iHashCode2 = (iHashCode + (stealDealComm == null ? 0 : stealDealComm.hashCode())) * 31;
        ProgressBarStyle progressBarStyle = this.progressBarStyle;
        int iHashCode3 = (iHashCode2 + (progressBarStyle == null ? 0 : progressBarStyle.hashCode())) * 31;
        StealDealComm stealDealComm2 = this.readyToOrderToastMsg;
        return Boolean.hashCode(this.rnrThresholdCrossed) + l.c(l.b(this.maxAllowedCampaignQuantity, (this.preselectStatus.hashCode() + ((iHashCode3 + (stealDealComm2 != null ? stealDealComm2.hashCode() : 0)) * 31)) * 31, 31), 31, this.campaignMov);
    }

    @NotNull
    public String toString() {
        String str = this.offerId;
        StealDealStatus stealDealStatus = this.status;
        StealDealComm stealDealComm = this.statusComm;
        StealDealComm stealDealComm2 = this.disabledToastMsg;
        StealDealComm stealDealComm3 = this.limitBreachToastMsg;
        ProgressBarStyle progressBarStyle = this.progressBarStyle;
        StealDealComm stealDealComm4 = this.readyToOrderToastMsg;
        PreselectStatus preselectStatus = this.preselectStatus;
        int i2 = this.maxAllowedCampaignQuantity;
        long j2 = this.campaignMov;
        boolean z = this.rnrThresholdCrossed;
        StringBuilder sb = new StringBuilder("StealDealInfo(offerId=");
        sb.append(str);
        sb.append(", status=");
        sb.append(stealDealStatus);
        sb.append(", statusComm=");
        sb.append(stealDealComm);
        sb.append(", disabledToastMsg=");
        sb.append(stealDealComm2);
        sb.append(", limitBreachToastMsg=");
        sb.append(stealDealComm3);
        sb.append(", progressBarStyle=");
        sb.append(progressBarStyle);
        sb.append(", readyToOrderToastMsg=");
        sb.append(stealDealComm4);
        sb.append(", preselectStatus=");
        sb.append(preselectStatus);
        sb.append(", maxAllowedCampaignQuantity=");
        sb.append(i2);
        sb.append(", campaignMov=");
        sb.append(j2);
        return com.airbnb.lottie.compose.a.q(sb, ", rnrThresholdCrossed=", z, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.offerId);
        this.status.writeToParcel(dest, flags);
        this.statusComm.writeToParcel(dest, flags);
        this.disabledToastMsg.writeToParcel(dest, flags);
        StealDealComm stealDealComm = this.limitBreachToastMsg;
        if (stealDealComm == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stealDealComm.writeToParcel(dest, flags);
        }
        ProgressBarStyle progressBarStyle = this.progressBarStyle;
        if (progressBarStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            progressBarStyle.writeToParcel(dest, flags);
        }
        StealDealComm stealDealComm2 = this.readyToOrderToastMsg;
        if (stealDealComm2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stealDealComm2.writeToParcel(dest, flags);
        }
        this.preselectStatus.writeToParcel(dest, flags);
        dest.writeInt(this.maxAllowedCampaignQuantity);
        dest.writeLong(this.campaignMov);
        dest.writeInt(this.rnrThresholdCrossed ? 1 : 0);
    }

    public StealDealInfo(@NotNull String str, @NotNull StealDealStatus stealDealStatus, @NotNull StealDealComm stealDealComm, @NotNull StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, @NotNull PreselectStatus preselectStatus, int i2, long j2, boolean z) {
        str.getClass();
        stealDealStatus.getClass();
        stealDealComm.getClass();
        stealDealComm2.getClass();
        preselectStatus.getClass();
        this.offerId = str;
        this.status = stealDealStatus;
        this.statusComm = stealDealComm;
        this.disabledToastMsg = stealDealComm2;
        this.limitBreachToastMsg = stealDealComm3;
        this.progressBarStyle = progressBarStyle;
        this.readyToOrderToastMsg = stealDealComm4;
        this.preselectStatus = preselectStatus;
        this.maxAllowedCampaignQuantity = i2;
        this.campaignMov = j2;
        this.rnrThresholdCrossed = z;
    }

    public /* synthetic */ StealDealInfo(String str, StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, StealDealComm stealDealComm3, ProgressBarStyle progressBarStyle, StealDealComm stealDealComm4, PreselectStatus preselectStatus, int i2, long j2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, stealDealStatus, stealDealComm, stealDealComm2, (i3 & 16) != 0 ? null : stealDealComm3, (i3 & 32) != 0 ? null : progressBarStyle, stealDealComm4, preselectStatus, i2, j2, z);
    }
}
