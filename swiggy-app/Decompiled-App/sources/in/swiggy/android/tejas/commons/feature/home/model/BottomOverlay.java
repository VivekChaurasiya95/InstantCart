package in.swiggy.android.tejas.commons.feature.home.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "Landroid/os/Parcelable;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "themeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", EntityTileTextContainer.TITLE, "", "subtitle", "<init>", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;Ljava/lang/String;Ljava/lang/String;)V", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getThemeType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomOverlay implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BottomOverlay> CREATOR = new Creator();

    @NotNull
    private final CTA cta;
    private final String subtitle;

    @NotNull
    private final ThemeType themeType;

    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<BottomOverlay> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BottomOverlay createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BottomOverlay(CTA.CREATOR.createFromParcel(parcel), ThemeType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BottomOverlay[] newArray(int i2) {
            return new BottomOverlay[i2];
        }
    }

    public BottomOverlay(@NotNull CTA cta, @NotNull ThemeType themeType, @NotNull String str, String str2) {
        cta.getClass();
        themeType.getClass();
        str.getClass();
        this.cta = cta;
        this.themeType = themeType;
        this.title = str;
        this.subtitle = str2;
    }

    public static /* synthetic */ BottomOverlay copy$default(BottomOverlay bottomOverlay, CTA cta, ThemeType themeType, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cta = bottomOverlay.cta;
        }
        if ((i2 & 2) != 0) {
            themeType = bottomOverlay.themeType;
        }
        if ((i2 & 4) != 0) {
            str = bottomOverlay.title;
        }
        if ((i2 & 8) != 0) {
            str2 = bottomOverlay.subtitle;
        }
        return bottomOverlay.copy(cta, themeType, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThemeType getThemeType() {
        return this.themeType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final BottomOverlay copy(@NotNull CTA cta, @NotNull ThemeType themeType, @NotNull String title, String subtitle) {
        cta.getClass();
        themeType.getClass();
        title.getClass();
        return new BottomOverlay(cta, themeType, title, subtitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomOverlay)) {
            return false;
        }
        BottomOverlay bottomOverlay = (BottomOverlay) other;
        return Intrinsics.e(this.cta, bottomOverlay.cta) && this.themeType == bottomOverlay.themeType && Intrinsics.e(this.title, bottomOverlay.title) && Intrinsics.e(this.subtitle, bottomOverlay.subtitle);
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final ThemeType getThemeType() {
        return this.themeType;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iB = w.b((this.themeType.hashCode() + (this.cta.hashCode() * 31)) * 31, 31, this.title);
        String str = this.subtitle;
        return iB + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        CTA cta = this.cta;
        ThemeType themeType = this.themeType;
        String str = this.title;
        String str2 = this.subtitle;
        StringBuilder sb = new StringBuilder("BottomOverlay(cta=");
        sb.append(cta);
        sb.append(", themeType=");
        sb.append(themeType);
        sb.append(", title=");
        return l.w(sb, str, ", subtitle=", str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.cta.writeToParcel(dest, flags);
        this.themeType.writeToParcel(dest, flags);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
    }

    public /* synthetic */ BottomOverlay(CTA cta, ThemeType themeType, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cta, themeType, str, (i2 & 8) != 0 ? null : str2);
    }
}
