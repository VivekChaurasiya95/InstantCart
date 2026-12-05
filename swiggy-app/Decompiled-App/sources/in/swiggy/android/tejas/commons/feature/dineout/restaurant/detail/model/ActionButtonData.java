package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", "Landroid/os/Parcelable;", EntityTileTextContainer.TITLE, "", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "backgroundColour", "actionList", "", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getBackgroundColour", "getActionList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ActionButtonData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ActionButtonData> CREATOR = new Creator();
    private final List<CTA> actionList;
    private final String backgroundColour;
    private final CornerRadius cornerRadius;

    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ActionButtonData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActionButtonData createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            ArrayList arrayList = null;
            CornerRadius cornerRadiusCreateFromParcel = parcel.readInt() == 0 ? null : CornerRadius.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(CTA.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new ActionButtonData(string, cornerRadiusCreateFromParcel, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActionButtonData[] newArray(int i2) {
            return new ActionButtonData[i2];
        }
    }

    public ActionButtonData(@NotNull String str, CornerRadius cornerRadius, String str2, List<CTA> list) {
        str.getClass();
        this.title = str;
        this.cornerRadius = cornerRadius;
        this.backgroundColour = str2;
        this.actionList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActionButtonData copy$default(ActionButtonData actionButtonData, String str, CornerRadius cornerRadius, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = actionButtonData.title;
        }
        if ((i2 & 2) != 0) {
            cornerRadius = actionButtonData.cornerRadius;
        }
        if ((i2 & 4) != 0) {
            str2 = actionButtonData.backgroundColour;
        }
        if ((i2 & 8) != 0) {
            list = actionButtonData.actionList;
        }
        return actionButtonData.copy(str, cornerRadius, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColour() {
        return this.backgroundColour;
    }

    public final List<CTA> component4() {
        return this.actionList;
    }

    @NotNull
    public final ActionButtonData copy(@NotNull String title, CornerRadius cornerRadius, String backgroundColour, List<CTA> actionList) {
        title.getClass();
        return new ActionButtonData(title, cornerRadius, backgroundColour, actionList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionButtonData)) {
            return false;
        }
        ActionButtonData actionButtonData = (ActionButtonData) other;
        return Intrinsics.e(this.title, actionButtonData.title) && Intrinsics.e(this.cornerRadius, actionButtonData.cornerRadius) && Intrinsics.e(this.backgroundColour, actionButtonData.backgroundColour) && Intrinsics.e(this.actionList, actionButtonData.actionList);
    }

    public final List<CTA> getActionList() {
        return this.actionList;
    }

    public final String getBackgroundColour() {
        return this.backgroundColour;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode2 = (iHashCode + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        String str = this.backgroundColour;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<CTA> list = this.actionList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        CornerRadius cornerRadius = this.cornerRadius;
        String str2 = this.backgroundColour;
        List<CTA> list = this.actionList;
        StringBuilder sb = new StringBuilder("ActionButtonData(title=");
        sb.append(str);
        sb.append(", cornerRadius=");
        sb.append(cornerRadius);
        sb.append(", backgroundColour=");
        return h.q(sb, str2, ", actionList=", list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.title);
        CornerRadius cornerRadius = this.cornerRadius;
        if (cornerRadius == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cornerRadius.writeToParcel(dest, flags);
        }
        dest.writeString(this.backgroundColour);
        List<CTA> list = this.actionList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        Iterator itN = j4.n(dest, 1, list);
        while (itN.hasNext()) {
            ((CTA) itN.next()).writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ ActionButtonData(String str, CornerRadius cornerRadius, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, cornerRadius, str2, (i2 & 8) != 0 ? null : list);
    }
}
