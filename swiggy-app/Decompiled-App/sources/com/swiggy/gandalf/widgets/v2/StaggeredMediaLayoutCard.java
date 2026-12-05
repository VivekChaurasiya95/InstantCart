package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002ABB£\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b+\u0010$R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b2\u0010.R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00109\u001a\u0004\b\u0016\u0010:R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010>\u001a\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "image_card_info", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lottie_card_info", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "media_info_layout_card", "Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "expiry_lottie", "", "auto_transition_trigger_in_seconds", "", "auto_transition_toast_message", "expiry_lottie_duration_in_seconds", "Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$Overlay;", "overlay", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "media_item_corner_radius", "", "is_haptic_enabled", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "crop_style", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "selection_border_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;JLjava/lang/String;JLcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$Overlay;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;ZLcom/swiggy/gandalf/widgets/v2/CropType;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "getImage_card_info", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLottie_card_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "getMedia_info_layout_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$ItemStyle;", "getExpiry_lottie", "J", "getAuto_transition_trigger_in_seconds", "()J", "Ljava/lang/String;", "getAuto_transition_toast_message", "()Ljava/lang/String;", "getExpiry_lottie_duration_in_seconds", "Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$Overlay;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$Overlay;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getMedia_item_corner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "getCrop_style", "()Lcom/swiggy/gandalf/widgets/v2/CropType;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getSelection_border_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "ItemStyle", "Overlay", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StaggeredMediaLayoutCard extends Message {

    @NotNull
    public static final ProtoAdapter<StaggeredMediaLayoutCard> ADAPTER = new dm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StaggeredMediaLayoutCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "autoTransitionToastMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 6)
    @NotNull
    private final String auto_transition_toast_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "autoTransitionTriggerInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 5)
    private final long auto_transition_trigger_in_seconds;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CropType#ADAPTER", jsonName = "cropStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 11)
    @NotNull
    private final CropType crop_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "expiryLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 4)
    private final LotteInfoLayoutCard.LotteCardInfo expiry_lottie;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "expiryLottieDurationInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 7)
    private final long expiry_lottie_duration_in_seconds;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ImageCardInfo#ADAPTER", jsonName = "imageCardInfo", oneofName = "media_item", schemaIndex = 0, tag = 1)
    private final ImageInfoLayoutCard.ImageCardInfo image_card_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isHapticEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 10)
    private final boolean is_haptic_enabled;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "lottieCardInfo", oneofName = "media_item", schemaIndex = 1, tag = 2)
    private final LotteInfoLayoutCard.LotteCardInfo lottie_card_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard#ADAPTER", jsonName = "mediaInfoLayoutCard", oneofName = "media_item", schemaIndex = 2, tag = 13)
    private final MediaInfoLayoutCard media_info_layout_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "mediaItemCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 9)
    private final CornerRadius media_item_corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard$Overlay#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 8)
    private final Overlay overlay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "selectionBorderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 12)
    private final BorderStyle selection_border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 3)
    private final ItemStyle style;

    public /* synthetic */ StaggeredMediaLayoutCard(ImageInfoLayoutCard.ImageCardInfo imageCardInfo, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, MediaInfoLayoutCard mediaInfoLayoutCard, ItemStyle itemStyle, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2, long j2, String str, long j3, Overlay overlay, CornerRadius cornerRadius, boolean z, CropType cropType, BorderStyle borderStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : imageCardInfo, (i2 & 2) != 0 ? null : lotteCardInfo, (i2 & 4) != 0 ? null : mediaInfoLayoutCard, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? null : lotteCardInfo2, (i2 & 32) != 0 ? 0L : j2, (i2 & 64) != 0 ? "" : str, (i2 & 128) == 0 ? j3 : 0L, (i2 & 256) != 0 ? null : overlay, (i2 & 512) != 0 ? null : cornerRadius, (i2 & 1024) != 0 ? false : z, (i2 & Barcode.FORMAT_PDF417) != 0 ? CropType.CROP_TYPE_INVALID.INSTANCE : cropType, (i2 & 4096) != 0 ? null : borderStyle, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static StaggeredMediaLayoutCard a(StaggeredMediaLayoutCard staggeredMediaLayoutCard, ImageInfoLayoutCard.ImageCardInfo imageCardInfo, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, MediaInfoLayoutCard mediaInfoLayoutCard, ItemStyle itemStyle, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2, Overlay overlay, CornerRadius cornerRadius, BorderStyle borderStyle, ByteString byteString) {
        long j2 = staggeredMediaLayoutCard.auto_transition_trigger_in_seconds;
        String str = staggeredMediaLayoutCard.auto_transition_toast_message;
        long j3 = staggeredMediaLayoutCard.expiry_lottie_duration_in_seconds;
        boolean z = staggeredMediaLayoutCard.is_haptic_enabled;
        CropType cropType = staggeredMediaLayoutCard.crop_style;
        staggeredMediaLayoutCard.getClass();
        return new StaggeredMediaLayoutCard(imageCardInfo, lotteCardInfo, mediaInfoLayoutCard, itemStyle, lotteCardInfo2, j2, str, j3, overlay, cornerRadius, z, cropType, borderStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaggeredMediaLayoutCard)) {
            return false;
        }
        StaggeredMediaLayoutCard staggeredMediaLayoutCard = (StaggeredMediaLayoutCard) obj;
        return Intrinsics.e(unknownFields(), staggeredMediaLayoutCard.unknownFields()) && Intrinsics.e(this.image_card_info, staggeredMediaLayoutCard.image_card_info) && Intrinsics.e(this.lottie_card_info, staggeredMediaLayoutCard.lottie_card_info) && Intrinsics.e(this.media_info_layout_card, staggeredMediaLayoutCard.media_info_layout_card) && Intrinsics.e(this.style, staggeredMediaLayoutCard.style) && Intrinsics.e(this.expiry_lottie, staggeredMediaLayoutCard.expiry_lottie) && this.auto_transition_trigger_in_seconds == staggeredMediaLayoutCard.auto_transition_trigger_in_seconds && Intrinsics.e(this.auto_transition_toast_message, staggeredMediaLayoutCard.auto_transition_toast_message) && this.expiry_lottie_duration_in_seconds == staggeredMediaLayoutCard.expiry_lottie_duration_in_seconds && Intrinsics.e(this.overlay, staggeredMediaLayoutCard.overlay) && Intrinsics.e(this.media_item_corner_radius, staggeredMediaLayoutCard.media_item_corner_radius) && this.is_haptic_enabled == staggeredMediaLayoutCard.is_haptic_enabled && Intrinsics.e(this.crop_style, staggeredMediaLayoutCard.crop_style) && Intrinsics.e(this.selection_border_style, staggeredMediaLayoutCard.selection_border_style);
    }

    @NotNull
    public final String getAuto_transition_toast_message() {
        return this.auto_transition_toast_message;
    }

    public final long getAuto_transition_trigger_in_seconds() {
        return this.auto_transition_trigger_in_seconds;
    }

    @NotNull
    public final CropType getCrop_style() {
        return this.crop_style;
    }

    public final LotteInfoLayoutCard.LotteCardInfo getExpiry_lottie() {
        return this.expiry_lottie;
    }

    public final long getExpiry_lottie_duration_in_seconds() {
        return this.expiry_lottie_duration_in_seconds;
    }

    public final ImageInfoLayoutCard.ImageCardInfo getImage_card_info() {
        return this.image_card_info;
    }

    public final LotteInfoLayoutCard.LotteCardInfo getLottie_card_info() {
        return this.lottie_card_info;
    }

    public final MediaInfoLayoutCard getMedia_info_layout_card() {
        return this.media_info_layout_card;
    }

    public final CornerRadius getMedia_item_corner_radius() {
        return this.media_item_corner_radius;
    }

    public final Overlay getOverlay() {
        return this.overlay;
    }

    public final BorderStyle getSelection_border_style() {
        return this.selection_border_style;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = this.image_card_info;
        int iHashCode2 = (iHashCode + (imageCardInfo != null ? imageCardInfo.hashCode() : 0)) * 37;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_card_info;
        int iHashCode3 = (iHashCode2 + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        int iHashCode4 = (iHashCode3 + (mediaInfoLayoutCard != null ? mediaInfoLayoutCard.hashCode() : 0)) * 37;
        ItemStyle itemStyle = this.style;
        int iHashCode5 = (iHashCode4 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2 = this.expiry_lottie;
        int iC = androidx.camera.camera2.internal.l.c(defpackage.w.b(androidx.camera.camera2.internal.l.c((iHashCode5 + (lotteCardInfo2 != null ? lotteCardInfo2.hashCode() : 0)) * 37, 37, this.auto_transition_trigger_in_seconds), 37, this.auto_transition_toast_message), 37, this.expiry_lottie_duration_in_seconds);
        Overlay overlay = this.overlay;
        int iHashCode6 = (iC + (overlay != null ? overlay.hashCode() : 0)) * 37;
        CornerRadius cornerRadius = this.media_item_corner_radius;
        int iHashCode7 = (this.crop_style.hashCode() + defpackage.w.c((iHashCode6 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.is_haptic_enabled)) * 37;
        BorderStyle borderStyle = this.selection_border_style;
        int iHashCode8 = iHashCode7 + (borderStyle != null ? borderStyle.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    /* JADX INFO: renamed from: is_haptic_enabled, reason: from getter */
    public final boolean getIs_haptic_enabled() {
        return this.is_haptic_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = this.image_card_info;
        if (imageCardInfo != null) {
            arrayList.add("image_card_info=" + imageCardInfo);
        }
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_card_info;
        if (lotteCardInfo != null) {
            arrayList.add("lottie_card_info=" + lotteCardInfo);
        }
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        if (mediaInfoLayoutCard != null) {
            arrayList.add("media_info_layout_card=" + mediaInfoLayoutCard);
        }
        ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            arrayList.add("style=" + itemStyle);
        }
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2 = this.expiry_lottie;
        if (lotteCardInfo2 != null) {
            arrayList.add("expiry_lottie=" + lotteCardInfo2);
        }
        com.google.android.gms.internal.ads.a.o(this.auto_transition_trigger_in_seconds, "auto_transition_trigger_in_seconds=", arrayList);
        com.google.android.gms.internal.ads.a.v("auto_transition_toast_message=", Internal.sanitize(this.auto_transition_toast_message), arrayList);
        com.google.android.gms.internal.ads.a.o(this.expiry_lottie_duration_in_seconds, "expiry_lottie_duration_in_seconds=", arrayList);
        Overlay overlay = this.overlay;
        if (overlay != null) {
            arrayList.add("overlay=" + overlay);
        }
        CornerRadius cornerRadius = this.media_item_corner_radius;
        if (cornerRadius != null) {
            arrayList.add("media_item_corner_radius=" + cornerRadius);
        }
        com.appsflyer.internal.k.y("is_haptic_enabled=", arrayList, this.is_haptic_enabled);
        arrayList.add("crop_style=" + this.crop_style);
        BorderStyle borderStyle = this.selection_border_style;
        if (borderStyle != null) {
            arrayList.add("selection_border_style=" + borderStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "StaggeredMediaLayoutCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$Overlay;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "text_info", "", "background_color", "icon_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "getIcon_url", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Overlay extends Message {

        @NotNull
        public static final ProtoAdapter<Overlay> ADAPTER = new fm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Overlay.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard.Overlay", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String icon_url;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text_info;

        public /* synthetic */ Overlay(TextInfo textInfo, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Overlay a(Overlay overlay, TextInfo textInfo, ByteString byteString) {
            String str = overlay.background_color;
            String str2 = overlay.icon_url;
            overlay.getClass();
            return new Overlay(textInfo, str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Overlay)) {
                return false;
            }
            Overlay overlay = (Overlay) obj;
            return Intrinsics.e(unknownFields(), overlay.unknownFields()) && Intrinsics.e(this.text_info, overlay.text_info) && Intrinsics.e(this.background_color, overlay.background_color) && Intrinsics.e(this.icon_url, overlay.icon_url);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getIcon_url() {
            return this.icon_url;
        }

        public final TextInfo getText_info() {
            return this.text_info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text_info;
            int iHashCode2 = this.icon_url.hashCode() + defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.background_color);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            TextInfo textInfo = this.text_info;
            if (textInfo != null) {
                h.z("text_info=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Overlay{", "}", null, 56);
        }

        public Overlay() {
            this(null, null, null, null, 15, null);
        }

        public Overlay(TextInfo textInfo, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_info = textInfo;
            this.background_color = str;
            this.icon_url = str2;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard$ItemStyle;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.TOP, "left", "Lokio/ByteString;", "unknownFields", "<init>", "(FFFFLokio/ByteString;)V", "F", "getWidth", "()F", "getHeight", "getTop", "getLeft", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ItemStyle> ADAPTER = new em(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard.ItemStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float height;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final float left;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final float top;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final float width;

        public /* synthetic */ ItemStyle(float f2, float f3, float f4, float f5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? 0.0f : f5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static ItemStyle a(ItemStyle itemStyle, ByteString byteString) {
            float f2 = itemStyle.width;
            float f3 = itemStyle.height;
            float f4 = itemStyle.top;
            float f5 = itemStyle.left;
            itemStyle.getClass();
            return new ItemStyle(f2, f3, f4, f5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemStyle)) {
                return false;
            }
            ItemStyle itemStyle = (ItemStyle) obj;
            return Intrinsics.e(unknownFields(), itemStyle.unknownFields()) && this.width == itemStyle.width && this.height == itemStyle.height && this.top == itemStyle.top && this.left == itemStyle.left;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getLeft() {
            return this.left;
        }

        public final float getTop() {
            return this.top;
        }

        public final float getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.left) + androidx.appcompat.widget.a1.c(this.top, androidx.appcompat.widget.a1.c(this.height, androidx.appcompat.widget.a1.c(this.width, unknownFields().hashCode() * 37, 37), 37), 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.p("width=", this.width, arrayList);
            com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
            com.google.android.gms.internal.ads.a.p("top=", this.top, arrayList);
            com.google.android.gms.internal.ads.a.p("left=", this.left, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ItemStyle{", "}", null, 56);
        }

        public ItemStyle() {
            this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }

        public ItemStyle(float f2, float f3, float f4, float f5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = f2;
            this.height = f3;
            this.top = f4;
            this.left = f5;
        }
    }

    public StaggeredMediaLayoutCard() {
        this(null, null, null, null, null, 0L, null, 0L, null, null, false, null, null, null, 16383, null);
    }

    public StaggeredMediaLayoutCard(ImageInfoLayoutCard.ImageCardInfo imageCardInfo, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, MediaInfoLayoutCard mediaInfoLayoutCard, ItemStyle itemStyle, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2, long j2, @NotNull String str, long j3, Overlay overlay, CornerRadius cornerRadius, boolean z, @NotNull CropType cropType, BorderStyle borderStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_card_info = imageCardInfo;
        this.lottie_card_info = lotteCardInfo;
        this.media_info_layout_card = mediaInfoLayoutCard;
        this.style = itemStyle;
        this.expiry_lottie = lotteCardInfo2;
        this.auto_transition_trigger_in_seconds = j2;
        this.auto_transition_toast_message = str;
        this.expiry_lottie_duration_in_seconds = j3;
        this.overlay = overlay;
        this.media_item_corner_radius = cornerRadius;
        this.is_haptic_enabled = z;
        this.crop_style = cropType;
        this.selection_border_style = borderStyle;
        if (Internal.countNonNull(imageCardInfo, lotteCardInfo, mediaInfoLayoutCard) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of image_card_info, lottie_card_info, media_info_layout_card may be non-null");
        throw null;
    }
}
