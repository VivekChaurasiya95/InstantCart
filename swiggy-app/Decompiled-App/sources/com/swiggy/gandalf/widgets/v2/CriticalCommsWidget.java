package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import j$.time.Instant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B{\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b!\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "text_info", "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "primary_button", "secondary_button", "Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "border_animation", "Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$OverlaySection;", "overlay", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$FooterSection;", "footer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$OverlaySection;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$FooterSection;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getPrimary_button", "()Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getSecondary_button", "Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "getBorder_animation", "()Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$OverlaySection;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$OverlaySection;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$FooterSection;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$FooterSection;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "OverlaySection", "FooterSection", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CriticalCommsWidget extends Message {

    @NotNull
    public static final ProtoAdapter<CriticalCommsWidget> ADAPTER = new b5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CriticalCommsWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CriticalCommsWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/critical_comms_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderAnimationConfig#ADAPTER", jsonName = "borderAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final BorderAnimationConfig border_animation;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CriticalCommsWidget$FooterSection#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final FooterSection footer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CriticalCommsWidget$OverlaySection#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final OverlaySection overlay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", jsonName = "primaryButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final SuperButton primary_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", jsonName = "secondaryButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final SuperButton secondary_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextBoxV2 text_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Padding widget_padding;

    public /* synthetic */ CriticalCommsWidget(TextBoxV2 textBoxV2, String str, SuperButton superButton, SuperButton superButton2, BorderAnimationConfig borderAnimationConfig, OverlaySection overlaySection, Padding padding, FooterSection footerSection, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textBoxV2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : superButton, (i2 & 8) != 0 ? null : superButton2, (i2 & 16) != 0 ? null : borderAnimationConfig, (i2 & 32) != 0 ? null : overlaySection, (i2 & 64) != 0 ? null : padding, (i2 & 128) != 0 ? null : footerSection, (i2 & 256) != 0 ? null : analytics, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static CriticalCommsWidget a(CriticalCommsWidget criticalCommsWidget, TextBoxV2 textBoxV2, SuperButton superButton, SuperButton superButton2, BorderAnimationConfig borderAnimationConfig, OverlaySection overlaySection, Padding padding, FooterSection footerSection, Analytics analytics, ByteString byteString) {
        String str = criticalCommsWidget.image_id;
        criticalCommsWidget.getClass();
        return new CriticalCommsWidget(textBoxV2, str, superButton, superButton2, borderAnimationConfig, overlaySection, padding, footerSection, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CriticalCommsWidget)) {
            return false;
        }
        CriticalCommsWidget criticalCommsWidget = (CriticalCommsWidget) obj;
        return Intrinsics.e(unknownFields(), criticalCommsWidget.unknownFields()) && Intrinsics.e(this.text_info, criticalCommsWidget.text_info) && Intrinsics.e(this.image_id, criticalCommsWidget.image_id) && Intrinsics.e(this.primary_button, criticalCommsWidget.primary_button) && Intrinsics.e(this.secondary_button, criticalCommsWidget.secondary_button) && Intrinsics.e(this.border_animation, criticalCommsWidget.border_animation) && Intrinsics.e(this.overlay, criticalCommsWidget.overlay) && Intrinsics.e(this.widget_padding, criticalCommsWidget.widget_padding) && Intrinsics.e(this.footer, criticalCommsWidget.footer) && Intrinsics.e(this.analytics, criticalCommsWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final BorderAnimationConfig getBorder_animation() {
        return this.border_animation;
    }

    public final FooterSection getFooter() {
        return this.footer;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final OverlaySection getOverlay() {
        return this.overlay;
    }

    public final SuperButton getPrimary_button() {
        return this.primary_button;
    }

    public final SuperButton getSecondary_button() {
        return this.secondary_button;
    }

    public final TextBoxV2 getText_info() {
        return this.text_info;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextBoxV2 textBoxV2 = this.text_info;
        int iB = defpackage.w.b((iHashCode + (textBoxV2 != null ? textBoxV2.hashCode() : 0)) * 37, 37, this.image_id);
        SuperButton superButton = this.primary_button;
        int iHashCode2 = (iB + (superButton != null ? superButton.hashCode() : 0)) * 37;
        SuperButton superButton2 = this.secondary_button;
        int iHashCode3 = (iHashCode2 + (superButton2 != null ? superButton2.hashCode() : 0)) * 37;
        BorderAnimationConfig borderAnimationConfig = this.border_animation;
        int iHashCode4 = (iHashCode3 + (borderAnimationConfig != null ? borderAnimationConfig.hashCode() : 0)) * 37;
        OverlaySection overlaySection = this.overlay;
        int iHashCode5 = (iHashCode4 + (overlaySection != null ? overlaySection.hashCode() : 0)) * 37;
        Padding padding = this.widget_padding;
        int iHashCode6 = (iHashCode5 + (padding != null ? padding.hashCode() : 0)) * 37;
        FooterSection footerSection = this.footer;
        int iHashCode7 = (iHashCode6 + (footerSection != null ? footerSection.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode8 = iHashCode7 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextBoxV2 textBoxV2 = this.text_info;
        if (textBoxV2 != null) {
            arrayList.add("text_info=" + textBoxV2);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        SuperButton superButton = this.primary_button;
        if (superButton != null) {
            arrayList.add("primary_button=" + superButton);
        }
        SuperButton superButton2 = this.secondary_button;
        if (superButton2 != null) {
            arrayList.add("secondary_button=" + superButton2);
        }
        BorderAnimationConfig borderAnimationConfig = this.border_animation;
        if (borderAnimationConfig != null) {
            arrayList.add("border_animation=" + borderAnimationConfig);
        }
        OverlaySection overlaySection = this.overlay;
        if (overlaySection != null) {
            arrayList.add("overlay=" + overlaySection);
        }
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        FooterSection footerSection = this.footer;
        if (footerSection != null) {
            arrayList.add("footer=" + footerSection);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CriticalCommsWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$FooterSection;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "text_info", "", "show_loader", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;ZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "Z", "getShow_loader", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FooterSection extends Message {

        @NotNull
        public static final ProtoAdapter<FooterSection> ADAPTER = new c5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FooterSection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CriticalCommsWidget.FooterSection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/critical_comms_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showLoader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean show_loader;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextBoxV2 text_info;

        public /* synthetic */ FooterSection(TextBoxV2 textBoxV2, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textBoxV2, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static FooterSection a(FooterSection footerSection, TextBoxV2 textBoxV2, ByteString byteString) {
            boolean z = footerSection.show_loader;
            footerSection.getClass();
            return new FooterSection(textBoxV2, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FooterSection)) {
                return false;
            }
            FooterSection footerSection = (FooterSection) obj;
            return Intrinsics.e(unknownFields(), footerSection.unknownFields()) && Intrinsics.e(this.text_info, footerSection.text_info) && this.show_loader == footerSection.show_loader;
        }

        public final boolean getShow_loader() {
            return this.show_loader;
        }

        public final TextBoxV2 getText_info() {
            return this.text_info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextBoxV2 textBoxV2 = this.text_info;
            int iHashCode2 = Boolean.hashCode(this.show_loader) + ((iHashCode + (textBoxV2 != null ? textBoxV2.hashCode() : 0)) * 37);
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
            TextBoxV2 textBoxV2 = this.text_info;
            if (textBoxV2 != null) {
                arrayList.add("text_info=" + textBoxV2);
            }
            com.appsflyer.internal.k.y("show_loader=", arrayList, this.show_loader);
            return CollectionsKt.b0(arrayList, ", ", "FooterSection{", "}", null, 56);
        }

        public FooterSection() {
            this(null, false, null, 7, null);
        }

        public FooterSection(TextBoxV2 textBoxV2, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_info = textBoxV2;
            this.show_loader = z;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CriticalCommsWidget$OverlaySection;", "Lcom/squareup/wire/Message;", "", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "j$/time/Instant", "Lcom/squareup/wire/Instant;", "end_time", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lj$/time/Instant;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage", "()Ljava/lang/String;", "Lj$/time/Instant;", "getEnd_time", "()Lj$/time/Instant;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OverlaySection extends Message {

        @NotNull
        public static final ProtoAdapter<OverlaySection> ADAPTER = new d5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OverlaySection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CriticalCommsWidget.OverlaySection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/critical_comms_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "endTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Instant end_time;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextBoxV2 text;

        public /* synthetic */ OverlaySection(String str, Instant instant, TextBoxV2 textBoxV2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : instant, (i2 & 4) != 0 ? null : textBoxV2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static OverlaySection a(OverlaySection overlaySection, Instant instant, TextBoxV2 textBoxV2, ByteString byteString) {
            String str = overlaySection.image;
            overlaySection.getClass();
            return new OverlaySection(str, instant, textBoxV2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OverlaySection)) {
                return false;
            }
            OverlaySection overlaySection = (OverlaySection) obj;
            return Intrinsics.e(unknownFields(), overlaySection.unknownFields()) && Intrinsics.e(this.image, overlaySection.image) && Intrinsics.e(this.end_time, overlaySection.end_time) && Intrinsics.e(this.text, overlaySection.text);
        }

        public final Instant getEnd_time() {
            return this.end_time;
        }

        @NotNull
        public final String getImage() {
            return this.image;
        }

        public final TextBoxV2 getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image);
            Instant instant = this.end_time;
            int iHashCode = (iB + (instant != null ? instant.hashCode() : 0)) * 37;
            TextBoxV2 textBoxV2 = this.text;
            int iHashCode2 = iHashCode + (textBoxV2 != null ? textBoxV2.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
            Instant instant = this.end_time;
            if (instant != null) {
                arrayList.add("end_time=" + instant);
            }
            TextBoxV2 textBoxV2 = this.text;
            if (textBoxV2 != null) {
                arrayList.add("text=" + textBoxV2);
            }
            return CollectionsKt.b0(arrayList, ", ", "OverlaySection{", "}", null, 56);
        }

        public OverlaySection() {
            this(null, null, null, null, 15, null);
        }

        public OverlaySection(@NotNull String str, Instant instant, TextBoxV2 textBoxV2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image = str;
            this.end_time = instant;
            this.text = textBoxV2;
        }
    }

    public CriticalCommsWidget() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public CriticalCommsWidget(TextBoxV2 textBoxV2, @NotNull String str, SuperButton superButton, SuperButton superButton2, BorderAnimationConfig borderAnimationConfig, OverlaySection overlaySection, Padding padding, FooterSection footerSection, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text_info = textBoxV2;
        this.image_id = str;
        this.primary_button = superButton;
        this.secondary_button = superButton2;
        this.border_animation = borderAnimationConfig;
        this.overlay = overlaySection;
        this.widget_padding = padding;
        this.footer = footerSection;
        this.analytics = analytics;
    }
}
