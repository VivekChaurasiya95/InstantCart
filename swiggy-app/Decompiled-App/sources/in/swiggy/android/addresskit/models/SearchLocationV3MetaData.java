package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lin/swiggy/android/addresskit/models/SearchLocationV3MetaData;", "Landroid/os/Parcelable;", "fromNux", "", "fromPinPage", "isDormantNudgeFlow", "autoFocusSearchBar", "businessLine", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "prefillQuery", "", "<init>", "(ZZZZLin/swiggy/android/commons/utils/imageutil/BusinessLine;Ljava/lang/String;)V", "getFromNux", "()Z", "getFromPinPage", "getAutoFocusSearchBar", "getBusinessLine", "()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "getPrefillQuery", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SearchLocationV3MetaData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchLocationV3MetaData> CREATOR = new Creator();
    private final boolean autoFocusSearchBar;

    @NotNull
    private final BusinessLine businessLine;
    private final boolean fromNux;
    private final boolean fromPinPage;
    private final boolean isDormantNudgeFlow;
    private final String prefillQuery;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SearchLocationV3MetaData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchLocationV3MetaData createFromParcel(Parcel parcel) {
            parcel.getClass();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            return new SearchLocationV3MetaData(z, z2, z2, parcel.readInt() != 0, BusinessLine.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchLocationV3MetaData[] newArray(int i2) {
            return new SearchLocationV3MetaData[i2];
        }
    }

    public /* synthetic */ SearchLocationV3MetaData(boolean z, boolean z2, boolean z3, boolean z4, BusinessLine businessLine, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4, businessLine, (i2 & 32) != 0 ? null : str);
    }

    public static /* synthetic */ SearchLocationV3MetaData copy$default(SearchLocationV3MetaData searchLocationV3MetaData, boolean z, boolean z2, boolean z3, boolean z4, BusinessLine businessLine, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = searchLocationV3MetaData.fromNux;
        }
        if ((i2 & 2) != 0) {
            z2 = searchLocationV3MetaData.fromPinPage;
        }
        if ((i2 & 4) != 0) {
            z3 = searchLocationV3MetaData.isDormantNudgeFlow;
        }
        if ((i2 & 8) != 0) {
            z4 = searchLocationV3MetaData.autoFocusSearchBar;
        }
        if ((i2 & 16) != 0) {
            businessLine = searchLocationV3MetaData.businessLine;
        }
        if ((i2 & 32) != 0) {
            str = searchLocationV3MetaData.prefillQuery;
        }
        BusinessLine businessLine2 = businessLine;
        String str2 = str;
        return searchLocationV3MetaData.copy(z, z2, z3, z4, businessLine2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFromNux() {
        return this.fromNux;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFromPinPage() {
        return this.fromPinPage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDormantNudgeFlow() {
        return this.isDormantNudgeFlow;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAutoFocusSearchBar() {
        return this.autoFocusSearchBar;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrefillQuery() {
        return this.prefillQuery;
    }

    @NotNull
    public final SearchLocationV3MetaData copy(boolean fromNux, boolean fromPinPage, boolean isDormantNudgeFlow, boolean autoFocusSearchBar, @NotNull BusinessLine businessLine, String prefillQuery) {
        businessLine.getClass();
        return new SearchLocationV3MetaData(fromNux, fromPinPage, isDormantNudgeFlow, autoFocusSearchBar, businessLine, prefillQuery);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationV3MetaData)) {
            return false;
        }
        SearchLocationV3MetaData searchLocationV3MetaData = (SearchLocationV3MetaData) other;
        return this.fromNux == searchLocationV3MetaData.fromNux && this.fromPinPage == searchLocationV3MetaData.fromPinPage && this.isDormantNudgeFlow == searchLocationV3MetaData.isDormantNudgeFlow && this.autoFocusSearchBar == searchLocationV3MetaData.autoFocusSearchBar && this.businessLine == searchLocationV3MetaData.businessLine && Intrinsics.e(this.prefillQuery, searchLocationV3MetaData.prefillQuery);
    }

    public final boolean getAutoFocusSearchBar() {
        return this.autoFocusSearchBar;
    }

    @NotNull
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    public final boolean getFromNux() {
        return this.fromNux;
    }

    public final boolean getFromPinPage() {
        return this.fromPinPage;
    }

    public final String getPrefillQuery() {
        return this.prefillQuery;
    }

    public int hashCode() {
        int iHashCode = (this.businessLine.hashCode() + w.c(w.c(w.c(Boolean.hashCode(this.fromNux) * 31, 31, this.fromPinPage), 31, this.isDormantNudgeFlow), 31, this.autoFocusSearchBar)) * 31;
        String str = this.prefillQuery;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isDormantNudgeFlow() {
        return this.isDormantNudgeFlow;
    }

    @NotNull
    public String toString() {
        boolean z = this.fromNux;
        boolean z2 = this.fromPinPage;
        boolean z3 = this.isDormantNudgeFlow;
        boolean z4 = this.autoFocusSearchBar;
        BusinessLine businessLine = this.businessLine;
        String str = this.prefillQuery;
        StringBuilder sbQ = x0.q("SearchLocationV3MetaData(fromNux=", ", fromPinPage=", ", isDormantNudgeFlow=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", autoFocusSearchBar=", z4, ", businessLine=");
        sbQ.append(businessLine);
        sbQ.append(", prefillQuery=");
        sbQ.append(str);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.fromNux ? 1 : 0);
        dest.writeInt(this.fromPinPage ? 1 : 0);
        dest.writeInt(this.isDormantNudgeFlow ? 1 : 0);
        dest.writeInt(this.autoFocusSearchBar ? 1 : 0);
        dest.writeString(this.businessLine.name());
        dest.writeString(this.prefillQuery);
    }

    public SearchLocationV3MetaData(boolean z, boolean z2, boolean z3, boolean z4, @NotNull BusinessLine businessLine, String str) {
        businessLine.getClass();
        this.fromNux = z;
        this.fromPinPage = z2;
        this.isDormantNudgeFlow = z3;
        this.autoFocusSearchBar = z4;
        this.businessLine = businessLine;
        this.prefillQuery = str;
    }
}
