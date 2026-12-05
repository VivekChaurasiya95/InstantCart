package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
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
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bO\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u000buvwxyz{|}~\u007fB¹\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u0017\u0012\b\b\u0002\u0010\"\u001a\u00020\u0017\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\u0006\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00100\u001a\u00020\u0006\u0012\b\b\u0002\u00102\u001a\u000201¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u00107R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b<\u0010;R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b@\u0010?R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\bG\u0010?R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010Q\u001a\u0004\bR\u0010SR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010T\u001a\u0004\bU\u0010VR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010Z\u001a\u0004\b[\u0010\\R\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010]\u001a\u0004\b^\u0010_R\u001a\u0010!\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010Q\u001a\u0004\b`\u0010SR\u001a\u0010\"\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010Q\u001a\u0004\ba\u0010SR\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010&\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010e\u001a\u0004\bf\u0010gR\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010)\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b)\u0010;R\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010k\u001a\u0004\bl\u0010mR\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010n\u001a\u0004\bo\u0010pR\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010q\u001a\u0004\br\u0010sR\u001a\u00100\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\bt\u0010;¨\u0006\u0080\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/squareup/wire/Message;", "", "", "rows", "columns", "", "horizontal_scroll_enabled", "should_snap", "", "item_spacing", "line_spacing", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "container_style", "view_port", "Lcom/swiggy/gandalf/widgets/v2/ScrollBar;", "scroll_bar", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "auto_scroll_config", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "separator_config", "", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "widget_border_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "ordering", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "dot_scroll_bar", "display_style", "background_asset_id", "Lcom/swiggy/gandalf/widgets/v2/PageScrollBar;", "page_scroll_bar", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnimationType;", "scroll_animation_type", "Lcom/swiggy/gandalf/widgets/v2/Asset;", "foreground_asset", "is_infinite_scroll", "Lcom/swiggy/gandalf/widgets/v2/Layout$BackgroundInfo;", "background_info", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroConfig;", "gyro_config", "Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "custom_style", "arrow_enabled", "Lokio/ByteString;", "unknownFields", "<init>", "(IIZZFFLcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;FLcom/swiggy/gandalf/widgets/v2/ScrollBar;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PageScrollBar;Lcom/swiggy/gandalf/widgets/v2/ScrollAnimationType;Lcom/swiggy/gandalf/widgets/v2/Asset;ZLcom/swiggy/gandalf/widgets/v2/Layout$BackgroundInfo;Lcom/swiggy/gandalf/widgets/v2/Layout$GyroConfig;Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;ZLokio/ByteString;)V", "I", "getRows", "()I", "getColumns", "Z", "getHorizontal_scroll_enabled", "()Z", "getShould_snap", "F", "getItem_spacing", "()F", "getLine_spacing", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getView_port", "Lcom/swiggy/gandalf/widgets/v2/ScrollBar;", "getScroll_bar", "()Lcom/swiggy/gandalf/widgets/v2/ScrollBar;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getAuto_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "getSeparator_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "getWidget_border_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "getOrdering", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "getDot_scroll_bar", "()Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "getDisplay_style", "getBackground_asset_id", "Lcom/swiggy/gandalf/widgets/v2/PageScrollBar;", "getPage_scroll_bar", "()Lcom/swiggy/gandalf/widgets/v2/PageScrollBar;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnimationType;", "getScroll_animation_type", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnimationType;", "Lcom/swiggy/gandalf/widgets/v2/Asset;", "getForeground_asset", "()Lcom/swiggy/gandalf/widgets/v2/Asset;", "Lcom/swiggy/gandalf/widgets/v2/Layout$BackgroundInfo;", "getBackground_info", "()Lcom/swiggy/gandalf/widgets/v2/Layout$BackgroundInfo;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroConfig;", "getGyro_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$GyroConfig;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "getCustom_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "getArrow_enabled", "ContainerStyle", "AutoScrollConfig", "SeparatorConfig", "WidgetBorderStyle", "CornerRadius", "Theme", "Ordering", "BackgroundInfo", "GyroConfig", "GyroScopeStyle", "CustomStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Layout extends Message {

    @NotNull
    public static final ProtoAdapter<Layout> ADAPTER = new qc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Layout.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "arrowEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final boolean arrow_enabled;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "autoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final AutoScrollConfig auto_scroll_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String background_asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$BackgroundInfo#ADAPTER", jsonName = "backgroundInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    private final BackgroundInfo background_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int columns;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CustomStyle#ADAPTER", jsonName = "customStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    private final CustomStyle custom_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String display_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DotScrollBar#ADAPTER", jsonName = "dotScrollBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final DotScrollBar dot_scroll_bar;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Asset#ADAPTER", jsonName = "foregroundAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final Asset foreground_asset;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$GyroConfig#ADAPTER", jsonName = "gyroConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    private final GyroConfig gyro_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "horizontalScrollEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean horizontal_scroll_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isInfiniteScroll", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final boolean is_infinite_scroll;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float item_spacing;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "lineSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float line_spacing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Ordering#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final Ordering ordering;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PageScrollBar#ADAPTER", jsonName = "pageScrollBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final PageScrollBar page_scroll_bar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int rows;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnimationType#ADAPTER", jsonName = "scrollAnimationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final ScrollAnimationType scroll_animation_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollBar#ADAPTER", jsonName = "scrollBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final ScrollBar scroll_bar;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig#ADAPTER", jsonName = "separatorConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final SeparatorConfig separator_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "shouldSnap", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean should_snap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "viewPort", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final float view_port;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$WidgetBorderStyle#ADAPTER", jsonName = "widgetBorderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final WidgetBorderStyle widget_border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Padding widget_padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Theme widget_theme;

    public /* synthetic */ Layout(int i2, int i3, boolean z, boolean z2, float f2, float f3, Padding padding, ContainerStyle containerStyle, float f4, ScrollBar scrollBar, AutoScrollConfig autoScrollConfig, SeparatorConfig separatorConfig, String str, WidgetBorderStyle widgetBorderStyle, Theme theme, Ordering ordering, DotScrollBar dotScrollBar, String str2, String str3, PageScrollBar pageScrollBar, ScrollAnimationType scrollAnimationType, Asset asset, boolean z3, BackgroundInfo backgroundInfo, GyroConfig gyroConfig, CustomStyle customStyle, boolean z4, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? false : z2, (i4 & 16) != 0 ? 0.0f : f2, (i4 & 32) != 0 ? 0.0f : f3, (i4 & 64) != 0 ? null : padding, (i4 & 128) != 0 ? null : containerStyle, (i4 & 256) == 0 ? f4 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i4 & 512) != 0 ? null : scrollBar, (i4 & 1024) != 0 ? null : autoScrollConfig, (i4 & Barcode.FORMAT_PDF417) != 0 ? null : separatorConfig, (i4 & 4096) != 0 ? "" : str, (i4 & 8192) != 0 ? null : widgetBorderStyle, (i4 & 16384) != 0 ? null : theme, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? Ordering.ORDERING_INVALID.INSTANCE : ordering, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : dotScrollBar, (i4 & 131072) != 0 ? "" : str2, (i4 & 262144) == 0 ? str3 : "", (i4 & 524288) != 0 ? null : pageScrollBar, (i4 & 1048576) != 0 ? ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID.INSTANCE : scrollAnimationType, (i4 & 2097152) != 0 ? null : asset, (i4 & 4194304) != 0 ? false : z3, (i4 & 8388608) != 0 ? null : backgroundInfo, (i4 & 16777216) != 0 ? null : gyroConfig, (i4 & 33554432) != 0 ? null : customStyle, (i4 & 67108864) != 0 ? false : z4, (i4 & 134217728) != 0 ? ByteString.f88811d : byteString);
    }

    public static Layout a(Layout layout, Padding padding, ContainerStyle containerStyle, ScrollBar scrollBar, AutoScrollConfig autoScrollConfig, SeparatorConfig separatorConfig, WidgetBorderStyle widgetBorderStyle, Theme theme, DotScrollBar dotScrollBar, PageScrollBar pageScrollBar, Asset asset, BackgroundInfo backgroundInfo, GyroConfig gyroConfig, CustomStyle customStyle, ByteString byteString, int i2) {
        int i3 = layout.rows;
        int i4 = layout.columns;
        boolean z = layout.horizontal_scroll_enabled;
        boolean z2 = layout.should_snap;
        float f2 = layout.item_spacing;
        float f3 = layout.line_spacing;
        Padding padding2 = (i2 & 64) != 0 ? layout.widget_padding : padding;
        ContainerStyle containerStyle2 = (i2 & 128) != 0 ? layout.container_style : containerStyle;
        float f4 = layout.view_port;
        ScrollBar scrollBar2 = (i2 & 512) != 0 ? layout.scroll_bar : scrollBar;
        AutoScrollConfig autoScrollConfig2 = (i2 & 1024) != 0 ? layout.auto_scroll_config : autoScrollConfig;
        SeparatorConfig separatorConfig2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? layout.separator_config : separatorConfig;
        String str = layout.background_color;
        WidgetBorderStyle widgetBorderStyle2 = (i2 & 8192) != 0 ? layout.widget_border_style : widgetBorderStyle;
        Theme theme2 = (i2 & 16384) != 0 ? layout.widget_theme : theme;
        Ordering ordering = layout.ordering;
        DotScrollBar dotScrollBar2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? layout.dot_scroll_bar : dotScrollBar;
        String str2 = layout.display_style;
        String str3 = layout.background_asset_id;
        PageScrollBar pageScrollBar2 = (i2 & 524288) != 0 ? layout.page_scroll_bar : pageScrollBar;
        ScrollAnimationType scrollAnimationType = layout.scroll_animation_type;
        Asset asset2 = (i2 & 2097152) != 0 ? layout.foreground_asset : asset;
        boolean z3 = layout.is_infinite_scroll;
        BackgroundInfo backgroundInfo2 = (i2 & 8388608) != 0 ? layout.background_info : backgroundInfo;
        GyroConfig gyroConfig2 = (i2 & 16777216) != 0 ? layout.gyro_config : gyroConfig;
        CustomStyle customStyle2 = (i2 & 33554432) != 0 ? layout.custom_style : customStyle;
        boolean z4 = layout.arrow_enabled;
        ByteString byteStringUnknownFields = (i2 & 134217728) != 0 ? layout.unknownFields() : byteString;
        layout.getClass();
        return new Layout(i3, i4, z, z2, f2, f3, padding2, containerStyle2, f4, scrollBar2, autoScrollConfig2, separatorConfig2, str, widgetBorderStyle2, theme2, ordering, dotScrollBar2, str2, str3, pageScrollBar2, scrollAnimationType, asset2, z3, backgroundInfo2, gyroConfig2, customStyle2, z4, byteStringUnknownFields);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Layout)) {
            return false;
        }
        Layout layout = (Layout) obj;
        return Intrinsics.e(unknownFields(), layout.unknownFields()) && this.rows == layout.rows && this.columns == layout.columns && this.horizontal_scroll_enabled == layout.horizontal_scroll_enabled && this.should_snap == layout.should_snap && this.item_spacing == layout.item_spacing && this.line_spacing == layout.line_spacing && Intrinsics.e(this.widget_padding, layout.widget_padding) && Intrinsics.e(this.container_style, layout.container_style) && this.view_port == layout.view_port && Intrinsics.e(this.scroll_bar, layout.scroll_bar) && Intrinsics.e(this.auto_scroll_config, layout.auto_scroll_config) && Intrinsics.e(this.separator_config, layout.separator_config) && Intrinsics.e(this.background_color, layout.background_color) && Intrinsics.e(this.widget_border_style, layout.widget_border_style) && Intrinsics.e(this.widget_theme, layout.widget_theme) && Intrinsics.e(this.ordering, layout.ordering) && Intrinsics.e(this.dot_scroll_bar, layout.dot_scroll_bar) && Intrinsics.e(this.display_style, layout.display_style) && Intrinsics.e(this.background_asset_id, layout.background_asset_id) && Intrinsics.e(this.page_scroll_bar, layout.page_scroll_bar) && Intrinsics.e(this.scroll_animation_type, layout.scroll_animation_type) && Intrinsics.e(this.foreground_asset, layout.foreground_asset) && this.is_infinite_scroll == layout.is_infinite_scroll && Intrinsics.e(this.background_info, layout.background_info) && Intrinsics.e(this.gyro_config, layout.gyro_config) && Intrinsics.e(this.custom_style, layout.custom_style) && this.arrow_enabled == layout.arrow_enabled;
    }

    public final boolean getArrow_enabled() {
        return this.arrow_enabled;
    }

    public final AutoScrollConfig getAuto_scroll_config() {
        return this.auto_scroll_config;
    }

    @NotNull
    public final String getBackground_asset_id() {
        return this.background_asset_id;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final BackgroundInfo getBackground_info() {
        return this.background_info;
    }

    public final int getColumns() {
        return this.columns;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final CustomStyle getCustom_style() {
        return this.custom_style;
    }

    @NotNull
    public final String getDisplay_style() {
        return this.display_style;
    }

    public final DotScrollBar getDot_scroll_bar() {
        return this.dot_scroll_bar;
    }

    public final Asset getForeground_asset() {
        return this.foreground_asset;
    }

    public final GyroConfig getGyro_config() {
        return this.gyro_config;
    }

    public final boolean getHorizontal_scroll_enabled() {
        return this.horizontal_scroll_enabled;
    }

    public final float getItem_spacing() {
        return this.item_spacing;
    }

    public final float getLine_spacing() {
        return this.line_spacing;
    }

    @NotNull
    public final Ordering getOrdering() {
        return this.ordering;
    }

    public final PageScrollBar getPage_scroll_bar() {
        return this.page_scroll_bar;
    }

    public final int getRows() {
        return this.rows;
    }

    @NotNull
    public final ScrollAnimationType getScroll_animation_type() {
        return this.scroll_animation_type;
    }

    public final ScrollBar getScroll_bar() {
        return this.scroll_bar;
    }

    public final SeparatorConfig getSeparator_config() {
        return this.separator_config;
    }

    public final boolean getShould_snap() {
        return this.should_snap;
    }

    public final float getView_port() {
        return this.view_port;
    }

    public final WidgetBorderStyle getWidget_border_style() {
        return this.widget_border_style;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.appcompat.widget.a1.c(this.line_spacing, androidx.appcompat.widget.a1.c(this.item_spacing, defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.columns, androidx.camera.camera2.internal.l.b(this.rows, unknownFields().hashCode() * 37, 37), 37), 37, this.horizontal_scroll_enabled), 37, this.should_snap), 37), 37);
        Padding padding = this.widget_padding;
        int iHashCode = (iC + (padding != null ? padding.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iC2 = androidx.appcompat.widget.a1.c(this.view_port, (iHashCode + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37, 37);
        ScrollBar scrollBar = this.scroll_bar;
        int iHashCode2 = (iC2 + (scrollBar != null ? scrollBar.hashCode() : 0)) * 37;
        AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        int iHashCode3 = (iHashCode2 + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37;
        SeparatorConfig separatorConfig = this.separator_config;
        int iB = defpackage.w.b((iHashCode3 + (separatorConfig != null ? separatorConfig.hashCode() : 0)) * 37, 37, this.background_color);
        WidgetBorderStyle widgetBorderStyle = this.widget_border_style;
        int iHashCode4 = (iB + (widgetBorderStyle != null ? widgetBorderStyle.hashCode() : 0)) * 37;
        Theme theme = this.widget_theme;
        int iHashCode5 = (this.ordering.hashCode() + ((iHashCode4 + (theme != null ? theme.hashCode() : 0)) * 37)) * 37;
        DotScrollBar dotScrollBar = this.dot_scroll_bar;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode5 + (dotScrollBar != null ? dotScrollBar.hashCode() : 0)) * 37, 37, this.display_style), 37, this.background_asset_id);
        PageScrollBar pageScrollBar = this.page_scroll_bar;
        int iHashCode6 = (this.scroll_animation_type.hashCode() + ((iB2 + (pageScrollBar != null ? pageScrollBar.hashCode() : 0)) * 37)) * 37;
        Asset asset = this.foreground_asset;
        int iC3 = defpackage.w.c((iHashCode6 + (asset != null ? asset.hashCode() : 0)) * 37, 37, this.is_infinite_scroll);
        BackgroundInfo backgroundInfo = this.background_info;
        int iHashCode7 = (iC3 + (backgroundInfo != null ? backgroundInfo.hashCode() : 0)) * 37;
        GyroConfig gyroConfig = this.gyro_config;
        int iHashCode8 = (iHashCode7 + (gyroConfig != null ? gyroConfig.hashCode() : 0)) * 37;
        CustomStyle customStyle = this.custom_style;
        int iHashCode9 = Boolean.hashCode(this.arrow_enabled) + ((iHashCode8 + (customStyle != null ? customStyle.hashCode() : 0)) * 37);
        this.hashCode = iHashCode9;
        return iHashCode9;
    }

    /* JADX INFO: renamed from: is_infinite_scroll, reason: from getter */
    public final boolean getIs_infinite_scroll() {
        return this.is_infinite_scroll;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.rows, "rows=", arrayList);
        com.appsflyer.internal.k.q(this.columns, "columns=", arrayList);
        com.appsflyer.internal.k.y("horizontal_scroll_enabled=", arrayList, this.horizontal_scroll_enabled);
        com.appsflyer.internal.k.y("should_snap=", arrayList, this.should_snap);
        com.google.android.gms.internal.ads.a.p("item_spacing=", this.item_spacing, arrayList);
        com.google.android.gms.internal.ads.a.p("line_spacing=", this.line_spacing, arrayList);
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            arrayList.add("container_style=" + containerStyle);
        }
        com.google.android.gms.internal.ads.a.p("view_port=", this.view_port, arrayList);
        ScrollBar scrollBar = this.scroll_bar;
        if (scrollBar != null) {
            arrayList.add("scroll_bar=" + scrollBar);
        }
        AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        if (autoScrollConfig != null) {
            arrayList.add("auto_scroll_config=" + autoScrollConfig);
        }
        SeparatorConfig separatorConfig = this.separator_config;
        if (separatorConfig != null) {
            arrayList.add("separator_config=" + separatorConfig);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        WidgetBorderStyle widgetBorderStyle = this.widget_border_style;
        if (widgetBorderStyle != null) {
            arrayList.add("widget_border_style=" + widgetBorderStyle);
        }
        Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        arrayList.add("ordering=" + this.ordering);
        DotScrollBar dotScrollBar = this.dot_scroll_bar;
        if (dotScrollBar != null) {
            arrayList.add("dot_scroll_bar=" + dotScrollBar);
        }
        com.google.android.gms.internal.ads.a.v("display_style=", Internal.sanitize(this.display_style), arrayList);
        com.google.android.gms.internal.ads.a.v("background_asset_id=", Internal.sanitize(this.background_asset_id), arrayList);
        PageScrollBar pageScrollBar = this.page_scroll_bar;
        if (pageScrollBar != null) {
            arrayList.add("page_scroll_bar=" + pageScrollBar);
        }
        arrayList.add("scroll_animation_type=" + this.scroll_animation_type);
        Asset asset = this.foreground_asset;
        if (asset != null) {
            arrayList.add("foreground_asset=" + asset);
        }
        com.appsflyer.internal.k.y("is_infinite_scroll=", arrayList, this.is_infinite_scroll);
        BackgroundInfo backgroundInfo = this.background_info;
        if (backgroundInfo != null) {
            arrayList.add("background_info=" + backgroundInfo);
        }
        GyroConfig gyroConfig = this.gyro_config;
        if (gyroConfig != null) {
            arrayList.add("gyro_config=" + gyroConfig);
        }
        CustomStyle customStyle = this.custom_style;
        if (customStyle != null) {
            arrayList.add("custom_style=" + customStyle);
        }
        com.appsflyer.internal.k.y("arrow_enabled=", arrayList, this.arrow_enabled);
        return CollectionsKt.b0(arrayList, ", ", "Layout{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "default_mode", "dark_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "getDefault_mode", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "getDark_mode", "ThemeInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Theme extends Message {

        @NotNull
        public static final ProtoAdapter<Theme> ADAPTER = new zc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Theme.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.Theme", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo#ADAPTER", jsonName = "darkMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final ThemeInfo dark_mode;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo#ADAPTER", jsonName = "defaultMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final ThemeInfo default_mode;

        public /* synthetic */ Theme(ThemeInfo themeInfo, ThemeInfo themeInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : themeInfo, (i2 & 2) != 0 ? null : themeInfo2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Theme)) {
                return false;
            }
            Theme theme = (Theme) obj;
            return Intrinsics.e(unknownFields(), theme.unknownFields()) && Intrinsics.e(this.default_mode, theme.default_mode) && Intrinsics.e(this.dark_mode, theme.dark_mode);
        }

        public final ThemeInfo getDark_mode() {
            return this.dark_mode;
        }

        public final ThemeInfo getDefault_mode() {
            return this.default_mode;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            ThemeInfo themeInfo = this.default_mode;
            int iHashCode2 = (iHashCode + (themeInfo != null ? themeInfo.hashCode() : 0)) * 37;
            ThemeInfo themeInfo2 = this.dark_mode;
            int iHashCode3 = iHashCode2 + (themeInfo2 != null ? themeInfo2.hashCode() : 0);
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
            ThemeInfo themeInfo = this.default_mode;
            if (themeInfo != null) {
                arrayList.add("default_mode=" + themeInfo);
            }
            ThemeInfo themeInfo2 = this.dark_mode;
            if (themeInfo2 != null) {
                arrayList.add("dark_mode=" + themeInfo2);
            }
            return CollectionsKt.b0(arrayList, ", ", "Theme{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "Lcom/squareup/wire/Message;", "", "", "background_colour", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", CollectionLinkProcessor.THEME, "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "theme_variant", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_colour", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "getTheme_variant", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "ThemeType", "ThemeVariant", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class ThemeInfo extends Message {

            @NotNull
            public static final ProtoAdapter<ThemeInfo> ADAPTER = new ad(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.Theme.ThemeInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String background_colour;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo$ThemeType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final ThemeType theme;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo$ThemeVariant#ADAPTER", jsonName = "themeVariant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final ThemeVariant theme_variant;

            public /* synthetic */ ThemeInfo(String str, ThemeType themeType, ThemeVariant themeVariant, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i2 & 4) != 0 ? ThemeVariant.THEME_VARIANT_INVALID.INSTANCE : themeVariant, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static ThemeInfo a(ThemeInfo themeInfo, ByteString byteString) {
                String str = themeInfo.background_colour;
                ThemeType themeType = themeInfo.theme;
                ThemeVariant themeVariant = themeInfo.theme_variant;
                themeInfo.getClass();
                return new ThemeInfo(str, themeType, themeVariant, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ThemeInfo)) {
                    return false;
                }
                ThemeInfo themeInfo = (ThemeInfo) obj;
                return Intrinsics.e(unknownFields(), themeInfo.unknownFields()) && Intrinsics.e(this.background_colour, themeInfo.background_colour) && Intrinsics.e(this.theme, themeInfo.theme) && Intrinsics.e(this.theme_variant, themeInfo.theme_variant);
            }

            @NotNull
            public final String getBackground_colour() {
                return this.background_colour;
            }

            @NotNull
            public final ThemeType getTheme() {
                return this.theme;
            }

            @NotNull
            public final ThemeVariant getTheme_variant() {
                return this.theme_variant;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.theme_variant.hashCode() + ((this.theme.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.background_colour)) * 37);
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
                com.google.android.gms.internal.ads.a.v("background_colour=", Internal.sanitize(this.background_colour), arrayList);
                arrayList.add("theme=" + this.theme);
                arrayList.add("theme_variant=" + this.theme_variant);
                return CollectionsKt.b0(arrayList, ", ", "ThemeInfo{", "}", null, 56);
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_TYPE_INVALID", "THEME_TYPE_LIGHT", "THEME_TYPE_DARK", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$THEME_TYPE_DARK;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$THEME_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$THEME_TYPE_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static abstract class ThemeType implements WireEnum {

                @NotNull
                public static final ProtoAdapter<ThemeType> ADAPTER = new bd(kotlin.jvm.internal.q.a(ThemeType.class), Syntax.PROTO_3, THEME_TYPE_INVALID.INSTANCE);

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f26758a;

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$THEME_TYPE_DARK;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class THEME_TYPE_DARK extends ThemeType {

                    @NotNull
                    public static final THEME_TYPE_DARK INSTANCE = new THEME_TYPE_DARK();

                    private THEME_TYPE_DARK() {
                        super(2, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof THEME_TYPE_DARK);
                    }

                    public final int hashCode() {
                        return 1355845213;
                    }

                    public final String toString() {
                        return "THEME_TYPE_DARK";
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$THEME_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class THEME_TYPE_INVALID extends ThemeType {

                    @NotNull
                    public static final THEME_TYPE_INVALID INSTANCE = new THEME_TYPE_INVALID();

                    private THEME_TYPE_INVALID() {
                        super(0, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof THEME_TYPE_INVALID);
                    }

                    public final int hashCode() {
                        return -1664476784;
                    }

                    public final String toString() {
                        return "THEME_TYPE_INVALID";
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$THEME_TYPE_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class THEME_TYPE_LIGHT extends ThemeType {

                    @NotNull
                    public static final THEME_TYPE_LIGHT INSTANCE = new THEME_TYPE_LIGHT();

                    private THEME_TYPE_LIGHT() {
                        super(1, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof THEME_TYPE_LIGHT);
                    }

                    public final int hashCode() {
                        return -910855441;
                    }

                    public final String toString() {
                        return "THEME_TYPE_LIGHT";
                    }
                }

                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class Unrecognized extends ThemeType {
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

                    @Override // com.swiggy.gandalf.widgets.v2.Layout.Theme.ThemeInfo.ThemeType, com.squareup.wire.WireEnum
                    /* JADX INFO: renamed from: getValue, reason: from getter */
                    public final int getF26716a() {
                        return this.b;
                    }

                    public final int hashCode() {
                        return Integer.hashCode(this.b);
                    }

                    public final String toString() {
                        return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                    }
                }

                private ThemeType(int i2) {
                    this.f26758a = i2;
                }

                @NotNull
                public static final ThemeType fromValue(int i2) {
                    if (i2 == 0) {
                        return THEME_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 != 1) {
                        return i2 != 2 ? new Unrecognized(i2) : THEME_TYPE_DARK.INSTANCE;
                    }
                    return THEME_TYPE_LIGHT.INSTANCE;
                }

                @Override // com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public int getF26716a() {
                    return this.f26758a;
                }

                public /* synthetic */ ThemeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(i2);
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_VARIANT_INVALID", "THEME_VARIANT_DEFAULT", "THEME_VARIANT_GOURMET", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$THEME_VARIANT_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$THEME_VARIANT_GOURMET;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$THEME_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static abstract class ThemeVariant implements WireEnum {

                @NotNull
                public static final ProtoAdapter<ThemeVariant> ADAPTER = new cd(kotlin.jvm.internal.q.a(ThemeVariant.class), Syntax.PROTO_3, THEME_VARIANT_INVALID.INSTANCE);

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f26759a;

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$THEME_VARIANT_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class THEME_VARIANT_DEFAULT extends ThemeVariant {

                    @NotNull
                    public static final THEME_VARIANT_DEFAULT INSTANCE = new THEME_VARIANT_DEFAULT();

                    private THEME_VARIANT_DEFAULT() {
                        super(1, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof THEME_VARIANT_DEFAULT);
                    }

                    public final int hashCode() {
                        return 400678844;
                    }

                    public final String toString() {
                        return "THEME_VARIANT_DEFAULT";
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$THEME_VARIANT_GOURMET;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class THEME_VARIANT_GOURMET extends ThemeVariant {

                    @NotNull
                    public static final THEME_VARIANT_GOURMET INSTANCE = new THEME_VARIANT_GOURMET();

                    private THEME_VARIANT_GOURMET() {
                        super(2, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof THEME_VARIANT_GOURMET);
                    }

                    public final int hashCode() {
                        return -931134542;
                    }

                    public final String toString() {
                        return "THEME_VARIANT_GOURMET";
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$THEME_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class THEME_VARIANT_INVALID extends ThemeVariant {

                    @NotNull
                    public static final THEME_VARIANT_INVALID INSTANCE = new THEME_VARIANT_INVALID();

                    private THEME_VARIANT_INVALID() {
                        super(0, null);
                    }

                    public final boolean equals(Object obj) {
                        return this == obj || (obj instanceof THEME_VARIANT_INVALID);
                    }

                    public final int hashCode() {
                        return 815659890;
                    }

                    public final String toString() {
                        return "THEME_VARIANT_INVALID";
                    }
                }

                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class Unrecognized extends ThemeVariant {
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

                    @Override // com.swiggy.gandalf.widgets.v2.Layout.Theme.ThemeInfo.ThemeVariant, com.squareup.wire.WireEnum
                    /* JADX INFO: renamed from: getValue, reason: from getter */
                    public final int getF26716a() {
                        return this.b;
                    }

                    public final int hashCode() {
                        return Integer.hashCode(this.b);
                    }

                    public final String toString() {
                        return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                    }
                }

                private ThemeVariant(int i2) {
                    this.f26759a = i2;
                }

                @NotNull
                public static final ThemeVariant fromValue(int i2) {
                    if (i2 == 0) {
                        return THEME_VARIANT_INVALID.INSTANCE;
                    }
                    if (i2 != 1) {
                        return i2 != 2 ? new Unrecognized(i2) : THEME_VARIANT_GOURMET.INSTANCE;
                    }
                    return THEME_VARIANT_DEFAULT.INSTANCE;
                }

                @Override // com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public int getF26716a() {
                    return this.f26759a;
                }

                public /* synthetic */ ThemeVariant(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(i2);
                }
            }

            public ThemeInfo() {
                this(null, null, null, null, 15, null);
            }

            public ThemeInfo(@NotNull String str, @NotNull ThemeType themeType, @NotNull ThemeVariant themeVariant, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.background_colour = str;
                this.theme = themeType;
                this.theme_variant = themeVariant;
            }
        }

        public Theme() {
            this(null, null, null, 7, null);
        }

        public Theme(ThemeInfo themeInfo, ThemeInfo themeInfo2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.default_mode = themeInfo;
            this.dark_mode = themeInfo2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0004\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/squareup/wire/Message;", "", "", "is_scroll_enabled", "", "auto_scroll_duration", "auto_scroll_reset_duration", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "auto_scroll_type", "Lokio/ByteString;", "unknownFields", "<init>", "(ZIILcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;Lokio/ByteString;)V", "Z", "()Z", "I", "getAuto_scroll_duration", "()I", "getAuto_scroll_reset_duration", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "getAuto_scroll_type", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "AutoScrollType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AutoScrollConfig extends Message {

        @NotNull
        public static final ProtoAdapter<AutoScrollConfig> ADAPTER = new oc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AutoScrollConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.AutoScrollConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoScrollDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int auto_scroll_duration;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoScrollResetDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int auto_scroll_reset_duration;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig$AutoScrollType#ADAPTER", jsonName = "autoScrollType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final AutoScrollType auto_scroll_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isScrollEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_scroll_enabled;

        public /* synthetic */ AutoScrollConfig(boolean z, int i2, int i3, AutoScrollType autoScrollType, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE : autoScrollType, (i4 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static AutoScrollConfig a(AutoScrollConfig autoScrollConfig, ByteString byteString) {
            boolean z = autoScrollConfig.is_scroll_enabled;
            int i2 = autoScrollConfig.auto_scroll_duration;
            int i3 = autoScrollConfig.auto_scroll_reset_duration;
            AutoScrollType autoScrollType = autoScrollConfig.auto_scroll_type;
            autoScrollConfig.getClass();
            return new AutoScrollConfig(z, i2, i3, autoScrollType, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AutoScrollConfig)) {
                return false;
            }
            AutoScrollConfig autoScrollConfig = (AutoScrollConfig) obj;
            return Intrinsics.e(unknownFields(), autoScrollConfig.unknownFields()) && this.is_scroll_enabled == autoScrollConfig.is_scroll_enabled && this.auto_scroll_duration == autoScrollConfig.auto_scroll_duration && this.auto_scroll_reset_duration == autoScrollConfig.auto_scroll_reset_duration && Intrinsics.e(this.auto_scroll_type, autoScrollConfig.auto_scroll_type);
        }

        public final int getAuto_scroll_duration() {
            return this.auto_scroll_duration;
        }

        public final int getAuto_scroll_reset_duration() {
            return this.auto_scroll_reset_duration;
        }

        @NotNull
        public final AutoScrollType getAuto_scroll_type() {
            return this.auto_scroll_type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.auto_scroll_type.hashCode() + androidx.camera.camera2.internal.l.b(this.auto_scroll_reset_duration, androidx.camera.camera2.internal.l.b(this.auto_scroll_duration, defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_scroll_enabled), 37), 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_scroll_enabled, reason: from getter */
        public final boolean getIs_scroll_enabled() {
            return this.is_scroll_enabled;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_scroll_enabled=", arrayList, this.is_scroll_enabled);
            com.appsflyer.internal.k.q(this.auto_scroll_duration, "auto_scroll_duration=", arrayList);
            com.appsflyer.internal.k.q(this.auto_scroll_reset_duration, "auto_scroll_reset_duration=", arrayList);
            arrayList.add("auto_scroll_type=" + this.auto_scroll_type);
            return CollectionsKt.b0(arrayList, ", ", "AutoScrollConfig{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "AUTO_SCROLL_TYPE_INVALID", "AUTO_SCROLL_TYPE_STATIC", "AUTO_SCROLL_TYPE_DYNAMIC", "AUTO_SCROLL_TYPE_CONTINUOUS", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_CONTINUOUS;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_DYNAMIC;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_STATIC;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class AutoScrollType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<AutoScrollType> ADAPTER = new nc(kotlin.jvm.internal.q.a(AutoScrollType.class), Syntax.PROTO_3, AUTO_SCROLL_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26755a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_CONTINUOUS;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class AUTO_SCROLL_TYPE_CONTINUOUS extends AutoScrollType {

                @NotNull
                public static final AUTO_SCROLL_TYPE_CONTINUOUS INSTANCE = new AUTO_SCROLL_TYPE_CONTINUOUS();

                private AUTO_SCROLL_TYPE_CONTINUOUS() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof AUTO_SCROLL_TYPE_CONTINUOUS);
                }

                public final int hashCode() {
                    return -1153814007;
                }

                public final String toString() {
                    return "AUTO_SCROLL_TYPE_CONTINUOUS";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_DYNAMIC;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class AUTO_SCROLL_TYPE_DYNAMIC extends AutoScrollType {

                @NotNull
                public static final AUTO_SCROLL_TYPE_DYNAMIC INSTANCE = new AUTO_SCROLL_TYPE_DYNAMIC();

                private AUTO_SCROLL_TYPE_DYNAMIC() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof AUTO_SCROLL_TYPE_DYNAMIC);
                }

                public final int hashCode() {
                    return -52106395;
                }

                public final String toString() {
                    return "AUTO_SCROLL_TYPE_DYNAMIC";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class AUTO_SCROLL_TYPE_INVALID extends AutoScrollType {

                @NotNull
                public static final AUTO_SCROLL_TYPE_INVALID INSTANCE = new AUTO_SCROLL_TYPE_INVALID();

                private AUTO_SCROLL_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof AUTO_SCROLL_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -217088739;
                }

                public final String toString() {
                    return "AUTO_SCROLL_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$AUTO_SCROLL_TYPE_STATIC;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class AUTO_SCROLL_TYPE_STATIC extends AutoScrollType {

                @NotNull
                public static final AUTO_SCROLL_TYPE_STATIC INSTANCE = new AUTO_SCROLL_TYPE_STATIC();

                private AUTO_SCROLL_TYPE_STATIC() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof AUTO_SCROLL_TYPE_STATIC);
                }

                public final int hashCode() {
                    return 7127656;
                }

                public final String toString() {
                    return "AUTO_SCROLL_TYPE_STATIC";
                }
            }

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static AutoScrollType a(int i2) {
                    if (i2 == 0) {
                        return AUTO_SCROLL_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return AUTO_SCROLL_TYPE_STATIC.INSTANCE;
                    }
                    if (i2 != 2) {
                        return i2 != 3 ? new Unrecognized(i2) : AUTO_SCROLL_TYPE_CONTINUOUS.INSTANCE;
                    }
                    return AUTO_SCROLL_TYPE_DYNAMIC.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends AutoScrollType {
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

                @Override // com.swiggy.gandalf.widgets.v2.Layout.AutoScrollConfig.AutoScrollType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26716a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private AutoScrollType(int i2) {
                this.f26755a = i2;
            }

            @NotNull
            public static final AutoScrollType fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26716a() {
                return this.f26755a;
            }

            public /* synthetic */ AutoScrollType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public AutoScrollConfig() {
            this(false, 0, 0, null, null, 31, null);
        }

        public AutoScrollConfig(boolean z, int i2, int i3, @NotNull AutoScrollType autoScrollType, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_scroll_enabled = z;
            this.auto_scroll_duration = i2;
            this.auto_scroll_reset_duration = i3;
            this.auto_scroll_type = autoScrollType;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GYRO_SCOPE_STYLE_INVALID", "GYRO_SCOPE_STYLE_HORIZONTAL", "GYRO_SCOPE_STYLE_VERTICAL", "GYRO_SCOPE_STYLE_BOTH", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_BOTH;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class GyroScopeStyle implements WireEnum {

        @NotNull
        public static final ProtoAdapter<GyroScopeStyle> ADAPTER = new vc(kotlin.jvm.internal.q.a(GyroScopeStyle.class), Syntax.PROTO_3, GYRO_SCOPE_STYLE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26756a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static GyroScopeStyle a(int i2) {
                if (i2 == 0) {
                    return GYRO_SCOPE_STYLE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return GYRO_SCOPE_STYLE_HORIZONTAL.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : GYRO_SCOPE_STYLE_BOTH.INSTANCE;
                }
                return GYRO_SCOPE_STYLE_VERTICAL.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_BOTH;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_BOTH extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_BOTH INSTANCE = new GYRO_SCOPE_STYLE_BOTH();

            private GYRO_SCOPE_STYLE_BOTH() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_BOTH);
            }

            public final int hashCode() {
                return 756176265;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_BOTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_HORIZONTAL extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_HORIZONTAL INSTANCE = new GYRO_SCOPE_STYLE_HORIZONTAL();

            private GYRO_SCOPE_STYLE_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_HORIZONTAL);
            }

            public final int hashCode() {
                return 358806572;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_INVALID extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_INVALID INSTANCE = new GYRO_SCOPE_STYLE_INVALID();

            private GYRO_SCOPE_STYLE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_INVALID);
            }

            public final int hashCode() {
                return 2034286287;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$GYRO_SCOPE_STYLE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_VERTICAL extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_VERTICAL INSTANCE = new GYRO_SCOPE_STYLE_VERTICAL();

            private GYRO_SCOPE_STYLE_VERTICAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_VERTICAL);
            }

            public final int hashCode() {
                return 325399934;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_VERTICAL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends GyroScopeStyle {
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

            @Override // com.swiggy.gandalf.widgets.v2.Layout.GyroScopeStyle, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26716a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private GyroScopeStyle(int i2) {
            this.f26756a = i2;
        }

        @NotNull
        public static final GyroScopeStyle fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26716a() {
            return this.f26756a;
        }

        public /* synthetic */ GyroScopeStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ORDERING_INVALID", "ORDERING_ROW_WISE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering$ORDERING_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering$ORDERING_ROW_WISE;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Ordering implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Ordering> ADAPTER = new wc(kotlin.jvm.internal.q.a(Ordering.class), Syntax.PROTO_3, ORDERING_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26757a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering$ORDERING_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ORDERING_INVALID extends Ordering {

            @NotNull
            public static final ORDERING_INVALID INSTANCE = new ORDERING_INVALID();

            private ORDERING_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ORDERING_INVALID);
            }

            public final int hashCode() {
                return 928958373;
            }

            public final String toString() {
                return "ORDERING_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering$ORDERING_ROW_WISE;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ORDERING_ROW_WISE extends Ordering {

            @NotNull
            public static final ORDERING_ROW_WISE INSTANCE = new ORDERING_ROW_WISE();

            private ORDERING_ROW_WISE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ORDERING_ROW_WISE);
            }

            public final int hashCode() {
                return -1817470981;
            }

            public final String toString() {
                return "ORDERING_ROW_WISE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Ordering;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Ordering {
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

            @Override // com.swiggy.gandalf.widgets.v2.Layout.Ordering, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26716a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Ordering(int i2) {
            this.f26757a = i2;
        }

        @NotNull
        public static final Ordering fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : ORDERING_ROW_WISE.INSTANCE;
            }
            return ORDERING_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26716a() {
            return this.f26757a;
        }

        public /* synthetic */ Ordering(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Layout() {
        this(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
    }

    public Layout(int i2, int i3, boolean z, boolean z2, float f2, float f3, Padding padding, ContainerStyle containerStyle, float f4, ScrollBar scrollBar, AutoScrollConfig autoScrollConfig, SeparatorConfig separatorConfig, @NotNull String str, WidgetBorderStyle widgetBorderStyle, Theme theme, @NotNull Ordering ordering, DotScrollBar dotScrollBar, @NotNull String str2, @NotNull String str3, PageScrollBar pageScrollBar, @NotNull ScrollAnimationType scrollAnimationType, Asset asset, boolean z3, BackgroundInfo backgroundInfo, GyroConfig gyroConfig, CustomStyle customStyle, boolean z4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.rows = i2;
        this.columns = i3;
        this.horizontal_scroll_enabled = z;
        this.should_snap = z2;
        this.item_spacing = f2;
        this.line_spacing = f3;
        this.widget_padding = padding;
        this.container_style = containerStyle;
        this.view_port = f4;
        this.scroll_bar = scrollBar;
        this.auto_scroll_config = autoScrollConfig;
        this.separator_config = separatorConfig;
        this.background_color = str;
        this.widget_border_style = widgetBorderStyle;
        this.widget_theme = theme;
        this.ordering = ordering;
        this.dot_scroll_bar = dotScrollBar;
        this.display_style = str2;
        this.background_asset_id = str3;
        this.page_scroll_bar = pageScrollBar;
        this.scroll_animation_type = scrollAnimationType;
        this.foreground_asset = asset;
        this.is_infinite_scroll = z3;
        this.background_info = backgroundInfo;
        this.gyro_config = gyroConfig;
        this.custom_style = customStyle;
        this.arrow_enabled = z4;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016BK\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0004\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "Lcom/squareup/wire/Message;", "", "", "is_separator_visible", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", ComposeSessionReplayConstants.CSS.TOP, "bottom", "left", ComposeSessionReplayConstants.CSS.RIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(ZLcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Lokio/ByteString;)V", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "getTop", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "getBottom", "getLeft", "getRight", "SeparatorStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SeparatorConfig extends Message {

        @NotNull
        public static final ProtoAdapter<SeparatorConfig> ADAPTER = new xc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SeparatorConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.SeparatorConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final SeparatorStyle bottom;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSeparatorVisible", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_separator_visible;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final SeparatorStyle left;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final SeparatorStyle right;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final SeparatorStyle top;

        public /* synthetic */ SeparatorConfig(boolean z, SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2, SeparatorStyle separatorStyle3, SeparatorStyle separatorStyle4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : separatorStyle, (i2 & 4) != 0 ? null : separatorStyle2, (i2 & 8) != 0 ? null : separatorStyle3, (i2 & 16) != 0 ? null : separatorStyle4, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static SeparatorConfig a(SeparatorConfig separatorConfig, SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2, SeparatorStyle separatorStyle3, SeparatorStyle separatorStyle4, ByteString byteString) {
            boolean z = separatorConfig.is_separator_visible;
            separatorConfig.getClass();
            return new SeparatorConfig(z, separatorStyle, separatorStyle2, separatorStyle3, separatorStyle4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SeparatorConfig)) {
                return false;
            }
            SeparatorConfig separatorConfig = (SeparatorConfig) obj;
            return Intrinsics.e(unknownFields(), separatorConfig.unknownFields()) && this.is_separator_visible == separatorConfig.is_separator_visible && Intrinsics.e(this.top, separatorConfig.top) && Intrinsics.e(this.bottom, separatorConfig.bottom) && Intrinsics.e(this.left, separatorConfig.left) && Intrinsics.e(this.right, separatorConfig.right);
        }

        public final SeparatorStyle getBottom() {
            return this.bottom;
        }

        public final SeparatorStyle getLeft() {
            return this.left;
        }

        public final SeparatorStyle getRight() {
            return this.right;
        }

        public final SeparatorStyle getTop() {
            return this.top;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_separator_visible);
            SeparatorStyle separatorStyle = this.top;
            int iHashCode = (iC + (separatorStyle != null ? separatorStyle.hashCode() : 0)) * 37;
            SeparatorStyle separatorStyle2 = this.bottom;
            int iHashCode2 = (iHashCode + (separatorStyle2 != null ? separatorStyle2.hashCode() : 0)) * 37;
            SeparatorStyle separatorStyle3 = this.left;
            int iHashCode3 = (iHashCode2 + (separatorStyle3 != null ? separatorStyle3.hashCode() : 0)) * 37;
            SeparatorStyle separatorStyle4 = this.right;
            int iHashCode4 = iHashCode3 + (separatorStyle4 != null ? separatorStyle4.hashCode() : 0);
            this.hashCode = iHashCode4;
            return iHashCode4;
        }

        /* JADX INFO: renamed from: is_separator_visible, reason: from getter */
        public final boolean getIs_separator_visible() {
            return this.is_separator_visible;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_separator_visible=", arrayList, this.is_separator_visible);
            SeparatorStyle separatorStyle = this.top;
            if (separatorStyle != null) {
                arrayList.add("top=" + separatorStyle);
            }
            SeparatorStyle separatorStyle2 = this.bottom;
            if (separatorStyle2 != null) {
                arrayList.add("bottom=" + separatorStyle2);
            }
            SeparatorStyle separatorStyle3 = this.left;
            if (separatorStyle3 != null) {
                arrayList.add("left=" + separatorStyle3);
            }
            SeparatorStyle separatorStyle4 = this.right;
            if (separatorStyle4 != null) {
                arrayList.add("right=" + separatorStyle4);
            }
            return CollectionsKt.b0(arrayList, ", ", "SeparatorConfig{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "Lcom/squareup/wire/Message;", "", "", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FLcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "F", "getHeight", "()F", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class SeparatorStyle extends Message {

            @NotNull
            public static final ProtoAdapter<SeparatorStyle> ADAPTER = new yc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SeparatorStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.SeparatorConfig.SeparatorStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final float height;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final Padding padding;

            public /* synthetic */ SeparatorStyle(String str, float f2, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? null : padding, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static SeparatorStyle a(SeparatorStyle separatorStyle, Padding padding, ByteString byteString) {
                String str = separatorStyle.color;
                float f2 = separatorStyle.height;
                separatorStyle.getClass();
                return new SeparatorStyle(str, f2, padding, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SeparatorStyle)) {
                    return false;
                }
                SeparatorStyle separatorStyle = (SeparatorStyle) obj;
                return Intrinsics.e(unknownFields(), separatorStyle.unknownFields()) && Intrinsics.e(this.color, separatorStyle.color) && this.height == separatorStyle.height && Intrinsics.e(this.padding, separatorStyle.padding);
            }

            @NotNull
            public final String getColor() {
                return this.color;
            }

            public final float getHeight() {
                return this.height;
            }

            public final Padding getPadding() {
                return this.padding;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iC = androidx.appcompat.widget.a1.c(this.height, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.color), 37);
                Padding padding = this.padding;
                int iHashCode = iC + (padding != null ? padding.hashCode() : 0);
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
                com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
                com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
                Padding padding = this.padding;
                if (padding != null) {
                    com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "SeparatorStyle{", "}", null, 56);
            }

            public SeparatorStyle() {
                this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }

            public SeparatorStyle(@NotNull String str, float f2, Padding padding, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.color = str;
                this.height = f2;
                this.padding = padding;
            }
        }

        public SeparatorConfig() {
            this(false, null, null, null, null, null, 63, null);
        }

        public SeparatorConfig(boolean z, SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2, SeparatorStyle separatorStyle3, SeparatorStyle separatorStyle4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_separator_visible = z;
            this.top = separatorStyle;
            this.bottom = separatorStyle2;
            this.left = separatorStyle3;
            this.right = separatorStyle4;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$BackgroundInfo;", "Lcom/squareup/wire/Message;", "", "", "fetch_asset_from_child", "enable_blur", "", "opacity", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "media_config", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZFLcom/swiggy/gandalf/widgets/v2/MediaConfig;Lokio/ByteString;)V", "Z", "getFetch_asset_from_child", "()Z", "getEnable_blur", "F", "getOpacity", "()F", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getMedia_config", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BackgroundInfo extends Message {

        @NotNull
        public static final ProtoAdapter<BackgroundInfo> ADAPTER = new pc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BackgroundInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.BackgroundInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableBlur", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean enable_blur;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "fetchAssetFromChild", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean fetch_asset_from_child;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", jsonName = "mediaConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final MediaConfig media_config;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final float opacity;

        public /* synthetic */ BackgroundInfo(boolean z, boolean z2, float f2, MediaConfig mediaConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 8) != 0 ? null : mediaConfig, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static BackgroundInfo a(BackgroundInfo backgroundInfo, MediaConfig mediaConfig, ByteString byteString) {
            boolean z = backgroundInfo.fetch_asset_from_child;
            boolean z2 = backgroundInfo.enable_blur;
            float f2 = backgroundInfo.opacity;
            backgroundInfo.getClass();
            return new BackgroundInfo(z, z2, f2, mediaConfig, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BackgroundInfo)) {
                return false;
            }
            BackgroundInfo backgroundInfo = (BackgroundInfo) obj;
            return Intrinsics.e(unknownFields(), backgroundInfo.unknownFields()) && this.fetch_asset_from_child == backgroundInfo.fetch_asset_from_child && this.enable_blur == backgroundInfo.enable_blur && this.opacity == backgroundInfo.opacity && Intrinsics.e(this.media_config, backgroundInfo.media_config);
        }

        public final boolean getEnable_blur() {
            return this.enable_blur;
        }

        public final boolean getFetch_asset_from_child() {
            return this.fetch_asset_from_child;
        }

        public final MediaConfig getMedia_config() {
            return this.media_config;
        }

        public final float getOpacity() {
            return this.opacity;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = androidx.appcompat.widget.a1.c(this.opacity, defpackage.w.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.fetch_asset_from_child), 37, this.enable_blur), 37);
            MediaConfig mediaConfig = this.media_config;
            int iHashCode = iC + (mediaConfig != null ? mediaConfig.hashCode() : 0);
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
            com.appsflyer.internal.k.y("fetch_asset_from_child=", arrayList, this.fetch_asset_from_child);
            com.appsflyer.internal.k.y("enable_blur=", arrayList, this.enable_blur);
            com.google.android.gms.internal.ads.a.p("opacity=", this.opacity, arrayList);
            MediaConfig mediaConfig = this.media_config;
            if (mediaConfig != null) {
                arrayList.add("media_config=" + mediaConfig);
            }
            return CollectionsKt.b0(arrayList, ", ", "BackgroundInfo{", "}", null, 56);
        }

        public BackgroundInfo() {
            this(false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 31, null);
        }

        public BackgroundInfo(boolean z, boolean z2, float f2, MediaConfig mediaConfig, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.fetch_asset_from_child = z;
            this.enable_blur = z2;
            this.opacity = f2;
            this.media_config = mediaConfig;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Lcom/squareup/wire/Message;", "", "", "top_left", "top_right", "bottom_left", "bottom_right", "Lokio/ByteString;", "unknownFields", "<init>", "(FFFFLokio/ByteString;)V", "F", "getTop_left", "()F", "getTop_right", "getBottom_left", "getBottom_right", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CornerRadius extends Message {

        @NotNull
        public static final ProtoAdapter<CornerRadius> ADAPTER = new sc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CornerRadius.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.CornerRadius", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "bottomLeft", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final float bottom_left;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "bottomRight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final float bottom_right;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "topLeft", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final float top_left;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "topRight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float top_right;

        public /* synthetic */ CornerRadius(float f2, float f3, float f4, float f5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? 0.0f : f5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static CornerRadius a(CornerRadius cornerRadius, ByteString byteString) {
            float f2 = cornerRadius.top_left;
            float f3 = cornerRadius.top_right;
            float f4 = cornerRadius.bottom_left;
            float f5 = cornerRadius.bottom_right;
            cornerRadius.getClass();
            return new CornerRadius(f2, f3, f4, f5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CornerRadius)) {
                return false;
            }
            CornerRadius cornerRadius = (CornerRadius) obj;
            return Intrinsics.e(unknownFields(), cornerRadius.unknownFields()) && this.top_left == cornerRadius.top_left && this.top_right == cornerRadius.top_right && this.bottom_left == cornerRadius.bottom_left && this.bottom_right == cornerRadius.bottom_right;
        }

        public final float getBottom_left() {
            return this.bottom_left;
        }

        public final float getBottom_right() {
            return this.bottom_right;
        }

        public final float getTop_left() {
            return this.top_left;
        }

        public final float getTop_right() {
            return this.top_right;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.bottom_right) + androidx.appcompat.widget.a1.c(this.bottom_left, androidx.appcompat.widget.a1.c(this.top_right, androidx.appcompat.widget.a1.c(this.top_left, unknownFields().hashCode() * 37, 37), 37), 37);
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
            com.google.android.gms.internal.ads.a.p("top_left=", this.top_left, arrayList);
            com.google.android.gms.internal.ads.a.p("top_right=", this.top_right, arrayList);
            com.google.android.gms.internal.ads.a.p("bottom_left=", this.bottom_left, arrayList);
            com.google.android.gms.internal.ads.a.p("bottom_right=", this.bottom_right, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CornerRadius{", "}", null, 56);
        }

        public CornerRadius() {
            this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }

        public CornerRadius(float f2, float f3, float f4, float f5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.top_left = f2;
            this.top_right = f3;
            this.bottom_left = f4;
            this.bottom_right = f5;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", ComposeSessionReplayConstants.CSS.TOP, "bottom", "left", ComposeSessionReplayConstants.CSS.RIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getTop", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBottom", "getLeft", "getRight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class WidgetBorderStyle extends Message {

        @NotNull
        public static final ProtoAdapter<WidgetBorderStyle> ADAPTER = new dd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(WidgetBorderStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.WidgetBorderStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final BorderStyle bottom;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final BorderStyle left;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final BorderStyle right;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final BorderStyle top;

        public /* synthetic */ WidgetBorderStyle(BorderStyle borderStyle, BorderStyle borderStyle2, BorderStyle borderStyle3, BorderStyle borderStyle4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : borderStyle, (i2 & 2) != 0 ? null : borderStyle2, (i2 & 4) != 0 ? null : borderStyle3, (i2 & 8) != 0 ? null : borderStyle4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WidgetBorderStyle)) {
                return false;
            }
            WidgetBorderStyle widgetBorderStyle = (WidgetBorderStyle) obj;
            return Intrinsics.e(unknownFields(), widgetBorderStyle.unknownFields()) && Intrinsics.e(this.top, widgetBorderStyle.top) && Intrinsics.e(this.bottom, widgetBorderStyle.bottom) && Intrinsics.e(this.left, widgetBorderStyle.left) && Intrinsics.e(this.right, widgetBorderStyle.right);
        }

        public final BorderStyle getBottom() {
            return this.bottom;
        }

        public final BorderStyle getLeft() {
            return this.left;
        }

        public final BorderStyle getRight() {
            return this.right;
        }

        public final BorderStyle getTop() {
            return this.top;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            BorderStyle borderStyle = this.top;
            int iHashCode2 = (iHashCode + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37;
            BorderStyle borderStyle2 = this.bottom;
            int iHashCode3 = (iHashCode2 + (borderStyle2 != null ? borderStyle2.hashCode() : 0)) * 37;
            BorderStyle borderStyle3 = this.left;
            int iHashCode4 = (iHashCode3 + (borderStyle3 != null ? borderStyle3.hashCode() : 0)) * 37;
            BorderStyle borderStyle4 = this.right;
            int iHashCode5 = iHashCode4 + (borderStyle4 != null ? borderStyle4.hashCode() : 0);
            this.hashCode = iHashCode5;
            return iHashCode5;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            BorderStyle borderStyle = this.top;
            if (borderStyle != null) {
                arrayList.add("top=" + borderStyle);
            }
            BorderStyle borderStyle2 = this.bottom;
            if (borderStyle2 != null) {
                arrayList.add("bottom=" + borderStyle2);
            }
            BorderStyle borderStyle3 = this.left;
            if (borderStyle3 != null) {
                arrayList.add("left=" + borderStyle3);
            }
            BorderStyle borderStyle4 = this.right;
            if (borderStyle4 != null) {
                arrayList.add("right=" + borderStyle4);
            }
            return CollectionsKt.b0(arrayList, ", ", "WidgetBorderStyle{", "}", null, 56);
        }

        public WidgetBorderStyle() {
            this(null, null, null, null, null, 31, null);
        }

        public WidgetBorderStyle(BorderStyle borderStyle, BorderStyle borderStyle2, BorderStyle borderStyle3, BorderStyle borderStyle4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.top = borderStyle;
            this.bottom = borderStyle2;
            this.left = borderStyle3;
            this.right = borderStyle4;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0004\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$GyroConfig;", "Lcom/squareup/wire/Message;", "", "", "is_gyro_enabled", "", "", "stokes_gradient_config_list", "", "gyroscope_angle", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "gyro_scope_style", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/util/List;ILcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;Lokio/ByteString;)V", "Z", "()Z", "I", "getGyroscope_angle", "()I", "Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "getGyro_scope_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$GyroScopeStyle;", "Ljava/util/List;", "getStokes_gradient_config_list", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class GyroConfig extends Message {

        @NotNull
        public static final ProtoAdapter<GyroConfig> ADAPTER = new uc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GyroConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.GyroConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$GyroScopeStyle#ADAPTER", jsonName = "gyroScopeStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final GyroScopeStyle gyro_scope_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "gyroscopeAngle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int gyroscope_angle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isGyroEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_gyro_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "stokesGradientConfigList", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<String> stokes_gradient_config_list;

        public GyroConfig(boolean z, List list, int i2, GyroScopeStyle gyroScopeStyle, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? EmptyList.f87280a : list, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID.INSTANCE : gyroScopeStyle, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static GyroConfig a(GyroConfig gyroConfig, ByteString byteString) {
            boolean z = gyroConfig.is_gyro_enabled;
            List<String> list = gyroConfig.stokes_gradient_config_list;
            int i2 = gyroConfig.gyroscope_angle;
            GyroScopeStyle gyroScopeStyle = gyroConfig.gyro_scope_style;
            gyroConfig.getClass();
            return new GyroConfig(z, list, i2, gyroScopeStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GyroConfig)) {
                return false;
            }
            GyroConfig gyroConfig = (GyroConfig) obj;
            return Intrinsics.e(unknownFields(), gyroConfig.unknownFields()) && this.is_gyro_enabled == gyroConfig.is_gyro_enabled && Intrinsics.e(this.stokes_gradient_config_list, gyroConfig.stokes_gradient_config_list) && this.gyroscope_angle == gyroConfig.gyroscope_angle && Intrinsics.e(this.gyro_scope_style, gyroConfig.gyro_scope_style);
        }

        @NotNull
        public final GyroScopeStyle getGyro_scope_style() {
            return this.gyro_scope_style;
        }

        public final int getGyroscope_angle() {
            return this.gyroscope_angle;
        }

        @NotNull
        public final List<String> getStokes_gradient_config_list() {
            return this.stokes_gradient_config_list;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.gyro_scope_style.hashCode() + androidx.camera.camera2.internal.l.b(this.gyroscope_angle, androidx.camera.camera2.internal.l.d(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_gyro_enabled), 37, this.stokes_gradient_config_list), 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_gyro_enabled, reason: from getter */
        public final boolean getIs_gyro_enabled() {
            return this.is_gyro_enabled;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_gyro_enabled=", arrayList, this.is_gyro_enabled);
            if (!this.stokes_gradient_config_list.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("stokes_gradient_config_list=", Internal.sanitize(this.stokes_gradient_config_list), arrayList);
            }
            com.appsflyer.internal.k.q(this.gyroscope_angle, "gyroscope_angle=", arrayList);
            arrayList.add("gyro_scope_style=" + this.gyro_scope_style);
            return CollectionsKt.b0(arrayList, ", ", "GyroConfig{", "}", null, 56);
        }

        public GyroConfig() {
            this(false, null, 0, null, null, 31, null);
        }

        public GyroConfig(boolean z, @NotNull List<String> list, int i2, @NotNull GyroScopeStyle gyroScopeStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_gyro_enabled = z;
            this.gyroscope_angle = i2;
            this.gyro_scope_style = gyroScopeStyle;
            this.stokes_gradient_config_list = Internal.immutableCopyOf("stokes_gradient_config_list", list);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "container_padding", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "container_corner_radius", "", "container_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "container_separator_config", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "container_background_gradient", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "elevation", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getContainer_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getContainer_corner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Ljava/lang/String;", "getContainer_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "getContainer_separator_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getContainer_background_gradient", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "getElevation", "()Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ContainerStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ContainerStyle> ADAPTER = new rc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContainerStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.ContainerStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "containerBackgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final GradientStyle container_background_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "containerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String container_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "containerCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final CornerRadius container_corner_radius;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "containerPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Padding container_padding;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig#ADAPTER", jsonName = "containerSeparatorConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final SeparatorConfig container_separator_config;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ElevationLevel#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final ElevationLevel elevation;

        public /* synthetic */ ContainerStyle(Padding padding, CornerRadius cornerRadius, String str, SeparatorConfig separatorConfig, GradientStyle gradientStyle, ElevationLevel elevationLevel, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : padding, (i2 & 2) != 0 ? null : cornerRadius, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : separatorConfig, (i2 & 16) != 0 ? null : gradientStyle, (i2 & 32) != 0 ? ElevationLevel.ELEVATION_LEVEL_INVALID.INSTANCE : elevationLevel, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static ContainerStyle a(ContainerStyle containerStyle, Padding padding, CornerRadius cornerRadius, SeparatorConfig separatorConfig, GradientStyle gradientStyle, ByteString byteString) {
            String str = containerStyle.container_color;
            ElevationLevel elevationLevel = containerStyle.elevation;
            containerStyle.getClass();
            return new ContainerStyle(padding, cornerRadius, str, separatorConfig, gradientStyle, elevationLevel, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ContainerStyle)) {
                return false;
            }
            ContainerStyle containerStyle = (ContainerStyle) obj;
            return Intrinsics.e(unknownFields(), containerStyle.unknownFields()) && Intrinsics.e(this.container_padding, containerStyle.container_padding) && Intrinsics.e(this.container_corner_radius, containerStyle.container_corner_radius) && Intrinsics.e(this.container_color, containerStyle.container_color) && Intrinsics.e(this.container_separator_config, containerStyle.container_separator_config) && Intrinsics.e(this.container_background_gradient, containerStyle.container_background_gradient) && Intrinsics.e(this.elevation, containerStyle.elevation);
        }

        public final GradientStyle getContainer_background_gradient() {
            return this.container_background_gradient;
        }

        @NotNull
        public final String getContainer_color() {
            return this.container_color;
        }

        public final CornerRadius getContainer_corner_radius() {
            return this.container_corner_radius;
        }

        public final Padding getContainer_padding() {
            return this.container_padding;
        }

        public final SeparatorConfig getContainer_separator_config() {
            return this.container_separator_config;
        }

        @NotNull
        public final ElevationLevel getElevation() {
            return this.elevation;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Padding padding = this.container_padding;
            int iHashCode2 = (iHashCode + (padding != null ? padding.hashCode() : 0)) * 37;
            CornerRadius cornerRadius = this.container_corner_radius;
            int iB = defpackage.w.b((iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.container_color);
            SeparatorConfig separatorConfig = this.container_separator_config;
            int iHashCode3 = (iB + (separatorConfig != null ? separatorConfig.hashCode() : 0)) * 37;
            GradientStyle gradientStyle = this.container_background_gradient;
            int iHashCode4 = this.elevation.hashCode() + ((iHashCode3 + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37);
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
            Padding padding = this.container_padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("container_padding=", padding, arrayList);
            }
            CornerRadius cornerRadius = this.container_corner_radius;
            if (cornerRadius != null) {
                arrayList.add("container_corner_radius=" + cornerRadius);
            }
            com.google.android.gms.internal.ads.a.v("container_color=", Internal.sanitize(this.container_color), arrayList);
            SeparatorConfig separatorConfig = this.container_separator_config;
            if (separatorConfig != null) {
                arrayList.add("container_separator_config=" + separatorConfig);
            }
            GradientStyle gradientStyle = this.container_background_gradient;
            if (gradientStyle != null) {
                arrayList.add("container_background_gradient=" + gradientStyle);
            }
            arrayList.add("elevation=" + this.elevation);
            return CollectionsKt.b0(arrayList, ", ", "ContainerStyle{", "}", null, 56);
        }

        public ContainerStyle() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public ContainerStyle(Padding padding, CornerRadius cornerRadius, @NotNull String str, SeparatorConfig separatorConfig, GradientStyle gradientStyle, @NotNull ElevationLevel elevationLevel, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.container_padding = padding;
            this.container_corner_radius = cornerRadius;
            this.container_color = str;
            this.container_separator_config = separatorConfig;
            this.container_background_gradient = gradientStyle;
            this.elevation = elevationLevel;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "Lcom/squareup/wire/Message;", "", "", "margin_left", "margin_right", "", ComposeSessionReplayConstants.CSS.WIDTH, "margin_top", "margin_bottom", "padding_left", "padding_right", "padding_top", "padding_bottom", "Lokio/ByteString;", "unknownFields", "<init>", "(FFLjava/lang/String;FFFFFFLokio/ByteString;)V", "F", "getMargin_left", "()F", "getMargin_right", "Ljava/lang/String;", "getWidth", "()Ljava/lang/String;", "getMargin_top", "getMargin_bottom", "getPadding_left", "getPadding_right", "getPadding_top", "getPadding_bottom", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CustomStyle extends Message {

        @NotNull
        public static final ProtoAdapter<CustomStyle> ADAPTER = new tc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Layout.CustomStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "marginBottom", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final float margin_bottom;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "marginLeft", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final float margin_left;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "marginRight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float margin_right;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "marginTop", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final float margin_top;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "paddingBottom", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final float padding_bottom;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "paddingLeft", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final float padding_left;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "paddingRight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final float padding_right;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "paddingTop", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final float padding_top;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String width;

        public /* synthetic */ CustomStyle(float f2, float f3, String str, float f4, float f5, float f6, float f7, float f8, float f9, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? 0.0f : f4, (i2 & 16) != 0 ? 0.0f : f5, (i2 & 32) != 0 ? 0.0f : f6, (i2 & 64) != 0 ? 0.0f : f7, (i2 & 128) != 0 ? 0.0f : f8, (i2 & 256) != 0 ? 0.0f : f9, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static CustomStyle a(CustomStyle customStyle, ByteString byteString) {
            float f2 = customStyle.margin_left;
            float f3 = customStyle.margin_right;
            String str = customStyle.width;
            float f4 = customStyle.margin_top;
            float f5 = customStyle.margin_bottom;
            float f6 = customStyle.padding_left;
            float f7 = customStyle.padding_right;
            float f8 = customStyle.padding_top;
            float f9 = customStyle.padding_bottom;
            customStyle.getClass();
            return new CustomStyle(f2, f3, str, f4, f5, f6, f7, f8, f9, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CustomStyle)) {
                return false;
            }
            CustomStyle customStyle = (CustomStyle) obj;
            return Intrinsics.e(unknownFields(), customStyle.unknownFields()) && this.margin_left == customStyle.margin_left && this.margin_right == customStyle.margin_right && Intrinsics.e(this.width, customStyle.width) && this.margin_top == customStyle.margin_top && this.margin_bottom == customStyle.margin_bottom && this.padding_left == customStyle.padding_left && this.padding_right == customStyle.padding_right && this.padding_top == customStyle.padding_top && this.padding_bottom == customStyle.padding_bottom;
        }

        public final float getMargin_bottom() {
            return this.margin_bottom;
        }

        public final float getMargin_left() {
            return this.margin_left;
        }

        public final float getMargin_right() {
            return this.margin_right;
        }

        public final float getMargin_top() {
            return this.margin_top;
        }

        public final float getPadding_bottom() {
            return this.padding_bottom;
        }

        public final float getPadding_left() {
            return this.padding_left;
        }

        public final float getPadding_right() {
            return this.padding_right;
        }

        public final float getPadding_top() {
            return this.padding_top;
        }

        @NotNull
        public final String getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.padding_bottom) + androidx.appcompat.widget.a1.c(this.padding_top, androidx.appcompat.widget.a1.c(this.padding_right, androidx.appcompat.widget.a1.c(this.padding_left, androidx.appcompat.widget.a1.c(this.margin_bottom, androidx.appcompat.widget.a1.c(this.margin_top, defpackage.w.b(androidx.appcompat.widget.a1.c(this.margin_right, androidx.appcompat.widget.a1.c(this.margin_left, unknownFields().hashCode() * 37, 37), 37), 37, this.width), 37), 37), 37), 37), 37);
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
            com.google.android.gms.internal.ads.a.p("margin_left=", this.margin_left, arrayList);
            com.google.android.gms.internal.ads.a.p("margin_right=", this.margin_right, arrayList);
            com.google.android.gms.internal.ads.a.v("width=", Internal.sanitize(this.width), arrayList);
            com.google.android.gms.internal.ads.a.p("margin_top=", this.margin_top, arrayList);
            com.google.android.gms.internal.ads.a.p("margin_bottom=", this.margin_bottom, arrayList);
            com.google.android.gms.internal.ads.a.p("padding_left=", this.padding_left, arrayList);
            com.google.android.gms.internal.ads.a.p("padding_right=", this.padding_right, arrayList);
            com.google.android.gms.internal.ads.a.p("padding_top=", this.padding_top, arrayList);
            com.google.android.gms.internal.ads.a.p("padding_bottom=", this.padding_bottom, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CustomStyle{", "}", null, 56);
        }

        public CustomStyle() {
            this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 1023, null);
        }

        public CustomStyle(float f2, float f3, @NotNull String str, float f4, float f5, float f6, float f7, float f8, float f9, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.margin_left = f2;
            this.margin_right = f3;
            this.width = str;
            this.margin_top = f4;
            this.margin_bottom = f5;
            this.padding_left = f6;
            this.padding_right = f7;
            this.padding_top = f8;
            this.padding_bottom = f9;
        }
    }
}
