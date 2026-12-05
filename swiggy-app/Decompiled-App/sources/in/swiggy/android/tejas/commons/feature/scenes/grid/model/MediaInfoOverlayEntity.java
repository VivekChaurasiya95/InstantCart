package in.swiggy.android.tejas.commons.feature.scenes.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020 R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "Landroid/os/Parcelable;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "countdown", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountdownTimerEntity;", "gradient", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "titleRenderType", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/TitleRenderType;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountdownTimerEntity;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/TitleRenderType;)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubtitle", "getDescription", "getCountdown", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountdownTimerEntity;", "getGradient", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "getTitleRenderType", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/TitleRenderType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaInfoOverlayEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MediaInfoOverlayEntity> CREATOR = new Creator();
    private final CountdownTimerEntity countdown;
    private final TextInfoV2 description;
    private final GradientStyle gradient;
    private final TextInfoV2 subtitle;
    private final TextInfoV2 title;

    @NotNull
    private final TitleRenderType titleRenderType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<MediaInfoOverlayEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaInfoOverlayEntity createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MediaInfoOverlayEntity((TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), parcel.readInt() == 0 ? null : CountdownTimerEntity.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? GradientStyle.CREATOR.createFromParcel(parcel) : null, TitleRenderType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaInfoOverlayEntity[] newArray(int i2) {
            return new MediaInfoOverlayEntity[i2];
        }
    }

    public /* synthetic */ MediaInfoOverlayEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, CountdownTimerEntity countdownTimerEntity, GradientStyle gradientStyle, TitleRenderType titleRenderType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfoV2, (i2 & 2) != 0 ? null : textInfoV3, (i2 & 4) != 0 ? null : textInfoV4, (i2 & 8) != 0 ? null : countdownTimerEntity, (i2 & 16) != 0 ? null : gradientStyle, (i2 & 32) != 0 ? TitleRenderType.TITLE_RENDER_TYPE_INVALID : titleRenderType);
    }

    public static /* synthetic */ MediaInfoOverlayEntity copy$default(MediaInfoOverlayEntity mediaInfoOverlayEntity, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, CountdownTimerEntity countdownTimerEntity, GradientStyle gradientStyle, TitleRenderType titleRenderType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = mediaInfoOverlayEntity.title;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = mediaInfoOverlayEntity.subtitle;
        }
        if ((i2 & 4) != 0) {
            textInfoV4 = mediaInfoOverlayEntity.description;
        }
        if ((i2 & 8) != 0) {
            countdownTimerEntity = mediaInfoOverlayEntity.countdown;
        }
        if ((i2 & 16) != 0) {
            gradientStyle = mediaInfoOverlayEntity.gradient;
        }
        if ((i2 & 32) != 0) {
            titleRenderType = mediaInfoOverlayEntity.titleRenderType;
        }
        GradientStyle gradientStyle2 = gradientStyle;
        TitleRenderType titleRenderType2 = titleRenderType;
        return mediaInfoOverlayEntity.copy(textInfoV2, textInfoV3, textInfoV4, countdownTimerEntity, gradientStyle2, titleRenderType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CountdownTimerEntity getCountdown() {
        return this.countdown;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GradientStyle getGradient() {
        return this.gradient;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TitleRenderType getTitleRenderType() {
        return this.titleRenderType;
    }

    @NotNull
    public final MediaInfoOverlayEntity copy(TextInfoV2 title, TextInfoV2 subtitle, TextInfoV2 description, CountdownTimerEntity countdown, GradientStyle gradient, @NotNull TitleRenderType titleRenderType) {
        titleRenderType.getClass();
        return new MediaInfoOverlayEntity(title, subtitle, description, countdown, gradient, titleRenderType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaInfoOverlayEntity)) {
            return false;
        }
        MediaInfoOverlayEntity mediaInfoOverlayEntity = (MediaInfoOverlayEntity) other;
        return Intrinsics.e(this.title, mediaInfoOverlayEntity.title) && Intrinsics.e(this.subtitle, mediaInfoOverlayEntity.subtitle) && Intrinsics.e(this.description, mediaInfoOverlayEntity.description) && Intrinsics.e(this.countdown, mediaInfoOverlayEntity.countdown) && Intrinsics.e(this.gradient, mediaInfoOverlayEntity.gradient) && this.titleRenderType == mediaInfoOverlayEntity.titleRenderType;
    }

    public final CountdownTimerEntity getCountdown() {
        return this.countdown;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final GradientStyle getGradient() {
        return this.gradient;
    }

    public final TextInfoV2 getSubtitle() {
        return this.subtitle;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    @NotNull
    public final TitleRenderType getTitleRenderType() {
        return this.titleRenderType;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.subtitle;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        TextInfoV2 textInfoV4 = this.description;
        int iHashCode3 = (iHashCode2 + (textInfoV4 == null ? 0 : textInfoV4.hashCode())) * 31;
        CountdownTimerEntity countdownTimerEntity = this.countdown;
        int iHashCode4 = (iHashCode3 + (countdownTimerEntity == null ? 0 : countdownTimerEntity.hashCode())) * 31;
        GradientStyle gradientStyle = this.gradient;
        return this.titleRenderType.hashCode() + ((iHashCode4 + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "MediaInfoOverlayEntity(title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", countdown=" + this.countdown + ", gradient=" + this.gradient + ", titleRenderType=" + this.titleRenderType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeSerializable(this.title);
        dest.writeSerializable(this.subtitle);
        dest.writeSerializable(this.description);
        CountdownTimerEntity countdownTimerEntity = this.countdown;
        if (countdownTimerEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            countdownTimerEntity.writeToParcel(dest, flags);
        }
        GradientStyle gradientStyle = this.gradient;
        if (gradientStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gradientStyle.writeToParcel(dest, flags);
        }
        dest.writeString(this.titleRenderType.name());
    }

    public MediaInfoOverlayEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, CountdownTimerEntity countdownTimerEntity, GradientStyle gradientStyle, @NotNull TitleRenderType titleRenderType) {
        titleRenderType.getClass();
        this.title = textInfoV2;
        this.subtitle = textInfoV3;
        this.description = textInfoV4;
        this.countdown = countdownTimerEntity;
        this.gradient = gradientStyle;
        this.titleRenderType = titleRenderType;
    }

    public MediaInfoOverlayEntity() {
        this(null, null, null, null, null, null, 63, null);
    }
}
