package in.swiggy.android.tejas.feature.cart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/cart/Message;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/cart/Popup;", "inline", "Lin/swiggy/android/tejas/feature/cart/Popup;", "a", "()Lin/swiggy/android/tejas/feature/cart/Popup;", "popup", "getPopup", "Lin/swiggy/android/tejas/feature/cart/Crouton;", "crouton", "Lin/swiggy/android/tejas/feature/cart/Crouton;", "getCrouton", "()Lin/swiggy/android/tejas/feature/cart/Crouton;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Message implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Message> CREATOR = new a();

    @SerializedName("crouton")
    private final Crouton crouton;

    @SerializedName("inline")
    private final Popup inline;

    @SerializedName("popup")
    private final Popup popup;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Message(parcel.readInt() == 0 ? null : Popup.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Popup.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Crouton.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Message[i2];
        }
    }

    public Message(Popup popup, Popup popup2, Crouton crouton) {
        this.inline = popup;
        this.popup = popup2;
        this.crouton = crouton;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Popup getInline() {
        return this.inline;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Message)) {
            return false;
        }
        Message message = (Message) obj;
        return Intrinsics.e(this.inline, message.inline) && Intrinsics.e(this.popup, message.popup) && Intrinsics.e(this.crouton, message.crouton);
    }

    public final int hashCode() {
        Popup popup = this.inline;
        int iHashCode = (popup == null ? 0 : popup.hashCode()) * 31;
        Popup popup2 = this.popup;
        int iHashCode2 = (iHashCode + (popup2 == null ? 0 : popup2.hashCode())) * 31;
        Crouton crouton = this.crouton;
        return iHashCode2 + (crouton != null ? crouton.hashCode() : 0);
    }

    public final String toString() {
        return "Message(inline=" + this.inline + ", popup=" + this.popup + ", crouton=" + this.crouton + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Popup popup = this.inline;
        if (popup == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            popup.writeToParcel(parcel, i2);
        }
        Popup popup2 = this.popup;
        if (popup2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            popup2.writeToParcel(parcel, i2);
        }
        Crouton crouton = this.crouton;
        if (crouton == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            crouton.writeToParcel(parcel, i2);
        }
    }

    public Message() {
        this(null, null, null);
    }
}
