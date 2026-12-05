package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RxShortInfo;", "", b.CITY, "", b.LOCALITY, "name", EntityTileTextContainer.TITLE, "titleTextColor", "subtitleTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getLocality", "getName", "getTitle", "getTitleTextColor", "getSubtitleTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RxShortInfo {

    @NotNull
    private final String city;

    @NotNull
    private final String locality;

    @NotNull
    private final String name;
    private final String subtitleTextColor;

    @NotNull
    private final String title;
    private final String titleTextColor;

    public RxShortInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6) {
        a.D(str, str2, str3, str4);
        this.city = str;
        this.locality = str2;
        this.name = str3;
        this.title = str4;
        this.titleTextColor = str5;
        this.subtitleTextColor = str6;
    }

    public static /* synthetic */ RxShortInfo copy$default(RxShortInfo rxShortInfo, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rxShortInfo.city;
        }
        if ((i2 & 2) != 0) {
            str2 = rxShortInfo.locality;
        }
        if ((i2 & 4) != 0) {
            str3 = rxShortInfo.name;
        }
        if ((i2 & 8) != 0) {
            str4 = rxShortInfo.title;
        }
        if ((i2 & 16) != 0) {
            str5 = rxShortInfo.titleTextColor;
        }
        if ((i2 & 32) != 0) {
            str6 = rxShortInfo.subtitleTextColor;
        }
        String str7 = str5;
        String str8 = str6;
        return rxShortInfo.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitleTextColor() {
        return this.subtitleTextColor;
    }

    @NotNull
    public final RxShortInfo copy(@NotNull String city, @NotNull String locality, @NotNull String name, @NotNull String title, String titleTextColor, String subtitleTextColor) {
        city.getClass();
        locality.getClass();
        name.getClass();
        title.getClass();
        return new RxShortInfo(city, locality, name, title, titleTextColor, subtitleTextColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RxShortInfo)) {
            return false;
        }
        RxShortInfo rxShortInfo = (RxShortInfo) other;
        return Intrinsics.e(this.city, rxShortInfo.city) && Intrinsics.e(this.locality, rxShortInfo.locality) && Intrinsics.e(this.name, rxShortInfo.name) && Intrinsics.e(this.title, rxShortInfo.title) && Intrinsics.e(this.titleTextColor, rxShortInfo.titleTextColor) && Intrinsics.e(this.subtitleTextColor, rxShortInfo.subtitleTextColor);
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getSubtitleTextColor() {
        return this.subtitleTextColor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    public int hashCode() {
        int iB = w.b(w.b(w.b(this.city.hashCode() * 31, 31, this.locality), 31, this.name), 31, this.title);
        String str = this.titleTextColor;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitleTextColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.city;
        String str2 = this.locality;
        String str3 = this.name;
        String str4 = this.title;
        String str5 = this.titleTextColor;
        String str6 = this.subtitleTextColor;
        StringBuilder sbW = w.w("RxShortInfo(city=", str, ", locality=", str2, ", name=");
        a.z(sbW, str3, ", title=", str4, ", titleTextColor=");
        return l.w(sbW, str5, ", subtitleTextColor=", str6, ")");
    }
}
