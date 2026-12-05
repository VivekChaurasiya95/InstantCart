package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÕ\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0016\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\b\b\u0002\u00102\u001a\u000201¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u00107R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b9\u00107R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b@\u0010?R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\bA\u0010?R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\bE\u00107R\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b\u0010\u0010?R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00105\u001a\u0004\bI\u00107R\u001a\u0010\u0014\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010=\u001a\u0004\bJ\u0010?R\u001a\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010=\u001a\u0004\b\u0015\u0010?R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\bN\u0010?R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\bR\u00107R\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\bS\u00107R\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u00105\u001a\u0004\bT\u00107R\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\bU\u00107R\u001a\u0010\u001f\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010K\u001a\u0004\bV\u0010MR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010W\u001a\u0004\bX\u0010YR\"\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010Z\u0012\u0004\b]\u0010^\u001a\u0004\b[\u0010\\R\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010_\u001a\u0004\b`\u0010aR\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010b\u001a\u0004\bc\u0010dR\u001c\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010e\u001a\u0004\bf\u0010gR\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010h\u001a\u0004\bi\u0010jR\u001a\u00100\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010k\u001a\u0004\bl\u0010mR \u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010n\u001a\u0004\bo\u0010p¨\u0006q"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "thumbnail", "video_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "auto_play", "mute", "auto_dismiss", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "entity_type", "is_frequency_capping_enabled", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "entity_id", "show_video_mute_button", "is_manual_ads", "", "playback_time", "repeat", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "ad_provider_type", EntityTileTextContainer.TITLE, "sub_title", "title_icon", "fallback_image_id", "auto_scroll_timer", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "overlay", "Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "mute_icon_style", "Lcom/swiggy/gandalf/widgets/v2/MuteIcon;", "mute_icon", "", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_config", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "external_marketing", "Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "footer_overlay", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "overlay_icon", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;ZZZLcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Ljava/lang/String;ZZIZLcom/swiggy/gandalf/widgets/v2/AdProviderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;Lcom/swiggy/gandalf/widgets/v2/IconStyle;Lcom/swiggy/gandalf/widgets/v2/MuteIcon;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getThumbnail", "getVideo_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Z", "getAuto_play", "()Z", "getMute", "getAuto_dismiss", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getEntity_id", "getShow_video_mute_button", "I", "getPlayback_time", "()I", "getRepeat", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getAd_provider_type", "()Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getTitle", "getSub_title", "getTitle_icon", "getFallback_image_id", "getAuto_scroll_timer", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "getMute_icon_style", "()Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "getMute_icon_style$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/MuteIcon;", "getMute_icon", "()Lcom/swiggy/gandalf/widgets/v2/MuteIcon;", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "getExternal_marketing", "()Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "getFooter_overlay", "()Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "getOverlay_icon", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Ljava/util/List;", "getGradient_config", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoCardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<VideoCardInfo> ADAPTER = new qq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VideoCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.VideoCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/video_card_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 12)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdProviderType#ADAPTER", jsonName = "adProviderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 18)
    @NotNull
    private final AdProviderType ad_provider_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoDismiss", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 8)
    private final boolean auto_dismiss;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoPlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 6)
    private final boolean auto_play;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoScrollTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 23)
    private final int auto_scroll_timer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 13)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 10)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExternalMarketing#ADAPTER", jsonName = "externalMarketing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = 29)
    private final ExternalMarketing external_marketing;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fallbackImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 22)
    @NotNull
    private final String fallback_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FooterOverlay#ADAPTER", jsonName = "footerOverlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 30)
    private final FooterOverlay footer_overlay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientConfig", label = WireField.Label.REPEATED, schemaIndex = 25, tag = 28)
    @NotNull
    private final List<GradientStyle> gradient_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 11)
    private final boolean is_frequency_capping_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isManualAds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 15)
    private final boolean is_manual_ads;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 7)
    private final boolean mute;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MuteIcon#ADAPTER", jsonName = "muteIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 26)
    private final MuteIcon mute_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IconStyle#ADAPTER", jsonName = "muteIconStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 25)
    private final IconStyle mute_icon_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoOverlay#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 24)
    private final MediaInfoOverlay overlay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$OverlayIcon#ADAPTER", jsonName = "overlayIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 31)
    private final ImageInfoLayoutCard.OverlayIcon overlay_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "playbackTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 16)
    private final int playback_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 17)
    private final boolean repeat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showVideoMuteButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 14)
    private final boolean show_video_mute_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = 20)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 32)
    @NotNull
    private final ThemeType theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String thumbnail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 21)
    @NotNull
    private final String title_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "videoId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String video_id;

    public VideoCardInfo(String str, String str2, String str3, Cta cta, boolean z, boolean z2, boolean z3, Analytics analytics, String str4, boolean z4, ImageInfoLayoutCard.Accessibility accessibility, String str5, boolean z5, boolean z6, int i2, boolean z7, AdProviderType adProviderType, String str6, String str7, String str8, String str9, int i3, MediaInfoOverlay mediaInfoOverlay, IconStyle iconStyle, MuteIcon muteIcon, List list, ExternalMarketing externalMarketing, FooterOverlay footerOverlay, ImageInfoLayoutCard.OverlayIcon overlayIcon, ThemeType themeType, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? null : cta, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? false : z2, (i4 & 64) != 0 ? false : z3, (i4 & 128) != 0 ? null : analytics, (i4 & 256) != 0 ? "" : str4, (i4 & 512) != 0 ? false : z4, (i4 & 1024) != 0 ? null : accessibility, (i4 & Barcode.FORMAT_PDF417) != 0 ? "" : str5, (i4 & 4096) != 0 ? false : z5, (i4 & 8192) != 0 ? false : z6, (i4 & 16384) != 0 ? 0 : i2, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? false : z7, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE : adProviderType, (i4 & 131072) != 0 ? "" : str6, (i4 & 262144) != 0 ? "" : str7, (i4 & 524288) != 0 ? "" : str8, (i4 & 1048576) == 0 ? str9 : "", (i4 & 2097152) != 0 ? 0 : i3, (i4 & 4194304) != 0 ? null : mediaInfoOverlay, (i4 & 8388608) != 0 ? null : iconStyle, (i4 & 16777216) != 0 ? null : muteIcon, (i4 & 33554432) != 0 ? EmptyList.f87280a : list, (i4 & 67108864) != 0 ? null : externalMarketing, (i4 & 134217728) != 0 ? null : footerOverlay, (i4 & 268435456) != 0 ? null : overlayIcon, (i4 & 536870912) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i4 & 1073741824) != 0 ? ByteString.f88811d : byteString);
    }

    public static VideoCardInfo a(VideoCardInfo videoCardInfo, Cta cta, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, MediaInfoOverlay mediaInfoOverlay, IconStyle iconStyle, MuteIcon muteIcon, List list, ExternalMarketing externalMarketing, FooterOverlay footerOverlay, ImageInfoLayoutCard.OverlayIcon overlayIcon, ByteString byteString) {
        String str = videoCardInfo.id;
        String str2 = videoCardInfo.thumbnail;
        String str3 = videoCardInfo.video_id;
        boolean z = videoCardInfo.auto_play;
        boolean z2 = videoCardInfo.mute;
        boolean z3 = videoCardInfo.auto_dismiss;
        String str4 = videoCardInfo.entity_type;
        boolean z4 = videoCardInfo.is_frequency_capping_enabled;
        String str5 = videoCardInfo.entity_id;
        boolean z5 = videoCardInfo.show_video_mute_button;
        boolean z6 = videoCardInfo.is_manual_ads;
        int i2 = videoCardInfo.playback_time;
        boolean z7 = videoCardInfo.repeat;
        AdProviderType adProviderType = videoCardInfo.ad_provider_type;
        String str6 = videoCardInfo.title;
        String str7 = videoCardInfo.sub_title;
        String str8 = videoCardInfo.title_icon;
        String str9 = videoCardInfo.fallback_image_id;
        int i3 = videoCardInfo.auto_scroll_timer;
        ThemeType themeType = videoCardInfo.theme_type;
        videoCardInfo.getClass();
        return new VideoCardInfo(str, str2, str3, cta, z, z2, z3, analytics, str4, z4, accessibility, str5, z5, z6, i2, z7, adProviderType, str6, str7, str8, str9, i3, mediaInfoOverlay, iconStyle, muteIcon, list, externalMarketing, footerOverlay, overlayIcon, themeType, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getMute_icon_style$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoCardInfo)) {
            return false;
        }
        VideoCardInfo videoCardInfo = (VideoCardInfo) obj;
        return Intrinsics.e(unknownFields(), videoCardInfo.unknownFields()) && Intrinsics.e(this.id, videoCardInfo.id) && Intrinsics.e(this.thumbnail, videoCardInfo.thumbnail) && Intrinsics.e(this.video_id, videoCardInfo.video_id) && Intrinsics.e(this.cta, videoCardInfo.cta) && this.auto_play == videoCardInfo.auto_play && this.mute == videoCardInfo.mute && this.auto_dismiss == videoCardInfo.auto_dismiss && Intrinsics.e(this.analytics, videoCardInfo.analytics) && Intrinsics.e(this.entity_type, videoCardInfo.entity_type) && this.is_frequency_capping_enabled == videoCardInfo.is_frequency_capping_enabled && Intrinsics.e(this.accessibility, videoCardInfo.accessibility) && Intrinsics.e(this.entity_id, videoCardInfo.entity_id) && this.show_video_mute_button == videoCardInfo.show_video_mute_button && this.is_manual_ads == videoCardInfo.is_manual_ads && this.playback_time == videoCardInfo.playback_time && this.repeat == videoCardInfo.repeat && Intrinsics.e(this.ad_provider_type, videoCardInfo.ad_provider_type) && Intrinsics.e(this.title, videoCardInfo.title) && Intrinsics.e(this.sub_title, videoCardInfo.sub_title) && Intrinsics.e(this.title_icon, videoCardInfo.title_icon) && Intrinsics.e(this.fallback_image_id, videoCardInfo.fallback_image_id) && this.auto_scroll_timer == videoCardInfo.auto_scroll_timer && Intrinsics.e(this.overlay, videoCardInfo.overlay) && Intrinsics.e(this.mute_icon_style, videoCardInfo.mute_icon_style) && Intrinsics.e(this.mute_icon, videoCardInfo.mute_icon) && Intrinsics.e(this.gradient_config, videoCardInfo.gradient_config) && Intrinsics.e(this.external_marketing, videoCardInfo.external_marketing) && Intrinsics.e(this.footer_overlay, videoCardInfo.footer_overlay) && Intrinsics.e(this.overlay_icon, videoCardInfo.overlay_icon) && Intrinsics.e(this.theme_type, videoCardInfo.theme_type);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final AdProviderType getAd_provider_type() {
        return this.ad_provider_type;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final boolean getAuto_dismiss() {
        return this.auto_dismiss;
    }

    public final boolean getAuto_play() {
        return this.auto_play;
    }

    public final int getAuto_scroll_timer() {
        return this.auto_scroll_timer;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final ExternalMarketing getExternal_marketing() {
        return this.external_marketing;
    }

    @NotNull
    public final String getFallback_image_id() {
        return this.fallback_image_id;
    }

    public final FooterOverlay getFooter_overlay() {
        return this.footer_overlay;
    }

    @NotNull
    public final List<GradientStyle> getGradient_config() {
        return this.gradient_config;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getMute() {
        return this.mute;
    }

    public final MuteIcon getMute_icon() {
        return this.mute_icon;
    }

    public final IconStyle getMute_icon_style() {
        return this.mute_icon_style;
    }

    public final MediaInfoOverlay getOverlay() {
        return this.overlay;
    }

    public final ImageInfoLayoutCard.OverlayIcon getOverlay_icon() {
        return this.overlay_icon;
    }

    public final int getPlayback_time() {
        return this.playback_time;
    }

    public final boolean getRepeat() {
        return this.repeat;
    }

    public final boolean getShow_video_mute_button() {
        return this.show_video_mute_button;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final ThemeType getTheme_type() {
        return this.theme_type;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_icon() {
        return this.title_icon;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.thumbnail), 37, this.video_id);
        Cta cta = this.cta;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.auto_play), 37, this.mute), 37, this.auto_dismiss);
        Analytics analytics = this.analytics;
        int iC2 = defpackage.w.c(defpackage.w.b((iC + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.entity_type), 37, this.is_frequency_capping_enabled);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iB2 = androidx.camera.camera2.internal.l.b(this.auto_scroll_timer, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.ad_provider_type.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.playback_time, defpackage.w.c(defpackage.w.c(defpackage.w.b((iC2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.entity_id), 37, this.show_video_mute_button), 37, this.is_manual_ads), 37), 37, this.repeat)) * 37, 37, this.title), 37, this.sub_title), 37, this.title_icon), 37, this.fallback_image_id), 37);
        MediaInfoOverlay mediaInfoOverlay = this.overlay;
        int iHashCode = (iB2 + (mediaInfoOverlay != null ? mediaInfoOverlay.hashCode() : 0)) * 37;
        IconStyle iconStyle = this.mute_icon_style;
        int iHashCode2 = (iHashCode + (iconStyle != null ? iconStyle.hashCode() : 0)) * 37;
        MuteIcon muteIcon = this.mute_icon;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode2 + (muteIcon != null ? muteIcon.hashCode() : 0)) * 37, 37, this.gradient_config);
        ExternalMarketing externalMarketing = this.external_marketing;
        int iHashCode3 = (iD + (externalMarketing != null ? externalMarketing.hashCode() : 0)) * 37;
        FooterOverlay footerOverlay = this.footer_overlay;
        int iHashCode4 = (iHashCode3 + (footerOverlay != null ? footerOverlay.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.OverlayIcon overlayIcon = this.overlay_icon;
        int iHashCode5 = this.theme_type.hashCode() + ((iHashCode4 + (overlayIcon != null ? overlayIcon.hashCode() : 0)) * 37);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_frequency_capping_enabled, reason: from getter */
    public final boolean getIs_frequency_capping_enabled() {
        return this.is_frequency_capping_enabled;
    }

    /* JADX INFO: renamed from: is_manual_ads, reason: from getter */
    public final boolean getIs_manual_ads() {
        return this.is_manual_ads;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
        com.google.android.gms.internal.ads.a.v("video_id=", Internal.sanitize(this.video_id), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.appsflyer.internal.k.y("auto_play=", arrayList, this.auto_play);
        com.appsflyer.internal.k.y("mute=", arrayList, this.mute);
        com.appsflyer.internal.k.y("auto_dismiss=", arrayList, this.auto_dismiss);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.appsflyer.internal.k.y("show_video_mute_button=", arrayList, this.show_video_mute_button);
        com.appsflyer.internal.k.y("is_manual_ads=", arrayList, this.is_manual_ads);
        com.appsflyer.internal.k.q(this.playback_time, "playback_time=", arrayList);
        com.appsflyer.internal.k.y("repeat=", arrayList, this.repeat);
        arrayList.add("ad_provider_type=" + this.ad_provider_type);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_icon=", Internal.sanitize(this.title_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("fallback_image_id=", Internal.sanitize(this.fallback_image_id), arrayList);
        com.appsflyer.internal.k.q(this.auto_scroll_timer, "auto_scroll_timer=", arrayList);
        MediaInfoOverlay mediaInfoOverlay = this.overlay;
        if (mediaInfoOverlay != null) {
            arrayList.add("overlay=" + mediaInfoOverlay);
        }
        IconStyle iconStyle = this.mute_icon_style;
        if (iconStyle != null) {
            arrayList.add("mute_icon_style=" + iconStyle);
        }
        MuteIcon muteIcon = this.mute_icon;
        if (muteIcon != null) {
            arrayList.add("mute_icon=" + muteIcon);
        }
        if (!this.gradient_config.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("gradient_config=", arrayList, this.gradient_config);
        }
        ExternalMarketing externalMarketing = this.external_marketing;
        if (externalMarketing != null) {
            arrayList.add("external_marketing=" + externalMarketing);
        }
        FooterOverlay footerOverlay = this.footer_overlay;
        if (footerOverlay != null) {
            arrayList.add("footer_overlay=" + footerOverlay);
        }
        ImageInfoLayoutCard.OverlayIcon overlayIcon = this.overlay_icon;
        if (overlayIcon != null) {
            arrayList.add("overlay_icon=" + overlayIcon);
        }
        arrayList.add("theme_type=" + this.theme_type);
        return CollectionsKt.b0(arrayList, ", ", "VideoCardInfo{", "}", null, 56);
    }

    public VideoCardInfo() {
        this(null, null, null, null, false, false, false, null, null, false, null, null, false, false, 0, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, null);
    }

    public VideoCardInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, boolean z, boolean z2, boolean z3, Analytics analytics, @NotNull String str4, boolean z4, ImageInfoLayoutCard.Accessibility accessibility, @NotNull String str5, boolean z5, boolean z6, int i2, boolean z7, @NotNull AdProviderType adProviderType, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, int i3, MediaInfoOverlay mediaInfoOverlay, IconStyle iconStyle, MuteIcon muteIcon, @NotNull List<GradientStyle> list, ExternalMarketing externalMarketing, FooterOverlay footerOverlay, ImageInfoLayoutCard.OverlayIcon overlayIcon, @NotNull ThemeType themeType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.thumbnail = str2;
        this.video_id = str3;
        this.cta = cta;
        this.auto_play = z;
        this.mute = z2;
        this.auto_dismiss = z3;
        this.analytics = analytics;
        this.entity_type = str4;
        this.is_frequency_capping_enabled = z4;
        this.accessibility = accessibility;
        this.entity_id = str5;
        this.show_video_mute_button = z5;
        this.is_manual_ads = z6;
        this.playback_time = i2;
        this.repeat = z7;
        this.ad_provider_type = adProviderType;
        this.title = str6;
        this.sub_title = str7;
        this.title_icon = str8;
        this.fallback_image_id = str9;
        this.auto_scroll_timer = i3;
        this.overlay = mediaInfoOverlay;
        this.mute_icon_style = iconStyle;
        this.mute_icon = muteIcon;
        this.external_marketing = externalMarketing;
        this.footer_overlay = footerOverlay;
        this.overlay_icon = overlayIcon;
        this.theme_type = themeType;
        this.gradient_config = Internal.immutableCopyOf("gradient_config", list);
    }
}
