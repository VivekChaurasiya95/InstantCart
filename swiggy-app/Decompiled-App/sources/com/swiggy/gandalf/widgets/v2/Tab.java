package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bL\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\b\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001BÑ\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020\u001e\u0012\b\b\u0002\u0010\"\u001a\u00020\u001e\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u001e\u0012\b\b\u0002\u0010'\u001a\u00020\u001e\u0012\b\b\u0002\u0010(\u001a\u00020\u001e\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030*\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020.\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b?\u0010>R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b@\u0010>R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010<\u001a\u0004\bD\u0010>R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\bH\u0010>R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\bI\u0010>R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\bJ\u0010>R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\bK\u0010>R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\bL\u0010>R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\bM\u0010>R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\bN\u0010>R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\bO\u0010>R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\bP\u0010>R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010<\u001a\u0004\bQ\u0010>R \u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010<\u0012\u0004\bS\u0010T\u001a\u0004\bR\u0010>R \u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010<\u0012\u0004\bV\u0010T\u001a\u0004\bU\u0010>R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010<\u001a\u0004\bW\u0010>R \u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010<\u0012\u0004\bY\u0010T\u001a\u0004\bX\u0010>R \u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010<\u0012\u0004\b[\u0010T\u001a\u0004\bZ\u0010>R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\\\u001a\u0004\b]\u0010^R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\\\u001a\u0004\b_\u0010^R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010 \u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010`\u001a\u0004\bc\u0010bR\u001a\u0010!\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010`\u001a\u0004\bd\u0010bR\u001a\u0010\"\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010`\u001a\u0004\be\u0010bR\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010<\u001a\u0004\bf\u0010>R\u001a\u0010$\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010<\u001a\u0004\bg\u0010>R\u001a\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010<\u001a\u0004\bh\u0010>R\u001a\u0010&\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010`\u001a\u0004\bi\u0010bR\u001a\u0010'\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010`\u001a\u0004\bj\u0010bR\u001a\u0010(\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010`\u001a\u0004\bk\u0010bR\u001a\u0010)\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010<\u001a\u0004\bl\u0010>R\u001a\u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010<\u001a\u0004\bm\u0010>R\u001a\u0010-\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010<\u001a\u0004\bn\u0010>R\u001a\u0010/\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010o\u001a\u0004\bp\u0010qR\u001a\u00100\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010<\u001a\u0004\br\u0010>R\u001c\u00102\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010s\u001a\u0004\bt\u0010uR\u001c\u00104\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010v\u001a\u0004\bw\u0010xR\u001a\u00105\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\by\u0010>R\u001c\u00107\u001a\u0004\u0018\u0001068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010z\u001a\u0004\b{\u0010|R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010}\u001a\u0004\b~\u0010\u007f¨\u0006\u0084\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "image_id", "", "selected", "identifier", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "selected_image", "unselected_image", "tag", "selected_bg_color", "unselected_bg_color", "selected_text_color", "unselected_text_color", "selected_border_color", "unselected_border_color", "cta", "selected_title_font", "unselected_title_font", "sub_title", "selected_sub_title_font", "unselected_sub_title_font", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "selected_media_details", "unselected_media_details", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "select_title_font", "unselect_title_font", "select_sub_title_font", "unselect_sub_title_font", "disabled_image", "disabled_text_color", "disabled_border_color", "disabled_title_font", "disabled_sub_title_font", "single_tab_title_font", "single_tab_bg_color", "", "color_gradient", "slider_color", "masthead_background", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "parent_bg_color", "Lcom/swiggy/gandalf/widgets/v2/Tab$Badge;", "badge", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "image_size", "tab_meta_info", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "auto_scroll_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Tab$Badge;Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "getImage_id", "Z", "getSelected", "()Z", "getIdentifier", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getSelected_image", "getUnselected_image", "getTag", "getSelected_bg_color", "getUnselected_bg_color", "getSelected_text_color", "getUnselected_text_color", "getSelected_border_color", "getUnselected_border_color", "getCta", "getSelected_title_font", "getSelected_title_font$annotations", "()V", "getUnselected_title_font", "getUnselected_title_font$annotations", "getSub_title", "getSelected_sub_title_font", "getSelected_sub_title_font$annotations", "getUnselected_sub_title_font", "getUnselected_sub_title_font$annotations", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "getSelected_media_details", "()Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "getUnselected_media_details", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getSelect_title_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getUnselect_title_font", "getSelect_sub_title_font", "getUnselect_sub_title_font", "getDisabled_image", "getDisabled_text_color", "getDisabled_border_color", "getDisabled_title_font", "getDisabled_sub_title_font", "getSingle_tab_title_font", "getSingle_tab_bg_color", "getSlider_color", "getMasthead_background", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getParent_bg_color", "Lcom/swiggy/gandalf/widgets/v2/Tab$Badge;", "getBadge", "()Lcom/swiggy/gandalf/widgets/v2/Tab$Badge;", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getImage_size", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getTab_meta_info", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getAuto_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Ljava/util/List;", "getColor_gradient", "()Ljava/util/List;", "MediaDetails", "LottieItem", "ImageItem", "Badge", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Tab extends Message {

    @NotNull
    public static final ProtoAdapter<Tab> ADAPTER = new co(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Tab.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tab", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tab.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "autoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 43)
    private final Layout.AutoScrollConfig auto_scroll_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$Badge#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    private final Badge badge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "colorGradient", label = WireField.Label.REPEATED, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final List<String> color_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    @NotNull
    private final String disabled_border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    @NotNull
    private final String disabled_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "disabledSubTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    @NotNull
    private final FontName disabled_sub_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
    @NotNull
    private final String disabled_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "disabledTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    @NotNull
    private final FontName disabled_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String identifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    private final Container.ContainerSize image_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mastheadBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    @NotNull
    private final String masthead_background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    @NotNull
    private final String parent_bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "selectSubTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    @NotNull
    private final FontName select_sub_title_font;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "selectTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final FontName select_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String selected_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String selected_border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String selected_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$MediaDetails#ADAPTER", jsonName = "selectedMediaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final MediaDetails selected_media_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedSubTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String selected_sub_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String selected_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String selected_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "singleTabBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    @NotNull
    private final String single_tab_bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "singleTabTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    @NotNull
    private final FontName single_tab_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sliderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    @NotNull
    private final String slider_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabMetaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    @NotNull
    private final String tab_meta_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String tag;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    @NotNull
    private final ThemeType theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "unselectSubTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final FontName unselect_sub_title_font;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "unselectTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final FontName unselect_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String unselected_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String unselected_border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String unselected_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$MediaDetails#ADAPTER", jsonName = "unselectedMediaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final MediaDetails unselected_media_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedSubTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String unselected_sub_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String unselected_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String unselected_title_font;

    /* JADX WARN: Illegal instructions before constructor call */
    public Tab(String str, String str2, String str3, boolean z, String str4, Analytics analytics, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, MediaDetails mediaDetails, MediaDetails mediaDetails2, FontName fontName, FontName fontName2, FontName fontName3, FontName fontName4, String str20, String str21, String str22, FontName fontName5, FontName fontName6, FontName fontName7, String str23, List list, String str24, String str25, ThemeType themeType, String str26, Badge badge, Container.ContainerSize containerSize, String str27, Layout.AutoScrollConfig autoScrollConfig, ByteString byteString, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str28 = (i2 & 1) != 0 ? "" : str;
        this(str28, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str10, (i2 & 4096) != 0 ? "" : str11, (i2 & 8192) != 0 ? "" : str12, (i2 & 16384) != 0 ? "" : str13, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str14, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str15, (i2 & 131072) != 0 ? "" : str16, (i2 & 262144) != 0 ? "" : str17, (i2 & 524288) != 0 ? "" : str18, (i2 & 1048576) != 0 ? "" : str19, (i2 & 2097152) != 0 ? null : mediaDetails, (i2 & 4194304) != 0 ? null : mediaDetails2, (i2 & 8388608) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 16777216) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 33554432) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName3, (i2 & 67108864) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName4, (i2 & 134217728) != 0 ? "" : str20, (i2 & 268435456) != 0 ? "" : str21, (i2 & 536870912) != 0 ? "" : str22, (i2 & 1073741824) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName5, (i2 & Integer.MIN_VALUE) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName6, (i3 & 1) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName7, (i3 & 2) != 0 ? "" : str23, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? "" : str24, (i3 & 16) != 0 ? "" : str25, (i3 & 32) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i3 & 64) != 0 ? "" : str26, (i3 & 128) != 0 ? null : badge, (i3 & 256) != 0 ? null : containerSize, (i3 & 512) == 0 ? str27 : "", (i3 & 1024) != 0 ? null : autoScrollConfig, (i3 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static Tab a(Tab tab, Analytics analytics, MediaDetails mediaDetails, MediaDetails mediaDetails2, Badge badge, Container.ContainerSize containerSize, Layout.AutoScrollConfig autoScrollConfig, ByteString byteString) {
        String str = tab.id;
        String str2 = tab.title;
        String str3 = tab.image_id;
        boolean z = tab.selected;
        String str4 = tab.identifier;
        String str5 = tab.selected_image;
        String str6 = tab.unselected_image;
        String str7 = tab.tag;
        String str8 = tab.selected_bg_color;
        String str9 = tab.unselected_bg_color;
        String str10 = tab.selected_text_color;
        String str11 = tab.unselected_text_color;
        String str12 = tab.selected_border_color;
        String str13 = tab.unselected_border_color;
        String str14 = tab.cta;
        String str15 = tab.selected_title_font;
        String str16 = tab.unselected_title_font;
        String str17 = tab.sub_title;
        String str18 = tab.selected_sub_title_font;
        String str19 = tab.unselected_sub_title_font;
        FontName fontName = tab.select_title_font;
        FontName fontName2 = tab.unselect_title_font;
        FontName fontName3 = tab.select_sub_title_font;
        FontName fontName4 = tab.unselect_sub_title_font;
        String str20 = tab.disabled_image;
        String str21 = tab.disabled_text_color;
        String str22 = tab.disabled_border_color;
        FontName fontName5 = tab.disabled_title_font;
        FontName fontName6 = tab.disabled_sub_title_font;
        FontName fontName7 = tab.single_tab_title_font;
        String str23 = tab.single_tab_bg_color;
        List<String> list = tab.color_gradient;
        String str24 = tab.slider_color;
        String str25 = tab.masthead_background;
        ThemeType themeType = tab.theme_type;
        String str26 = tab.parent_bg_color;
        String str27 = tab.tab_meta_info;
        tab.getClass();
        return new Tab(str, str2, str3, z, str4, analytics, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, mediaDetails, mediaDetails2, fontName, fontName2, fontName3, fontName4, str20, str21, str22, fontName5, fontName6, fontName7, str23, list, str24, str25, themeType, str26, badge, containerSize, str27, autoScrollConfig, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getSelected_sub_title_font$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getSelected_title_font$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getUnselected_sub_title_font$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getUnselected_title_font$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) obj;
        return Intrinsics.e(unknownFields(), tab.unknownFields()) && Intrinsics.e(this.id, tab.id) && Intrinsics.e(this.title, tab.title) && Intrinsics.e(this.image_id, tab.image_id) && this.selected == tab.selected && Intrinsics.e(this.identifier, tab.identifier) && Intrinsics.e(this.analytics, tab.analytics) && Intrinsics.e(this.selected_image, tab.selected_image) && Intrinsics.e(this.unselected_image, tab.unselected_image) && Intrinsics.e(this.tag, tab.tag) && Intrinsics.e(this.selected_bg_color, tab.selected_bg_color) && Intrinsics.e(this.unselected_bg_color, tab.unselected_bg_color) && Intrinsics.e(this.selected_text_color, tab.selected_text_color) && Intrinsics.e(this.unselected_text_color, tab.unselected_text_color) && Intrinsics.e(this.selected_border_color, tab.selected_border_color) && Intrinsics.e(this.unselected_border_color, tab.unselected_border_color) && Intrinsics.e(this.cta, tab.cta) && Intrinsics.e(this.selected_title_font, tab.selected_title_font) && Intrinsics.e(this.unselected_title_font, tab.unselected_title_font) && Intrinsics.e(this.sub_title, tab.sub_title) && Intrinsics.e(this.selected_sub_title_font, tab.selected_sub_title_font) && Intrinsics.e(this.unselected_sub_title_font, tab.unselected_sub_title_font) && Intrinsics.e(this.selected_media_details, tab.selected_media_details) && Intrinsics.e(this.unselected_media_details, tab.unselected_media_details) && Intrinsics.e(this.select_title_font, tab.select_title_font) && Intrinsics.e(this.unselect_title_font, tab.unselect_title_font) && Intrinsics.e(this.select_sub_title_font, tab.select_sub_title_font) && Intrinsics.e(this.unselect_sub_title_font, tab.unselect_sub_title_font) && Intrinsics.e(this.disabled_image, tab.disabled_image) && Intrinsics.e(this.disabled_text_color, tab.disabled_text_color) && Intrinsics.e(this.disabled_border_color, tab.disabled_border_color) && Intrinsics.e(this.disabled_title_font, tab.disabled_title_font) && Intrinsics.e(this.disabled_sub_title_font, tab.disabled_sub_title_font) && Intrinsics.e(this.single_tab_title_font, tab.single_tab_title_font) && Intrinsics.e(this.single_tab_bg_color, tab.single_tab_bg_color) && Intrinsics.e(this.color_gradient, tab.color_gradient) && Intrinsics.e(this.slider_color, tab.slider_color) && Intrinsics.e(this.masthead_background, tab.masthead_background) && Intrinsics.e(this.theme_type, tab.theme_type) && Intrinsics.e(this.parent_bg_color, tab.parent_bg_color) && Intrinsics.e(this.badge, tab.badge) && Intrinsics.e(this.image_size, tab.image_size) && Intrinsics.e(this.tab_meta_info, tab.tab_meta_info) && Intrinsics.e(this.auto_scroll_config, tab.auto_scroll_config);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Layout.AutoScrollConfig getAuto_scroll_config() {
        return this.auto_scroll_config;
    }

    public final Badge getBadge() {
        return this.badge;
    }

    @NotNull
    public final List<String> getColor_gradient() {
        return this.color_gradient;
    }

    @NotNull
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDisabled_border_color() {
        return this.disabled_border_color;
    }

    @NotNull
    public final String getDisabled_image() {
        return this.disabled_image;
    }

    @NotNull
    public final FontName getDisabled_sub_title_font() {
        return this.disabled_sub_title_font;
    }

    @NotNull
    public final String getDisabled_text_color() {
        return this.disabled_text_color;
    }

    @NotNull
    public final FontName getDisabled_title_font() {
        return this.disabled_title_font;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final Container.ContainerSize getImage_size() {
        return this.image_size;
    }

    @NotNull
    public final String getMasthead_background() {
        return this.masthead_background;
    }

    @NotNull
    public final String getParent_bg_color() {
        return this.parent_bg_color;
    }

    @NotNull
    public final FontName getSelect_sub_title_font() {
        return this.select_sub_title_font;
    }

    @NotNull
    public final FontName getSelect_title_font() {
        return this.select_title_font;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getSelected_bg_color() {
        return this.selected_bg_color;
    }

    @NotNull
    public final String getSelected_border_color() {
        return this.selected_border_color;
    }

    @NotNull
    public final String getSelected_image() {
        return this.selected_image;
    }

    public final MediaDetails getSelected_media_details() {
        return this.selected_media_details;
    }

    @NotNull
    public final String getSelected_sub_title_font() {
        return this.selected_sub_title_font;
    }

    @NotNull
    public final String getSelected_text_color() {
        return this.selected_text_color;
    }

    @NotNull
    public final String getSelected_title_font() {
        return this.selected_title_font;
    }

    @NotNull
    public final String getSingle_tab_bg_color() {
        return this.single_tab_bg_color;
    }

    @NotNull
    public final FontName getSingle_tab_title_font() {
        return this.single_tab_title_font;
    }

    @NotNull
    public final String getSlider_color() {
        return this.slider_color;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getTab_meta_info() {
        return this.tab_meta_info;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final ThemeType getTheme_type() {
        return this.theme_type;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final FontName getUnselect_sub_title_font() {
        return this.unselect_sub_title_font;
    }

    @NotNull
    public final FontName getUnselect_title_font() {
        return this.unselect_title_font;
    }

    @NotNull
    public final String getUnselected_bg_color() {
        return this.unselected_bg_color;
    }

    @NotNull
    public final String getUnselected_border_color() {
        return this.unselected_border_color;
    }

    @NotNull
    public final String getUnselected_image() {
        return this.unselected_image;
    }

    public final MediaDetails getUnselected_media_details() {
        return this.unselected_media_details;
    }

    @NotNull
    public final String getUnselected_sub_title_font() {
        return this.unselected_sub_title_font;
    }

    @NotNull
    public final String getUnselected_text_color() {
        return this.unselected_text_color;
    }

    @NotNull
    public final String getUnselected_title_font() {
        return this.unselected_title_font;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title), 37, this.image_id), 37, this.selected), 37, this.identifier);
        Analytics analytics = this.analytics;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.selected_image), 37, this.unselected_image), 37, this.tag), 37, this.selected_bg_color), 37, this.unselected_bg_color), 37, this.selected_text_color), 37, this.unselected_text_color), 37, this.selected_border_color), 37, this.unselected_border_color), 37, this.cta), 37, this.selected_title_font), 37, this.unselected_title_font), 37, this.sub_title), 37, this.selected_sub_title_font), 37, this.unselected_sub_title_font);
        MediaDetails mediaDetails = this.selected_media_details;
        int iHashCode = (iB2 + (mediaDetails != null ? mediaDetails.hashCode() : 0)) * 37;
        MediaDetails mediaDetails2 = this.unselected_media_details;
        int iB3 = defpackage.w.b((this.theme_type.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(com.swiggy.assure.v1.x0.a(this.single_tab_title_font, com.swiggy.assure.v1.x0.a(this.disabled_sub_title_font, com.swiggy.assure.v1.x0.a(this.disabled_title_font, defpackage.w.b(defpackage.w.b(defpackage.w.b(com.swiggy.assure.v1.x0.a(this.unselect_sub_title_font, com.swiggy.assure.v1.x0.a(this.select_sub_title_font, com.swiggy.assure.v1.x0.a(this.unselect_title_font, com.swiggy.assure.v1.x0.a(this.select_title_font, (iHashCode + (mediaDetails2 != null ? mediaDetails2.hashCode() : 0)) * 37, 37), 37), 37), 37), 37, this.disabled_image), 37, this.disabled_text_color), 37, this.disabled_border_color), 37), 37), 37), 37, this.single_tab_bg_color), 37, this.color_gradient), 37, this.slider_color), 37, this.masthead_background)) * 37, 37, this.parent_bg_color);
        Badge badge = this.badge;
        int iHashCode2 = (iB3 + (badge != null ? badge.hashCode() : 0)) * 37;
        Container.ContainerSize containerSize = this.image_size;
        int iB4 = defpackage.w.b((iHashCode2 + (containerSize != null ? containerSize.hashCode() : 0)) * 37, 37, this.tab_meta_info);
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        int iHashCode3 = iB4 + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.appsflyer.internal.k.y("selected=", arrayList, this.selected);
        com.google.android.gms.internal.ads.a.v("identifier=", Internal.sanitize(this.identifier), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("selected_image=", Internal.sanitize(this.selected_image), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_image=", Internal.sanitize(this.unselected_image), arrayList);
        com.google.android.gms.internal.ads.a.v("tag=", Internal.sanitize(this.tag), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_bg_color=", Internal.sanitize(this.selected_bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_bg_color=", Internal.sanitize(this.unselected_bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_text_color=", Internal.sanitize(this.selected_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_text_color=", Internal.sanitize(this.unselected_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_border_color=", Internal.sanitize(this.selected_border_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_border_color=", Internal.sanitize(this.unselected_border_color), arrayList);
        com.google.android.gms.internal.ads.a.v("cta=", Internal.sanitize(this.cta), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_title_font=", Internal.sanitize(this.selected_title_font), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_title_font=", Internal.sanitize(this.unselected_title_font), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_sub_title_font=", Internal.sanitize(this.selected_sub_title_font), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_sub_title_font=", Internal.sanitize(this.unselected_sub_title_font), arrayList);
        MediaDetails mediaDetails = this.selected_media_details;
        if (mediaDetails != null) {
            arrayList.add("selected_media_details=" + mediaDetails);
        }
        MediaDetails mediaDetails2 = this.unselected_media_details;
        if (mediaDetails2 != null) {
            arrayList.add("unselected_media_details=" + mediaDetails2);
        }
        com.google.android.gms.internal.ads.a.s("select_title_font=", this.select_title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("unselect_title_font=", this.unselect_title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("select_sub_title_font=", this.select_sub_title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("unselect_sub_title_font=", this.unselect_sub_title_font, arrayList);
        com.google.android.gms.internal.ads.a.v("disabled_image=", Internal.sanitize(this.disabled_image), arrayList);
        com.google.android.gms.internal.ads.a.v("disabled_text_color=", Internal.sanitize(this.disabled_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("disabled_border_color=", Internal.sanitize(this.disabled_border_color), arrayList);
        com.google.android.gms.internal.ads.a.s("disabled_title_font=", this.disabled_title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("disabled_sub_title_font=", this.disabled_sub_title_font, arrayList);
        com.google.android.gms.internal.ads.a.s("single_tab_title_font=", this.single_tab_title_font, arrayList);
        com.google.android.gms.internal.ads.a.v("single_tab_bg_color=", Internal.sanitize(this.single_tab_bg_color), arrayList);
        if (!this.color_gradient.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("color_gradient=", Internal.sanitize(this.color_gradient), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("slider_color=", Internal.sanitize(this.slider_color), arrayList);
        com.google.android.gms.internal.ads.a.v("masthead_background=", Internal.sanitize(this.masthead_background), arrayList);
        arrayList.add("theme_type=" + this.theme_type);
        com.google.android.gms.internal.ads.a.v("parent_bg_color=", Internal.sanitize(this.parent_bg_color), arrayList);
        Badge badge = this.badge;
        if (badge != null) {
            arrayList.add("badge=" + badge);
        }
        Container.ContainerSize containerSize = this.image_size;
        if (containerSize != null) {
            arrayList.add("image_size=" + containerSize);
        }
        com.google.android.gms.internal.ads.a.v("tab_meta_info=", Internal.sanitize(this.tab_meta_info), arrayList);
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        if (autoScrollConfig != null) {
            arrayList.add("auto_scroll_config=" + autoScrollConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "Tab{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem;", "Lcom/squareup/wire/Message;", "", "", "resource", "", "repeat_count", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "repeat_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;Lokio/ByteString;)V", "Ljava/lang/String;", "getResource", "()Ljava/lang/String;", "J", "getRepeat_count", "()J", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "getRepeat_mode", "()Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "LottieRepeatMode", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LottieItem extends Message {

        @NotNull
        public static final ProtoAdapter<LottieItem> ADAPTER = new fo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LottieItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tab.LottieItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tab.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "repeatCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long repeat_count;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$LottieItem$LottieRepeatMode#ADAPTER", jsonName = "repeatMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final LottieRepeatMode repeat_mode;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String resource;

        public /* synthetic */ LottieItem(String str, long j2, LottieRepeatMode lottieRepeatMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE : lottieRepeatMode, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static LottieItem a(LottieItem lottieItem, ByteString byteString) {
            String str = lottieItem.resource;
            long j2 = lottieItem.repeat_count;
            LottieRepeatMode lottieRepeatMode = lottieItem.repeat_mode;
            lottieItem.getClass();
            return new LottieItem(str, j2, lottieRepeatMode, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LottieItem)) {
                return false;
            }
            LottieItem lottieItem = (LottieItem) obj;
            return Intrinsics.e(unknownFields(), lottieItem.unknownFields()) && Intrinsics.e(this.resource, lottieItem.resource) && this.repeat_count == lottieItem.repeat_count && Intrinsics.e(this.repeat_mode, lottieItem.repeat_mode);
        }

        public final long getRepeat_count() {
            return this.repeat_count;
        }

        @NotNull
        public final LottieRepeatMode getRepeat_mode() {
            return this.repeat_mode;
        }

        @NotNull
        public final String getResource() {
            return this.resource;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.repeat_mode.hashCode() + androidx.camera.camera2.internal.l.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.resource), 37, this.repeat_count);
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
            com.google.android.gms.internal.ads.a.v("resource=", Internal.sanitize(this.resource), arrayList);
            com.google.android.gms.internal.ads.a.o(this.repeat_count, "repeat_count=", arrayList);
            arrayList.add("repeat_mode=" + this.repeat_mode);
            return CollectionsKt.b0(arrayList, ", ", "LottieItem{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOTTIE_REPEAT_MODE_INVALID", "LOTTIE_REPEAT_MODE_ONCE", "LOTTIE_REPEAT_MODE_REVERSE_LOOP", "LOTTIE_REPEAT_MODE_LOOP", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_LOOP;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_ONCE;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_REVERSE_LOOP;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class LottieRepeatMode implements WireEnum {

            @NotNull
            public static final ProtoAdapter<LottieRepeatMode> ADAPTER = new go(kotlin.jvm.internal.q.a(LottieRepeatMode.class), Syntax.PROTO_3, LOTTIE_REPEAT_MODE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26805a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static LottieRepeatMode a(int i2) {
                    if (i2 == 0) {
                        return LOTTIE_REPEAT_MODE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return LOTTIE_REPEAT_MODE_ONCE.INSTANCE;
                    }
                    if (i2 != 2) {
                        return i2 != 3 ? new Unrecognized(i2) : LOTTIE_REPEAT_MODE_LOOP.INSTANCE;
                    }
                    return LOTTIE_REPEAT_MODE_REVERSE_LOOP.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class LOTTIE_REPEAT_MODE_INVALID extends LottieRepeatMode {

                @NotNull
                public static final LOTTIE_REPEAT_MODE_INVALID INSTANCE = new LOTTIE_REPEAT_MODE_INVALID();

                private LOTTIE_REPEAT_MODE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof LOTTIE_REPEAT_MODE_INVALID);
                }

                public final int hashCode() {
                    return -1618079024;
                }

                public final String toString() {
                    return "LOTTIE_REPEAT_MODE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_LOOP;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class LOTTIE_REPEAT_MODE_LOOP extends LottieRepeatMode {

                @NotNull
                public static final LOTTIE_REPEAT_MODE_LOOP INSTANCE = new LOTTIE_REPEAT_MODE_LOOP();

                private LOTTIE_REPEAT_MODE_LOOP() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof LOTTIE_REPEAT_MODE_LOOP);
                }

                public final int hashCode() {
                    return -621480885;
                }

                public final String toString() {
                    return "LOTTIE_REPEAT_MODE_LOOP";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_ONCE;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class LOTTIE_REPEAT_MODE_ONCE extends LottieRepeatMode {

                @NotNull
                public static final LOTTIE_REPEAT_MODE_ONCE INSTANCE = new LOTTIE_REPEAT_MODE_ONCE();

                private LOTTIE_REPEAT_MODE_ONCE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof LOTTIE_REPEAT_MODE_ONCE);
                }

                public final int hashCode() {
                    return -621392856;
                }

                public final String toString() {
                    return "LOTTIE_REPEAT_MODE_ONCE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$LOTTIE_REPEAT_MODE_REVERSE_LOOP;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class LOTTIE_REPEAT_MODE_REVERSE_LOOP extends LottieRepeatMode {

                @NotNull
                public static final LOTTIE_REPEAT_MODE_REVERSE_LOOP INSTANCE = new LOTTIE_REPEAT_MODE_REVERSE_LOOP();

                private LOTTIE_REPEAT_MODE_REVERSE_LOOP() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof LOTTIE_REPEAT_MODE_REVERSE_LOOP);
                }

                public final int hashCode() {
                    return -453238616;
                }

                public final String toString() {
                    return "LOTTIE_REPEAT_MODE_REVERSE_LOOP";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem$LottieRepeatMode;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends LottieRepeatMode {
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

                @Override // com.swiggy.gandalf.widgets.v2.Tab.LottieItem.LottieRepeatMode, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27087a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private LottieRepeatMode(int i2) {
                this.f26805a = i2;
            }

            @NotNull
            public static final LottieRepeatMode fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF27087a() {
                return this.f26805a;
            }

            public /* synthetic */ LottieRepeatMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public LottieItem() {
            this(null, 0L, null, null, 15, null);
        }

        public LottieItem(@NotNull String str, long j2, @NotNull LottieRepeatMode lottieRepeatMode, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.resource = str;
            this.repeat_count = j2;
            this.repeat_mode = lottieRepeatMode;
        }
    }

    public Tab() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 4095, null);
    }

    public Tab(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, Analytics analytics, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19, MediaDetails mediaDetails, MediaDetails mediaDetails2, @NotNull FontName fontName, @NotNull FontName fontName2, @NotNull FontName fontName3, @NotNull FontName fontName4, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull FontName fontName5, @NotNull FontName fontName6, @NotNull FontName fontName7, @NotNull String str23, @NotNull List<String> list, @NotNull String str24, @NotNull String str25, @NotNull ThemeType themeType, @NotNull String str26, Badge badge, Container.ContainerSize containerSize, @NotNull String str27, Layout.AutoScrollConfig autoScrollConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.image_id = str3;
        this.selected = z;
        this.identifier = str4;
        this.analytics = analytics;
        this.selected_image = str5;
        this.unselected_image = str6;
        this.tag = str7;
        this.selected_bg_color = str8;
        this.unselected_bg_color = str9;
        this.selected_text_color = str10;
        this.unselected_text_color = str11;
        this.selected_border_color = str12;
        this.unselected_border_color = str13;
        this.cta = str14;
        this.selected_title_font = str15;
        this.unselected_title_font = str16;
        this.sub_title = str17;
        this.selected_sub_title_font = str18;
        this.unselected_sub_title_font = str19;
        this.selected_media_details = mediaDetails;
        this.unselected_media_details = mediaDetails2;
        this.select_title_font = fontName;
        this.unselect_title_font = fontName2;
        this.select_sub_title_font = fontName3;
        this.unselect_sub_title_font = fontName4;
        this.disabled_image = str20;
        this.disabled_text_color = str21;
        this.disabled_border_color = str22;
        this.disabled_title_font = fontName5;
        this.disabled_sub_title_font = fontName6;
        this.single_tab_title_font = fontName7;
        this.single_tab_bg_color = str23;
        this.slider_color = str24;
        this.masthead_background = str25;
        this.theme_type = themeType;
        this.parent_bg_color = str26;
        this.badge = badge;
        this.image_size = containerSize;
        this.tab_meta_info = str27;
        this.auto_scroll_config = autoScrollConfig;
        this.color_gradient = Internal.immutableCopyOf("color_gradient", list);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$ImageItem;", "Lcom/squareup/wire/Message;", "", "", "resource", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getResource", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ImageItem extends Message {

        @NotNull
        public static final ProtoAdapter<ImageItem> ADAPTER = new eo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tab.ImageItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tab.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String resource;

        public /* synthetic */ ImageItem(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static ImageItem a(ImageItem imageItem, ByteString byteString) {
            String str = imageItem.resource;
            imageItem.getClass();
            return new ImageItem(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ImageItem)) {
                return false;
            }
            ImageItem imageItem = (ImageItem) obj;
            return Intrinsics.e(unknownFields(), imageItem.unknownFields()) && Intrinsics.e(this.resource, imageItem.resource);
        }

        @NotNull
        public final String getResource() {
            return this.resource;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.resource.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("resource=", Internal.sanitize(this.resource), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ImageItem{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ImageItem() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ImageItem(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.resource = str;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem;", "lottie", "Lcom/swiggy/gandalf/widgets/v2/Tab$ImageItem;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem;Lcom/swiggy/gandalf/widgets/v2/Tab$ImageItem;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem;", "getLottie", "()Lcom/swiggy/gandalf/widgets/v2/Tab$LottieItem;", "Lcom/swiggy/gandalf/widgets/v2/Tab$ImageItem;", "getImage", "()Lcom/swiggy/gandalf/widgets/v2/Tab$ImageItem;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MediaDetails extends Message {

        @NotNull
        public static final ProtoAdapter<MediaDetails> ADAPTER = new ho(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tab.MediaDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tab.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$ImageItem#ADAPTER", oneofName = "media_item", schemaIndex = 1, tag = 2)
        private final ImageItem image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final ImageInfoLayoutCard.ItemStyle item_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$LottieItem#ADAPTER", oneofName = "media_item", schemaIndex = 0, tag = 1)
        private final LottieItem lottie;

        public /* synthetic */ MediaDetails(LottieItem lottieItem, ImageItem imageItem, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : lottieItem, (i2 & 2) != 0 ? null : imageItem, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MediaDetails)) {
                return false;
            }
            MediaDetails mediaDetails = (MediaDetails) obj;
            return Intrinsics.e(unknownFields(), mediaDetails.unknownFields()) && Intrinsics.e(this.lottie, mediaDetails.lottie) && Intrinsics.e(this.image, mediaDetails.image) && Intrinsics.e(this.item_style, mediaDetails.item_style);
        }

        public final ImageItem getImage() {
            return this.image;
        }

        public final ImageInfoLayoutCard.ItemStyle getItem_style() {
            return this.item_style;
        }

        public final LottieItem getLottie() {
            return this.lottie;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LottieItem lottieItem = this.lottie;
            int iHashCode2 = (iHashCode + (lottieItem != null ? lottieItem.hashCode() : 0)) * 37;
            ImageItem imageItem = this.image;
            int iHashCode3 = (iHashCode2 + (imageItem != null ? imageItem.hashCode() : 0)) * 37;
            ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
            int iHashCode4 = iHashCode3 + (itemStyle != null ? itemStyle.hashCode() : 0);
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
            LottieItem lottieItem = this.lottie;
            if (lottieItem != null) {
                arrayList.add("lottie=" + lottieItem);
            }
            ImageItem imageItem = this.image;
            if (imageItem != null) {
                arrayList.add("image=" + imageItem);
            }
            ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "MediaDetails{", "}", null, 56);
        }

        public MediaDetails() {
            this(null, null, null, null, 15, null);
        }

        public MediaDetails(LottieItem lottieItem, ImageItem imageItem, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.lottie = lottieItem;
            this.image = imageItem;
            this.item_style = itemStyle;
            if (Internal.countNonNull(lottieItem, imageItem) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of lottie, image may be non-null");
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tab$Badge;", "Lcom/squareup/wire/Message;", "", "", "icon_url", "selected_bg_color", "unselected_bg_color", "selected_icon_color", "unselected_icon_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_url", "()Ljava/lang/String;", "getSelected_bg_color", "getUnselected_bg_color", "getSelected_icon_color", "getUnselected_icon_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Badge extends Message {

        @NotNull
        public static final ProtoAdapter<Badge> ADAPTER = new bo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Badge.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tab.Badge", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tab.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String selected_bg_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedIconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String selected_icon_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String unselected_bg_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedIconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String unselected_icon_color;

        public /* synthetic */ Badge(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Badge a(Badge badge, ByteString byteString) {
            String str = badge.icon_url;
            String str2 = badge.selected_bg_color;
            String str3 = badge.unselected_bg_color;
            String str4 = badge.selected_icon_color;
            String str5 = badge.unselected_icon_color;
            badge.getClass();
            return new Badge(str, str2, str3, str4, str5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) obj;
            return Intrinsics.e(unknownFields(), badge.unknownFields()) && Intrinsics.e(this.icon_url, badge.icon_url) && Intrinsics.e(this.selected_bg_color, badge.selected_bg_color) && Intrinsics.e(this.unselected_bg_color, badge.unselected_bg_color) && Intrinsics.e(this.selected_icon_color, badge.selected_icon_color) && Intrinsics.e(this.unselected_icon_color, badge.unselected_icon_color);
        }

        @NotNull
        public final String getIcon_url() {
            return this.icon_url;
        }

        @NotNull
        public final String getSelected_bg_color() {
            return this.selected_bg_color;
        }

        @NotNull
        public final String getSelected_icon_color() {
            return this.selected_icon_color;
        }

        @NotNull
        public final String getUnselected_bg_color() {
            return this.unselected_bg_color;
        }

        @NotNull
        public final String getUnselected_icon_color() {
            return this.unselected_icon_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.unselected_icon_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_url), 37, this.selected_bg_color), 37, this.unselected_bg_color), 37, this.selected_icon_color);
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
            com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_bg_color=", Internal.sanitize(this.selected_bg_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_bg_color=", Internal.sanitize(this.unselected_bg_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_icon_color=", Internal.sanitize(this.selected_icon_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_icon_color=", Internal.sanitize(this.unselected_icon_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Badge{", "}", null, 56);
        }

        public Badge() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Badge(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon_url = str;
            this.selected_bg_color = str2;
            this.unselected_bg_color = str3;
            this.selected_icon_color = str4;
            this.unselected_icon_color = str5;
        }
    }
}
