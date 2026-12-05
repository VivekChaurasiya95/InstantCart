package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ThemeSelectorCard;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThemeSelectorCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ThemeSelectorCard> CREATOR = new wh(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Header f34610a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeItemStyle f34612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CornerRadius f34613e;

    public ThemeSelectorCard(Header header, List list, String str, ThemeItemStyle themeItemStyle, CornerRadius cornerRadius) {
        header.getClass();
        list.getClass();
        str.getClass();
        this.f34610a = header;
        this.b = list;
        this.f34611c = str;
        this.f34612d = themeItemStyle;
        this.f34613e = cornerRadius;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeSelectorCard)) {
            return false;
        }
        ThemeSelectorCard themeSelectorCard = (ThemeSelectorCard) obj;
        return Intrinsics.e(this.f34610a, themeSelectorCard.f34610a) && Intrinsics.e(this.b, themeSelectorCard.b) && Intrinsics.e(this.f34611c, themeSelectorCard.f34611c) && Intrinsics.e(this.f34612d, themeSelectorCard.f34612d) && Intrinsics.e(this.f34613e, themeSelectorCard.f34613e);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(this.f34610a.f33938a.hashCode() * 31, 31, this.b), 31, this.f34611c);
        ThemeItemStyle themeItemStyle = this.f34612d;
        int iHashCode = (iB + (themeItemStyle == null ? 0 : themeItemStyle.hashCode())) * 31;
        CornerRadius cornerRadius = this.f34613e;
        return iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0);
    }

    public final String toString() {
        return "ThemeSelectorCard(header=" + this.f34610a + ", themeIds=" + this.b + ", defaultSelectedThemeId=" + this.f34611c + ", itemStyle=" + this.f34612d + ", cornerRadius=" + this.f34613e + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        this.f34610a.writeToParcel(parcel, i2);
        parcel.writeStringList(this.b);
        parcel.writeString(this.f34611c);
        ThemeItemStyle themeItemStyle = this.f34612d;
        if (themeItemStyle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            themeItemStyle.writeToParcel(parcel, i2);
        }
        CornerRadius cornerRadius = this.f34613e;
        if (cornerRadius == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cornerRadius.writeToParcel(parcel, i2);
        }
    }
}
