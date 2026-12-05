package in.swiggy.android.tejas.feature.launch.model.consumable;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/consumable/FeedbackItem;", "Landroid/os/Parcelable;", "", "typeId", "I", "g", "()I", "", "type", "Ljava/lang/String;", "f", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "e", "emptyActionTitle", "c", "", "dispositionTitles", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "", "Lin/swiggy/android/tejas/feature/launch/model/consumable/Disposition;", "dispositions", "Ljava/util/List;", "b", "()Ljava/util/List;", "CREATOR", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeedbackItem implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final Map<Integer, String> dispositionTitles;

    @NotNull
    private final List<Disposition> dispositions;

    @NotNull
    private final String emptyActionTitle;

    @NotNull
    private final String title;

    @NotNull
    private final String type;
    private final int typeId;

    public FeedbackItem(Parcel parcel) {
        this.typeId = parcel.readInt();
        String string = parcel.readString();
        this.type = string == null ? "" : string;
        String string2 = parcel.readString();
        this.title = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.emptyActionTitle = string3 != null ? string3 : "";
        HashMap map = new HashMap();
        this.dispositionTitles = map;
        parcel.readMap(map, String.class.getClassLoader());
        List<Disposition> listCreateTypedArrayList = parcel.createTypedArrayList(Disposition.INSTANCE);
        this.dispositions = listCreateTypedArrayList == null ? EmptyList.f87280a : listCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getDispositionTitles() {
        return this.dispositionTitles;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getDispositions() {
        return this.dispositions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEmptyActionTitle() {
        return this.emptyActionTitle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getTypeId() {
        return this.typeId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.typeId);
        parcel.writeString(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.emptyActionTitle);
        parcel.writeMap(this.dispositionTitles);
        parcel.writeTypedList(this.dispositions);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackItem$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FeedbackItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new FeedbackItem[i2];
        }

        private Companion() {
        }
    }

    public FeedbackItem(int i2, String str, String str2, String str3, HashMap map, ArrayList arrayList) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.typeId = i2;
        this.type = str;
        this.title = str2;
        this.emptyActionTitle = str3;
        this.dispositionTitles = map;
        this.dispositions = arrayList;
    }
}
