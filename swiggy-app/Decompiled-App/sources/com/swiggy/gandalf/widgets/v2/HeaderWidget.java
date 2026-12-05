package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u009d\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b.\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b8\u0010\u001eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b9\u00101¨\u0006;"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HeaderWidget;", "Lcom/squareup/wire/Message;", "", "", "background_color", "Lcom/swiggy/gandalf/widgets/v2/HeaderText;", "header_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/CtaStyle;", "cta_style", "Lcom/swiggy/gandalf/widgets/v2/PopupInfo;", "popup_info", "Lcom/swiggy/gandalf/widgets/v2/HeaderWidget$Icon;", "left_icon", "right_icon", "Lcom/swiggy/gandalf/widgets/v2/HeaderIcon;", "header_icon", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "sub_header_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/HeaderText;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/CtaStyle;Lcom/swiggy/gandalf/widgets/v2/PopupInfo;Lcom/swiggy/gandalf/widgets/v2/HeaderWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/HeaderWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/HeaderIcon;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Lcom/swiggy/gandalf/widgets/v2/Padding;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/HeaderIcon;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/HeaderText;", "getHeader_text", "()Lcom/swiggy/gandalf/widgets/v2/HeaderText;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/CtaStyle;", "getCta_style", "()Lcom/swiggy/gandalf/widgets/v2/CtaStyle;", "Lcom/swiggy/gandalf/widgets/v2/PopupInfo;", "getPopup_info", "()Lcom/swiggy/gandalf/widgets/v2/PopupInfo;", "Lcom/swiggy/gandalf/widgets/v2/HeaderWidget$Icon;", "getLeft_icon", "()Lcom/swiggy/gandalf/widgets/v2/HeaderWidget$Icon;", "getRight_icon", "Lcom/swiggy/gandalf/widgets/v2/HeaderIcon;", "getHeader_icon", "()Lcom/swiggy/gandalf/widgets/v2/HeaderIcon;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_id", "getSub_header_icon", "Icon", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderWidget extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderWidget> ADAPTER = new ga(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HeaderWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CtaStyle#ADAPTER", jsonName = "ctaStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CtaStyle cta_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderIcon#ADAPTER", jsonName = "headerIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final HeaderIcon header_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderText#ADAPTER", jsonName = "headerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final HeaderText header_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderWidget$Icon#ADAPTER", jsonName = "leftIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Icon left_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopupInfo#ADAPTER", jsonName = "popupInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final PopupInfo popup_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderWidget$Icon#ADAPTER", jsonName = "rightIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Icon right_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderIcon#ADAPTER", jsonName = "subHeaderIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final HeaderIcon sub_header_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String widget_id;

    public /* synthetic */ HeaderWidget(String str, HeaderText headerText, Cta cta, CtaStyle ctaStyle, PopupInfo popupInfo, Icon icon, Icon icon2, HeaderIcon headerIcon, FrequencyCappingInfo frequencyCappingInfo, Padding padding, String str2, HeaderIcon headerIcon2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : headerText, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : ctaStyle, (i2 & 16) != 0 ? null : popupInfo, (i2 & 32) != 0 ? null : icon, (i2 & 64) != 0 ? null : icon2, (i2 & 128) != 0 ? null : headerIcon, (i2 & 256) != 0 ? null : frequencyCappingInfo, (i2 & 512) != 0 ? null : padding, (i2 & 1024) == 0 ? str2 : "", (i2 & Barcode.FORMAT_PDF417) == 0 ? headerIcon2 : null, (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeaderWidget a(HeaderWidget headerWidget, HeaderText headerText, Cta cta, CtaStyle ctaStyle, PopupInfo popupInfo, Icon icon, Icon icon2, HeaderIcon headerIcon, FrequencyCappingInfo frequencyCappingInfo, Padding padding, HeaderIcon headerIcon2, ByteString byteString) {
        String str = headerWidget.background_color;
        String str2 = headerWidget.widget_id;
        headerWidget.getClass();
        return new HeaderWidget(str, headerText, cta, ctaStyle, popupInfo, icon, icon2, headerIcon, frequencyCappingInfo, padding, str2, headerIcon2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderWidget)) {
            return false;
        }
        HeaderWidget headerWidget = (HeaderWidget) obj;
        return Intrinsics.e(unknownFields(), headerWidget.unknownFields()) && Intrinsics.e(this.background_color, headerWidget.background_color) && Intrinsics.e(this.header_text, headerWidget.header_text) && Intrinsics.e(this.cta, headerWidget.cta) && Intrinsics.e(this.cta_style, headerWidget.cta_style) && Intrinsics.e(this.popup_info, headerWidget.popup_info) && Intrinsics.e(this.left_icon, headerWidget.left_icon) && Intrinsics.e(this.right_icon, headerWidget.right_icon) && Intrinsics.e(this.header_icon, headerWidget.header_icon) && Intrinsics.e(this.frequency_capping_info, headerWidget.frequency_capping_info) && Intrinsics.e(this.padding, headerWidget.padding) && Intrinsics.e(this.widget_id, headerWidget.widget_id) && Intrinsics.e(this.sub_header_icon, headerWidget.sub_header_icon);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final CtaStyle getCta_style() {
        return this.cta_style;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final HeaderIcon getHeader_icon() {
        return this.header_icon;
    }

    public final HeaderText getHeader_text() {
        return this.header_text;
    }

    public final Icon getLeft_icon() {
        return this.left_icon;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final PopupInfo getPopup_info() {
        return this.popup_info;
    }

    public final Icon getRight_icon() {
        return this.right_icon;
    }

    public final HeaderIcon getSub_header_icon() {
        return this.sub_header_icon;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.background_color);
        HeaderText headerText = this.header_text;
        int iHashCode = (iB + (headerText != null ? headerText.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        CtaStyle ctaStyle = this.cta_style;
        int iHashCode3 = (iHashCode2 + (ctaStyle != null ? ctaStyle.hashCode() : 0)) * 37;
        PopupInfo popupInfo = this.popup_info;
        int iHashCode4 = (iHashCode3 + (popupInfo != null ? popupInfo.hashCode() : 0)) * 37;
        Icon icon = this.left_icon;
        int iHashCode5 = (iHashCode4 + (icon != null ? icon.hashCode() : 0)) * 37;
        Icon icon2 = this.right_icon;
        int iHashCode6 = (iHashCode5 + (icon2 != null ? icon2.hashCode() : 0)) * 37;
        HeaderIcon headerIcon = this.header_icon;
        int iHashCode7 = (iHashCode6 + (headerIcon != null ? headerIcon.hashCode() : 0)) * 37;
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode8 = (iHashCode7 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iB2 = defpackage.w.b((iHashCode8 + (padding != null ? padding.hashCode() : 0)) * 37, 37, this.widget_id);
        HeaderIcon headerIcon2 = this.sub_header_icon;
        int iHashCode9 = iB2 + (headerIcon2 != null ? headerIcon2.hashCode() : 0);
        this.hashCode = iHashCode9;
        return iHashCode9;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        HeaderText headerText = this.header_text;
        if (headerText != null) {
            arrayList.add("header_text=" + headerText);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        CtaStyle ctaStyle = this.cta_style;
        if (ctaStyle != null) {
            arrayList.add("cta_style=" + ctaStyle);
        }
        PopupInfo popupInfo = this.popup_info;
        if (popupInfo != null) {
            arrayList.add("popup_info=" + popupInfo);
        }
        Icon icon = this.left_icon;
        if (icon != null) {
            arrayList.add("left_icon=" + icon);
        }
        Icon icon2 = this.right_icon;
        if (icon2 != null) {
            arrayList.add("right_icon=" + icon2);
        }
        HeaderIcon headerIcon = this.header_icon;
        if (headerIcon != null) {
            arrayList.add("header_icon=" + headerIcon);
        }
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        HeaderIcon headerIcon2 = this.sub_header_icon;
        if (headerIcon2 != null) {
            arrayList.add("sub_header_icon=" + headerIcon2);
        }
        return CollectionsKt.b0(arrayList, ", ", "HeaderWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HeaderWidget$Icon;", "Lcom/squareup/wire/Message;", "", "", "icon_type", "icon_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_type", "()Ljava/lang/String;", "getIcon_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new ha(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HeaderWidget.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/header.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String icon_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon_type;

        public /* synthetic */ Icon(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ByteString byteString) {
            String str = icon.icon_type;
            String str2 = icon.icon_color;
            icon.getClass();
            return new Icon(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.icon_type, icon.icon_type) && Intrinsics.e(this.icon_color, icon.icon_color);
        }

        @NotNull
        public final String getIcon_color() {
            return this.icon_color;
        }

        @NotNull
        public final String getIcon_type() {
            return this.icon_type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.icon_color.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_type);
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
            com.google.android.gms.internal.ads.a.v("icon_type=", Internal.sanitize(this.icon_type), arrayList);
            com.google.android.gms.internal.ads.a.v("icon_color=", Internal.sanitize(this.icon_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        public Icon() {
            this(null, null, null, 7, null);
        }

        public Icon(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon_type = str;
            this.icon_color = str2;
        }
    }

    public HeaderWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public HeaderWidget(@NotNull String str, HeaderText headerText, Cta cta, CtaStyle ctaStyle, PopupInfo popupInfo, Icon icon, Icon icon2, HeaderIcon headerIcon, FrequencyCappingInfo frequencyCappingInfo, Padding padding, @NotNull String str2, HeaderIcon headerIcon2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background_color = str;
        this.header_text = headerText;
        this.cta = cta;
        this.cta_style = ctaStyle;
        this.popup_info = popupInfo;
        this.left_icon = icon;
        this.right_icon = icon2;
        this.header_icon = headerIcon;
        this.frequency_capping_info = frequencyCappingInfo;
        this.padding = padding;
        this.widget_id = str2;
        this.sub_header_icon = headerIcon2;
    }
}
