package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/DashAction;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "type", "c", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "a", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashAction implements Parcelable {

    @NotNull
    public static final String ACTION_CALL_PARTNER = "CALL_PARTNER";

    @NotNull
    public static final String ACTION_NOT_DELIVERED_CALL = "NOT_DELIVERED";

    @NotNull
    public static final String ACTION_TYPE_CANCELLED_CLOSE = "CANCELLED_CLOSE";

    @NotNull
    public static final String ACTION_TYPE_DELIVERED_CLOSE = "DELIVERED_CLOSE";

    @NotNull
    public static final String ACTION_TYPE_GOT_IT_CLOSE = "GOT_IT";

    @NotNull
    public static final String ACTION_TYPE_VIEW_RECEIPT = "VIEW_RECEIPT";

    @NotNull
    public static final String SUB_TITLE_DEFAULT_1 = "SUB_TITLE_DEFAULT_1";

    @NotNull
    public static final String SUB_TITLE_DEFAULT_2 = "SUB_TITLE_DEFAULT_2";

    @NotNull
    public static final String SUB_TITLE_DEFAULT_3 = "SUB_TITLE_DEFAULT_3";

    @NotNull
    public static final String TITLE_DEFAULT_1 = "TITLE_DEFAULT_1";

    @NotNull
    public static final String TITLE_DEFAULT_2 = "TITLE_DEFAULT_2";

    @NotNull
    public static final String TITLE_DEFAULT_3 = "TITLE_DEFAULT_3";

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    @NotNull
    public static final Parcelable.Creator<DashAction> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DashAction(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashAction[i2];
        }
    }

    public DashAction(String str, String str2, String str3) {
        this.title = str;
        this.type = str2;
        this.description = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.type);
        parcel.writeString(this.description);
    }
}
