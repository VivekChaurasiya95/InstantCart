package in.swiggy.android.tejas.feature.cart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/cart/Crouton;", "Landroid/os/Parcelable;", "", "iconUrl", "Ljava/lang/String;", "getIconUrl", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "Lin/swiggy/android/tejas/feature/cart/CssProperties;", "cssProperties", "Lin/swiggy/android/tejas/feature/cart/CssProperties;", "getCssProperties", "()Lin/swiggy/android/tejas/feature/cart/CssProperties;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Crouton implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Crouton> CREATOR = new a();

    @SerializedName("css_properties")
    @NotNull
    private final CssProperties cssProperties;

    @SerializedName("icon_url")
    @NotNull
    private final String iconUrl;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Crouton(parcel.readString(), parcel.readString(), CssProperties.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Crouton[i2];
        }
    }

    public Crouton(String str, String str2, CssProperties cssProperties) {
        str.getClass();
        str2.getClass();
        cssProperties.getClass();
        this.iconUrl = str;
        this.title = str2;
        this.cssProperties = cssProperties;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Crouton)) {
            return false;
        }
        Crouton crouton = (Crouton) obj;
        return Intrinsics.e(this.iconUrl, crouton.iconUrl) && Intrinsics.e(this.title, crouton.title) && Intrinsics.e(this.cssProperties, crouton.cssProperties);
    }

    public final int hashCode() {
        return this.cssProperties.hashCode() + w.b(this.iconUrl.hashCode() * 31, 31, this.title);
    }

    public final String toString() {
        String str = this.iconUrl;
        String str2 = this.title;
        CssProperties cssProperties = this.cssProperties;
        StringBuilder sbW = w.w("Crouton(iconUrl=", str, ", title=", str2, ", cssProperties=");
        sbW.append(cssProperties);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.title);
        this.cssProperties.writeToParcel(parcel, i2);
    }
}
