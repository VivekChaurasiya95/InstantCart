package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002WXB±\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u001d\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u001d\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u001d\u0012\b\b\u0002\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010-R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u00107R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b8\u00101R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b9\u0010-R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b:\u00101R\u001a\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b;\u00101R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b?\u0010>R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b@\u0010-R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\bA\u0010-R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0017\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\bE\u00101R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010+\u001a\u0004\bI\u0010-R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\bJ\u0010-R\u001a\u0010\u001c\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u00102\u001a\u0004\bK\u00104R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\bO\u0010-R\u001a\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\bP\u0010-R\u001a\u0010!\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010L\u001a\u0004\bQ\u0010NR\u001a\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\bR\u0010-R\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010+\u001a\u0004\bS\u0010-R\u001a\u0010$\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010L\u001a\u0004\bT\u0010NR\u001a\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\bU\u0010-R\u001a\u0010&\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010L\u001a\u0004\bV\u0010N¨\u0006Y"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "", "font_size", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "font_name", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "alignment", "line_spacing", "border_color", "border_radius", "border_width", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "margin", "padding", "container_background_color", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "max_lines", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "highlight_pre_string", "highlight_post_string", "highlighted_font_name", "", "show_divider", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "icon_url", "highlighted_text_underlined", "highlighted_color", "icon_size", "show_leading_divider", "leading_divider_color", "show_separator", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/Label$FontName;Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;ILjava/lang/String;IILcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Padding;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;ILcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Label$FontName;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "I", "getFont_size", "()I", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "getLine_spacing", "getBorder_color", "getBorder_radius", "getBorder_width", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "getContainer_background_color", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getMax_lines", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getHighlight_pre_string", "getHighlight_post_string", "getHighlighted_font_name", "Z", "getShow_divider", "()Z", "getWidget_id", "getIcon_url", "getHighlighted_text_underlined", "getHighlighted_color", "getIcon_size", "getShow_leading_divider", "getLeading_divider_color", "getShow_separator", "FontName", "Alignment", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Label extends Message {

    @NotNull
    public static final ProtoAdapter<Label> ADAPTER = new lc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Label.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Label", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/label.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final Alignment alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "borderRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int border_radius;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "borderWidth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final int border_width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "containerBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String container_background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final FontName font_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "fontSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int font_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightedColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String highlighted_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$FontName#ADAPTER", jsonName = "highlightedFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final FontName highlighted_font_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "highlightedTextUnderlined", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final boolean highlighted_text_underlined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final String icon_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leadingDividerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final String leading_divider_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "lineSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int line_spacing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Padding margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxLines", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final int max_lines;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Padding padding;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final boolean show_divider;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showLeadingDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    private final boolean show_leading_divider;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final boolean show_separator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String widget_id;

    public /* synthetic */ Label(String str, String str2, int i2, FontName fontName, Alignment alignment, int i3, String str3, int i4, int i5, Padding padding, Padding padding2, String str4, String str5, Cta cta, int i6, Analytics analytics, String str6, String str7, FontName fontName2, boolean z, String str8, String str9, boolean z2, String str10, String str11, boolean z3, String str12, boolean z4, ByteString byteString, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i7 & 16) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? "" : str3, (i7 & 128) != 0 ? 0 : i4, (i7 & 256) != 0 ? 0 : i5, (i7 & 512) != 0 ? null : padding, (i7 & 1024) != 0 ? null : padding2, (i7 & Barcode.FORMAT_PDF417) != 0 ? "" : str4, (i7 & 4096) != 0 ? "" : str5, (i7 & 8192) != 0 ? null : cta, (i7 & 16384) != 0 ? 0 : i6, (i7 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : analytics, (i7 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str6, (i7 & 131072) != 0 ? "" : str7, (i7 & 262144) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i7 & 524288) != 0 ? false : z, (i7 & 1048576) != 0 ? "" : str8, (i7 & 2097152) != 0 ? "" : str9, (i7 & 4194304) != 0 ? false : z2, (i7 & 8388608) != 0 ? "" : str10, (i7 & 16777216) != 0 ? "" : str11, (i7 & 33554432) != 0 ? false : z3, (i7 & 67108864) == 0 ? str12 : "", (i7 & 134217728) != 0 ? false : z4, (i7 & 268435456) != 0 ? ByteString.f88811d : byteString);
    }

    public static Label a(Label label, Padding padding, Padding padding2, Cta cta, Analytics analytics, ByteString byteString) {
        String str = label.text;
        String str2 = label.text_color;
        int i2 = label.font_size;
        FontName fontName = label.font_name;
        Alignment alignment = label.alignment;
        int i3 = label.line_spacing;
        String str3 = label.border_color;
        int i4 = label.border_radius;
        int i5 = label.border_width;
        String str4 = label.container_background_color;
        String str5 = label.background_color;
        int i6 = label.max_lines;
        String str6 = label.highlight_pre_string;
        String str7 = label.highlight_post_string;
        FontName fontName2 = label.highlighted_font_name;
        boolean z = label.show_divider;
        String str8 = label.widget_id;
        String str9 = label.icon_url;
        boolean z2 = label.highlighted_text_underlined;
        String str10 = label.highlighted_color;
        String str11 = label.icon_size;
        boolean z3 = label.show_leading_divider;
        String str12 = label.leading_divider_color;
        boolean z4 = label.show_separator;
        label.getClass();
        return new Label(str, str2, i2, fontName, alignment, i3, str3, i4, i5, padding, padding2, str4, str5, cta, i6, analytics, str6, str7, fontName2, z, str8, str9, z2, str10, str11, z3, str12, z4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Label)) {
            return false;
        }
        Label label = (Label) obj;
        return Intrinsics.e(unknownFields(), label.unknownFields()) && Intrinsics.e(this.text, label.text) && Intrinsics.e(this.text_color, label.text_color) && this.font_size == label.font_size && Intrinsics.e(this.font_name, label.font_name) && Intrinsics.e(this.alignment, label.alignment) && this.line_spacing == label.line_spacing && Intrinsics.e(this.border_color, label.border_color) && this.border_radius == label.border_radius && this.border_width == label.border_width && Intrinsics.e(this.margin, label.margin) && Intrinsics.e(this.padding, label.padding) && Intrinsics.e(this.container_background_color, label.container_background_color) && Intrinsics.e(this.background_color, label.background_color) && Intrinsics.e(this.cta, label.cta) && this.max_lines == label.max_lines && Intrinsics.e(this.analytics, label.analytics) && Intrinsics.e(this.highlight_pre_string, label.highlight_pre_string) && Intrinsics.e(this.highlight_post_string, label.highlight_post_string) && Intrinsics.e(this.highlighted_font_name, label.highlighted_font_name) && this.show_divider == label.show_divider && Intrinsics.e(this.widget_id, label.widget_id) && Intrinsics.e(this.icon_url, label.icon_url) && this.highlighted_text_underlined == label.highlighted_text_underlined && Intrinsics.e(this.highlighted_color, label.highlighted_color) && Intrinsics.e(this.icon_size, label.icon_size) && this.show_leading_divider == label.show_leading_divider && Intrinsics.e(this.leading_divider_color, label.leading_divider_color) && this.show_separator == label.show_separator;
    }

    @NotNull
    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getBorder_color() {
        return this.border_color;
    }

    public final int getBorder_radius() {
        return this.border_radius;
    }

    public final int getBorder_width() {
        return this.border_width;
    }

    @NotNull
    public final String getContainer_background_color() {
        return this.container_background_color;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final FontName getFont_name() {
        return this.font_name;
    }

    public final int getFont_size() {
        return this.font_size;
    }

    @NotNull
    public final String getHighlight_post_string() {
        return this.highlight_post_string;
    }

    @NotNull
    public final String getHighlight_pre_string() {
        return this.highlight_pre_string;
    }

    @NotNull
    public final String getHighlighted_color() {
        return this.highlighted_color;
    }

    @NotNull
    public final FontName getHighlighted_font_name() {
        return this.highlighted_font_name;
    }

    public final boolean getHighlighted_text_underlined() {
        return this.highlighted_text_underlined;
    }

    @NotNull
    public final String getIcon_size() {
        return this.icon_size;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    @NotNull
    public final String getLeading_divider_color() {
        return this.leading_divider_color;
    }

    public final int getLine_spacing() {
        return this.line_spacing;
    }

    public final Padding getMargin() {
        return this.margin;
    }

    public final int getMax_lines() {
        return this.max_lines;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final boolean getShow_divider() {
        return this.show_divider;
    }

    public final boolean getShow_leading_divider() {
        return this.show_leading_divider;
    }

    public final boolean getShow_separator() {
        return this.show_separator;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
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
        int iB = androidx.camera.camera2.internal.l.b(this.border_width, androidx.camera.camera2.internal.l.b(this.border_radius, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.line_spacing, (this.alignment.hashCode() + ((this.font_name.hashCode() + androidx.camera.camera2.internal.l.b(this.font_size, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37)) * 37)) * 37, 37), 37, this.border_color), 37), 37);
        Padding padding = this.margin;
        int iHashCode = (iB + (padding != null ? padding.hashCode() : 0)) * 37;
        Padding padding2 = this.padding;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode + (padding2 != null ? padding2.hashCode() : 0)) * 37, 37, this.container_background_color), 37, this.background_color);
        Cta cta = this.cta;
        int iB3 = androidx.camera.camera2.internal.l.b(this.max_lines, (iB2 + (cta != null ? cta.hashCode() : 0)) * 37, 37);
        Analytics analytics = this.analytics;
        int iHashCode2 = Boolean.hashCode(this.show_separator) + defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.c((this.highlighted_font_name.hashCode() + defpackage.w.b(defpackage.w.b((iB3 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.highlight_pre_string), 37, this.highlight_post_string)) * 37, 37, this.show_divider), 37, this.widget_id), 37, this.icon_url), 37, this.highlighted_text_underlined), 37, this.highlighted_color), 37, this.icon_size), 37, this.show_leading_divider), 37, this.leading_divider_color);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.appsflyer.internal.k.q(this.font_size, "font_size=", arrayList);
        arrayList.add("font_name=" + this.font_name);
        arrayList.add("alignment=" + this.alignment);
        com.appsflyer.internal.k.q(this.line_spacing, "line_spacing=", arrayList);
        com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
        com.appsflyer.internal.k.q(this.border_radius, "border_radius=", arrayList);
        com.appsflyer.internal.k.q(this.border_width, "border_width=", arrayList);
        Padding padding = this.margin;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("margin=", padding, arrayList);
        }
        Padding padding2 = this.padding;
        if (padding2 != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("container_background_color=", Internal.sanitize(this.container_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.appsflyer.internal.k.q(this.max_lines, "max_lines=", arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("highlight_pre_string=", Internal.sanitize(this.highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_post_string=", Internal.sanitize(this.highlight_post_string), arrayList);
        arrayList.add("highlighted_font_name=" + this.highlighted_font_name);
        com.appsflyer.internal.k.y("show_divider=", arrayList, this.show_divider);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        com.appsflyer.internal.k.y("highlighted_text_underlined=", arrayList, this.highlighted_text_underlined);
        com.google.android.gms.internal.ads.a.v("highlighted_color=", Internal.sanitize(this.highlighted_color), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_size=", Internal.sanitize(this.icon_size), arrayList);
        com.appsflyer.internal.k.y("show_leading_divider=", arrayList, this.show_leading_divider);
        com.google.android.gms.internal.ads.a.v("leading_divider_color=", Internal.sanitize(this.leading_divider_color), arrayList);
        com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
        return CollectionsKt.b0(arrayList, ", ", "Label{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ALIGNMENT_INVALID", "ALIGNMENT_LEFT", "ALIGNMENT_RIGHT", "ALIGNMENT_CENTER", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Alignment implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Alignment> ADAPTER = new kc(kotlin.jvm.internal.q.a(Alignment.class), Syntax.PROTO_3, ALIGNMENT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26753a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ALIGNMENT_CENTER extends Alignment {

            @NotNull
            public static final ALIGNMENT_CENTER INSTANCE = new ALIGNMENT_CENTER();

            private ALIGNMENT_CENTER() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ALIGNMENT_CENTER);
            }

            public final int hashCode() {
                return -508486503;
            }

            public final String toString() {
                return "ALIGNMENT_CENTER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ALIGNMENT_INVALID extends Alignment {

            @NotNull
            public static final ALIGNMENT_INVALID INSTANCE = new ALIGNMENT_INVALID();

            private ALIGNMENT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ALIGNMENT_INVALID);
            }

            public final int hashCode() {
                return -1583633901;
            }

            public final String toString() {
                return "ALIGNMENT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ALIGNMENT_LEFT extends Alignment {

            @NotNull
            public static final ALIGNMENT_LEFT INSTANCE = new ALIGNMENT_LEFT();

            private ALIGNMENT_LEFT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ALIGNMENT_LEFT);
            }

            public final int hashCode() {
                return 209794379;
            }

            public final String toString() {
                return "ALIGNMENT_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$ALIGNMENT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ALIGNMENT_RIGHT extends Alignment {

            @NotNull
            public static final ALIGNMENT_RIGHT INSTANCE = new ALIGNMENT_RIGHT();

            private ALIGNMENT_RIGHT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ALIGNMENT_RIGHT);
            }

            public final int hashCode() {
                return -2080647880;
            }

            public final String toString() {
                return "ALIGNMENT_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Alignment a(int i2) {
                if (i2 == 0) {
                    return ALIGNMENT_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return ALIGNMENT_LEFT.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : ALIGNMENT_CENTER.INSTANCE;
                }
                return ALIGNMENT_RIGHT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$Alignment$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Alignment {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.Label.Alignment, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26806a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Alignment(int i2) {
            this.f26753a = i2;
        }

        @NotNull
        public static final Alignment fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26806a() {
            return this.f26753a;
        }

        public /* synthetic */ Alignment(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001::\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u00019@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwx¨\u0006y"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FONT_NAME_INVALID", "FONT_NAME_BLACK", "FONT_NAME_BOLD", "FONT_NAME_CONDENSED_BOLD", "FONT_NAME_CONDENSED_REGULAR", "FONT_NAME_EXTRA_BOLD", "FONT_NAME_LIGHT", "FONT_NAME_MEDIUM", "FONT_NAME_REGULAR", "FONT_NAME_SEMI_BOLD", "FONT_NAME_HEADER_H5", "FONT_NAME_BUTTON_BT2", "FONT_NAME_HEADER_H1", "FONT_NAME_HEADER_H2", "FONT_NAME_HEADER_H3", "FONT_NAME_HEADER_H3_REG", "FONT_NAME_HEADER_H3_MED", "FONT_NAME_HEADER_H4", "FONT_NAME_SUB_HEADER_S1_REG", "FONT_NAME_SUB_HEADER_S1_BOLD", "FONT_NAME_BODY_B1_REG", "FONT_NAME_BODY_B1_MED", "FONT_NAME_BODY_B1_BOLD", "FONT_NAME_BODY_B2_REG", "FONT_NAME_BODY_B2_MED", "FONT_NAME_BODY_B2_BOLD", "FONT_NAME_BODY_B3_REG", "FONT_NAME_BODY_B3_MED", "FONT_NAME_ALL_CAPS_AC1", "FONT_NAME_BUTTON_TEXT_ACB_T1", "FONT_NAME_BUTTON_TEXT_BT3", "FONT_NAME_BUTTON_TEXT_BT4", "FONT_NAME_BUTTON_TEXT_BT5", "FONT_NAME_TAG_TEXT", "FONT_NAME_DISCOUNT_HEADER_H1", "FONT_NAME_DISCOUNT_SUB_HEADER_S1", "FONT_NAME_DISCOUNT_HEADER_H2", "FONT_NAME_DISCOUNT_HEADER_H3", "FONT_NAME_DISCOUNT_HEADER_H4", "FONT_NAME_DISCOUNT_SUB_HEADER_S2", "FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE", "FONT_NAME_DISCOUNT_INACTIVE", "FONT_NAME_DISCOUNT_BODY_B1", "FONT_NAME_DISCOUNT_MAIN", "FONT_NAME_DISCOUNT_SUBTEXT", "FONT_NAME_DISCOUNT_ONE_TITLE_LARGE", "FONT_NAME_DISCOUNT_ONE_TITLE_SMALL", "FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL", "FONT_NAME_CAPTION_TEXT", "FONT_NAME_BODY_B3_BOLD", "FONT_NAME_V2_BODY2_NEUTRAL_REGULAR", "FONT_NAME_V2_BODY2_NEUTRAL_BOLD", "FONT_NAME_V2_BODY3_NEUTRAL_BOLD", "FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM", "FONT_NAME_V2_BODY3_NEUTRAL_REGULAR", "FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_ALL_CAPS_AC1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B1_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B1_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B2_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B2_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B2_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B3_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B3_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B3_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_BT2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_ACB_T1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_BT3;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_BT4;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_BT5;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_CAPTION_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_CONDENSED_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_BODY_B1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_MAIN;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_SUBTEXT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_EXTRA_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H3_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H3_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H5;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_SEMI_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_SUB_HEADER_S1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_SUB_HEADER_S1_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_TAG_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY2_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY3_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY3_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FontName implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FontName> ADAPTER = new mc(kotlin.jvm.internal.q.a(FontName.class), Syntax.PROTO_3, FONT_NAME_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26754a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static FontName a(int i2) {
                switch (i2) {
                    case 0:
                        return FONT_NAME_INVALID.INSTANCE;
                    case 1:
                        return FONT_NAME_BLACK.INSTANCE;
                    case 2:
                        return FONT_NAME_BOLD.INSTANCE;
                    case 3:
                        return FONT_NAME_CONDENSED_BOLD.INSTANCE;
                    case 4:
                        return FONT_NAME_CONDENSED_REGULAR.INSTANCE;
                    case 5:
                        return FONT_NAME_EXTRA_BOLD.INSTANCE;
                    case 6:
                        return FONT_NAME_LIGHT.INSTANCE;
                    case 7:
                        return FONT_NAME_MEDIUM.INSTANCE;
                    case 8:
                        return FONT_NAME_REGULAR.INSTANCE;
                    case 9:
                        return FONT_NAME_SEMI_BOLD.INSTANCE;
                    case 10:
                        return FONT_NAME_HEADER_H5.INSTANCE;
                    case 11:
                        return FONT_NAME_BUTTON_BT2.INSTANCE;
                    case 12:
                        return FONT_NAME_HEADER_H1.INSTANCE;
                    case 13:
                        return FONT_NAME_HEADER_H2.INSTANCE;
                    case 14:
                        return FONT_NAME_HEADER_H3.INSTANCE;
                    case 15:
                        return FONT_NAME_HEADER_H3_REG.INSTANCE;
                    case 16:
                        return FONT_NAME_HEADER_H3_MED.INSTANCE;
                    case 17:
                        return FONT_NAME_HEADER_H4.INSTANCE;
                    case 18:
                        return FONT_NAME_SUB_HEADER_S1_REG.INSTANCE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return FONT_NAME_SUB_HEADER_S1_BOLD.INSTANCE;
                    case 20:
                        return FONT_NAME_BODY_B1_REG.INSTANCE;
                    case 21:
                        return FONT_NAME_BODY_B1_MED.INSTANCE;
                    case 22:
                        return FONT_NAME_BODY_B1_BOLD.INSTANCE;
                    case 23:
                        return FONT_NAME_BODY_B2_REG.INSTANCE;
                    case 24:
                        return FONT_NAME_BODY_B2_MED.INSTANCE;
                    case 25:
                        return FONT_NAME_BODY_B2_BOLD.INSTANCE;
                    case 26:
                        return FONT_NAME_BODY_B3_REG.INSTANCE;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        return FONT_NAME_BODY_B3_MED.INSTANCE;
                    case 28:
                        return FONT_NAME_ALL_CAPS_AC1.INSTANCE;
                    case 29:
                        return FONT_NAME_BUTTON_TEXT_ACB_T1.INSTANCE;
                    case 30:
                        return FONT_NAME_BUTTON_TEXT_BT3.INSTANCE;
                    case 31:
                        return FONT_NAME_BUTTON_TEXT_BT4.INSTANCE;
                    case 32:
                        return FONT_NAME_BUTTON_TEXT_BT5.INSTANCE;
                    case 33:
                        return FONT_NAME_TAG_TEXT.INSTANCE;
                    case 34:
                        return FONT_NAME_DISCOUNT_HEADER_H1.INSTANCE;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        return FONT_NAME_DISCOUNT_SUB_HEADER_S1.INSTANCE;
                    case 36:
                        return FONT_NAME_DISCOUNT_HEADER_H2.INSTANCE;
                    case 37:
                        return FONT_NAME_DISCOUNT_HEADER_H3.INSTANCE;
                    case 38:
                        return FONT_NAME_DISCOUNT_HEADER_H4.INSTANCE;
                    case 39:
                        return FONT_NAME_DISCOUNT_SUB_HEADER_S2.INSTANCE;
                    case 40:
                        return FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE.INSTANCE;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        return FONT_NAME_DISCOUNT_INACTIVE.INSTANCE;
                    case 42:
                        return FONT_NAME_DISCOUNT_BODY_B1.INSTANCE;
                    case 43:
                        return FONT_NAME_DISCOUNT_MAIN.INSTANCE;
                    case 44:
                        return FONT_NAME_DISCOUNT_SUBTEXT.INSTANCE;
                    case 45:
                        return FONT_NAME_DISCOUNT_ONE_TITLE_LARGE.INSTANCE;
                    case 46:
                        return FONT_NAME_DISCOUNT_ONE_TITLE_SMALL.INSTANCE;
                    case 47:
                        return FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL.INSTANCE;
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                        return FONT_NAME_CAPTION_TEXT.INSTANCE;
                    case 49:
                        return FONT_NAME_BODY_B3_BOLD.INSTANCE;
                    case 50:
                        return FONT_NAME_V2_BODY2_NEUTRAL_REGULAR.INSTANCE;
                    case 51:
                        return FONT_NAME_V2_BODY2_NEUTRAL_BOLD.INSTANCE;
                    case 52:
                        return FONT_NAME_V2_BODY3_NEUTRAL_BOLD.INSTANCE;
                    case 53:
                        return FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM.INSTANCE;
                    case 54:
                        return FONT_NAME_V2_BODY3_NEUTRAL_REGULAR.INSTANCE;
                    case 55:
                        return FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_ALL_CAPS_AC1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_ALL_CAPS_AC1 extends FontName {

            @NotNull
            public static final FONT_NAME_ALL_CAPS_AC1 INSTANCE = new FONT_NAME_ALL_CAPS_AC1();

            private FONT_NAME_ALL_CAPS_AC1() {
                super(28, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_ALL_CAPS_AC1);
            }

            public final int hashCode() {
                return -1885813334;
            }

            public final String toString() {
                return "FONT_NAME_ALL_CAPS_AC1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BLACK extends FontName {

            @NotNull
            public static final FONT_NAME_BLACK INSTANCE = new FONT_NAME_BLACK();

            private FONT_NAME_BLACK() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BLACK);
            }

            public final int hashCode() {
                return -1833977468;
            }

            public final String toString() {
                return "FONT_NAME_BLACK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B1_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B1_BOLD INSTANCE = new FONT_NAME_BODY_B1_BOLD();

            private FONT_NAME_BODY_B1_BOLD() {
                super(22, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B1_BOLD);
            }

            public final int hashCode() {
                return -1756403277;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B1_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B1_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B1_MED extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B1_MED INSTANCE = new FONT_NAME_BODY_B1_MED();

            private FONT_NAME_BODY_B1_MED() {
                super(21, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B1_MED);
            }

            public final int hashCode() {
                return 1467372734;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B1_MED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B1_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B1_REG extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B1_REG INSTANCE = new FONT_NAME_BODY_B1_REG();

            private FONT_NAME_BODY_B1_REG() {
                super(20, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B1_REG);
            }

            public final int hashCode() {
                return 1467377542;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B1_REG";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B2_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B2_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B2_BOLD INSTANCE = new FONT_NAME_BODY_B2_BOLD();

            private FONT_NAME_BODY_B2_BOLD() {
                super(25, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B2_BOLD);
            }

            public final int hashCode() {
                return -1727774126;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B2_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B2_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B2_MED extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B2_MED INSTANCE = new FONT_NAME_BODY_B2_MED();

            private FONT_NAME_BODY_B2_MED() {
                super(24, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B2_MED);
            }

            public final int hashCode() {
                return 1468296255;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B2_MED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B2_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B2_REG extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B2_REG INSTANCE = new FONT_NAME_BODY_B2_REG();

            private FONT_NAME_BODY_B2_REG() {
                super(23, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B2_REG);
            }

            public final int hashCode() {
                return 1468301063;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B2_REG";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B3_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B3_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B3_BOLD INSTANCE = new FONT_NAME_BODY_B3_BOLD();

            private FONT_NAME_BODY_B3_BOLD() {
                super(49, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B3_BOLD);
            }

            public final int hashCode() {
                return -1699144975;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B3_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B3_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B3_MED extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B3_MED INSTANCE = new FONT_NAME_BODY_B3_MED();

            private FONT_NAME_BODY_B3_MED() {
                super(27, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B3_MED);
            }

            public final int hashCode() {
                return 1469219776;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B3_MED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BODY_B3_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BODY_B3_REG extends FontName {

            @NotNull
            public static final FONT_NAME_BODY_B3_REG INSTANCE = new FONT_NAME_BODY_B3_REG();

            private FONT_NAME_BODY_B3_REG() {
                super(26, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BODY_B3_REG);
            }

            public final int hashCode() {
                return 1469224584;
            }

            public final String toString() {
                return "FONT_NAME_BODY_B3_REG";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_BOLD INSTANCE = new FONT_NAME_BOLD();

            private FONT_NAME_BOLD() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BOLD);
            }

            public final int hashCode() {
                return 910673984;
            }

            public final String toString() {
                return "FONT_NAME_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_BT2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BUTTON_BT2 extends FontName {

            @NotNull
            public static final FONT_NAME_BUTTON_BT2 INSTANCE = new FONT_NAME_BUTTON_BT2();

            private FONT_NAME_BUTTON_BT2() {
                super(11, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BUTTON_BT2);
            }

            public final int hashCode() {
                return -819035890;
            }

            public final String toString() {
                return "FONT_NAME_BUTTON_BT2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_ACB_T1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BUTTON_TEXT_ACB_T1 extends FontName {

            @NotNull
            public static final FONT_NAME_BUTTON_TEXT_ACB_T1 INSTANCE = new FONT_NAME_BUTTON_TEXT_ACB_T1();

            private FONT_NAME_BUTTON_TEXT_ACB_T1() {
                super(29, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_ACB_T1);
            }

            public final int hashCode() {
                return -1395111204;
            }

            public final String toString() {
                return "FONT_NAME_BUTTON_TEXT_ACB_T1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_BT3;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT3 extends FontName {

            @NotNull
            public static final FONT_NAME_BUTTON_TEXT_BT3 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT3();

            private FONT_NAME_BUTTON_TEXT_BT3() {
                super(30, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT3);
            }

            public final int hashCode() {
                return 815379937;
            }

            public final String toString() {
                return "FONT_NAME_BUTTON_TEXT_BT3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_BT4;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT4 extends FontName {

            @NotNull
            public static final FONT_NAME_BUTTON_TEXT_BT4 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT4();

            private FONT_NAME_BUTTON_TEXT_BT4() {
                super(31, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT4);
            }

            public final int hashCode() {
                return 815379938;
            }

            public final String toString() {
                return "FONT_NAME_BUTTON_TEXT_BT4";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_BUTTON_TEXT_BT5;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT5 extends FontName {

            @NotNull
            public static final FONT_NAME_BUTTON_TEXT_BT5 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT5();

            private FONT_NAME_BUTTON_TEXT_BT5() {
                super(32, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT5);
            }

            public final int hashCode() {
                return 815379939;
            }

            public final String toString() {
                return "FONT_NAME_BUTTON_TEXT_BT5";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_CAPTION_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_CAPTION_TEXT extends FontName {

            @NotNull
            public static final FONT_NAME_CAPTION_TEXT INSTANCE = new FONT_NAME_CAPTION_TEXT();

            private FONT_NAME_CAPTION_TEXT() {
                super(48, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_CAPTION_TEXT);
            }

            public final int hashCode() {
                return -59365695;
            }

            public final String toString() {
                return "FONT_NAME_CAPTION_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_CONDENSED_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_CONDENSED_BOLD INSTANCE = new FONT_NAME_CONDENSED_BOLD();

            private FONT_NAME_CONDENSED_BOLD() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_CONDENSED_BOLD);
            }

            public final int hashCode() {
                return -1917593928;
            }

            public final String toString() {
                return "FONT_NAME_CONDENSED_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_CONDENSED_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_CONDENSED_REGULAR extends FontName {

            @NotNull
            public static final FONT_NAME_CONDENSED_REGULAR INSTANCE = new FONT_NAME_CONDENSED_REGULAR();

            private FONT_NAME_CONDENSED_REGULAR() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_CONDENSED_REGULAR);
            }

            public final int hashCode() {
                return 1344124521;
            }

            public final String toString() {
                return "FONT_NAME_CONDENSED_REGULAR";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_BODY_B1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_BODY_B1 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_BODY_B1 INSTANCE = new FONT_NAME_DISCOUNT_BODY_B1();

            private FONT_NAME_DISCOUNT_BODY_B1() {
                super(42, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_BODY_B1);
            }

            public final int hashCode() {
                return -2023600087;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_BODY_B1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H1 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_HEADER_H1 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H1();

            private FONT_NAME_DISCOUNT_HEADER_H1() {
                super(34, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H1);
            }

            public final int hashCode() {
                return -554769192;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_HEADER_H1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H2 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_HEADER_H2 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H2();

            private FONT_NAME_DISCOUNT_HEADER_H2() {
                super(36, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H2);
            }

            public final int hashCode() {
                return -554769191;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_HEADER_H2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H3 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_HEADER_H3 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H3();

            private FONT_NAME_DISCOUNT_HEADER_H3() {
                super(37, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H3);
            }

            public final int hashCode() {
                return -554769190;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_HEADER_H3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H4 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_HEADER_H4 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H4();

            private FONT_NAME_DISCOUNT_HEADER_H4() {
                super(38, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H4);
            }

            public final int hashCode() {
                return -554769189;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_HEADER_H4";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_INACTIVE extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_INACTIVE INSTANCE = new FONT_NAME_DISCOUNT_INACTIVE();

            private FONT_NAME_DISCOUNT_INACTIVE() {
                super(41, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_INACTIVE);
            }

            public final int hashCode() {
                return 13648846;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_INACTIVE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_MAIN;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_MAIN extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_MAIN INSTANCE = new FONT_NAME_DISCOUNT_MAIN();

            private FONT_NAME_DISCOUNT_MAIN() {
                super(43, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_MAIN);
            }

            public final int hashCode() {
                return 451354268;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_MAIN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE INSTANCE = new FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE();

            private FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE() {
                super(40, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE);
            }

            public final int hashCode() {
                return 2124308845;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL INSTANCE = new FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL();

            private FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL() {
                super(47, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL);
            }

            public final int hashCode() {
                return 2131114809;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_ONE_TITLE_LARGE extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_ONE_TITLE_LARGE INSTANCE = new FONT_NAME_DISCOUNT_ONE_TITLE_LARGE();

            private FONT_NAME_DISCOUNT_ONE_TITLE_LARGE() {
                super(45, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_TITLE_LARGE);
            }

            public final int hashCode() {
                return 1054253336;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_ONE_TITLE_LARGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_ONE_TITLE_SMALL extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_ONE_TITLE_SMALL INSTANCE = new FONT_NAME_DISCOUNT_ONE_TITLE_SMALL();

            private FONT_NAME_DISCOUNT_ONE_TITLE_SMALL() {
                super(46, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_TITLE_SMALL);
            }

            public final int hashCode() {
                return 1061059300;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_ONE_TITLE_SMALL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_SUBTEXT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_SUBTEXT extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_SUBTEXT INSTANCE = new FONT_NAME_DISCOUNT_SUBTEXT();

            private FONT_NAME_DISCOUNT_SUBTEXT() {
                super(44, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUBTEXT);
            }

            public final int hashCode() {
                return 348815242;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_SUBTEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_SUB_HEADER_S1 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_SUB_HEADER_S1 INSTANCE = new FONT_NAME_DISCOUNT_SUB_HEADER_S1();

            private FONT_NAME_DISCOUNT_SUB_HEADER_S1() {
                super(35, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUB_HEADER_S1);
            }

            public final int hashCode() {
                return -1578093490;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_SUB_HEADER_S1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_DISCOUNT_SUB_HEADER_S2 extends FontName {

            @NotNull
            public static final FONT_NAME_DISCOUNT_SUB_HEADER_S2 INSTANCE = new FONT_NAME_DISCOUNT_SUB_HEADER_S2();

            private FONT_NAME_DISCOUNT_SUB_HEADER_S2() {
                super(39, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUB_HEADER_S2);
            }

            public final int hashCode() {
                return -1578093489;
            }

            public final String toString() {
                return "FONT_NAME_DISCOUNT_SUB_HEADER_S2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_EXTRA_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_EXTRA_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_EXTRA_BOLD INSTANCE = new FONT_NAME_EXTRA_BOLD();

            private FONT_NAME_EXTRA_BOLD() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_EXTRA_BOLD);
            }

            public final int hashCode() {
                return -401972497;
            }

            public final String toString() {
                return "FONT_NAME_EXTRA_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H1 extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H1 INSTANCE = new FONT_NAME_HEADER_H1();

            private FONT_NAME_HEADER_H1() {
                super(12, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H1);
            }

            public final int hashCode() {
                return 2104014592;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H2 extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H2 INSTANCE = new FONT_NAME_HEADER_H2();

            private FONT_NAME_HEADER_H2() {
                super(13, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H2);
            }

            public final int hashCode() {
                return 2104014593;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H3 extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H3 INSTANCE = new FONT_NAME_HEADER_H3();

            private FONT_NAME_HEADER_H3() {
                super(14, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H3);
            }

            public final int hashCode() {
                return 2104014594;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H3_MED;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H3_MED extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H3_MED INSTANCE = new FONT_NAME_HEADER_H3_MED();

            private FONT_NAME_HEADER_H3_MED() {
                super(16, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H3_MED);
            }

            public final int hashCode() {
                return -1669480721;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H3_MED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H3_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H3_REG extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H3_REG INSTANCE = new FONT_NAME_HEADER_H3_REG();

            private FONT_NAME_HEADER_H3_REG() {
                super(15, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H3_REG);
            }

            public final int hashCode() {
                return -1669475913;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H3_REG";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H4 extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H4 INSTANCE = new FONT_NAME_HEADER_H4();

            private FONT_NAME_HEADER_H4() {
                super(17, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H4);
            }

            public final int hashCode() {
                return 2104014595;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H4";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_HEADER_H5;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_HEADER_H5 extends FontName {

            @NotNull
            public static final FONT_NAME_HEADER_H5 INSTANCE = new FONT_NAME_HEADER_H5();

            private FONT_NAME_HEADER_H5() {
                super(10, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_HEADER_H5);
            }

            public final int hashCode() {
                return 2104014596;
            }

            public final String toString() {
                return "FONT_NAME_HEADER_H5";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_INVALID extends FontName {

            @NotNull
            public static final FONT_NAME_INVALID INSTANCE = new FONT_NAME_INVALID();

            private FONT_NAME_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_INVALID);
            }

            public final int hashCode() {
                return 478399036;
            }

            public final String toString() {
                return "FONT_NAME_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_LIGHT extends FontName {

            @NotNull
            public static final FONT_NAME_LIGHT INSTANCE = new FONT_NAME_LIGHT();

            private FONT_NAME_LIGHT() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_LIGHT);
            }

            public final int hashCode() {
                return -1824825701;
            }

            public final String toString() {
                return "FONT_NAME_LIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_MEDIUM extends FontName {

            @NotNull
            public static final FONT_NAME_MEDIUM INSTANCE = new FONT_NAME_MEDIUM();

            private FONT_NAME_MEDIUM() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_MEDIUM);
            }

            public final int hashCode() {
                return -710175120;
            }

            public final String toString() {
                return "FONT_NAME_MEDIUM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_REGULAR extends FontName {

            @NotNull
            public static final FONT_NAME_REGULAR INSTANCE = new FONT_NAME_REGULAR();

            private FONT_NAME_REGULAR() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_REGULAR);
            }

            public final int hashCode() {
                return -394922015;
            }

            public final String toString() {
                return "FONT_NAME_REGULAR";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_SEMI_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_SEMI_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_SEMI_BOLD INSTANCE = new FONT_NAME_SEMI_BOLD();

            private FONT_NAME_SEMI_BOLD() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_SEMI_BOLD);
            }

            public final int hashCode() {
                return 1628659675;
            }

            public final String toString() {
                return "FONT_NAME_SEMI_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_SUB_HEADER_S1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_SUB_HEADER_S1_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_SUB_HEADER_S1_BOLD INSTANCE = new FONT_NAME_SUB_HEADER_S1_BOLD();

            private FONT_NAME_SUB_HEADER_S1_BOLD() {
                super(19, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_SUB_HEADER_S1_BOLD);
            }

            public final int hashCode() {
                return 1584419502;
            }

            public final String toString() {
                return "FONT_NAME_SUB_HEADER_S1_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_SUB_HEADER_S1_REG;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_SUB_HEADER_S1_REG extends FontName {

            @NotNull
            public static final FONT_NAME_SUB_HEADER_S1_REG INSTANCE = new FONT_NAME_SUB_HEADER_S1_REG();

            private FONT_NAME_SUB_HEADER_S1_REG() {
                super(18, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_SUB_HEADER_S1_REG);
            }

            public final int hashCode() {
                return 1852240683;
            }

            public final String toString() {
                return "FONT_NAME_SUB_HEADER_S1_REG";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_TAG_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_TAG_TEXT extends FontName {

            @NotNull
            public static final FONT_NAME_TAG_TEXT INSTANCE = new FONT_NAME_TAG_TEXT();

            private FONT_NAME_TAG_TEXT() {
                super(33, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_TAG_TEXT);
            }

            public final int hashCode() {
                return 587403021;
            }

            public final String toString() {
                return "FONT_NAME_TAG_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_V2_BODY2_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_BOLD();

            private FONT_NAME_V2_BODY2_NEUTRAL_BOLD() {
                super(51, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_BOLD);
            }

            public final int hashCode() {
                return -76054188;
            }

            public final String toString() {
                return "FONT_NAME_V2_BODY2_NEUTRAL_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM extends FontName {

            @NotNull
            public static final FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM();

            private FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM() {
                super(55, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM);
            }

            public final int hashCode() {
                return 231824004;
            }

            public final String toString() {
                return "FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY2_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_REGULAR extends FontName {

            @NotNull
            public static final FONT_NAME_V2_BODY2_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_REGULAR();

            private FONT_NAME_V2_BODY2_NEUTRAL_REGULAR() {
                super(50, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_REGULAR);
            }

            public final int hashCode() {
                return -1257720243;
            }

            public final String toString() {
                return "FONT_NAME_V2_BODY2_NEUTRAL_REGULAR";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY3_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_BOLD extends FontName {

            @NotNull
            public static final FONT_NAME_V2_BODY3_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_BOLD();

            private FONT_NAME_V2_BODY3_NEUTRAL_BOLD() {
                super(52, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_BOLD);
            }

            public final int hashCode() {
                return -581612813;
            }

            public final String toString() {
                return "FONT_NAME_V2_BODY3_NEUTRAL_BOLD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM extends FontName {

            @NotNull
            public static final FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM();

            private FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM() {
                super(53, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM);
            }

            public final int hashCode() {
                return -278710173;
            }

            public final String toString() {
                return "FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$FONT_NAME_V2_BODY3_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_REGULAR extends FontName {

            @NotNull
            public static final FONT_NAME_V2_BODY3_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_REGULAR();

            private FONT_NAME_V2_BODY3_NEUTRAL_REGULAR() {
                super(54, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_REGULAR);
            }

            public final int hashCode() {
                return 95589454;
            }

            public final String toString() {
                return "FONT_NAME_V2_BODY3_NEUTRAL_REGULAR";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Label$FontName$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FontName {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.Label.FontName, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26806a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FontName(int i2) {
            this.f26754a = i2;
        }

        @NotNull
        public static final FontName fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26806a() {
            return this.f26754a;
        }

        public /* synthetic */ FontName(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Label() {
        this(null, null, 0, null, null, 0, null, 0, 0, null, null, null, null, null, 0, null, null, null, null, false, null, null, false, null, null, false, null, false, null, 536870911, null);
    }

    public Label(@NotNull String str, @NotNull String str2, int i2, @NotNull FontName fontName, @NotNull Alignment alignment, int i3, @NotNull String str3, int i4, int i5, Padding padding, Padding padding2, @NotNull String str4, @NotNull String str5, Cta cta, int i6, Analytics analytics, @NotNull String str6, @NotNull String str7, @NotNull FontName fontName2, boolean z, @NotNull String str8, @NotNull String str9, boolean z2, @NotNull String str10, @NotNull String str11, boolean z3, @NotNull String str12, boolean z4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.text_color = str2;
        this.font_size = i2;
        this.font_name = fontName;
        this.alignment = alignment;
        this.line_spacing = i3;
        this.border_color = str3;
        this.border_radius = i4;
        this.border_width = i5;
        this.margin = padding;
        this.padding = padding2;
        this.container_background_color = str4;
        this.background_color = str5;
        this.cta = cta;
        this.max_lines = i6;
        this.analytics = analytics;
        this.highlight_pre_string = str6;
        this.highlight_post_string = str7;
        this.highlighted_font_name = fontName2;
        this.show_divider = z;
        this.widget_id = str8;
        this.icon_url = str9;
        this.highlighted_text_underlined = z2;
        this.highlighted_color = str10;
        this.icon_size = str11;
        this.show_leading_divider = z3;
        this.leading_divider_color = str12;
        this.show_separator = z4;
    }
}
