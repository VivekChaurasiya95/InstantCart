package in.swiggy.android.tejas.commons.feature.scenes.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;", "Landroid/os/Parcelable;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subtext", "tertiaryText", "containerStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubtext", "getTertiaryText", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContentBoxEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ContentBoxEntity> CREATOR = new Creator();
    private final WidgetBorderStyle borderStyle;
    private final ContainerStyle containerStyle;
    private final TextInfoV2 subtext;
    private final TextInfoV2 tertiaryText;
    private final TextInfoV2 text;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ContentBoxEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ContentBoxEntity createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ContentBoxEntity((TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), parcel.readInt() == 0 ? null : ContainerStyle.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? WidgetBorderStyle.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ContentBoxEntity[] newArray(int i2) {
            return new ContentBoxEntity[i2];
        }
    }

    public /* synthetic */ ContentBoxEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, ContainerStyle containerStyle, WidgetBorderStyle widgetBorderStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfoV2, (i2 & 2) != 0 ? null : textInfoV3, (i2 & 4) != 0 ? null : textInfoV4, (i2 & 8) != 0 ? null : containerStyle, (i2 & 16) != 0 ? null : widgetBorderStyle);
    }

    public static /* synthetic */ ContentBoxEntity copy$default(ContentBoxEntity contentBoxEntity, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, ContainerStyle containerStyle, WidgetBorderStyle widgetBorderStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = contentBoxEntity.text;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = contentBoxEntity.subtext;
        }
        if ((i2 & 4) != 0) {
            textInfoV4 = contentBoxEntity.tertiaryText;
        }
        if ((i2 & 8) != 0) {
            containerStyle = contentBoxEntity.containerStyle;
        }
        if ((i2 & 16) != 0) {
            widgetBorderStyle = contentBoxEntity.borderStyle;
        }
        WidgetBorderStyle widgetBorderStyle2 = widgetBorderStyle;
        TextInfoV2 textInfoV5 = textInfoV4;
        return contentBoxEntity.copy(textInfoV2, textInfoV3, textInfoV5, containerStyle, widgetBorderStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getTertiaryText() {
        return this.tertiaryText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WidgetBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final ContentBoxEntity copy(TextInfoV2 text, TextInfoV2 subtext, TextInfoV2 tertiaryText, ContainerStyle containerStyle, WidgetBorderStyle borderStyle) {
        return new ContentBoxEntity(text, subtext, tertiaryText, containerStyle, borderStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentBoxEntity)) {
            return false;
        }
        ContentBoxEntity contentBoxEntity = (ContentBoxEntity) other;
        return Intrinsics.e(this.text, contentBoxEntity.text) && Intrinsics.e(this.subtext, contentBoxEntity.subtext) && Intrinsics.e(this.tertiaryText, contentBoxEntity.tertiaryText) && Intrinsics.e(this.containerStyle, contentBoxEntity.containerStyle) && Intrinsics.e(this.borderStyle, contentBoxEntity.borderStyle);
    }

    public final WidgetBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    public final TextInfoV2 getSubtext() {
        return this.subtext;
    }

    public final TextInfoV2 getTertiaryText() {
        return this.tertiaryText;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.subtext;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        TextInfoV2 textInfoV4 = this.tertiaryText;
        int iHashCode3 = (iHashCode2 + (textInfoV4 == null ? 0 : textInfoV4.hashCode())) * 31;
        ContainerStyle containerStyle = this.containerStyle;
        int iHashCode4 = (iHashCode3 + (containerStyle == null ? 0 : containerStyle.hashCode())) * 31;
        WidgetBorderStyle widgetBorderStyle = this.borderStyle;
        return iHashCode4 + (widgetBorderStyle != null ? widgetBorderStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ContentBoxEntity(text=" + this.text + ", subtext=" + this.subtext + ", tertiaryText=" + this.tertiaryText + ", containerStyle=" + this.containerStyle + ", borderStyle=" + this.borderStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeSerializable(this.text);
        dest.writeSerializable(this.subtext);
        dest.writeSerializable(this.tertiaryText);
        ContainerStyle containerStyle = this.containerStyle;
        if (containerStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            containerStyle.writeToParcel(dest, flags);
        }
        WidgetBorderStyle widgetBorderStyle = this.borderStyle;
        if (widgetBorderStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            widgetBorderStyle.writeToParcel(dest, flags);
        }
    }

    public ContentBoxEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, ContainerStyle containerStyle, WidgetBorderStyle widgetBorderStyle) {
        this.text = textInfoV2;
        this.subtext = textInfoV3;
        this.tertiaryText = textInfoV4;
        this.containerStyle = containerStyle;
        this.borderStyle = widgetBorderStyle;
    }

    public ContentBoxEntity() {
        this(null, null, null, null, null, 31, null);
    }
}
