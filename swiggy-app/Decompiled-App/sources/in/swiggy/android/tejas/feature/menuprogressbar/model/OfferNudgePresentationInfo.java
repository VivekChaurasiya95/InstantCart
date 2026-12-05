package in.swiggy.android.tejas.feature.menuprogressbar.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/menuprogressbar/model/OfferNudgePresentationInfo;", "Landroid/os/Parcelable;", "", "header", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "subHeader", "h", "", "progress", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "", "showUnlockAnimation", "Z", "f", "()Z", "j", "(Z)V", "state", "g", "l", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImage;", "headerImage", "Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImage;", "c", "()Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImage;", "subheaderImage", "i", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferNudgePresentationInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfferNudgePresentationInfo> CREATOR = new a();
    private final String header;
    private final InlineImage headerImage;
    private final Integer progress;
    private boolean showUnlockAnimation;
    private String state;
    private final String subHeader;
    private final InlineImage subheaderImage;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OfferNudgePresentationInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : InlineImage.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? InlineImage.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new OfferNudgePresentationInfo[i2];
        }
    }

    public /* synthetic */ OfferNudgePresentationInfo(String str, String str2, Integer num, boolean z, InlineImage inlineImage, InlineImage inlineImage2, int i2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? false : z, (String) null, (i2 & 32) != 0 ? null : inlineImage, (i2 & 64) != 0 ? null : inlineImage2);
    }

    public static OfferNudgePresentationInfo a(OfferNudgePresentationInfo offerNudgePresentationInfo, String str) {
        String str2 = offerNudgePresentationInfo.header;
        String str3 = offerNudgePresentationInfo.subHeader;
        Integer num = offerNudgePresentationInfo.progress;
        boolean z = offerNudgePresentationInfo.showUnlockAnimation;
        InlineImage inlineImage = offerNudgePresentationInfo.headerImage;
        InlineImage inlineImage2 = offerNudgePresentationInfo.subheaderImage;
        offerNudgePresentationInfo.getClass();
        return new OfferNudgePresentationInfo(str2, str3, num, z, str, inlineImage, inlineImage2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final InlineImage getHeaderImage() {
        return this.headerImage;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getProgress() {
        return this.progress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfferNudgePresentationInfo)) {
            return false;
        }
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        return Intrinsics.e(this.header, offerNudgePresentationInfo.header) && Intrinsics.e(this.subHeader, offerNudgePresentationInfo.subHeader) && Intrinsics.e(this.progress, offerNudgePresentationInfo.progress) && this.showUnlockAnimation == offerNudgePresentationInfo.showUnlockAnimation && Intrinsics.e(this.state, offerNudgePresentationInfo.state) && Intrinsics.e(this.headerImage, offerNudgePresentationInfo.headerImage) && Intrinsics.e(this.subheaderImage, offerNudgePresentationInfo.subheaderImage);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowUnlockAnimation() {
        return this.showUnlockAnimation;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public final int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subHeader;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.progress;
        int iC = w.c((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.showUnlockAnimation);
        String str3 = this.state;
        int iHashCode3 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        InlineImage inlineImage = this.headerImage;
        int iHashCode4 = (iHashCode3 + (inlineImage == null ? 0 : inlineImage.hashCode())) * 31;
        InlineImage inlineImage2 = this.subheaderImage;
        return iHashCode4 + (inlineImage2 != null ? inlineImage2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final InlineImage getSubheaderImage() {
        return this.subheaderImage;
    }

    public final void j(boolean z) {
        this.showUnlockAnimation = z;
    }

    public final void l(String str) {
        this.state = str;
    }

    public final String toString() {
        String str = this.header;
        String str2 = this.subHeader;
        Integer num = this.progress;
        boolean z = this.showUnlockAnimation;
        String str3 = this.state;
        InlineImage inlineImage = this.headerImage;
        InlineImage inlineImage2 = this.subheaderImage;
        StringBuilder sbW = w.w("OfferNudgePresentationInfo(header=", str, ", subHeader=", str2, ", progress=");
        sbW.append(num);
        sbW.append(", showUnlockAnimation=");
        sbW.append(z);
        sbW.append(", state=");
        sbW.append(str3);
        sbW.append(", headerImage=");
        sbW.append(inlineImage);
        sbW.append(", subheaderImage=");
        sbW.append(inlineImage2);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.header);
        parcel.writeString(this.subHeader);
        Integer num = this.progress;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeInt(this.showUnlockAnimation ? 1 : 0);
        parcel.writeString(this.state);
        InlineImage inlineImage = this.headerImage;
        if (inlineImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inlineImage.writeToParcel(parcel, i2);
        }
        InlineImage inlineImage2 = this.subheaderImage;
        if (inlineImage2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inlineImage2.writeToParcel(parcel, i2);
        }
    }

    public OfferNudgePresentationInfo(String str, String str2, Integer num, boolean z, String str3, InlineImage inlineImage, InlineImage inlineImage2) {
        this.header = str;
        this.subHeader = str2;
        this.progress = num;
        this.showUnlockAnimation = z;
        this.state = str3;
        this.headerImage = inlineImage;
        this.subheaderImage = inlineImage2;
    }

    public OfferNudgePresentationInfo() {
        this((String) null, (String) null, (Integer) null, false, (InlineImage) null, (InlineImage) null, 127);
    }
}
