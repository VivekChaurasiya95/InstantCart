package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerInfoWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerInfoWidget$Banner;", "banner", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerInfoWidget$Banner;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerInfoWidget$Banner;", "getBanner", "()Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerInfoWidget$Banner;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "getWidget_type", "()Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Banner", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProgressiveBannerInfoWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ProgressiveBannerInfoWidget> ADAPTER = new ej(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProgressiveBannerInfoWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ProgressiveBannerInfoWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/progressive_banner_info_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ProgressiveBannerInfoWidget$Banner#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Banner banner;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Layout.ContainerStyle container_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Padding widget_padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ProgressiveBannerType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final ProgressiveBannerType widget_type;

    public /* synthetic */ ProgressiveBannerInfoWidget(Banner banner, String str, ProgressiveBannerType progressiveBannerType, Padding padding, Layout.ContainerStyle containerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : banner, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE : progressiveBannerType, (i2 & 8) != 0 ? null : padding, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static ProgressiveBannerInfoWidget a(ProgressiveBannerInfoWidget progressiveBannerInfoWidget, Banner banner, Padding padding, Layout.ContainerStyle containerStyle, ByteString byteString) {
        String str = progressiveBannerInfoWidget.widget_id;
        ProgressiveBannerType progressiveBannerType = progressiveBannerInfoWidget.widget_type;
        progressiveBannerInfoWidget.getClass();
        return new ProgressiveBannerInfoWidget(banner, str, progressiveBannerType, padding, containerStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProgressiveBannerInfoWidget)) {
            return false;
        }
        ProgressiveBannerInfoWidget progressiveBannerInfoWidget = (ProgressiveBannerInfoWidget) obj;
        return Intrinsics.e(unknownFields(), progressiveBannerInfoWidget.unknownFields()) && Intrinsics.e(this.banner, progressiveBannerInfoWidget.banner) && Intrinsics.e(this.widget_id, progressiveBannerInfoWidget.widget_id) && Intrinsics.e(this.widget_type, progressiveBannerInfoWidget.widget_type) && Intrinsics.e(this.widget_padding, progressiveBannerInfoWidget.widget_padding) && Intrinsics.e(this.container_style, progressiveBannerInfoWidget.container_style);
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final Layout.ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    @NotNull
    public final ProgressiveBannerType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Banner banner = this.banner;
        int iHashCode2 = (this.widget_type.hashCode() + defpackage.w.b((iHashCode + (banner != null ? banner.hashCode() : 0)) * 37, 37, this.widget_id)) * 37;
        Padding padding = this.widget_padding;
        int iHashCode3 = (iHashCode2 + (padding != null ? padding.hashCode() : 0)) * 37;
        Layout.ContainerStyle containerStyle = this.container_style;
        int iHashCode4 = iHashCode3 + (containerStyle != null ? containerStyle.hashCode() : 0);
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
        Banner banner = this.banner;
        if (banner != null) {
            arrayList.add("banner=" + banner);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        Layout.ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            arrayList.add("container_style=" + containerStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "ProgressiveBannerInfoWidget{", "}", null, 56);
    }

    public ProgressiveBannerInfoWidget() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ProgressiveBannerInfoWidget(Banner banner, @NotNull String str, @NotNull ProgressiveBannerType progressiveBannerType, Padding padding, Layout.ContainerStyle containerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.banner = banner;
        this.widget_id = str;
        this.widget_type = progressiveBannerType;
        this.widget_padding = padding;
        this.container_style = containerStyle;
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\"\u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b)\u0010\u0018¨\u0006*"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerInfoWidget$Banner;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "entity_type", "icon_id", "Lcom/swiggy/gandalf/widgets/v2/TextMessage;", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "primary_cta", "secondary_cta", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "background_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextMessage;Lcom/swiggy/gandalf/widgets/v2/TextMessage;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "getEntity_type", "getIcon_id", "Lcom/swiggy/gandalf/widgets/v2/TextMessage;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextMessage;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getPrimary_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSecondary_cta", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getBackground_image_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Banner extends Message {

        @NotNull
        public static final ProtoAdapter<Banner> ADAPTER = new dj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Banner.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ProgressiveBannerInfoWidget.Banner", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/progressive_banner_info_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final ImageInfoLayoutCard.Accessibility accessibility;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String background_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String entity_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String entity_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final FrequencyCapping frequency_capping;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String icon_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "primaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Cta primary_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Cta secondary_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final TextMessage subtitle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TextMessage title;

        public /* synthetic */ Banner(String str, String str2, String str3, TextMessage textMessage, TextMessage textMessage2, Cta cta, Cta cta2, FrequencyCapping frequencyCapping, ImageInfoLayoutCard.Accessibility accessibility, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : textMessage, (i2 & 16) != 0 ? null : textMessage2, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? null : cta2, (i2 & 128) != 0 ? null : frequencyCapping, (i2 & 256) != 0 ? null : accessibility, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
        }

        public static Banner a(Banner banner, TextMessage textMessage, TextMessage textMessage2, Cta cta, Cta cta2, FrequencyCapping frequencyCapping, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString) {
            String str = banner.entity_id;
            String str2 = banner.entity_type;
            String str3 = banner.icon_id;
            String str4 = banner.background_image_id;
            banner.getClass();
            return new Banner(str, str2, str3, textMessage, textMessage2, cta, cta2, frequencyCapping, accessibility, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) obj;
            return Intrinsics.e(unknownFields(), banner.unknownFields()) && Intrinsics.e(this.entity_id, banner.entity_id) && Intrinsics.e(this.entity_type, banner.entity_type) && Intrinsics.e(this.icon_id, banner.icon_id) && Intrinsics.e(this.title, banner.title) && Intrinsics.e(this.subtitle, banner.subtitle) && Intrinsics.e(this.primary_cta, banner.primary_cta) && Intrinsics.e(this.secondary_cta, banner.secondary_cta) && Intrinsics.e(this.frequency_capping, banner.frequency_capping) && Intrinsics.e(this.accessibility, banner.accessibility) && Intrinsics.e(this.background_image_id, banner.background_image_id);
        }

        public final ImageInfoLayoutCard.Accessibility getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final String getBackground_image_id() {
            return this.background_image_id;
        }

        @NotNull
        public final String getEntity_id() {
            return this.entity_id;
        }

        @NotNull
        public final String getEntity_type() {
            return this.entity_type;
        }

        public final FrequencyCapping getFrequency_capping() {
            return this.frequency_capping;
        }

        @NotNull
        public final String getIcon_id() {
            return this.icon_id;
        }

        public final Cta getPrimary_cta() {
            return this.primary_cta;
        }

        public final Cta getSecondary_cta() {
            return this.secondary_cta;
        }

        public final TextMessage getSubtitle() {
            return this.subtitle;
        }

        public final TextMessage getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.entity_id), 37, this.entity_type), 37, this.icon_id);
            TextMessage textMessage = this.title;
            int iHashCode = (iB + (textMessage != null ? textMessage.hashCode() : 0)) * 37;
            TextMessage textMessage2 = this.subtitle;
            int iHashCode2 = (iHashCode + (textMessage2 != null ? textMessage2.hashCode() : 0)) * 37;
            Cta cta = this.primary_cta;
            int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
            Cta cta2 = this.secondary_cta;
            int iHashCode4 = (iHashCode3 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
            FrequencyCapping frequencyCapping = this.frequency_capping;
            int iHashCode5 = (iHashCode4 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37;
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            int iHashCode6 = this.background_image_id.hashCode() + ((iHashCode5 + (accessibility != null ? accessibility.hashCode() : 0)) * 37);
            this.hashCode = iHashCode6;
            return iHashCode6;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
            com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
            com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
            TextMessage textMessage = this.title;
            if (textMessage != null) {
                arrayList.add("title=" + textMessage);
            }
            TextMessage textMessage2 = this.subtitle;
            if (textMessage2 != null) {
                arrayList.add("subtitle=" + textMessage2);
            }
            Cta cta = this.primary_cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("primary_cta=", cta, arrayList);
            }
            Cta cta2 = this.secondary_cta;
            if (cta2 != null) {
                com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
            }
            FrequencyCapping frequencyCapping = this.frequency_capping;
            if (frequencyCapping != null) {
                com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
            }
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                h.y("accessibility=", accessibility, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_image_id=", Internal.sanitize(this.background_image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Banner{", "}", null, 56);
        }

        public Banner() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public Banner(@NotNull String str, @NotNull String str2, @NotNull String str3, TextMessage textMessage, TextMessage textMessage2, Cta cta, Cta cta2, FrequencyCapping frequencyCapping, ImageInfoLayoutCard.Accessibility accessibility, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.entity_id = str;
            this.entity_type = str2;
            this.icon_id = str3;
            this.title = textMessage;
            this.subtitle = textMessage2;
            this.primary_cta = cta;
            this.secondary_cta = cta2;
            this.frequency_capping = frequencyCapping;
            this.accessibility = accessibility;
            this.background_image_id = str4;
        }
    }
}
