package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;", "Landroid/os/Parcelable;", "icon", "", "badgeText", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "backgroundColor", "expiryTimer", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/Timer;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/Timer;)V", "getIcon", "()Ljava/lang/String;", "getBadgeText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getBackgroundColor", "getExpiryTimer", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/Timer;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Badge implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Badge> CREATOR = new Creator();
    private final String backgroundColor;
    private final TextInfoV2 badgeText;
    private final in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer expiryTimer;
    private final String icon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Badge> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Badge createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Badge(parcel.readString(), (TextInfoV2) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Badge[] newArray(int i2) {
            return new Badge[i2];
        }
    }

    public Badge(String str, TextInfoV2 textInfoV2, String str2, in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer timer) {
        this.icon = str;
        this.badgeText = textInfoV2;
        this.backgroundColor = str2;
        this.expiryTimer = timer;
    }

    public static /* synthetic */ Badge copy$default(Badge badge, String str, TextInfoV2 textInfoV2, String str2, in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer timer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badge.icon;
        }
        if ((i2 & 2) != 0) {
            textInfoV2 = badge.badgeText;
        }
        if ((i2 & 4) != 0) {
            str2 = badge.backgroundColor;
        }
        if ((i2 & 8) != 0) {
            timer = badge.expiryTimer;
        }
        return badge.copy(str, textInfoV2, str2, timer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer getExpiryTimer() {
        return this.expiryTimer;
    }

    @NotNull
    public final Badge copy(String icon, TextInfoV2 badgeText, String backgroundColor, in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer expiryTimer) {
        return new Badge(icon, badgeText, backgroundColor, expiryTimer);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Badge)) {
            return false;
        }
        Badge badge = (Badge) other;
        return Intrinsics.e(this.icon, badge.icon) && Intrinsics.e(this.badgeText, badge.badgeText) && Intrinsics.e(this.backgroundColor, badge.backgroundColor) && Intrinsics.e(this.expiryTimer, badge.expiryTimer);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final TextInfoV2 getBadgeText() {
        return this.badgeText;
    }

    public final in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer getExpiryTimer() {
        return this.expiryTimer;
    }

    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextInfoV2 textInfoV2 = this.badgeText;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer timer = this.expiryTimer;
        return iHashCode3 + (timer != null ? timer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Badge(icon=" + this.icon + ", badgeText=" + this.badgeText + ", backgroundColor=" + this.backgroundColor + ", expiryTimer=" + this.expiryTimer + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.icon);
        dest.writeSerializable(this.badgeText);
        dest.writeString(this.backgroundColor);
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer timer = this.expiryTimer;
        if (timer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            timer.writeToParcel(dest, flags);
        }
    }
}
