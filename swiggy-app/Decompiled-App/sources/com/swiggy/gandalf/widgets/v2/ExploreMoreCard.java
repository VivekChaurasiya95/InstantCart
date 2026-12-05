package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "Lcom/squareup/wire/Message;", "", "", "preview_image", "shadow_preview_image", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_size", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "bg_colour", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "container_padding", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "container_corner_radius", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getPreview_image", "()Ljava/lang/String;", "getShadow_preview_image", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_size", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBg_colour", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getContainer_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getContainer_corner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExploreMoreCard extends Message {

    @NotNull
    public static final ProtoAdapter<ExploreMoreCard> ADAPTER = new l6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExploreMoreCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ExploreMoreCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String bg_colour;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final BorderStyle border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "containerCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final CornerRadius container_corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "containerPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Padding container_padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.ItemStyle image_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "previewImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String preview_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shadowPreviewImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String shadow_preview_image;

    public /* synthetic */ ExploreMoreCard(String str, String str2, ImageInfoLayoutCard.ItemStyle itemStyle, Cta cta, String str3, Padding padding, CornerRadius cornerRadius, BorderStyle borderStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : padding, (i2 & 64) != 0 ? null : cornerRadius, (i2 & 128) != 0 ? null : borderStyle, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static ExploreMoreCard a(ExploreMoreCard exploreMoreCard, ImageInfoLayoutCard.ItemStyle itemStyle, Cta cta, Padding padding, CornerRadius cornerRadius, BorderStyle borderStyle, ByteString byteString) {
        String str = exploreMoreCard.preview_image;
        String str2 = exploreMoreCard.shadow_preview_image;
        String str3 = exploreMoreCard.bg_colour;
        exploreMoreCard.getClass();
        return new ExploreMoreCard(str, str2, itemStyle, cta, str3, padding, cornerRadius, borderStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExploreMoreCard)) {
            return false;
        }
        ExploreMoreCard exploreMoreCard = (ExploreMoreCard) obj;
        return Intrinsics.e(unknownFields(), exploreMoreCard.unknownFields()) && Intrinsics.e(this.preview_image, exploreMoreCard.preview_image) && Intrinsics.e(this.shadow_preview_image, exploreMoreCard.shadow_preview_image) && Intrinsics.e(this.image_size, exploreMoreCard.image_size) && Intrinsics.e(this.action, exploreMoreCard.action) && Intrinsics.e(this.bg_colour, exploreMoreCard.bg_colour) && Intrinsics.e(this.container_padding, exploreMoreCard.container_padding) && Intrinsics.e(this.container_corner_radius, exploreMoreCard.container_corner_radius) && Intrinsics.e(this.border_style, exploreMoreCard.border_style);
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getBg_colour() {
        return this.bg_colour;
    }

    public final BorderStyle getBorder_style() {
        return this.border_style;
    }

    public final CornerRadius getContainer_corner_radius() {
        return this.container_corner_radius;
    }

    public final Padding getContainer_padding() {
        return this.container_padding;
    }

    public final ImageInfoLayoutCard.ItemStyle getImage_size() {
        return this.image_size;
    }

    @NotNull
    public final String getPreview_image() {
        return this.preview_image;
    }

    @NotNull
    public final String getShadow_preview_image() {
        return this.shadow_preview_image;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.preview_image), 37, this.shadow_preview_image);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
        int iHashCode = (iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iB2 = defpackage.w.b((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.bg_colour);
        Padding padding = this.container_padding;
        int iHashCode2 = (iB2 + (padding != null ? padding.hashCode() : 0)) * 37;
        CornerRadius cornerRadius = this.container_corner_radius;
        int iHashCode3 = (iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
        BorderStyle borderStyle = this.border_style;
        int iHashCode4 = iHashCode3 + (borderStyle != null ? borderStyle.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("preview_image=", Internal.sanitize(this.preview_image), arrayList);
        com.google.android.gms.internal.ads.a.v("shadow_preview_image=", Internal.sanitize(this.shadow_preview_image), arrayList);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("image_size=", itemStyle, arrayList);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("bg_colour=", Internal.sanitize(this.bg_colour), arrayList);
        Padding padding = this.container_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("container_padding=", padding, arrayList);
        }
        CornerRadius cornerRadius = this.container_corner_radius;
        if (cornerRadius != null) {
            arrayList.add("container_corner_radius=" + cornerRadius);
        }
        BorderStyle borderStyle = this.border_style;
        if (borderStyle != null) {
            arrayList.add("border_style=" + borderStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "ExploreMoreCard{", "}", null, 56);
    }

    public ExploreMoreCard() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public ExploreMoreCard(@NotNull String str, @NotNull String str2, ImageInfoLayoutCard.ItemStyle itemStyle, Cta cta, @NotNull String str3, Padding padding, CornerRadius cornerRadius, BorderStyle borderStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.preview_image = str;
        this.shadow_preview_image = str2;
        this.image_size = itemStyle;
        this.action = cta;
        this.bg_colour = str3;
        this.container_padding = padding;
        this.container_corner_radius = cornerRadius;
        this.border_style = borderStyle;
    }
}
