package in.swiggy.android.tejas.feature.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/cart/Popup;", "Landroid/os/Parcelable;", "", "buttonText", "Ljava/lang/String;", "getButtonText", "()Ljava/lang/String;", "cta", "getCta", "iconUrl", "getIconUrl", "message", "a", EntityTileTextContainer.TITLE, "getTitle", "subtext", "getSubtext", "setSubtext", "(Ljava/lang/String;)V", "", "Lin/swiggy/android/tejas/feature/cart/Point;", "points", "Ljava/util/List;", "getPoints", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/cart/Button;", "buttons", "getButtons", "messageSeparatorIcon", "getMessageSeparatorIcon", "titleSeparatorIcon", "getTitleSeparatorIcon", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Popup implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Popup> CREATOR = new a();

    @SerializedName("button_text")
    private final String buttonText;

    @SerializedName("buttons")
    private final List<Button> buttons;

    @SerializedName("cta")
    private final String cta;

    @SerializedName("icon_url")
    private final String iconUrl;

    @SerializedName("message")
    @NotNull
    private final String message;

    @SerializedName("message_separator_icon_url")
    private final String messageSeparatorIcon;

    @SerializedName("points")
    private final List<Point> points;

    @SerializedName("subtext")
    private String subtext;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("title_separator_icon_url")
    private final String titleSeparatorIcon;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            int iA = 0;
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA2 = 0;
                while (iA2 != i2) {
                    iA2 = com.swiggy.gandalf.widgets.v2.h.a(Point.CREATOR, parcel, arrayList, iA2, 1);
                }
            }
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                while (iA != i3) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(Button.CREATOR, parcel, arrayList2, iA, 1);
                }
            }
            return new Popup(string, string2, string3, string4, string5, string6, arrayList, arrayList2, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Popup[i2];
        }
    }

    public Popup(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, ArrayList arrayList2, String str7, String str8) {
        str4.getClass();
        this.buttonText = str;
        this.cta = str2;
        this.iconUrl = str3;
        this.message = str4;
        this.title = str5;
        this.subtext = str6;
        this.points = arrayList;
        this.buttons = arrayList2;
        this.messageSeparatorIcon = str7;
        this.titleSeparatorIcon = str8;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Popup)) {
            return false;
        }
        Popup popup = (Popup) obj;
        return Intrinsics.e(this.buttonText, popup.buttonText) && Intrinsics.e(this.cta, popup.cta) && Intrinsics.e(this.iconUrl, popup.iconUrl) && Intrinsics.e(this.message, popup.message) && Intrinsics.e(this.title, popup.title) && Intrinsics.e(this.subtext, popup.subtext) && Intrinsics.e(this.points, popup.points) && Intrinsics.e(this.buttons, popup.buttons) && Intrinsics.e(this.messageSeparatorIcon, popup.messageSeparatorIcon) && Intrinsics.e(this.titleSeparatorIcon, popup.titleSeparatorIcon);
    }

    public final int hashCode() {
        String str = this.buttonText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cta;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconUrl;
        int iB = w.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.message);
        String str4 = this.title;
        int iHashCode3 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subtext;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Point> list = this.points;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Button> list2 = this.buttons;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.messageSeparatorIcon;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.titleSeparatorIcon;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        String str = this.buttonText;
        String str2 = this.cta;
        String str3 = this.iconUrl;
        String str4 = this.message;
        String str5 = this.title;
        String str6 = this.subtext;
        List<Point> list = this.points;
        List<Button> list2 = this.buttons;
        String str7 = this.messageSeparatorIcon;
        String str8 = this.titleSeparatorIcon;
        StringBuilder sbW = w.w("Popup(buttonText=", str, ", cta=", str2, ", iconUrl=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", message=", str4, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", subtext=", str6, ", points=");
        com.google.android.gms.internal.ads.a.y(sbW, list, ", buttons=", list2, ", messageSeparatorIcon=");
        return l.w(sbW, str7, ", titleSeparatorIcon=", str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.buttonText);
        parcel.writeString(this.cta);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.message);
        parcel.writeString(this.title);
        parcel.writeString(this.subtext);
        List<Point> list = this.points;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((Point) itN.next()).writeToParcel(parcel, i2);
            }
        }
        List<Button> list2 = this.buttons;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN2 = j4.n(parcel, 1, list2);
            while (itN2.hasNext()) {
                ((Button) itN2.next()).writeToParcel(parcel, i2);
            }
        }
        parcel.writeString(this.messageSeparatorIcon);
        parcel.writeString(this.titleSeparatorIcon);
    }
}
