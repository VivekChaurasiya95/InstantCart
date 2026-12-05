package in.swiggy.android.tejas.commons.feature.scenes.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconEntity;", "Landroid/os/Parcelable;", "assetEntity", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/AssetEntity;", "margin", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "muteIconType", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconType;", "iconPosition", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/IconPosition;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/AssetEntity;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconType;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/IconPosition;)V", "getAssetEntity", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/AssetEntity;", "getMargin", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "getMuteIconType", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconType;", "getIconPosition", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/IconPosition;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MuteIconEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MuteIconEntity> CREATOR = new Creator();

    @NotNull
    private final AssetEntity assetEntity;

    @NotNull
    private final IconPosition iconPosition;

    @NotNull
    private final WidgetMargin margin;

    @NotNull
    private final MuteIconType muteIconType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<MuteIconEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MuteIconEntity createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MuteIconEntity(AssetEntity.CREATOR.createFromParcel(parcel), WidgetMargin.CREATOR.createFromParcel(parcel), MuteIconType.valueOf(parcel.readString()), IconPosition.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MuteIconEntity[] newArray(int i2) {
            return new MuteIconEntity[i2];
        }
    }

    public MuteIconEntity(@NotNull AssetEntity assetEntity, @NotNull WidgetMargin widgetMargin, @NotNull MuteIconType muteIconType, @NotNull IconPosition iconPosition) {
        assetEntity.getClass();
        widgetMargin.getClass();
        muteIconType.getClass();
        iconPosition.getClass();
        this.assetEntity = assetEntity;
        this.margin = widgetMargin;
        this.muteIconType = muteIconType;
        this.iconPosition = iconPosition;
    }

    public static /* synthetic */ MuteIconEntity copy$default(MuteIconEntity muteIconEntity, AssetEntity assetEntity, WidgetMargin widgetMargin, MuteIconType muteIconType, IconPosition iconPosition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            assetEntity = muteIconEntity.assetEntity;
        }
        if ((i2 & 2) != 0) {
            widgetMargin = muteIconEntity.margin;
        }
        if ((i2 & 4) != 0) {
            muteIconType = muteIconEntity.muteIconType;
        }
        if ((i2 & 8) != 0) {
            iconPosition = muteIconEntity.iconPosition;
        }
        return muteIconEntity.copy(assetEntity, widgetMargin, muteIconType, iconPosition);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssetEntity getAssetEntity() {
        return this.assetEntity;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetMargin getMargin() {
        return this.margin;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MuteIconType getMuteIconType() {
        return this.muteIconType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IconPosition getIconPosition() {
        return this.iconPosition;
    }

    @NotNull
    public final MuteIconEntity copy(@NotNull AssetEntity assetEntity, @NotNull WidgetMargin margin, @NotNull MuteIconType muteIconType, @NotNull IconPosition iconPosition) {
        assetEntity.getClass();
        margin.getClass();
        muteIconType.getClass();
        iconPosition.getClass();
        return new MuteIconEntity(assetEntity, margin, muteIconType, iconPosition);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MuteIconEntity)) {
            return false;
        }
        MuteIconEntity muteIconEntity = (MuteIconEntity) other;
        return Intrinsics.e(this.assetEntity, muteIconEntity.assetEntity) && Intrinsics.e(this.margin, muteIconEntity.margin) && this.muteIconType == muteIconEntity.muteIconType && this.iconPosition == muteIconEntity.iconPosition;
    }

    @NotNull
    public final AssetEntity getAssetEntity() {
        return this.assetEntity;
    }

    @NotNull
    public final IconPosition getIconPosition() {
        return this.iconPosition;
    }

    @NotNull
    public final WidgetMargin getMargin() {
        return this.margin;
    }

    @NotNull
    public final MuteIconType getMuteIconType() {
        return this.muteIconType;
    }

    public int hashCode() {
        return this.iconPosition.hashCode() + ((this.muteIconType.hashCode() + ((this.margin.hashCode() + (this.assetEntity.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "MuteIconEntity(assetEntity=" + this.assetEntity + ", margin=" + this.margin + ", muteIconType=" + this.muteIconType + ", iconPosition=" + this.iconPosition + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.assetEntity.writeToParcel(dest, flags);
        this.margin.writeToParcel(dest, flags);
        dest.writeString(this.muteIconType.name());
        dest.writeString(this.iconPosition.name());
    }
}
