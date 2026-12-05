package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004bcdeB\u008d\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001a\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u00100R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b2\u00103\u001a\u0004\b1\u00100R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u00106R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0012\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\bF\u0010?R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\bJ\u00100R\u001a\u0010\u0016\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010C\u001a\u0004\bK\u0010ER\u001a\u0010\u0017\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010C\u001a\u0004\bL\u0010ER\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b\u0018\u00100R\u001a\u0010\u0019\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010=\u001a\u0004\bM\u0010?R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\bQ\u00100R\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010R\u001a\u0004\bS\u0010TR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010'\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010X\u001a\u0004\bY\u0010ZR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010[\u001a\u0004\b\\\u0010]R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010^\u001a\u0004\b_\u0010`R \u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010^\u001a\u0004\ba\u0010`¨\u0006f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget;", "Lcom/squareup/wire/Message;", "", "", "background_transparency", "autodismiss", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "position", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", APIConstants.BIN_INFO_CARD_TYPE, "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "banner_type", "", "horizontal_margin", "", "aspect_ratio", "", PaymentConstants.URL, "max_count", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "dismissible", "entity_id", "entity_type", "is_frequency_capping_enabled", "auto_close_time", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "dynamic_info", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "widget_background_transparency", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle;", "lotte_style", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingConfig;", "periodic_frequency_capping_config", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info_v2", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "source", "Lcom/swiggy/gandalf/widgets/v2/PopupBackground;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;IFLjava/lang/String;ILcom/swiggy/gandalf/widgets/v2/Cta;ZLjava/lang/String;Ljava/lang/String;ZILjava/util/List;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;ZLcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle;Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingConfig;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;Lcom/swiggy/gandalf/widgets/v2/PopupBackground;Lokio/ByteString;)V", "Z", "getBackground_transparency", "()Z", "getAutodismiss", "getAutodismiss$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "getCard_type", "()Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "getBanner_type", "()Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "I", "getHorizontal_margin", "()I", "F", "getAspect_ratio", "()F", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getMax_count", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getDismissible", "getEntity_id", "getEntity_type", "getAuto_close_time", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getWidget_background_transparency", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle;", "getLotte_style", "()Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle;", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingConfig;", "getPeriodic_frequency_capping_config", "()Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingConfig;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "getSource", "()Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "Lcom/swiggy/gandalf/widgets/v2/PopupBackground;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/PopupBackground;", "Ljava/util/List;", "getDynamic_info", "()Ljava/util/List;", "getDynamic_info_v2", "CrossButtonPosition", "CardType", "BannerType", "PopupSource", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PopUpWidget extends Message {

    @NotNull
    public static final ProtoAdapter<PopUpWidget> ADAPTER = new ei(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopUpWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PopUpWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final float aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoCloseTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final int auto_close_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean autodismiss;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopupBackground#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final PopupBackground background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "backgroundTransparency", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean background_transparency;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpWidget$BannerType#ADAPTER", jsonName = "bannerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final BannerType banner_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpWidget$CardType#ADAPTER", jsonName = "cardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final CardType card_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean dismissible;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfo#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 15, tag = 16)
    @NotNull
    private final List<DynamicInfo> dynamic_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = 20, tag = 21)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "horizontalMargin", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int horizontal_margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean is_frequency_capping_enabled;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle#ADAPTER", jsonName = "lotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final PopUpOnboardingLotteStyle lotte_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final int max_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingConfig#ADAPTER", jsonName = "periodicFrequencyCappingConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final PeriodicFrequencyCappingConfig periodic_frequency_capping_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpWidget$CrossButtonPosition#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final CrossButtonPosition position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpWidget$PopupSource#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final PopupSource source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "widgetBackgroundTransparency", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final boolean widget_background_transparency;

    public PopUpWidget(boolean z, boolean z2, CrossButtonPosition crossButtonPosition, CardType cardType, BannerType bannerType, int i2, float f2, String str, int i3, Cta cta, boolean z3, String str2, String str3, boolean z4, int i4, List list, FrequencyCapping frequencyCapping, boolean z5, PopUpOnboardingLotteStyle popUpOnboardingLotteStyle, PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig, List list2, PopupSource popupSource, PopupBackground popupBackground, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? false : z2, (i5 & 4) != 0 ? CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE : crossButtonPosition, (i5 & 8) != 0 ? CardType.CARD_TYPE_INVALID.INSTANCE : cardType, (i5 & 16) != 0 ? BannerType.BANNER_TYPE_INVALID.INSTANCE : bannerType, (i5 & 32) != 0 ? 0 : i2, (i5 & 64) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i5 & 128) != 0 ? "" : str, (i5 & 256) != 0 ? 0 : i3, (i5 & 512) != 0 ? null : cta, (i5 & 1024) != 0 ? false : z3, (i5 & Barcode.FORMAT_PDF417) != 0 ? "" : str2, (i5 & 4096) == 0 ? str3 : "", (i5 & 8192) != 0 ? false : z4, (i5 & 16384) != 0 ? 0 : i4, (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? EmptyList.f87280a : list, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : frequencyCapping, (i5 & 131072) != 0 ? false : z5, (i5 & 262144) != 0 ? null : popUpOnboardingLotteStyle, (i5 & 524288) != 0 ? null : periodicFrequencyCappingConfig, (i5 & 1048576) != 0 ? EmptyList.f87280a : list2, (i5 & 2097152) != 0 ? PopupSource.POPUP_SOURCE_INVALID.INSTANCE : popupSource, (i5 & 4194304) != 0 ? null : popupBackground, (i5 & 8388608) != 0 ? ByteString.f88811d : byteString);
    }

    public static PopUpWidget a(PopUpWidget popUpWidget, Cta cta, List list, FrequencyCapping frequencyCapping, PopUpOnboardingLotteStyle popUpOnboardingLotteStyle, PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig, List list2, PopupBackground popupBackground, ByteString byteString) {
        boolean z = popUpWidget.background_transparency;
        boolean z2 = popUpWidget.autodismiss;
        CrossButtonPosition crossButtonPosition = popUpWidget.position;
        CardType cardType = popUpWidget.card_type;
        BannerType bannerType = popUpWidget.banner_type;
        int i2 = popUpWidget.horizontal_margin;
        float f2 = popUpWidget.aspect_ratio;
        String str = popUpWidget.url;
        int i3 = popUpWidget.max_count;
        boolean z3 = popUpWidget.dismissible;
        String str2 = popUpWidget.entity_id;
        String str3 = popUpWidget.entity_type;
        boolean z4 = popUpWidget.is_frequency_capping_enabled;
        int i4 = popUpWidget.auto_close_time;
        boolean z5 = popUpWidget.widget_background_transparency;
        PopupSource popupSource = popUpWidget.source;
        popUpWidget.getClass();
        return new PopUpWidget(z, z2, crossButtonPosition, cardType, bannerType, i2, f2, str, i3, cta, z3, str2, str3, z4, i4, list, frequencyCapping, z5, popUpOnboardingLotteStyle, periodicFrequencyCappingConfig, list2, popupSource, popupBackground, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAutodismiss$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PopUpWidget)) {
            return false;
        }
        PopUpWidget popUpWidget = (PopUpWidget) obj;
        return Intrinsics.e(unknownFields(), popUpWidget.unknownFields()) && this.background_transparency == popUpWidget.background_transparency && this.autodismiss == popUpWidget.autodismiss && Intrinsics.e(this.position, popUpWidget.position) && Intrinsics.e(this.card_type, popUpWidget.card_type) && Intrinsics.e(this.banner_type, popUpWidget.banner_type) && this.horizontal_margin == popUpWidget.horizontal_margin && this.aspect_ratio == popUpWidget.aspect_ratio && Intrinsics.e(this.url, popUpWidget.url) && this.max_count == popUpWidget.max_count && Intrinsics.e(this.cta, popUpWidget.cta) && this.dismissible == popUpWidget.dismissible && Intrinsics.e(this.entity_id, popUpWidget.entity_id) && Intrinsics.e(this.entity_type, popUpWidget.entity_type) && this.is_frequency_capping_enabled == popUpWidget.is_frequency_capping_enabled && this.auto_close_time == popUpWidget.auto_close_time && Intrinsics.e(this.dynamic_info, popUpWidget.dynamic_info) && Intrinsics.e(this.frequency_capping, popUpWidget.frequency_capping) && this.widget_background_transparency == popUpWidget.widget_background_transparency && Intrinsics.e(this.lotte_style, popUpWidget.lotte_style) && Intrinsics.e(this.periodic_frequency_capping_config, popUpWidget.periodic_frequency_capping_config) && Intrinsics.e(this.dynamic_info_v2, popUpWidget.dynamic_info_v2) && Intrinsics.e(this.source, popUpWidget.source) && Intrinsics.e(this.background, popUpWidget.background);
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final int getAuto_close_time() {
        return this.auto_close_time;
    }

    public final boolean getAutodismiss() {
        return this.autodismiss;
    }

    public final PopupBackground getBackground() {
        return this.background;
    }

    public final boolean getBackground_transparency() {
        return this.background_transparency;
    }

    @NotNull
    public final BannerType getBanner_type() {
        return this.banner_type;
    }

    @NotNull
    public final CardType getCard_type() {
        return this.card_type;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final boolean getDismissible() {
        return this.dismissible;
    }

    @NotNull
    public final List<DynamicInfo> getDynamic_info() {
        return this.dynamic_info;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info_v2() {
        return this.dynamic_info_v2;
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

    public final int getHorizontal_margin() {
        return this.horizontal_margin;
    }

    public final PopUpOnboardingLotteStyle getLotte_style() {
        return this.lotte_style;
    }

    public final int getMax_count() {
        return this.max_count;
    }

    public final PeriodicFrequencyCappingConfig getPeriodic_frequency_capping_config() {
        return this.periodic_frequency_capping_config;
    }

    @NotNull
    public final CrossButtonPosition getPosition() {
        return this.position;
    }

    @NotNull
    public final PopupSource getSource() {
        return this.source;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final boolean getWidget_background_transparency() {
        return this.widget_background_transparency;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.max_count, defpackage.w.b(androidx.appcompat.widget.a1.c(this.aspect_ratio, androidx.camera.camera2.internal.l.b(this.horizontal_margin, (this.banner_type.hashCode() + ((this.card_type.hashCode() + ((this.position.hashCode() + defpackage.w.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.background_transparency), 37, this.autodismiss)) * 37)) * 37)) * 37, 37), 37), 37, this.url), 37);
        Cta cta = this.cta;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.auto_close_time, defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.c((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.dismissible), 37, this.entity_id), 37, this.entity_type), 37, this.is_frequency_capping_enabled), 37), 37, this.dynamic_info);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iC = defpackage.w.c((iD + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.widget_background_transparency);
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyle = this.lotte_style;
        int iHashCode = (iC + (popUpOnboardingLotteStyle != null ? popUpOnboardingLotteStyle.hashCode() : 0)) * 37;
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig = this.periodic_frequency_capping_config;
        int iHashCode2 = (this.source.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (periodicFrequencyCappingConfig != null ? periodicFrequencyCappingConfig.hashCode() : 0)) * 37, 37, this.dynamic_info_v2)) * 37;
        PopupBackground popupBackground = this.background;
        int iHashCode3 = iHashCode2 + (popupBackground != null ? popupBackground.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_frequency_capping_enabled, reason: from getter */
    public final boolean getIs_frequency_capping_enabled() {
        return this.is_frequency_capping_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("background_transparency=", arrayList, this.background_transparency);
        com.appsflyer.internal.k.y("autodismiss=", arrayList, this.autodismiss);
        arrayList.add("position=" + this.position);
        arrayList.add("card_type=" + this.card_type);
        arrayList.add("banner_type=" + this.banner_type);
        com.appsflyer.internal.k.q(this.horizontal_margin, "horizontal_margin=", arrayList);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
        com.appsflyer.internal.k.q(this.max_count, "max_count=", arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.appsflyer.internal.k.y("dismissible=", arrayList, this.dismissible);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
        com.appsflyer.internal.k.q(this.auto_close_time, "auto_close_time=", arrayList);
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.appsflyer.internal.k.y("widget_background_transparency=", arrayList, this.widget_background_transparency);
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyle = this.lotte_style;
        if (popUpOnboardingLotteStyle != null) {
            arrayList.add("lotte_style=" + popUpOnboardingLotteStyle);
        }
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig = this.periodic_frequency_capping_config;
        if (periodicFrequencyCappingConfig != null) {
            arrayList.add("periodic_frequency_capping_config=" + periodicFrequencyCappingConfig);
        }
        if (!this.dynamic_info_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
        }
        arrayList.add("source=" + this.source);
        PopupBackground popupBackground = this.background;
        if (popupBackground != null) {
            arrayList.add("background=" + popupBackground);
        }
        return CollectionsKt.b0(arrayList, ", ", "PopUpWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BANNER_TYPE_INVALID", "BANNER_TYPE_WEBVIEW", "BANNER_TYPE_IMAGE", "BANNER_TYPE_VIDEO", "BANNER_TYPE_LOTTIE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_LOTTIE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_VIDEO;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_WEBVIEW;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BannerType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BannerType> ADAPTER = new ci(kotlin.jvm.internal.q.a(BannerType.class), Syntax.PROTO_3, BANNER_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26777a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_IMAGE extends BannerType {

            @NotNull
            public static final BANNER_TYPE_IMAGE INSTANCE = new BANNER_TYPE_IMAGE();

            private BANNER_TYPE_IMAGE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_IMAGE);
            }

            public final int hashCode() {
                return 1793227234;
            }

            public final String toString() {
                return "BANNER_TYPE_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_INVALID extends BannerType {

            @NotNull
            public static final BANNER_TYPE_INVALID INSTANCE = new BANNER_TYPE_INVALID();

            private BANNER_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1057339582;
            }

            public final String toString() {
                return "BANNER_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_LOTTIE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_LOTTIE extends BannerType {

            @NotNull
            public static final BANNER_TYPE_LOTTIE INSTANCE = new BANNER_TYPE_LOTTIE();

            private BANNER_TYPE_LOTTIE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_LOTTIE);
            }

            public final int hashCode() {
                return -156217384;
            }

            public final String toString() {
                return "BANNER_TYPE_LOTTIE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_VIDEO;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_VIDEO extends BannerType {

            @NotNull
            public static final BANNER_TYPE_VIDEO INSTANCE = new BANNER_TYPE_VIDEO();

            private BANNER_TYPE_VIDEO() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_VIDEO);
            }

            public final int hashCode() {
                return 1805116674;
            }

            public final String toString() {
                return "BANNER_TYPE_VIDEO";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$BANNER_TYPE_WEBVIEW;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_WEBVIEW extends BannerType {

            @NotNull
            public static final BANNER_TYPE_WEBVIEW INSTANCE = new BANNER_TYPE_WEBVIEW();

            private BANNER_TYPE_WEBVIEW() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_WEBVIEW);
            }

            public final int hashCode() {
                return 321979072;
            }

            public final String toString() {
                return "BANNER_TYPE_WEBVIEW";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static BannerType a(int i2) {
                if (i2 == 0) {
                    return BANNER_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return BANNER_TYPE_WEBVIEW.INSTANCE;
                }
                if (i2 == 2) {
                    return BANNER_TYPE_IMAGE.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : BANNER_TYPE_LOTTIE.INSTANCE;
                }
                return BANNER_TYPE_VIDEO.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$BannerType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BannerType {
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

            @Override // com.swiggy.gandalf.widgets.v2.PopUpWidget.BannerType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27132a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BannerType(int i2) {
            this.f26777a = i2;
        }

        @NotNull
        public static final BannerType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27132a() {
            return this.f26777a;
        }

        public /* synthetic */ BannerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CARD_TYPE_INVALID", "CARD_TYPE_HALF_CARD", "CARD_TYPE_POPUP", "CARD_TYPE_FULL_SCREEN", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_FULL_SCREEN;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_HALF_CARD;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_POPUP;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CardType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CardType> ADAPTER = new di(kotlin.jvm.internal.q.a(CardType.class), Syntax.PROTO_3, CARD_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26778a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_FULL_SCREEN;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_TYPE_FULL_SCREEN extends CardType {

            @NotNull
            public static final CARD_TYPE_FULL_SCREEN INSTANCE = new CARD_TYPE_FULL_SCREEN();

            private CARD_TYPE_FULL_SCREEN() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_TYPE_FULL_SCREEN);
            }

            public final int hashCode() {
                return -1410727549;
            }

            public final String toString() {
                return "CARD_TYPE_FULL_SCREEN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_HALF_CARD;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_TYPE_HALF_CARD extends CardType {

            @NotNull
            public static final CARD_TYPE_HALF_CARD INSTANCE = new CARD_TYPE_HALF_CARD();

            private CARD_TYPE_HALF_CARD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_TYPE_HALF_CARD);
            }

            public final int hashCode() {
                return 210985667;
            }

            public final String toString() {
                return "CARD_TYPE_HALF_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_TYPE_INVALID extends CardType {

            @NotNull
            public static final CARD_TYPE_INVALID INSTANCE = new CARD_TYPE_INVALID();

            private CARD_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1336009406;
            }

            public final String toString() {
                return "CARD_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$CARD_TYPE_POPUP;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_TYPE_POPUP extends CardType {

            @NotNull
            public static final CARD_TYPE_POPUP INSTANCE = new CARD_TYPE_POPUP();

            private CARD_TYPE_POPUP() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_TYPE_POPUP);
            }

            public final int hashCode() {
                return 1759832883;
            }

            public final String toString() {
                return "CARD_TYPE_POPUP";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static CardType a(int i2) {
                if (i2 == 0) {
                    return CARD_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return CARD_TYPE_HALF_CARD.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : CARD_TYPE_FULL_SCREEN.INSTANCE;
                }
                return CARD_TYPE_POPUP.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CardType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CardType {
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

            @Override // com.swiggy.gandalf.widgets.v2.PopUpWidget.CardType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27132a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CardType(int i2) {
            this.f26778a = i2;
        }

        @NotNull
        public static final CardType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27132a() {
            return this.f26778a;
        }

        public /* synthetic */ CardType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CROSS_BUTTON_POSITION_INVALID", "CROSS_BUTTON_POSITION_NONE", "CROSS_BUTTON_POSITION_TOP_LEFT", "CROSS_BUTTON_POSITION_TOP_RIGHT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_NONE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CrossButtonPosition implements WireEnum {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26779a;
        public static final Companion b = new Companion();

        @NotNull
        public static final ProtoAdapter<CrossButtonPosition> ADAPTER = new fi(kotlin.jvm.internal.q.a(CrossButtonPosition.class), Syntax.PROTO_3, CROSS_BUTTON_POSITION_INVALID.INSTANCE);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CROSS_BUTTON_POSITION_INVALID extends CrossButtonPosition {

            @NotNull
            public static final CROSS_BUTTON_POSITION_INVALID INSTANCE = new CROSS_BUTTON_POSITION_INVALID();

            private CROSS_BUTTON_POSITION_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CROSS_BUTTON_POSITION_INVALID);
            }

            public final int hashCode() {
                return 43746171;
            }

            public final String toString() {
                return "CROSS_BUTTON_POSITION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_NONE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CROSS_BUTTON_POSITION_NONE extends CrossButtonPosition {

            @NotNull
            public static final CROSS_BUTTON_POSITION_NONE INSTANCE = new CROSS_BUTTON_POSITION_NONE();

            private CROSS_BUTTON_POSITION_NONE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CROSS_BUTTON_POSITION_NONE);
            }

            public final int hashCode() {
                return 782705684;
            }

            public final String toString() {
                return "CROSS_BUTTON_POSITION_NONE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CROSS_BUTTON_POSITION_TOP_LEFT extends CrossButtonPosition {

            @NotNull
            public static final CROSS_BUTTON_POSITION_TOP_LEFT INSTANCE = new CROSS_BUTTON_POSITION_TOP_LEFT();

            private CROSS_BUTTON_POSITION_TOP_LEFT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CROSS_BUTTON_POSITION_TOP_LEFT);
            }

            public final int hashCode() {
                return -204360787;
            }

            public final String toString() {
                return "CROSS_BUTTON_POSITION_TOP_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$CROSS_BUTTON_POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CROSS_BUTTON_POSITION_TOP_RIGHT extends CrossButtonPosition {

            @NotNull
            public static final CROSS_BUTTON_POSITION_TOP_RIGHT INSTANCE = new CROSS_BUTTON_POSITION_TOP_RIGHT();

            private CROSS_BUTTON_POSITION_TOP_RIGHT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CROSS_BUTTON_POSITION_TOP_RIGHT);
            }

            public final int hashCode() {
                return -2034556138;
            }

            public final String toString() {
                return "CROSS_BUTTON_POSITION_TOP_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static CrossButtonPosition a(int i2) {
                if (i2 == 0) {
                    return CROSS_BUTTON_POSITION_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return CROSS_BUTTON_POSITION_NONE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : CROSS_BUTTON_POSITION_TOP_RIGHT.INSTANCE;
                }
                return CROSS_BUTTON_POSITION_TOP_LEFT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CrossButtonPosition {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f26780c;

            public Unrecognized(int i2) {
                super(i2, null);
                this.f26780c = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.f26780c == ((Unrecognized) obj).f26780c;
            }

            @Override // com.swiggy.gandalf.widgets.v2.PopUpWidget.CrossButtonPosition, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27132a() {
                return this.f26780c;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f26780c);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.f26780c, "Unrecognized(value=", ")");
            }
        }

        private CrossButtonPosition(int i2) {
            this.f26779a = i2;
        }

        @NotNull
        public static final CrossButtonPosition fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27132a() {
            return this.f26779a;
        }

        public /* synthetic */ CrossButtonPosition(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POPUP_SOURCE_INVALID", "POPUP_SOURCE_HABIT_FORMING", "POPUP_SOURCE_DEFAULT", "POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_HABIT_FORMING;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class PopupSource implements WireEnum {

        @NotNull
        public static final ProtoAdapter<PopupSource> ADAPTER = new gi(kotlin.jvm.internal.q.a(PopupSource.class), Syntax.PROTO_3, POPUP_SOURCE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26781a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static PopupSource a(int i2) {
                if (i2 == 0) {
                    return POPUP_SOURCE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return POPUP_SOURCE_HABIT_FORMING.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE.INSTANCE;
                }
                return POPUP_SOURCE_DEFAULT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POPUP_SOURCE_DEFAULT extends PopupSource {

            @NotNull
            public static final POPUP_SOURCE_DEFAULT INSTANCE = new POPUP_SOURCE_DEFAULT();

            private POPUP_SOURCE_DEFAULT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POPUP_SOURCE_DEFAULT);
            }

            public final int hashCode() {
                return 86017944;
            }

            public final String toString() {
                return "POPUP_SOURCE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_HABIT_FORMING;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POPUP_SOURCE_HABIT_FORMING extends PopupSource {

            @NotNull
            public static final POPUP_SOURCE_HABIT_FORMING INSTANCE = new POPUP_SOURCE_HABIT_FORMING();

            private POPUP_SOURCE_HABIT_FORMING() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POPUP_SOURCE_HABIT_FORMING);
            }

            public final int hashCode() {
                return 828497098;
            }

            public final String toString() {
                return "POPUP_SOURCE_HABIT_FORMING";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POPUP_SOURCE_INVALID extends PopupSource {

            @NotNull
            public static final POPUP_SOURCE_INVALID INSTANCE = new POPUP_SOURCE_INVALID();

            private POPUP_SOURCE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POPUP_SOURCE_INVALID);
            }

            public final int hashCode() {
                return 500998990;
            }

            public final String toString() {
                return "POPUP_SOURCE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE extends PopupSource {

            @NotNull
            public static final POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE INSTANCE = new POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE();

            private POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE);
            }

            public final int hashCode() {
                return -1799924947;
            }

            public final String toString() {
                return "POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$PopupSource;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends PopupSource {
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

            @Override // com.swiggy.gandalf.widgets.v2.PopUpWidget.PopupSource, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27132a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private PopupSource(int i2) {
            this.f26781a = i2;
        }

        @NotNull
        public static final PopupSource fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27132a() {
            return this.f26781a;
        }

        public /* synthetic */ PopupSource(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public PopUpWidget() {
        this(false, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0, null, false, null, null, false, 0, null, null, false, null, null, null, null, null, null, 16777215, null);
    }

    public PopUpWidget(boolean z, boolean z2, @NotNull CrossButtonPosition crossButtonPosition, @NotNull CardType cardType, @NotNull BannerType bannerType, int i2, float f2, @NotNull String str, int i3, Cta cta, boolean z3, @NotNull String str2, @NotNull String str3, boolean z4, int i4, @NotNull List<DynamicInfo> list, FrequencyCapping frequencyCapping, boolean z5, PopUpOnboardingLotteStyle popUpOnboardingLotteStyle, PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig, @NotNull List<DynamicInfoV2> list2, @NotNull PopupSource popupSource, PopupBackground popupBackground, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background_transparency = z;
        this.autodismiss = z2;
        this.position = crossButtonPosition;
        this.card_type = cardType;
        this.banner_type = bannerType;
        this.horizontal_margin = i2;
        this.aspect_ratio = f2;
        this.url = str;
        this.max_count = i3;
        this.cta = cta;
        this.dismissible = z3;
        this.entity_id = str2;
        this.entity_type = str3;
        this.is_frequency_capping_enabled = z4;
        this.auto_close_time = i4;
        this.frequency_capping = frequencyCapping;
        this.widget_background_transparency = z5;
        this.lotte_style = popUpOnboardingLotteStyle;
        this.periodic_frequency_capping_config = periodicFrequencyCappingConfig;
        this.source = popupSource;
        this.background = popupBackground;
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list);
        this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list2);
    }
}
