package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/MealMastheadPresentation;", "", "creativeId", "", "creativeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/MealCreativeType;", "thumbnail", "duration", CollectionLinkProcessor.THEME, "Lin/swiggy/android/tejas/commons/listing/grid/model/MealThemeType;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/MealCreativeType;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/MealThemeType;)V", "getCreativeId", "()Ljava/lang/String;", "getCreativeType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MealCreativeType;", "getThumbnail", "getDuration", "getTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MealThemeType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MealMastheadPresentation {

    @NotNull
    private final String creativeId;

    @NotNull
    private final MealCreativeType creativeType;

    @NotNull
    private final String duration;

    @NotNull
    private final MealThemeType theme;

    @NotNull
    private final String thumbnail;

    public MealMastheadPresentation(@NotNull String str, @NotNull MealCreativeType mealCreativeType, @NotNull String str2, @NotNull String str3, @NotNull MealThemeType mealThemeType) {
        str.getClass();
        mealCreativeType.getClass();
        str2.getClass();
        str3.getClass();
        mealThemeType.getClass();
        this.creativeId = str;
        this.creativeType = mealCreativeType;
        this.thumbnail = str2;
        this.duration = str3;
        this.theme = mealThemeType;
    }

    public static /* synthetic */ MealMastheadPresentation copy$default(MealMastheadPresentation mealMastheadPresentation, String str, MealCreativeType mealCreativeType, String str2, String str3, MealThemeType mealThemeType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mealMastheadPresentation.creativeId;
        }
        if ((i2 & 2) != 0) {
            mealCreativeType = mealMastheadPresentation.creativeType;
        }
        if ((i2 & 4) != 0) {
            str2 = mealMastheadPresentation.thumbnail;
        }
        if ((i2 & 8) != 0) {
            str3 = mealMastheadPresentation.duration;
        }
        if ((i2 & 16) != 0) {
            mealThemeType = mealMastheadPresentation.theme;
        }
        MealThemeType mealThemeType2 = mealThemeType;
        String str4 = str2;
        return mealMastheadPresentation.copy(str, mealCreativeType, str4, str3, mealThemeType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MealCreativeType getCreativeType() {
        return this.creativeType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MealThemeType getTheme() {
        return this.theme;
    }

    @NotNull
    public final MealMastheadPresentation copy(@NotNull String creativeId, @NotNull MealCreativeType creativeType, @NotNull String thumbnail, @NotNull String duration, @NotNull MealThemeType theme) {
        creativeId.getClass();
        creativeType.getClass();
        thumbnail.getClass();
        duration.getClass();
        theme.getClass();
        return new MealMastheadPresentation(creativeId, creativeType, thumbnail, duration, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MealMastheadPresentation)) {
            return false;
        }
        MealMastheadPresentation mealMastheadPresentation = (MealMastheadPresentation) other;
        return Intrinsics.e(this.creativeId, mealMastheadPresentation.creativeId) && this.creativeType == mealMastheadPresentation.creativeType && Intrinsics.e(this.thumbnail, mealMastheadPresentation.thumbnail) && Intrinsics.e(this.duration, mealMastheadPresentation.duration) && this.theme == mealMastheadPresentation.theme;
    }

    @NotNull
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final MealCreativeType getCreativeType() {
        return this.creativeType;
    }

    @NotNull
    public final String getDuration() {
        return this.duration;
    }

    @NotNull
    public final MealThemeType getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        return this.theme.hashCode() + w.b(w.b((this.creativeType.hashCode() + (this.creativeId.hashCode() * 31)) * 31, 31, this.thumbnail), 31, this.duration);
    }

    @NotNull
    public String toString() {
        String str = this.creativeId;
        MealCreativeType mealCreativeType = this.creativeType;
        String str2 = this.thumbnail;
        String str3 = this.duration;
        MealThemeType mealThemeType = this.theme;
        StringBuilder sb = new StringBuilder("MealMastheadPresentation(creativeId=");
        sb.append(str);
        sb.append(", creativeType=");
        sb.append(mealCreativeType);
        sb.append(", thumbnail=");
        a.z(sb, str2, ", duration=", str3, ", theme=");
        sb.append(mealThemeType);
        sb.append(")");
        return sb.toString();
    }
}
