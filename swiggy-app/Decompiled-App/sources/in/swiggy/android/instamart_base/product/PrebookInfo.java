package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 72\u00020\u00012\u00020\u0002:\u000287B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b&\u0010$JJ\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b,\u0010\u001bJ\u001a\u0010/\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010\"R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010$R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b5\u0010$R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b6\u0010$¨\u00069"}, d2 = {"Lin/swiggy/android/instamart_base/product/PrebookInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "showHalfCard", "", "Lin/swiggy/android/instamart_base/product/PrebookPriceDetails;", "priceDetails", "bookingPriceDetails", "pendingPriceDetails", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZLjava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/PrebookInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Z", "component2", "()Ljava/util/List;", "component3", "component4", "copy", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;)Lin/swiggy/android/instamart_base/product/PrebookInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShowHalfCard", "Ljava/util/List;", "getPriceDetails", "getBookingPriceDetails", "getPendingPriceDetails", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PrebookInfo implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    private final List<PrebookPriceDetails> bookingPriceDetails;

    @NotNull
    private final List<PrebookPriceDetails> pendingPriceDetails;

    @NotNull
    private final List<PrebookPriceDetails> priceDetails;
    private final boolean showHalfCard;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<PrebookInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/PrebookInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/PrebookInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PrebookInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<PrebookInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrebookInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            int iA = 0;
            boolean z = parcel.readInt() != 0;
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA2 = 0;
            while (iA2 != i2) {
                iA2 = h.a(PrebookPriceDetails.CREATOR, parcel, arrayList, iA2, 1);
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            int iA3 = 0;
            while (iA3 != i3) {
                iA3 = h.a(PrebookPriceDetails.CREATOR, parcel, arrayList2, iA3, 1);
            }
            int i4 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i4);
            while (iA != i4) {
                iA = h.a(PrebookPriceDetails.CREATOR, parcel, arrayList3, iA, 1);
            }
            return new PrebookInfo(z, arrayList, arrayList2, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrebookInfo[] newArray(int i2) {
            return new PrebookInfo[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(0)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(1)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(2))};
    }

    public /* synthetic */ PrebookInfo(int i2, boolean z, List list, List list2, List list3, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, PrebookInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.showHalfCard = z;
        this.priceDetails = list;
        this.bookingPriceDetails = list2;
        this.pendingPriceDetails = list3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(PrebookPriceDetails$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(PrebookPriceDetails$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(PrebookPriceDetails$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrebookInfo copy$default(PrebookInfo prebookInfo, boolean z, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = prebookInfo.showHalfCard;
        }
        if ((i2 & 2) != 0) {
            list = prebookInfo.priceDetails;
        }
        if ((i2 & 4) != 0) {
            list2 = prebookInfo.bookingPriceDetails;
        }
        if ((i2 & 8) != 0) {
            list3 = prebookInfo.pendingPriceDetails;
        }
        return prebookInfo.copy(z, list, list2, list3);
    }

    public static final /* synthetic */ void write$Self$instamart_base(PrebookInfo self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.y(serialDesc, 0, self.showHalfCard);
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.priceDetails);
        output.C(serialDesc, 2, lazyArr[2].getF87262a(), self.bookingPriceDetails);
        output.C(serialDesc, 3, lazyArr[3].getF87262a(), self.pendingPriceDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowHalfCard() {
        return this.showHalfCard;
    }

    @NotNull
    public final List<PrebookPriceDetails> component2() {
        return this.priceDetails;
    }

    @NotNull
    public final List<PrebookPriceDetails> component3() {
        return this.bookingPriceDetails;
    }

    @NotNull
    public final List<PrebookPriceDetails> component4() {
        return this.pendingPriceDetails;
    }

    @NotNull
    public final PrebookInfo copy(boolean showHalfCard, @NotNull List<PrebookPriceDetails> priceDetails, @NotNull List<PrebookPriceDetails> bookingPriceDetails, @NotNull List<PrebookPriceDetails> pendingPriceDetails) {
        priceDetails.getClass();
        bookingPriceDetails.getClass();
        pendingPriceDetails.getClass();
        return new PrebookInfo(showHalfCard, priceDetails, bookingPriceDetails, pendingPriceDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrebookInfo)) {
            return false;
        }
        PrebookInfo prebookInfo = (PrebookInfo) other;
        return this.showHalfCard == prebookInfo.showHalfCard && Intrinsics.e(this.priceDetails, prebookInfo.priceDetails) && Intrinsics.e(this.bookingPriceDetails, prebookInfo.bookingPriceDetails) && Intrinsics.e(this.pendingPriceDetails, prebookInfo.pendingPriceDetails);
    }

    @NotNull
    public final List<PrebookPriceDetails> getBookingPriceDetails() {
        return this.bookingPriceDetails;
    }

    @NotNull
    public final List<PrebookPriceDetails> getPendingPriceDetails() {
        return this.pendingPriceDetails;
    }

    @NotNull
    public final List<PrebookPriceDetails> getPriceDetails() {
        return this.priceDetails;
    }

    public final boolean getShowHalfCard() {
        return this.showHalfCard;
    }

    public int hashCode() {
        return this.pendingPriceDetails.hashCode() + l.d(l.d(Boolean.hashCode(this.showHalfCard) * 31, 31, this.priceDetails), 31, this.bookingPriceDetails);
    }

    @NotNull
    public String toString() {
        return "PrebookInfo(showHalfCard=" + this.showHalfCard + ", priceDetails=" + this.priceDetails + ", bookingPriceDetails=" + this.bookingPriceDetails + ", pendingPriceDetails=" + this.pendingPriceDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.showHalfCard ? 1 : 0);
        Iterator itR = x0.r(this.priceDetails, dest);
        while (itR.hasNext()) {
            ((PrebookPriceDetails) itR.next()).writeToParcel(dest, flags);
        }
        Iterator itR2 = x0.r(this.bookingPriceDetails, dest);
        while (itR2.hasNext()) {
            ((PrebookPriceDetails) itR2.next()).writeToParcel(dest, flags);
        }
        Iterator itR3 = x0.r(this.pendingPriceDetails, dest);
        while (itR3.hasNext()) {
            ((PrebookPriceDetails) itR3.next()).writeToParcel(dest, flags);
        }
    }

    public PrebookInfo(boolean z, @NotNull List<PrebookPriceDetails> list, @NotNull List<PrebookPriceDetails> list2, @NotNull List<PrebookPriceDetails> list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.showHalfCard = z;
        this.priceDetails = list;
        this.bookingPriceDetails = list2;
        this.pendingPriceDetails = list3;
    }
}
