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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/cart/Button;", "Landroid/os/Parcelable;", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "Lin/swiggy/android/tejas/feature/cart/CssProperties;", "cssProperties", "Lin/swiggy/android/tejas/feature/cart/CssProperties;", "getCssProperties", "()Lin/swiggy/android/tejas/feature/cart/CssProperties;", "cta", "getCta", "Lin/swiggy/android/tejas/feature/cart/Meta;", "meta", "Lin/swiggy/android/tejas/feature/cart/Meta;", "getMeta", "()Lin/swiggy/android/tejas/feature/cart/Meta;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Button implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Button> CREATOR = new a();

    @SerializedName("css_properties")
    @NotNull
    private final CssProperties cssProperties;

    @SerializedName("cta")
    @NotNull
    private final String cta;

    @SerializedName("meta")
    @NotNull
    private final Meta meta;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Button(parcel.readString(), parcel.readString(), CssProperties.CREATOR.createFromParcel(parcel), parcel.readString(), Meta.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Button[i2];
        }
    }

    public Button(String str, String str2, CssProperties cssProperties, String str3, Meta meta) {
        str.getClass();
        str2.getClass();
        cssProperties.getClass();
        str3.getClass();
        meta.getClass();
        this.type = str;
        this.title = str2;
        this.cssProperties = cssProperties;
        this.cta = str3;
        this.meta = meta;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Button)) {
            return false;
        }
        Button button = (Button) obj;
        return Intrinsics.e(this.type, button.type) && Intrinsics.e(this.title, button.title) && Intrinsics.e(this.cssProperties, button.cssProperties) && Intrinsics.e(this.cta, button.cta) && Intrinsics.e(this.meta, button.meta);
    }

    public final int hashCode() {
        return this.meta.hashCode() + w.b((this.cssProperties.hashCode() + w.b(this.type.hashCode() * 31, 31, this.title)) * 31, 31, this.cta);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.title;
        CssProperties cssProperties = this.cssProperties;
        String str3 = this.cta;
        Meta meta = this.meta;
        StringBuilder sbW = w.w("Button(type=", str, ", title=", str2, ", cssProperties=");
        sbW.append(cssProperties);
        sbW.append(", cta=");
        sbW.append(str3);
        sbW.append(", meta=");
        sbW.append(meta);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.type);
        parcel.writeString(this.title);
        this.cssProperties.writeToParcel(parcel, i2);
        parcel.writeString(this.cta);
        this.meta.writeToParcel(parcel, i2);
    }
}
