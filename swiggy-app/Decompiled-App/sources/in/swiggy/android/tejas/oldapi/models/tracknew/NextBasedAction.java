package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.assure.v1.x0;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/NextBasedAction;", "Landroid/os/Parcelable;", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "icon", "getIcon", "", "askConfirmation", "Ljava/lang/Boolean;", "getAskConfirmation", "()Ljava/lang/Boolean;", "", "Lin/swiggy/android/tejas/oldapi/models/tracknew/Button;", "buttons", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "nbaMetadata", "Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "getNbaMetadata", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NextBasedAction implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<NextBasedAction> CREATOR = new a();

    @SerializedName("ask_confirmation")
    private final Boolean askConfirmation;

    @SerializedName("buttons")
    private final List<Button> buttons;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("icon")
    private final String icon;

    @SerializedName("metadata")
    private final NbaMetaData nbaMetadata;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int iA = 0;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                while (iA != i2) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(Button.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            return new NextBasedAction(string, string2, string3, string4, boolValueOf, arrayList, parcel.readInt() != 0 ? NbaMetaData.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new NextBasedAction[i2];
        }
    }

    public NextBasedAction(String str, String str2, String str3, String str4, Boolean bool, ArrayList arrayList, NbaMetaData nbaMetaData) {
        str.getClass();
        this.type = str;
        this.title = str2;
        this.description = str3;
        this.icon = str4;
        this.askConfirmation = bool;
        this.buttons = arrayList;
        this.nbaMetadata = nbaMetaData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NextBasedAction)) {
            return false;
        }
        NextBasedAction nextBasedAction = (NextBasedAction) obj;
        return Intrinsics.e(this.type, nextBasedAction.type) && Intrinsics.e(this.title, nextBasedAction.title) && Intrinsics.e(this.description, nextBasedAction.description) && Intrinsics.e(this.icon, nextBasedAction.icon) && Intrinsics.e(this.askConfirmation, nextBasedAction.askConfirmation) && Intrinsics.e(this.buttons, nextBasedAction.buttons) && Intrinsics.e(this.nbaMetadata, nextBasedAction.nbaMetadata);
    }

    public final int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.askConfirmation;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Button> list = this.buttons;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        NbaMetaData nbaMetaData = this.nbaMetadata;
        return iHashCode6 + (nbaMetaData != null ? nbaMetaData.hashCode() : 0);
    }

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeString(this.icon);
        Boolean bool = this.askConfirmation;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        List<Button> list = this.buttons;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((Button) itN.next()).writeToParcel(parcel, i2);
            }
        }
        NbaMetaData nbaMetaData = this.nbaMetadata;
        if (nbaMetaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nbaMetaData.writeToParcel(parcel, i2);
        }
    }
}
