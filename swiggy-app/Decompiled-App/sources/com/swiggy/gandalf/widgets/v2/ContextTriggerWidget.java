package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.AnyMessage;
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
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002OPBó\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b-\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b1\u00100R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b8\u0010(R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b9\u0010(R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b:\u0010(R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b>\u00100R\u001a\u0010\u0016\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010.\u001a\u0004\b?\u00100R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010.\u001a\u0004\bC\u00100R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\bD\u0010(R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\bH\u0010(R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010L\u001a\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerWidget;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", EntityTileTextContainer.TITLE, "sub_title", "collapsed_title", "", "hide_after_some_time", "show_after_time", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/squareup/wire/AnyMessage;", "media", "stroke_color", "fill_color", "cross_tint_color", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "menu_visits", "searches", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "type", "image_height", "cross_background_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "cross_stroke_color", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "container_padding", "", "hide_cross_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;IILcom/swiggy/gandalf/widgets/v2/Cta;Lcom/squareup/wire/AnyMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;IILcom/swiggy/gandalf/widgets/v2/ContextTriggerType;ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;ZLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "getSub_title", "getCollapsed_title", "I", "getHide_after_some_time", "()I", "getShow_after_time", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/squareup/wire/AnyMessage;", "getMedia", "()Lcom/squareup/wire/AnyMessage;", "getStroke_color", "getFill_color", "getCross_tint_color", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getMenu_visits", "getSearches", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "getImage_height", "getCross_background_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCross_stroke_color", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getContainer_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Z", "getHide_cross_icon", "()Z", "ContextTriggerImage", "ContextTriggerLottie", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContextTriggerWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ContextTriggerWidget> ADAPTER = new h4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContextTriggerWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContextTriggerWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/context_trigger_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", jsonName = "collapsedTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextBoxV2 collapsed_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "containerPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final Padding container_padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "crossBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String cross_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "crossStrokeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String cross_stroke_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "crossTintColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String cross_tint_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fillColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String fill_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "hideAfterSomeTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int hide_after_some_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideCrossIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final boolean hide_cross_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "imageHeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final int image_height;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final AnyMessage media;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "menuVisits", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final int menu_visits;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final int searches;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "showAfterTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int show_after_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String stroke_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextBoxV2 sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextBoxV2 title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContextTriggerType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final ContextTriggerType type;

    public /* synthetic */ ContextTriggerWidget(String str, TextBoxV2 textBoxV2, TextBoxV2 textBoxV3, TextBoxV2 textBoxV4, int i2, int i3, Cta cta, AnyMessage anyMessage, String str2, String str3, String str4, ImageInfoLayoutCard.Accessibility accessibility, int i4, int i5, ContextTriggerType contextTriggerType, int i6, String str5, Layout.CornerRadius cornerRadius, String str6, Padding padding, boolean z, ByteString byteString, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? null : textBoxV2, (i7 & 4) != 0 ? null : textBoxV3, (i7 & 8) != 0 ? null : textBoxV4, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? null : cta, (i7 & 128) != 0 ? null : anyMessage, (i7 & 256) != 0 ? "" : str2, (i7 & 512) != 0 ? "" : str3, (i7 & 1024) != 0 ? "" : str4, (i7 & Barcode.FORMAT_PDF417) != 0 ? null : accessibility, (i7 & 4096) != 0 ? 0 : i4, (i7 & 8192) != 0 ? 0 : i5, (i7 & 16384) != 0 ? ContextTriggerType.CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE : contextTriggerType, (i7 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? 0 : i6, (i7 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str5, (i7 & 131072) != 0 ? null : cornerRadius, (i7 & 262144) == 0 ? str6 : "", (i7 & 524288) != 0 ? null : padding, (i7 & 1048576) != 0 ? false : z, (i7 & 2097152) != 0 ? ByteString.f88811d : byteString);
    }

    public static ContextTriggerWidget a(ContextTriggerWidget contextTriggerWidget, TextBoxV2 textBoxV2, TextBoxV2 textBoxV3, TextBoxV2 textBoxV4, Cta cta, AnyMessage anyMessage, ImageInfoLayoutCard.Accessibility accessibility, Layout.CornerRadius cornerRadius, Padding padding, ByteString byteString) {
        String str = contextTriggerWidget.id;
        int i2 = contextTriggerWidget.hide_after_some_time;
        int i3 = contextTriggerWidget.show_after_time;
        String str2 = contextTriggerWidget.stroke_color;
        String str3 = contextTriggerWidget.fill_color;
        String str4 = contextTriggerWidget.cross_tint_color;
        int i4 = contextTriggerWidget.menu_visits;
        int i5 = contextTriggerWidget.searches;
        ContextTriggerType contextTriggerType = contextTriggerWidget.type;
        int i6 = contextTriggerWidget.image_height;
        String str5 = contextTriggerWidget.cross_background_color;
        String str6 = contextTriggerWidget.cross_stroke_color;
        boolean z = contextTriggerWidget.hide_cross_icon;
        contextTriggerWidget.getClass();
        return new ContextTriggerWidget(str, textBoxV2, textBoxV3, textBoxV4, i2, i3, cta, anyMessage, str2, str3, str4, accessibility, i4, i5, contextTriggerType, i6, str5, cornerRadius, str6, padding, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContextTriggerWidget)) {
            return false;
        }
        ContextTriggerWidget contextTriggerWidget = (ContextTriggerWidget) obj;
        return Intrinsics.e(unknownFields(), contextTriggerWidget.unknownFields()) && Intrinsics.e(this.id, contextTriggerWidget.id) && Intrinsics.e(this.title, contextTriggerWidget.title) && Intrinsics.e(this.sub_title, contextTriggerWidget.sub_title) && Intrinsics.e(this.collapsed_title, contextTriggerWidget.collapsed_title) && this.hide_after_some_time == contextTriggerWidget.hide_after_some_time && this.show_after_time == contextTriggerWidget.show_after_time && Intrinsics.e(this.cta, contextTriggerWidget.cta) && Intrinsics.e(this.media, contextTriggerWidget.media) && Intrinsics.e(this.stroke_color, contextTriggerWidget.stroke_color) && Intrinsics.e(this.fill_color, contextTriggerWidget.fill_color) && Intrinsics.e(this.cross_tint_color, contextTriggerWidget.cross_tint_color) && Intrinsics.e(this.accessibility, contextTriggerWidget.accessibility) && this.menu_visits == contextTriggerWidget.menu_visits && this.searches == contextTriggerWidget.searches && Intrinsics.e(this.type, contextTriggerWidget.type) && this.image_height == contextTriggerWidget.image_height && Intrinsics.e(this.cross_background_color, contextTriggerWidget.cross_background_color) && Intrinsics.e(this.corner_radius, contextTriggerWidget.corner_radius) && Intrinsics.e(this.cross_stroke_color, contextTriggerWidget.cross_stroke_color) && Intrinsics.e(this.container_padding, contextTriggerWidget.container_padding) && this.hide_cross_icon == contextTriggerWidget.hide_cross_icon;
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final TextBoxV2 getCollapsed_title() {
        return this.collapsed_title;
    }

    public final Padding getContainer_padding() {
        return this.container_padding;
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    @NotNull
    public final String getCross_background_color() {
        return this.cross_background_color;
    }

    @NotNull
    public final String getCross_stroke_color() {
        return this.cross_stroke_color;
    }

    @NotNull
    public final String getCross_tint_color() {
        return this.cross_tint_color;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getFill_color() {
        return this.fill_color;
    }

    public final int getHide_after_some_time() {
        return this.hide_after_some_time;
    }

    public final boolean getHide_cross_icon() {
        return this.hide_cross_icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getImage_height() {
        return this.image_height;
    }

    public final AnyMessage getMedia() {
        return this.media;
    }

    public final int getMenu_visits() {
        return this.menu_visits;
    }

    public final int getSearches() {
        return this.searches;
    }

    public final int getShow_after_time() {
        return this.show_after_time;
    }

    @NotNull
    public final String getStroke_color() {
        return this.stroke_color;
    }

    public final TextBoxV2 getSub_title() {
        return this.sub_title;
    }

    public final TextBoxV2 getTitle() {
        return this.title;
    }

    @NotNull
    public final ContextTriggerType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        TextBoxV2 textBoxV2 = this.title;
        int iHashCode = (iB + (textBoxV2 != null ? textBoxV2.hashCode() : 0)) * 37;
        TextBoxV2 textBoxV3 = this.sub_title;
        int iHashCode2 = (iHashCode + (textBoxV3 != null ? textBoxV3.hashCode() : 0)) * 37;
        TextBoxV2 textBoxV4 = this.collapsed_title;
        int iB2 = androidx.camera.camera2.internal.l.b(this.show_after_time, androidx.camera.camera2.internal.l.b(this.hide_after_some_time, (iHashCode2 + (textBoxV4 != null ? textBoxV4.hashCode() : 0)) * 37, 37), 37);
        Cta cta = this.cta;
        int iHashCode3 = (iB2 + (cta != null ? cta.hashCode() : 0)) * 37;
        AnyMessage anyMessage = this.media;
        int iB3 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode3 + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37, 37, this.stroke_color), 37, this.fill_color), 37, this.cross_tint_color);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iB4 = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.image_height, (this.type.hashCode() + androidx.camera.camera2.internal.l.b(this.searches, androidx.camera.camera2.internal.l.b(this.menu_visits, (iB3 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37), 37)) * 37, 37), 37, this.cross_background_color);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iB5 = defpackage.w.b((iB4 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.cross_stroke_color);
        Padding padding = this.container_padding;
        int iHashCode4 = Boolean.hashCode(this.hide_cross_icon) + ((iB5 + (padding != null ? padding.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        TextBoxV2 textBoxV2 = this.title;
        if (textBoxV2 != null) {
            arrayList.add("title=" + textBoxV2);
        }
        TextBoxV2 textBoxV3 = this.sub_title;
        if (textBoxV3 != null) {
            arrayList.add("sub_title=" + textBoxV3);
        }
        TextBoxV2 textBoxV4 = this.collapsed_title;
        if (textBoxV4 != null) {
            arrayList.add("collapsed_title=" + textBoxV4);
        }
        com.appsflyer.internal.k.q(this.hide_after_some_time, "hide_after_some_time=", arrayList);
        com.appsflyer.internal.k.q(this.show_after_time, "show_after_time=", arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        AnyMessage anyMessage = this.media;
        if (anyMessage != null) {
            arrayList.add("media=" + anyMessage);
        }
        com.google.android.gms.internal.ads.a.v("stroke_color=", Internal.sanitize(this.stroke_color), arrayList);
        com.google.android.gms.internal.ads.a.v("fill_color=", Internal.sanitize(this.fill_color), arrayList);
        com.google.android.gms.internal.ads.a.v("cross_tint_color=", Internal.sanitize(this.cross_tint_color), arrayList);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        com.appsflyer.internal.k.q(this.menu_visits, "menu_visits=", arrayList);
        com.appsflyer.internal.k.q(this.searches, "searches=", arrayList);
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.q(this.image_height, "image_height=", arrayList);
        com.google.android.gms.internal.ads.a.v("cross_background_color=", Internal.sanitize(this.cross_background_color), arrayList);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        com.google.android.gms.internal.ads.a.v("cross_stroke_color=", Internal.sanitize(this.cross_stroke_color), arrayList);
        Padding padding = this.container_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("container_padding=", padding, arrayList);
        }
        com.appsflyer.internal.k.y("hide_cross_icon=", arrayList, this.hide_cross_icon);
        return CollectionsKt.b0(arrayList, ", ", "ContextTriggerWidget{", "}", null, 56);
    }

    public ContextTriggerWidget() {
        this(null, null, null, null, 0, 0, null, null, null, null, null, null, 0, 0, null, 0, null, null, null, null, false, null, 4194303, null);
    }

    public ContextTriggerWidget(@NotNull String str, TextBoxV2 textBoxV2, TextBoxV2 textBoxV3, TextBoxV2 textBoxV4, int i2, int i3, Cta cta, AnyMessage anyMessage, @NotNull String str2, @NotNull String str3, @NotNull String str4, ImageInfoLayoutCard.Accessibility accessibility, int i4, int i5, @NotNull ContextTriggerType contextTriggerType, int i6, @NotNull String str5, Layout.CornerRadius cornerRadius, @NotNull String str6, Padding padding, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = textBoxV2;
        this.sub_title = textBoxV3;
        this.collapsed_title = textBoxV4;
        this.hide_after_some_time = i2;
        this.show_after_time = i3;
        this.cta = cta;
        this.media = anyMessage;
        this.stroke_color = str2;
        this.fill_color = str3;
        this.cross_tint_color = str4;
        this.accessibility = accessibility;
        this.menu_visits = i4;
        this.searches = i5;
        this.type = contextTriggerType;
        this.image_height = i6;
        this.cross_background_color = str5;
        this.corner_radius = cornerRadius;
        this.cross_stroke_color = str6;
        this.container_padding = padding;
        this.hide_cross_icon = z;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerWidget$ContextTriggerImage;", "Lcom/squareup/wire/Message;", "", "", "image_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_url", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ContextTriggerImage extends Message {

        @NotNull
        public static final ProtoAdapter<ContextTriggerImage> ADAPTER = new i4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContextTriggerImage.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContextTriggerWidget.ContextTriggerImage", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/context_trigger_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_url;

        public /* synthetic */ ContextTriggerImage(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static ContextTriggerImage a(ContextTriggerImage contextTriggerImage, ByteString byteString) {
            String str = contextTriggerImage.image_url;
            contextTriggerImage.getClass();
            return new ContextTriggerImage(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ContextTriggerImage)) {
                return false;
            }
            ContextTriggerImage contextTriggerImage = (ContextTriggerImage) obj;
            return Intrinsics.e(unknownFields(), contextTriggerImage.unknownFields()) && Intrinsics.e(this.image_url, contextTriggerImage.image_url);
        }

        @NotNull
        public final String getImage_url() {
            return this.image_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.image_url.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ContextTriggerImage{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ContextTriggerImage() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ContextTriggerImage(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_url = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerWidget$ContextTriggerLottie;", "Lcom/squareup/wire/Message;", "", "", "lottie_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLottie_url", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ContextTriggerLottie extends Message {

        @NotNull
        public static final ProtoAdapter<ContextTriggerLottie> ADAPTER = new j4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContextTriggerLottie.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContextTriggerWidget.ContextTriggerLottie", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/context_trigger_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String lottie_url;

        public /* synthetic */ ContextTriggerLottie(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static ContextTriggerLottie a(ContextTriggerLottie contextTriggerLottie, ByteString byteString) {
            String str = contextTriggerLottie.lottie_url;
            contextTriggerLottie.getClass();
            return new ContextTriggerLottie(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ContextTriggerLottie)) {
                return false;
            }
            ContextTriggerLottie contextTriggerLottie = (ContextTriggerLottie) obj;
            return Intrinsics.e(unknownFields(), contextTriggerLottie.unknownFields()) && Intrinsics.e(this.lottie_url, contextTriggerLottie.lottie_url);
        }

        @NotNull
        public final String getLottie_url() {
            return this.lottie_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.lottie_url.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ContextTriggerLottie{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ContextTriggerLottie() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ContextTriggerLottie(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.lottie_url = str;
        }
    }
}
