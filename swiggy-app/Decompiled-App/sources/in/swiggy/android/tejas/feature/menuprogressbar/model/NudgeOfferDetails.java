package in.swiggy.android.tejas.feature.menuprogressbar.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0005\u001a\u0004\b\u001c\u0010\u0007R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/feature/menuprogressbar/model/NudgeOfferDetails;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/feature/menuprogressbar/model/OfferNudgePresentationInfo;", "offerNudgePresentationInfo", "Ljava/util/List;", "e", "()Ljava/util/List;", "", "nudgeOffersMeta", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "", "isForwardProgress", "Z", "h", "()Z", "i", "(Z)V", "", "timeStamp", "Ljava/lang/Long;", "f", "()Ljava/lang/Long;", "unlockedOfferIds", "g", "lockedOfferId", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeOfferDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<NudgeOfferDetails> CREATOR = new a();
    private boolean isForwardProgress;
    private final String lockedOfferId;
    private String nudgeOffersMeta;
    private final List<OfferNudgePresentationInfo> offerNudgePresentationInfo;
    private final Long timeStamp;
    private final List<String> unlockedOfferIds;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(OfferNudgePresentationInfo.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new NudgeOfferDetails(arrayList, parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, parcel.createStringArrayList(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new NudgeOfferDetails[i2];
        }
    }

    public /* synthetic */ NudgeOfferDetails(List list, String str, boolean z, Long l2, int i2) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : l2, null, null);
    }

    public static NudgeOfferDetails a(NudgeOfferDetails nudgeOfferDetails, boolean z, Long l2, int i2) {
        List<OfferNudgePresentationInfo> list = nudgeOfferDetails.offerNudgePresentationInfo;
        String str = nudgeOfferDetails.nudgeOffersMeta;
        if ((i2 & 8) != 0) {
            l2 = nudgeOfferDetails.timeStamp;
        }
        List<String> list2 = nudgeOfferDetails.unlockedOfferIds;
        String str2 = nudgeOfferDetails.lockedOfferId;
        nudgeOfferDetails.getClass();
        return new NudgeOfferDetails(list, str, z, l2, list2, str2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLockedOfferId() {
        return this.lockedOfferId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNudgeOffersMeta() {
        return this.nudgeOffersMeta;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getOfferNudgePresentationInfo() {
        return this.offerNudgePresentationInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NudgeOfferDetails)) {
            return false;
        }
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        return Intrinsics.e(this.offerNudgePresentationInfo, nudgeOfferDetails.offerNudgePresentationInfo) && Intrinsics.e(this.nudgeOffersMeta, nudgeOfferDetails.nudgeOffersMeta) && this.isForwardProgress == nudgeOfferDetails.isForwardProgress && Intrinsics.e(this.timeStamp, nudgeOfferDetails.timeStamp) && Intrinsics.e(this.unlockedOfferIds, nudgeOfferDetails.unlockedOfferIds) && Intrinsics.e(this.lockedOfferId, nudgeOfferDetails.lockedOfferId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getUnlockedOfferIds() {
        return this.unlockedOfferIds;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsForwardProgress() {
        return this.isForwardProgress;
    }

    public final int hashCode() {
        List<OfferNudgePresentationInfo> list = this.offerNudgePresentationInfo;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.nudgeOffersMeta;
        int iC = w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isForwardProgress);
        Long l2 = this.timeStamp;
        int iHashCode2 = (iC + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<String> list2 = this.unlockedOfferIds;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.lockedOfferId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void i(boolean z) {
        this.isForwardProgress = z;
    }

    public final void j() {
        this.nudgeOffersMeta = "";
    }

    public final String toString() {
        List<OfferNudgePresentationInfo> list = this.offerNudgePresentationInfo;
        String str = this.nudgeOffersMeta;
        boolean z = this.isForwardProgress;
        Long l2 = this.timeStamp;
        List<String> list2 = this.unlockedOfferIds;
        String str2 = this.lockedOfferId;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("NudgeOfferDetails(offerNudgePresentationInfo=", ", nudgeOffersMeta=", str, list, ", isForwardProgress=");
        sbK.append(z);
        sbK.append(", timeStamp=");
        sbK.append(l2);
        sbK.append(", unlockedOfferIds=");
        sbK.append(list2);
        sbK.append(", lockedOfferId=");
        sbK.append(str2);
        sbK.append(")");
        return sbK.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        List<OfferNudgePresentationInfo> list = this.offerNudgePresentationInfo;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((OfferNudgePresentationInfo) itN.next()).writeToParcel(parcel, i2);
            }
        }
        parcel.writeString(this.nudgeOffersMeta);
        parcel.writeInt(this.isForwardProgress ? 1 : 0);
        Long l2 = this.timeStamp;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        parcel.writeStringList(this.unlockedOfferIds);
        parcel.writeString(this.lockedOfferId);
    }

    public NudgeOfferDetails(List list, String str, boolean z, Long l2, List list2, String str2) {
        this.offerNudgePresentationInfo = list;
        this.nudgeOffersMeta = str;
        this.isForwardProgress = z;
        this.timeStamp = l2;
        this.unlockedOfferIds = list2;
        this.lockedOfferId = str2;
    }

    public NudgeOfferDetails() {
        this(null, null, false, null, 63);
    }
}
