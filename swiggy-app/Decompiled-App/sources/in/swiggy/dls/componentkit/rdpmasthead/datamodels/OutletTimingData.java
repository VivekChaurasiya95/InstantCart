package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/OutletTimingData;", "Landroid/os/Parcelable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OutletTimingData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OutletTimingData> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81603a;
    public final ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f81604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f81605d;

    public OutletTimingData(String str, ThemeType themeType, List list, Function0 function0) {
        themeType.getClass();
        this.f81603a = str;
        this.b = themeType;
        this.f81604c = list;
        this.f81605d = function0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutletTimingData)) {
            return false;
        }
        OutletTimingData outletTimingData = (OutletTimingData) obj;
        return Intrinsics.e(this.f81603a, outletTimingData.f81603a) && this.b == outletTimingData.b && Intrinsics.e(this.f81604c, outletTimingData.f81604c) && Intrinsics.e(this.f81605d, outletTimingData.f81605d);
    }

    public final int hashCode() {
        String str = this.f81603a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        List list = this.f81604c;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Function0 function0 = this.f81605d;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "OutletTimingData(title=" + this.f81603a + ", themeType=" + this.b + ", infoList=" + this.f81604c + ", onCrossClick=" + this.f81605d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f81603a);
        parcel.writeString(this.b.name());
        List list = this.f81604c;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((OutletTextInfo) itN.next()).writeToParcel(parcel, i2);
            }
        }
        parcel.writeSerializable((Serializable) this.f81605d);
    }
}
