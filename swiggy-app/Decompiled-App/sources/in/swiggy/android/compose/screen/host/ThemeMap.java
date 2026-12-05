package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ThemeMap;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThemeMap implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ThemeMap> CREATOR = new wh(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34605a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeColor f34607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f34608e;

    public ThemeMap(String str, String str2, String str3, ThemeColor themeColor, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        themeColor.getClass();
        this.f34605a = str;
        this.b = str2;
        this.f34606c = str3;
        this.f34607d = themeColor;
        this.f34608e = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeMap)) {
            return false;
        }
        ThemeMap themeMap = (ThemeMap) obj;
        return Intrinsics.e(this.f34605a, themeMap.f34605a) && Intrinsics.e(this.b, themeMap.b) && Intrinsics.e(this.f34606c, themeMap.f34606c) && Intrinsics.e(this.f34607d, themeMap.f34607d) && this.f34608e.equals(themeMap.f34608e);
    }

    public final int hashCode() {
        return this.f34608e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f34605a.hashCode() * 31, 31, this.b), 31, this.f34606c), 31, this.f34607d.f34603a);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ThemeMap(themeId=", this.f34605a, ", imageUrl=", this.b, ", thumbnailUrl=");
        sbW.append(this.f34606c);
        sbW.append(", colors=");
        sbW.append(this.f34607d);
        sbW.append(", messages=");
        return androidx.activity.a.l(")", sbW, this.f34608e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34605a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34606c);
        ThemeColor themeColor = this.f34607d;
        themeColor.getClass();
        parcel.writeString(themeColor.f34603a);
        ArrayList arrayList = this.f34608e;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ThemeMessage) it.next()).writeToParcel(parcel, i2);
        }
    }
}
