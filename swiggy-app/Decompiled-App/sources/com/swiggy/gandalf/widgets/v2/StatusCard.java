package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u000eJKLMNOPQRSTUVWBÁ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b=\u00106R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010D\u001a\u0004\bE\u0010FR&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010G\u001a\u0004\bH\u0010I¨\u0006X"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderSection;", "header_section", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection;", "core_section", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$StatusPill;", "status_pill", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$LoaderCard;", "loader_card", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoCTACard;", "two_cta_card", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerCard;", "chest_of_drawer_card", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lottie_info", "image_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "meta", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CollapsedStateHeaderSection;", "collapsed_state_header_section", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoTextCard;", "two_text_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderSection;Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection;Lcom/swiggy/gandalf/widgets/v2/StatusCard$StatusPill;Lcom/swiggy/gandalf/widgets/v2/StatusCard$LoaderCard;Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoCTACard;Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerCard;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/StatusCard$CollapsedStateHeaderSection;Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoTextCard;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderSection;", "getHeader_section", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderSection;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection;", "getCore_section", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$StatusPill;", "getStatus_pill", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$StatusPill;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$LoaderCard;", "getLoader_card", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$LoaderCard;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoCTACard;", "getTwo_cta_card", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoCTACard;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerCard;", "getChest_of_drawer_card", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerCard;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLottie_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CollapsedStateHeaderSection;", "getCollapsed_state_header_section", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$CollapsedStateHeaderSection;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoTextCard;", "getTwo_text_card", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoTextCard;", "Ljava/util/Map;", "getMeta", "()Ljava/util/Map;", "TwoTextCard", "HeaderSection", "ScalingLottie", "CoreSection", "RatingDetails", "BodyMessage", "StatusPill", "HeaderInfo", "LoaderCard", "TwoCTACard", "PillItems", "ChestOfDrawerCard", "ChestOfDrawerItem", "CollapsedStateHeaderSection", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StatusCard extends Message {

    @NotNull
    public static final ProtoAdapter<StatusCard> ADAPTER = new lm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StatusCard.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$ChestOfDrawerCard#ADAPTER", jsonName = "chestOfDrawerCard", oneofName = "footer_section", schemaIndex = 5, tag = 13)
    private final ChestOfDrawerCard chest_of_drawer_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$CollapsedStateHeaderSection#ADAPTER", jsonName = "collapsedStateHeaderSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 12)
    private final CollapsedStateHeaderSection collapsed_state_header_section;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$CoreSection#ADAPTER", jsonName = "coreSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CoreSection core_section;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$HeaderSection#ADAPTER", jsonName = "headerSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final HeaderSection header_section;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 6)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", oneofName = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, schemaIndex = 9, tag = 9)
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$LoaderCard#ADAPTER", jsonName = "loaderCard", oneofName = "footer_section", schemaIndex = 3, tag = 4)
    private final LoaderCard loader_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "lottieInfo", oneofName = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, schemaIndex = 8, tag = 8)
    private final LotteInfoLayoutCard.LotteCardInfo lottie_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 11, tag = 11)
    @NotNull
    private final Map<String, String> meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$StatusPill#ADAPTER", jsonName = "statusPill", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StatusPill status_pill;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$TwoCTACard#ADAPTER", jsonName = "twoCtaCard", oneofName = "footer_section", schemaIndex = 4, tag = 5)
    private final TwoCTACard two_cta_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$TwoTextCard#ADAPTER", jsonName = "twoTextCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final TwoTextCard two_text_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 7)
    private final Padding widget_padding;

    public /* synthetic */ StatusCard(HeaderSection headerSection, CoreSection coreSection, StatusPill statusPill, LoaderCard loaderCard, TwoCTACard twoCTACard, ChestOfDrawerCard chestOfDrawerCard, String str, Padding padding, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, String str2, Analytics analytics, Map map, CollapsedStateHeaderSection collapsedStateHeaderSection, TwoTextCard twoTextCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : headerSection, (i2 & 2) != 0 ? null : coreSection, (i2 & 4) != 0 ? null : statusPill, (i2 & 8) != 0 ? null : loaderCard, (i2 & 16) != 0 ? null : twoCTACard, (i2 & 32) != 0 ? null : chestOfDrawerCard, (i2 & 64) != 0 ? "" : str, (i2 & 128) != 0 ? null : padding, (i2 & 256) != 0 ? null : lotteCardInfo, (i2 & 512) != 0 ? null : str2, (i2 & 1024) != 0 ? null : analytics, (i2 & Barcode.FORMAT_PDF417) != 0 ? kotlin.collections.p0.c() : map, (i2 & 4096) != 0 ? null : collapsedStateHeaderSection, (i2 & 8192) == 0 ? twoTextCard : null, (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static StatusCard a(StatusCard statusCard, HeaderSection headerSection, CoreSection coreSection, StatusPill statusPill, LoaderCard loaderCard, TwoCTACard twoCTACard, ChestOfDrawerCard chestOfDrawerCard, Padding padding, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, Analytics analytics, CollapsedStateHeaderSection collapsedStateHeaderSection, TwoTextCard twoTextCard, ByteString byteString) {
        String str = statusCard.id;
        String str2 = statusCard.image_id;
        Map<String, String> map = statusCard.meta;
        statusCard.getClass();
        return new StatusCard(headerSection, coreSection, statusPill, loaderCard, twoCTACard, chestOfDrawerCard, str, padding, lotteCardInfo, str2, analytics, map, collapsedStateHeaderSection, twoTextCard, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StatusCard)) {
            return false;
        }
        StatusCard statusCard = (StatusCard) obj;
        return Intrinsics.e(unknownFields(), statusCard.unknownFields()) && Intrinsics.e(this.header_section, statusCard.header_section) && Intrinsics.e(this.core_section, statusCard.core_section) && Intrinsics.e(this.status_pill, statusCard.status_pill) && Intrinsics.e(this.loader_card, statusCard.loader_card) && Intrinsics.e(this.two_cta_card, statusCard.two_cta_card) && Intrinsics.e(this.chest_of_drawer_card, statusCard.chest_of_drawer_card) && Intrinsics.e(this.id, statusCard.id) && Intrinsics.e(this.widget_padding, statusCard.widget_padding) && Intrinsics.e(this.lottie_info, statusCard.lottie_info) && Intrinsics.e(this.image_id, statusCard.image_id) && Intrinsics.e(this.analytics, statusCard.analytics) && Intrinsics.e(this.meta, statusCard.meta) && Intrinsics.e(this.collapsed_state_header_section, statusCard.collapsed_state_header_section) && Intrinsics.e(this.two_text_card, statusCard.two_text_card);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final ChestOfDrawerCard getChest_of_drawer_card() {
        return this.chest_of_drawer_card;
    }

    public final CollapsedStateHeaderSection getCollapsed_state_header_section() {
        return this.collapsed_state_header_section;
    }

    public final CoreSection getCore_section() {
        return this.core_section;
    }

    public final HeaderSection getHeader_section() {
        return this.header_section;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getImage_id() {
        return this.image_id;
    }

    public final LoaderCard getLoader_card() {
        return this.loader_card;
    }

    public final LotteInfoLayoutCard.LotteCardInfo getLottie_info() {
        return this.lottie_info;
    }

    @NotNull
    public final Map<String, String> getMeta() {
        return this.meta;
    }

    public final StatusPill getStatus_pill() {
        return this.status_pill;
    }

    public final TwoCTACard getTwo_cta_card() {
        return this.two_cta_card;
    }

    public final TwoTextCard getTwo_text_card() {
        return this.two_text_card;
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
        HeaderSection headerSection = this.header_section;
        int iHashCode2 = (iHashCode + (headerSection != null ? headerSection.hashCode() : 0)) * 37;
        CoreSection coreSection = this.core_section;
        int iHashCode3 = (iHashCode2 + (coreSection != null ? coreSection.hashCode() : 0)) * 37;
        StatusPill statusPill = this.status_pill;
        int iHashCode4 = (iHashCode3 + (statusPill != null ? statusPill.hashCode() : 0)) * 37;
        LoaderCard loaderCard = this.loader_card;
        int iHashCode5 = (iHashCode4 + (loaderCard != null ? loaderCard.hashCode() : 0)) * 37;
        TwoCTACard twoCTACard = this.two_cta_card;
        int iHashCode6 = (iHashCode5 + (twoCTACard != null ? twoCTACard.hashCode() : 0)) * 37;
        ChestOfDrawerCard chestOfDrawerCard = this.chest_of_drawer_card;
        int iB = defpackage.w.b((iHashCode6 + (chestOfDrawerCard != null ? chestOfDrawerCard.hashCode() : 0)) * 37, 37, this.id);
        Padding padding = this.widget_padding;
        int iHashCode7 = (iB + (padding != null ? padding.hashCode() : 0)) * 37;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
        int iHashCode8 = (iHashCode7 + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
        String str = this.image_id;
        int iHashCode9 = (iHashCode8 + (str != null ? str.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iD = androidx.activity.a.d(this.meta, (iHashCode9 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37);
        CollapsedStateHeaderSection collapsedStateHeaderSection = this.collapsed_state_header_section;
        int iHashCode10 = (iD + (collapsedStateHeaderSection != null ? collapsedStateHeaderSection.hashCode() : 0)) * 37;
        TwoTextCard twoTextCard = this.two_text_card;
        int iHashCode11 = iHashCode10 + (twoTextCard != null ? twoTextCard.hashCode() : 0);
        this.hashCode = iHashCode11;
        return iHashCode11;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        HeaderSection headerSection = this.header_section;
        if (headerSection != null) {
            arrayList.add("header_section=" + headerSection);
        }
        CoreSection coreSection = this.core_section;
        if (coreSection != null) {
            arrayList.add("core_section=" + coreSection);
        }
        StatusPill statusPill = this.status_pill;
        if (statusPill != null) {
            arrayList.add("status_pill=" + statusPill);
        }
        LoaderCard loaderCard = this.loader_card;
        if (loaderCard != null) {
            arrayList.add("loader_card=" + loaderCard);
        }
        TwoCTACard twoCTACard = this.two_cta_card;
        if (twoCTACard != null) {
            arrayList.add("two_cta_card=" + twoCTACard);
        }
        ChestOfDrawerCard chestOfDrawerCard = this.chest_of_drawer_card;
        if (chestOfDrawerCard != null) {
            arrayList.add("chest_of_drawer_card=" + chestOfDrawerCard);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
        if (lotteCardInfo != null) {
            arrayList.add("lottie_info=" + lotteCardInfo);
        }
        String str = this.image_id;
        if (str != null) {
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(str), arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        if (!this.meta.isEmpty()) {
            com.swiggy.assure.v1.x0.A("meta=", this.meta, arrayList);
        }
        CollapsedStateHeaderSection collapsedStateHeaderSection = this.collapsed_state_header_section;
        if (collapsedStateHeaderSection != null) {
            arrayList.add("collapsed_state_header_section=" + collapsedStateHeaderSection);
        }
        TwoTextCard twoTextCard = this.two_text_card;
        if (twoTextCard != null) {
            arrayList.add("two_text_card=" + twoTextCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "StatusCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u008b\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b,\u0010(R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection;", "Lcom/squareup/wire/Message;", "", "", "status_start_icon_id", "status_text", "status_colour", "title_message", "title_colour", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "body_layout", "", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$BodyMessage;", "messages", "", "show_ratings", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lottie_info", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$RatingDetails;", "rating_details", "collapsed_state_lottie_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;Ljava/util/List;ZLcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Lcom/swiggy/gandalf/widgets/v2/StatusCard$RatingDetails;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus_start_icon_id", "()Ljava/lang/String;", "getStatus_text", "getStatus_colour", "getTitle_message", "getTitle_colour", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "getBody_layout", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "Z", "getShow_ratings", "()Z", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLottie_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$RatingDetails;", "getRating_details", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$RatingDetails;", "getCollapsed_state_lottie_info", "Ljava/util/List;", "getMessages", "()Ljava/util/List;", "BodyLayout", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CoreSection extends Message {

        @NotNull
        public static final ProtoAdapter<CoreSection> ADAPTER = new nm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CoreSection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.CoreSection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$CoreSection$BodyLayout#ADAPTER", jsonName = "bodyLayout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final BodyLayout body_layout;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "collapsedStateLottieInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final LotteInfoLayoutCard.LotteCardInfo collapsed_state_lottie_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "lottieInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final LotteInfoLayoutCard.LotteCardInfo lottie_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$BodyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
        @NotNull
        private final List<BodyMessage> messages;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$RatingDetails#ADAPTER", jsonName = "ratingDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        private final RatingDetails rating_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showRatings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final boolean show_ratings;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String status_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusStartIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String status_start_icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String status_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String title_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String title_message;

        public CoreSection(String str, String str2, String str3, String str4, String str5, BodyLayout bodyLayout, List list, boolean z, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, RatingDetails ratingDetails, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? BodyLayout.BODY_LAYOUT_INVALID.INSTANCE : bodyLayout, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : lotteCardInfo, (i2 & 512) != 0 ? null : ratingDetails, (i2 & 1024) != 0 ? null : lotteCardInfo2, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
        }

        public static CoreSection a(CoreSection coreSection, List list, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, RatingDetails ratingDetails, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2, ByteString byteString) {
            String str = coreSection.status_start_icon_id;
            String str2 = coreSection.status_text;
            String str3 = coreSection.status_colour;
            String str4 = coreSection.title_message;
            String str5 = coreSection.title_colour;
            BodyLayout bodyLayout = coreSection.body_layout;
            boolean z = coreSection.show_ratings;
            coreSection.getClass();
            return new CoreSection(str, str2, str3, str4, str5, bodyLayout, list, z, lotteCardInfo, ratingDetails, lotteCardInfo2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CoreSection)) {
                return false;
            }
            CoreSection coreSection = (CoreSection) obj;
            return Intrinsics.e(unknownFields(), coreSection.unknownFields()) && Intrinsics.e(this.status_start_icon_id, coreSection.status_start_icon_id) && Intrinsics.e(this.status_text, coreSection.status_text) && Intrinsics.e(this.status_colour, coreSection.status_colour) && Intrinsics.e(this.title_message, coreSection.title_message) && Intrinsics.e(this.title_colour, coreSection.title_colour) && Intrinsics.e(this.body_layout, coreSection.body_layout) && Intrinsics.e(this.messages, coreSection.messages) && this.show_ratings == coreSection.show_ratings && Intrinsics.e(this.lottie_info, coreSection.lottie_info) && Intrinsics.e(this.rating_details, coreSection.rating_details) && Intrinsics.e(this.collapsed_state_lottie_info, coreSection.collapsed_state_lottie_info);
        }

        @NotNull
        public final BodyLayout getBody_layout() {
            return this.body_layout;
        }

        public final LotteInfoLayoutCard.LotteCardInfo getCollapsed_state_lottie_info() {
            return this.collapsed_state_lottie_info;
        }

        public final LotteInfoLayoutCard.LotteCardInfo getLottie_info() {
            return this.lottie_info;
        }

        @NotNull
        public final List<BodyMessage> getMessages() {
            return this.messages;
        }

        public final RatingDetails getRating_details() {
            return this.rating_details;
        }

        public final boolean getShow_ratings() {
            return this.show_ratings;
        }

        @NotNull
        public final String getStatus_colour() {
            return this.status_colour;
        }

        @NotNull
        public final String getStatus_start_icon_id() {
            return this.status_start_icon_id;
        }

        @NotNull
        public final String getStatus_text() {
            return this.status_text;
        }

        @NotNull
        public final String getTitle_colour() {
            return this.title_colour;
        }

        @NotNull
        public final String getTitle_message() {
            return this.title_message;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = defpackage.w.c(androidx.camera.camera2.internal.l.d((this.body_layout.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status_start_icon_id), 37, this.status_text), 37, this.status_colour), 37, this.title_message), 37, this.title_colour)) * 37, 37, this.messages), 37, this.show_ratings);
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
            int iHashCode = (iC + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
            RatingDetails ratingDetails = this.rating_details;
            int iHashCode2 = (iHashCode + (ratingDetails != null ? ratingDetails.hashCode() : 0)) * 37;
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2 = this.collapsed_state_lottie_info;
            int iHashCode3 = iHashCode2 + (lotteCardInfo2 != null ? lotteCardInfo2.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("status_start_icon_id=", Internal.sanitize(this.status_start_icon_id), arrayList);
            com.google.android.gms.internal.ads.a.v("status_text=", Internal.sanitize(this.status_text), arrayList);
            com.google.android.gms.internal.ads.a.v("status_colour=", Internal.sanitize(this.status_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("title_message=", Internal.sanitize(this.title_message), arrayList);
            com.google.android.gms.internal.ads.a.v("title_colour=", Internal.sanitize(this.title_colour), arrayList);
            arrayList.add("body_layout=" + this.body_layout);
            if (!this.messages.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("messages=", arrayList, this.messages);
            }
            com.appsflyer.internal.k.y("show_ratings=", arrayList, this.show_ratings);
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
            if (lotteCardInfo != null) {
                arrayList.add("lottie_info=" + lotteCardInfo);
            }
            RatingDetails ratingDetails = this.rating_details;
            if (ratingDetails != null) {
                arrayList.add("rating_details=" + ratingDetails);
            }
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2 = this.collapsed_state_lottie_info;
            if (lotteCardInfo2 != null) {
                arrayList.add("collapsed_state_lottie_info=" + lotteCardInfo2);
            }
            return CollectionsKt.b0(arrayList, ", ", "CoreSection{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BODY_LAYOUT_INVALID", "BODY_LAYOUT_SWIPE", "BODY_LAYOUT_LIST", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$BODY_LAYOUT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$BODY_LAYOUT_LIST;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$BODY_LAYOUT_SWIPE;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class BodyLayout implements WireEnum {

            @NotNull
            public static final ProtoAdapter<BodyLayout> ADAPTER = new mm(kotlin.jvm.internal.q.a(BodyLayout.class), Syntax.PROTO_3, BODY_LAYOUT_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26798a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$BODY_LAYOUT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BODY_LAYOUT_INVALID extends BodyLayout {

                @NotNull
                public static final BODY_LAYOUT_INVALID INSTANCE = new BODY_LAYOUT_INVALID();

                private BODY_LAYOUT_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BODY_LAYOUT_INVALID);
                }

                public final int hashCode() {
                    return 350620238;
                }

                public final String toString() {
                    return "BODY_LAYOUT_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$BODY_LAYOUT_LIST;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BODY_LAYOUT_LIST extends BodyLayout {

                @NotNull
                public static final BODY_LAYOUT_LIST INSTANCE = new BODY_LAYOUT_LIST();

                private BODY_LAYOUT_LIST() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BODY_LAYOUT_LIST);
                }

                public final int hashCode() {
                    return -1646901369;
                }

                public final String toString() {
                    return "BODY_LAYOUT_LIST";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$BODY_LAYOUT_SWIPE;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BODY_LAYOUT_SWIPE extends BodyLayout {

                @NotNull
                public static final BODY_LAYOUT_SWIPE INSTANCE = new BODY_LAYOUT_SWIPE();

                private BODY_LAYOUT_SWIPE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BODY_LAYOUT_SWIPE);
                }

                public final int hashCode() {
                    return 492537169;
                }

                public final String toString() {
                    return "BODY_LAYOUT_SWIPE";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$CoreSection$BodyLayout;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends BodyLayout {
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

                @Override // com.swiggy.gandalf.widgets.v2.StatusCard.CoreSection.BodyLayout, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26783a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private BodyLayout(int i2) {
                this.f26798a = i2;
            }

            @NotNull
            public static final BodyLayout fromValue(int i2) {
                if (i2 == 0) {
                    return BODY_LAYOUT_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : BODY_LAYOUT_LIST.INSTANCE;
                }
                return BODY_LAYOUT_SWIPE.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26783a() {
                return this.f26798a;
            }

            public /* synthetic */ BodyLayout(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public CoreSection() {
            this(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }

        public CoreSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull BodyLayout bodyLayout, @NotNull List<BodyMessage> list, boolean z, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, RatingDetails ratingDetails, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.status_start_icon_id = str;
            this.status_text = str2;
            this.status_colour = str3;
            this.title_message = str4;
            this.title_colour = str5;
            this.body_layout = bodyLayout;
            this.show_ratings = z;
            this.lottie_info = lotteCardInfo;
            this.rating_details = ratingDetails;
            this.collapsed_state_lottie_info = lotteCardInfo2;
            this.messages = Internal.immutableCopyOf("messages", list);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerItem;", "chest_of_drawer_items", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getChest_of_drawer_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ChestOfDrawerCard extends Message {

        @NotNull
        public static final ProtoAdapter<ChestOfDrawerCard> ADAPTER = new im(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ChestOfDrawerCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.ChestOfDrawerCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$ChestOfDrawerItem#ADAPTER", jsonName = "chestOfDrawerItems", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<ChestOfDrawerItem> chest_of_drawer_items;

        public ChestOfDrawerCard(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ChestOfDrawerCard)) {
                return false;
            }
            ChestOfDrawerCard chestOfDrawerCard = (ChestOfDrawerCard) obj;
            return Intrinsics.e(unknownFields(), chestOfDrawerCard.unknownFields()) && Intrinsics.e(this.chest_of_drawer_items, chestOfDrawerCard.chest_of_drawer_items);
        }

        @NotNull
        public final List<ChestOfDrawerItem> getChest_of_drawer_items() {
            return this.chest_of_drawer_items;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.chest_of_drawer_items.hashCode() + (unknownFields().hashCode() * 37);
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
            if (!this.chest_of_drawer_items.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("chest_of_drawer_items=", arrayList, this.chest_of_drawer_items);
            }
            return CollectionsKt.b0(arrayList, ", ", "ChestOfDrawerCard{", "}", null, 56);
        }

        public ChestOfDrawerCard() {
            this(null, null, 3, null);
        }

        public ChestOfDrawerCard(@NotNull List<ChestOfDrawerItem> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.chest_of_drawer_items = Internal.immutableCopyOf("chest_of_drawer_items", list);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$RatingDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "", "right_image_ids", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getRight_image_ids", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RatingDetails extends Message {

        @NotNull
        public static final ProtoAdapter<RatingDetails> ADAPTER = new sm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.RatingDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rightImageIds", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<String> right_image_ids;

        public RatingDetails(Cta cta, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static RatingDetails a(RatingDetails ratingDetails, Cta cta, ByteString byteString) {
            List<String> list = ratingDetails.right_image_ids;
            ratingDetails.getClass();
            return new RatingDetails(cta, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RatingDetails)) {
                return false;
            }
            RatingDetails ratingDetails = (RatingDetails) obj;
            return Intrinsics.e(unknownFields(), ratingDetails.unknownFields()) && Intrinsics.e(this.cta, ratingDetails.cta) && Intrinsics.e(this.right_image_ids, ratingDetails.right_image_ids);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final List<String> getRight_image_ids() {
            return this.right_image_ids;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Cta cta = this.cta;
            int iHashCode2 = this.right_image_ids.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37);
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
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            if (!this.right_image_ids.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("right_image_ids=", Internal.sanitize(this.right_image_ids), arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "RatingDetails{", "}", null, 56);
        }

        public RatingDetails() {
            this(null, null, null, 7, null);
        }

        public RatingDetails(Cta cta, @NotNull List<String> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.cta = cta;
            this.right_image_ids = Internal.immutableCopyOf("right_image_ids", list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$ScalingLottie;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lottie_info", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLottie_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "Ljava/lang/String;", "getImage", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ScalingLottie extends Message {

        @NotNull
        public static final ProtoAdapter<ScalingLottie> ADAPTER = new tm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScalingLottie.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.ScalingLottie", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "lottieInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final LotteInfoLayoutCard.LotteCardInfo lottie_info;

        public /* synthetic */ ScalingLottie(LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : lotteCardInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static ScalingLottie a(ScalingLottie scalingLottie, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, ByteString byteString) {
            String str = scalingLottie.image;
            scalingLottie.getClass();
            return new ScalingLottie(lotteCardInfo, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ScalingLottie)) {
                return false;
            }
            ScalingLottie scalingLottie = (ScalingLottie) obj;
            return Intrinsics.e(unknownFields(), scalingLottie.unknownFields()) && Intrinsics.e(this.lottie_info, scalingLottie.lottie_info) && Intrinsics.e(this.image, scalingLottie.image);
        }

        @NotNull
        public final String getImage() {
            return this.image;
        }

        public final LotteInfoLayoutCard.LotteCardInfo getLottie_info() {
            return this.lottie_info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
            int iHashCode2 = this.image.hashCode() + ((iHashCode + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37);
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
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
            if (lotteCardInfo != null) {
                arrayList.add("lottie_info=" + lotteCardInfo);
            }
            com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ScalingLottie{", "}", null, 56);
        }

        public ScalingLottie() {
            this(null, null, null, 7, null);
        }

        public ScalingLottie(LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.lottie_info = lotteCardInfo;
            this.image = str;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$LoaderCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "show_loader", "", "loader_current_value", "loader_max_value", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;ZIILcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Z", "getShow_loader", "()Z", "I", "getLoader_current_value", "()I", "getLoader_max_value", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LoaderCard extends Message {

        @NotNull
        public static final ProtoAdapter<LoaderCard> ADAPTER = new qm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LoaderCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.LoaderCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "loaderCurrentValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int loader_current_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "loaderMaxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final int loader_max_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showLoader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean show_loader;

        public /* synthetic */ LoaderCard(Cta cta, boolean z, int i2, int i3, Analytics analytics, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? null : cta, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? null : analytics, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static LoaderCard a(LoaderCard loaderCard, Cta cta, Analytics analytics, ByteString byteString) {
            boolean z = loaderCard.show_loader;
            int i2 = loaderCard.loader_current_value;
            int i3 = loaderCard.loader_max_value;
            loaderCard.getClass();
            return new LoaderCard(cta, z, i2, i3, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LoaderCard)) {
                return false;
            }
            LoaderCard loaderCard = (LoaderCard) obj;
            return Intrinsics.e(unknownFields(), loaderCard.unknownFields()) && Intrinsics.e(this.cta, loaderCard.cta) && this.show_loader == loaderCard.show_loader && this.loader_current_value == loaderCard.loader_current_value && this.loader_max_value == loaderCard.loader_max_value && Intrinsics.e(this.analytics, loaderCard.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final int getLoader_current_value() {
            return this.loader_current_value;
        }

        public final int getLoader_max_value() {
            return this.loader_max_value;
        }

        public final boolean getShow_loader() {
            return this.show_loader;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Cta cta = this.cta;
            int iB = androidx.camera.camera2.internal.l.b(this.loader_max_value, androidx.camera.camera2.internal.l.b(this.loader_current_value, defpackage.w.c((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.show_loader), 37), 37);
            Analytics analytics = this.analytics;
            int iHashCode2 = iB + (analytics != null ? analytics.hashCode() : 0);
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
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            com.appsflyer.internal.k.y("show_loader=", arrayList, this.show_loader);
            com.appsflyer.internal.k.q(this.loader_current_value, "loader_current_value=", arrayList);
            com.appsflyer.internal.k.q(this.loader_max_value, "loader_max_value=", arrayList);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "LoaderCard{", "}", null, 56);
        }

        public LoaderCard() {
            this(null, false, 0, 0, null, null, 63, null);
        }

        public LoaderCard(Cta cta, boolean z, int i2, int i3, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.cta = cta;
            this.show_loader = z;
            this.loader_current_value = i2;
            this.loader_max_value = i3;
            this.analytics = analytics;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$CollapsedStateHeaderSection;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "", "leading_icon", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "leading_text", "trailing_text", "header_text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/lang/String;", "getLeading_icon", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getLeading_text", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTrailing_text", "getHeader_text_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CollapsedStateHeaderSection extends Message {

        @NotNull
        public static final ProtoAdapter<CollapsedStateHeaderSection> ADAPTER = new km(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CollapsedStateHeaderSection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.CollapsedStateHeaderSection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final LinearGradient gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String header_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leadingIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String leading_icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "leadingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextInfo leading_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "trailingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TextInfo trailing_text;

        public /* synthetic */ CollapsedStateHeaderSection(LinearGradient linearGradient, String str, TextInfo textInfo, TextInfo textInfo2, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : linearGradient, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static CollapsedStateHeaderSection a(CollapsedStateHeaderSection collapsedStateHeaderSection, LinearGradient linearGradient, TextInfo textInfo, TextInfo textInfo2, ByteString byteString) {
            String str = collapsedStateHeaderSection.leading_icon;
            String str2 = collapsedStateHeaderSection.header_text_color;
            collapsedStateHeaderSection.getClass();
            return new CollapsedStateHeaderSection(linearGradient, str, textInfo, textInfo2, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CollapsedStateHeaderSection)) {
                return false;
            }
            CollapsedStateHeaderSection collapsedStateHeaderSection = (CollapsedStateHeaderSection) obj;
            return Intrinsics.e(unknownFields(), collapsedStateHeaderSection.unknownFields()) && Intrinsics.e(this.gradient, collapsedStateHeaderSection.gradient) && Intrinsics.e(this.leading_icon, collapsedStateHeaderSection.leading_icon) && Intrinsics.e(this.leading_text, collapsedStateHeaderSection.leading_text) && Intrinsics.e(this.trailing_text, collapsedStateHeaderSection.trailing_text) && Intrinsics.e(this.header_text_color, collapsedStateHeaderSection.header_text_color);
        }

        public final LinearGradient getGradient() {
            return this.gradient;
        }

        @NotNull
        public final String getHeader_text_color() {
            return this.header_text_color;
        }

        @NotNull
        public final String getLeading_icon() {
            return this.leading_icon;
        }

        public final TextInfo getLeading_text() {
            return this.leading_text;
        }

        public final TextInfo getTrailing_text() {
            return this.trailing_text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LinearGradient linearGradient = this.gradient;
            int iB = defpackage.w.b((iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.leading_icon);
            TextInfo textInfo = this.leading_text;
            int iHashCode2 = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.trailing_text;
            int iHashCode3 = this.header_text_color.hashCode() + ((iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37);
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
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("leading_icon=", Internal.sanitize(this.leading_icon), arrayList);
            TextInfo textInfo = this.leading_text;
            if (textInfo != null) {
                h.z("leading_text=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.trailing_text;
            if (textInfo2 != null) {
                h.z("trailing_text=", textInfo2, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("header_text_color=", Internal.sanitize(this.header_text_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CollapsedStateHeaderSection{", "}", null, 56);
        }

        public CollapsedStateHeaderSection() {
            this(null, null, null, null, null, null, 63, null);
        }

        public CollapsedStateHeaderSection(LinearGradient linearGradient, @NotNull String str, TextInfo textInfo, TextInfo textInfo2, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.gradient = linearGradient;
            this.leading_icon = str;
            this.leading_text = textInfo;
            this.trailing_text = textInfo2;
            this.header_text_color = str2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$PillItems;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "item_cta", "", "item_image_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "item_analytics", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "item_tooltip", "item_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getItem_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getItem_image_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getItem_analytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getItem_tooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getItem_text", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PillItems extends Message {

        @NotNull
        public static final ProtoAdapter<PillItems> ADAPTER = new rm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PillItems.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.PillItems", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "itemAnalytics", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Analytics item_analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "itemCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Cta item_cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String item_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String item_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipInfo#ADAPTER", jsonName = "itemTooltip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TooltipInfo item_tooltip;

        public /* synthetic */ PillItems(Cta cta, String str, Analytics analytics, TooltipInfo tooltipInfo, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : tooltipInfo, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static PillItems a(PillItems pillItems, Cta cta, Analytics analytics, TooltipInfo tooltipInfo, ByteString byteString) {
            String str = pillItems.item_image_id;
            String str2 = pillItems.item_text;
            pillItems.getClass();
            return new PillItems(cta, str, analytics, tooltipInfo, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PillItems)) {
                return false;
            }
            PillItems pillItems = (PillItems) obj;
            return Intrinsics.e(unknownFields(), pillItems.unknownFields()) && Intrinsics.e(this.item_cta, pillItems.item_cta) && Intrinsics.e(this.item_image_id, pillItems.item_image_id) && Intrinsics.e(this.item_analytics, pillItems.item_analytics) && Intrinsics.e(this.item_tooltip, pillItems.item_tooltip) && Intrinsics.e(this.item_text, pillItems.item_text);
        }

        public final Analytics getItem_analytics() {
            return this.item_analytics;
        }

        public final Cta getItem_cta() {
            return this.item_cta;
        }

        @NotNull
        public final String getItem_image_id() {
            return this.item_image_id;
        }

        @NotNull
        public final String getItem_text() {
            return this.item_text;
        }

        public final TooltipInfo getItem_tooltip() {
            return this.item_tooltip;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Cta cta = this.item_cta;
            int iB = defpackage.w.b((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.item_image_id);
            Analytics analytics = this.item_analytics;
            int iHashCode2 = (iB + (analytics != null ? analytics.hashCode() : 0)) * 37;
            TooltipInfo tooltipInfo = this.item_tooltip;
            int iHashCode3 = this.item_text.hashCode() + ((iHashCode2 + (tooltipInfo != null ? tooltipInfo.hashCode() : 0)) * 37);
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
            Cta cta = this.item_cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("item_cta=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("item_image_id=", Internal.sanitize(this.item_image_id), arrayList);
            Analytics analytics = this.item_analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("item_analytics=", analytics, arrayList);
            }
            TooltipInfo tooltipInfo = this.item_tooltip;
            if (tooltipInfo != null) {
                arrayList.add("item_tooltip=" + tooltipInfo);
            }
            com.google.android.gms.internal.ads.a.v("item_text=", Internal.sanitize(this.item_text), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "PillItems{", "}", null, 56);
        }

        public PillItems() {
            this(null, null, null, null, null, null, 63, null);
        }

        public PillItems(Cta cta, @NotNull String str, Analytics analytics, TooltipInfo tooltipInfo, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.item_cta = cta;
            this.item_image_id = str;
            this.item_analytics = analytics;
            this.item_tooltip = tooltipInfo;
            this.item_text = str2;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoTextCard;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "title_styling", "sub_title", "sub_title_styling", "background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "getTitle_styling", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "getSub_title", "getSub_title_styling", "getBackground_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TwoTextCard extends Message {

        @NotNull
        public static final ProtoAdapter<TwoTextCard> ADAPTER = new wm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TwoTextCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.TwoTextCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String sub_title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2$TextStyle#ADAPTER", jsonName = "subTitleStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TextBoxV2.TextStyle sub_title_styling;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2$TextStyle#ADAPTER", jsonName = "titleStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextBoxV2.TextStyle title_styling;

        public /* synthetic */ TwoTextCard(String str, TextBoxV2.TextStyle textStyle, String str2, TextBoxV2.TextStyle textStyle2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textStyle, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : textStyle2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static TwoTextCard a(TwoTextCard twoTextCard, TextBoxV2.TextStyle textStyle, TextBoxV2.TextStyle textStyle2, ByteString byteString) {
            String str = twoTextCard.title;
            String str2 = twoTextCard.sub_title;
            String str3 = twoTextCard.background_color;
            twoTextCard.getClass();
            return new TwoTextCard(str, textStyle, str2, textStyle2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TwoTextCard)) {
                return false;
            }
            TwoTextCard twoTextCard = (TwoTextCard) obj;
            return Intrinsics.e(unknownFields(), twoTextCard.unknownFields()) && Intrinsics.e(this.title, twoTextCard.title) && Intrinsics.e(this.title_styling, twoTextCard.title_styling) && Intrinsics.e(this.sub_title, twoTextCard.sub_title) && Intrinsics.e(this.sub_title_styling, twoTextCard.sub_title_styling) && Intrinsics.e(this.background_color, twoTextCard.background_color);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getSub_title() {
            return this.sub_title;
        }

        public final TextBoxV2.TextStyle getSub_title_styling() {
            return this.sub_title_styling;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final TextBoxV2.TextStyle getTitle_styling() {
            return this.title_styling;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
            TextBoxV2.TextStyle textStyle = this.title_styling;
            int iB2 = defpackage.w.b((iB + (textStyle != null ? textStyle.hashCode() : 0)) * 37, 37, this.sub_title);
            TextBoxV2.TextStyle textStyle2 = this.sub_title_styling;
            int iHashCode = this.background_color.hashCode() + ((iB2 + (textStyle2 != null ? textStyle2.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            TextBoxV2.TextStyle textStyle = this.title_styling;
            if (textStyle != null) {
                arrayList.add("title_styling=" + textStyle);
            }
            com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
            TextBoxV2.TextStyle textStyle2 = this.sub_title_styling;
            if (textStyle2 != null) {
                arrayList.add("sub_title_styling=" + textStyle2);
            }
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "TwoTextCard{", "}", null, 56);
        }

        public TwoTextCard() {
            this(null, null, null, null, null, null, 63, null);
        }

        public TwoTextCard(@NotNull String str, TextBoxV2.TextStyle textStyle, @NotNull String str2, TextBoxV2.TextStyle textStyle2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.title_styling = textStyle;
            this.sub_title = str2;
            this.sub_title_styling = textStyle2;
            this.background_color = str3;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "start_icon_id", "end_icon_id", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "header_icon_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getStart_icon_id", "()Ljava/lang/String;", "getEnd_icon_id", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getHeader_icon_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class HeaderInfo extends Message {

        @NotNull
        public static final ProtoAdapter<HeaderInfo> ADAPTER = new om(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.HeaderInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String end_icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String header_icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String start_icon_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text;

        public /* synthetic */ HeaderInfo(TextInfo textInfo, String str, String str2, String str3, Cta cta, Analytics analytics, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static HeaderInfo a(HeaderInfo headerInfo, TextInfo textInfo, Cta cta, Analytics analytics, ByteString byteString) {
            String str = headerInfo.start_icon_id;
            String str2 = headerInfo.end_icon_id;
            String str3 = headerInfo.background_color;
            String str4 = headerInfo.header_icon_id;
            headerInfo.getClass();
            return new HeaderInfo(textInfo, str, str2, str3, cta, analytics, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HeaderInfo)) {
                return false;
            }
            HeaderInfo headerInfo = (HeaderInfo) obj;
            return Intrinsics.e(unknownFields(), headerInfo.unknownFields()) && Intrinsics.e(this.text, headerInfo.text) && Intrinsics.e(this.start_icon_id, headerInfo.start_icon_id) && Intrinsics.e(this.end_icon_id, headerInfo.end_icon_id) && Intrinsics.e(this.background_color, headerInfo.background_color) && Intrinsics.e(this.cta, headerInfo.cta) && Intrinsics.e(this.analytics, headerInfo.analytics) && Intrinsics.e(this.header_icon_id, headerInfo.header_icon_id);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getEnd_icon_id() {
            return this.end_icon_id;
        }

        @NotNull
        public final String getHeader_icon_id() {
            return this.header_icon_id;
        }

        @NotNull
        public final String getStart_icon_id() {
            return this.start_icon_id;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text;
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.start_icon_id), 37, this.end_icon_id), 37, this.background_color);
            Cta cta = this.cta;
            int iHashCode2 = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode3 = this.header_icon_id.hashCode() + ((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                h.z("text=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("start_icon_id=", Internal.sanitize(this.start_icon_id), arrayList);
            com.google.android.gms.internal.ads.a.v("end_icon_id=", Internal.sanitize(this.end_icon_id), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("header_icon_id=", Internal.sanitize(this.header_icon_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "HeaderInfo{", "}", null, 56);
        }

        public HeaderInfo() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public HeaderInfo(TextInfo textInfo, @NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, Analytics analytics, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.start_icon_id = str;
            this.end_icon_id = str2;
            this.background_color = str3;
            this.cta = cta;
            this.analytics = analytics;
            this.header_icon_id = str4;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$ChestOfDrawerItem;", "Lcom/squareup/wire/Message;", "", "", "item_start_image_id", "item_end_image_id", "item_text", "", "item_state_disabled", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "item_tooltip_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "item_cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "item_analytics", "", "item_weight", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/TooltipInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;FLokio/ByteString;)V", "Ljava/lang/String;", "getItem_start_image_id", "()Ljava/lang/String;", "getItem_end_image_id", "getItem_text", "Z", "getItem_state_disabled", "()Z", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getItem_tooltip_info", "()Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getItem_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getItem_analytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "F", "getItem_weight", "()F", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ChestOfDrawerItem extends Message {

        @NotNull
        public static final ProtoAdapter<ChestOfDrawerItem> ADAPTER = new jm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ChestOfDrawerItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.ChestOfDrawerItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "itemAnalytics", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Analytics item_analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "itemCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Cta item_cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemEndImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String item_end_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemStartImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String item_start_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "itemStateDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final boolean item_state_disabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String item_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipInfo#ADAPTER", jsonName = "itemTooltipInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final TooltipInfo item_tooltip_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemWeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final float item_weight;

        public /* synthetic */ ChestOfDrawerItem(String str, String str2, String str3, boolean z, TooltipInfo tooltipInfo, Cta cta, Analytics analytics, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : tooltipInfo, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static ChestOfDrawerItem a(ChestOfDrawerItem chestOfDrawerItem, TooltipInfo tooltipInfo, Cta cta, Analytics analytics, ByteString byteString) {
            String str = chestOfDrawerItem.item_start_image_id;
            String str2 = chestOfDrawerItem.item_end_image_id;
            String str3 = chestOfDrawerItem.item_text;
            boolean z = chestOfDrawerItem.item_state_disabled;
            float f2 = chestOfDrawerItem.item_weight;
            chestOfDrawerItem.getClass();
            return new ChestOfDrawerItem(str, str2, str3, z, tooltipInfo, cta, analytics, f2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ChestOfDrawerItem)) {
                return false;
            }
            ChestOfDrawerItem chestOfDrawerItem = (ChestOfDrawerItem) obj;
            return Intrinsics.e(unknownFields(), chestOfDrawerItem.unknownFields()) && Intrinsics.e(this.item_start_image_id, chestOfDrawerItem.item_start_image_id) && Intrinsics.e(this.item_end_image_id, chestOfDrawerItem.item_end_image_id) && Intrinsics.e(this.item_text, chestOfDrawerItem.item_text) && this.item_state_disabled == chestOfDrawerItem.item_state_disabled && Intrinsics.e(this.item_tooltip_info, chestOfDrawerItem.item_tooltip_info) && Intrinsics.e(this.item_cta, chestOfDrawerItem.item_cta) && Intrinsics.e(this.item_analytics, chestOfDrawerItem.item_analytics) && this.item_weight == chestOfDrawerItem.item_weight;
        }

        public final Analytics getItem_analytics() {
            return this.item_analytics;
        }

        public final Cta getItem_cta() {
            return this.item_cta;
        }

        @NotNull
        public final String getItem_end_image_id() {
            return this.item_end_image_id;
        }

        @NotNull
        public final String getItem_start_image_id() {
            return this.item_start_image_id;
        }

        public final boolean getItem_state_disabled() {
            return this.item_state_disabled;
        }

        @NotNull
        public final String getItem_text() {
            return this.item_text;
        }

        public final TooltipInfo getItem_tooltip_info() {
            return this.item_tooltip_info;
        }

        public final float getItem_weight() {
            return this.item_weight;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.item_start_image_id), 37, this.item_end_image_id), 37, this.item_text), 37, this.item_state_disabled);
            TooltipInfo tooltipInfo = this.item_tooltip_info;
            int iHashCode = (iC + (tooltipInfo != null ? tooltipInfo.hashCode() : 0)) * 37;
            Cta cta = this.item_cta;
            int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.item_analytics;
            int iHashCode3 = Float.hashCode(this.item_weight) + ((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("item_start_image_id=", Internal.sanitize(this.item_start_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("item_end_image_id=", Internal.sanitize(this.item_end_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("item_text=", Internal.sanitize(this.item_text), arrayList);
            com.appsflyer.internal.k.y("item_state_disabled=", arrayList, this.item_state_disabled);
            TooltipInfo tooltipInfo = this.item_tooltip_info;
            if (tooltipInfo != null) {
                arrayList.add("item_tooltip_info=" + tooltipInfo);
            }
            Cta cta = this.item_cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("item_cta=", cta, arrayList);
            }
            Analytics analytics = this.item_analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("item_analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.p("item_weight=", this.item_weight, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ChestOfDrawerItem{", "}", null, 56);
        }

        public ChestOfDrawerItem() {
            this(null, null, null, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 511, null);
        }

        public ChestOfDrawerItem(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, TooltipInfo tooltipInfo, Cta cta, Analytics analytics, float f2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.item_start_image_id = str;
            this.item_end_image_id = str2;
            this.item_text = str3;
            this.item_state_disabled = z;
            this.item_tooltip_info = tooltipInfo;
            this.item_cta = cta;
            this.item_analytics = analytics;
            this.item_weight = f2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$BodyMessage;", "Lcom/squareup/wire/Message;", "", "", Constants.SessionReplay.OFFLINE_KEY_BODY, "highlight_pre_string", "highlight_post_string", "highlighted_text_colour", "normal_text_colour", "end_image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "start_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "getHighlight_pre_string", "getHighlight_post_string", "getHighlighted_text_colour", "getNormal_text_colour", "getEnd_image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getStart_image_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BodyMessage extends Message {

        @NotNull
        public static final ProtoAdapter<BodyMessage> ADAPTER = new hm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BodyMessage.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.BodyMessage", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String body;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String end_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String highlight_post_string;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String highlight_pre_string;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightedTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String highlighted_text_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "normalTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String normal_text_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String start_image_id;

        public /* synthetic */ BodyMessage(String str, String str2, String str3, String str4, String str5, String str6, Cta cta, Analytics analytics, String str7, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? null : cta, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static BodyMessage a(BodyMessage bodyMessage, Cta cta, Analytics analytics, ByteString byteString) {
            String str = bodyMessage.body;
            String str2 = bodyMessage.highlight_pre_string;
            String str3 = bodyMessage.highlight_post_string;
            String str4 = bodyMessage.highlighted_text_colour;
            String str5 = bodyMessage.normal_text_colour;
            String str6 = bodyMessage.end_image_id;
            String str7 = bodyMessage.start_image_id;
            bodyMessage.getClass();
            return new BodyMessage(str, str2, str3, str4, str5, str6, cta, analytics, str7, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BodyMessage)) {
                return false;
            }
            BodyMessage bodyMessage = (BodyMessage) obj;
            return Intrinsics.e(unknownFields(), bodyMessage.unknownFields()) && Intrinsics.e(this.body, bodyMessage.body) && Intrinsics.e(this.highlight_pre_string, bodyMessage.highlight_pre_string) && Intrinsics.e(this.highlight_post_string, bodyMessage.highlight_post_string) && Intrinsics.e(this.highlighted_text_colour, bodyMessage.highlighted_text_colour) && Intrinsics.e(this.normal_text_colour, bodyMessage.normal_text_colour) && Intrinsics.e(this.end_image_id, bodyMessage.end_image_id) && Intrinsics.e(this.cta, bodyMessage.cta) && Intrinsics.e(this.analytics, bodyMessage.analytics) && Intrinsics.e(this.start_image_id, bodyMessage.start_image_id);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getEnd_image_id() {
            return this.end_image_id;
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
        public final String getHighlighted_text_colour() {
            return this.highlighted_text_colour;
        }

        @NotNull
        public final String getNormal_text_colour() {
            return this.normal_text_colour;
        }

        @NotNull
        public final String getStart_image_id() {
            return this.start_image_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.body), 37, this.highlight_pre_string), 37, this.highlight_post_string), 37, this.highlighted_text_colour), 37, this.normal_text_colour), 37, this.end_image_id);
            Cta cta = this.cta;
            int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode2 = this.start_image_id.hashCode() + ((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("body=", Internal.sanitize(this.body), arrayList);
            com.google.android.gms.internal.ads.a.v("highlight_pre_string=", Internal.sanitize(this.highlight_pre_string), arrayList);
            com.google.android.gms.internal.ads.a.v("highlight_post_string=", Internal.sanitize(this.highlight_post_string), arrayList);
            com.google.android.gms.internal.ads.a.v("highlighted_text_colour=", Internal.sanitize(this.highlighted_text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("normal_text_colour=", Internal.sanitize(this.normal_text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("end_image_id=", Internal.sanitize(this.end_image_id), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("start_image_id=", Internal.sanitize(this.start_image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "BodyMessage{", "}", null, 56);
        }

        public BodyMessage() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public BodyMessage(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, Cta cta, Analytics analytics, @NotNull String str7, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.body = str;
            this.highlight_pre_string = str2;
            this.highlight_post_string = str3;
            this.highlighted_text_colour = str4;
            this.normal_text_colour = str5;
            this.end_image_id = str6;
            this.cta = cta;
            this.analytics = analytics;
            this.start_image_id = str7;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderSection;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_colour", "subtext", "subtext_colour", "subtext_end_icon_id", "start_icon_id", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$BodyMessage;", "callout", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$ScalingLottie;", "stamp_animation", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/StatusCard$BodyMessage;Lcom/swiggy/gandalf/widgets/v2/StatusCard$ScalingLottie;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_colour", "getSubtext", "getSubtext_colour", "getSubtext_end_icon_id", "getStart_icon_id", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$BodyMessage;", "getCallout", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$BodyMessage;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$ScalingLottie;", "getStamp_animation", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$ScalingLottie;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class HeaderSection extends Message {

        @NotNull
        public static final ProtoAdapter<HeaderSection> ADAPTER = new pm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderSection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.HeaderSection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$BodyMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final BodyMessage callout;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final LinearGradient gradient;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$ScalingLottie#ADAPTER", jsonName = "stampAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final ScalingLottie stamp_animation;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String start_icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String subtext;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String subtext_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextEndIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String subtext_end_icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text_colour;

        public /* synthetic */ HeaderSection(LinearGradient linearGradient, String str, String str2, String str3, String str4, String str5, String str6, BodyMessage bodyMessage, ScalingLottie scalingLottie, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : linearGradient, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? null : bodyMessage, (i2 & 256) != 0 ? null : scalingLottie, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static HeaderSection a(HeaderSection headerSection, LinearGradient linearGradient, BodyMessage bodyMessage, ScalingLottie scalingLottie, ByteString byteString) {
            String str = headerSection.text;
            String str2 = headerSection.text_colour;
            String str3 = headerSection.subtext;
            String str4 = headerSection.subtext_colour;
            String str5 = headerSection.subtext_end_icon_id;
            String str6 = headerSection.start_icon_id;
            headerSection.getClass();
            return new HeaderSection(linearGradient, str, str2, str3, str4, str5, str6, bodyMessage, scalingLottie, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HeaderSection)) {
                return false;
            }
            HeaderSection headerSection = (HeaderSection) obj;
            return Intrinsics.e(unknownFields(), headerSection.unknownFields()) && Intrinsics.e(this.gradient, headerSection.gradient) && Intrinsics.e(this.text, headerSection.text) && Intrinsics.e(this.text_colour, headerSection.text_colour) && Intrinsics.e(this.subtext, headerSection.subtext) && Intrinsics.e(this.subtext_colour, headerSection.subtext_colour) && Intrinsics.e(this.subtext_end_icon_id, headerSection.subtext_end_icon_id) && Intrinsics.e(this.start_icon_id, headerSection.start_icon_id) && Intrinsics.e(this.callout, headerSection.callout) && Intrinsics.e(this.stamp_animation, headerSection.stamp_animation);
        }

        public final BodyMessage getCallout() {
            return this.callout;
        }

        public final LinearGradient getGradient() {
            return this.gradient;
        }

        public final ScalingLottie getStamp_animation() {
            return this.stamp_animation;
        }

        @NotNull
        public final String getStart_icon_id() {
            return this.start_icon_id;
        }

        @NotNull
        public final String getSubtext() {
            return this.subtext;
        }

        @NotNull
        public final String getSubtext_colour() {
            return this.subtext_colour;
        }

        @NotNull
        public final String getSubtext_end_icon_id() {
            return this.subtext_end_icon_id;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getText_colour() {
            return this.text_colour;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LinearGradient linearGradient = this.gradient;
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.text), 37, this.text_colour), 37, this.subtext), 37, this.subtext_colour), 37, this.subtext_end_icon_id), 37, this.start_icon_id);
            BodyMessage bodyMessage = this.callout;
            int iHashCode2 = (iB + (bodyMessage != null ? bodyMessage.hashCode() : 0)) * 37;
            ScalingLottie scalingLottie = this.stamp_animation;
            int iHashCode3 = iHashCode2 + (scalingLottie != null ? scalingLottie.hashCode() : 0);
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
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_colour=", Internal.sanitize(this.text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext_colour=", Internal.sanitize(this.subtext_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext_end_icon_id=", Internal.sanitize(this.subtext_end_icon_id), arrayList);
            com.google.android.gms.internal.ads.a.v("start_icon_id=", Internal.sanitize(this.start_icon_id), arrayList);
            BodyMessage bodyMessage = this.callout;
            if (bodyMessage != null) {
                arrayList.add("callout=" + bodyMessage);
            }
            ScalingLottie scalingLottie = this.stamp_animation;
            if (scalingLottie != null) {
                arrayList.add("stamp_animation=" + scalingLottie);
            }
            return CollectionsKt.b0(arrayList, ", ", "HeaderSection{", "}", null, 56);
        }

        public HeaderSection() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public HeaderSection(LinearGradient linearGradient, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, BodyMessage bodyMessage, ScalingLottie scalingLottie, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.gradient = linearGradient;
            this.text = str;
            this.text_colour = str2;
            this.subtext = str3;
            this.subtext_colour = str4;
            this.subtext_end_icon_id = str5;
            this.start_icon_id = str6;
            this.callout = bodyMessage;
            this.stamp_animation = scalingLottie;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b$\u0010\u0016¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$StatusPill;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "background_gradient_style", "foreground_gradient_style", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lottie_info", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderInfo;", "header_details", "animation_trigger_text", "text_color", "subtext_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSubtext", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground_gradient_style", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getForeground_gradient_style", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLottie_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderInfo;", "getHeader_details", "()Lcom/swiggy/gandalf/widgets/v2/StatusCard$HeaderInfo;", "getAnimation_trigger_text", "getText_color", "getSubtext_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StatusPill extends Message {

        @NotNull
        public static final ProtoAdapter<StatusPill> ADAPTER = new um(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StatusPill.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.StatusPill", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "animationTriggerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String animation_trigger_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "backgroundGradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final LinearGradient background_gradient_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "foregroundGradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final LinearGradient foreground_gradient_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$HeaderInfo#ADAPTER", jsonName = "headerDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final HeaderInfo header_details;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", jsonName = "lottieInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final LotteInfoLayoutCard.LotteCardInfo lottie_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String subtext;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String subtext_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String text_color;

        public /* synthetic */ StatusPill(String str, String str2, LinearGradient linearGradient, LinearGradient linearGradient2, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, HeaderInfo headerInfo, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : linearGradient, (i2 & 8) != 0 ? null : linearGradient2, (i2 & 16) != 0 ? null : lotteCardInfo, (i2 & 32) != 0 ? null : headerInfo, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static StatusPill a(StatusPill statusPill, LinearGradient linearGradient, LinearGradient linearGradient2, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, HeaderInfo headerInfo, ByteString byteString) {
            String str = statusPill.text;
            String str2 = statusPill.subtext;
            String str3 = statusPill.animation_trigger_text;
            String str4 = statusPill.text_color;
            String str5 = statusPill.subtext_color;
            statusPill.getClass();
            return new StatusPill(str, str2, linearGradient, linearGradient2, lotteCardInfo, headerInfo, str3, str4, str5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StatusPill)) {
                return false;
            }
            StatusPill statusPill = (StatusPill) obj;
            return Intrinsics.e(unknownFields(), statusPill.unknownFields()) && Intrinsics.e(this.text, statusPill.text) && Intrinsics.e(this.subtext, statusPill.subtext) && Intrinsics.e(this.background_gradient_style, statusPill.background_gradient_style) && Intrinsics.e(this.foreground_gradient_style, statusPill.foreground_gradient_style) && Intrinsics.e(this.lottie_info, statusPill.lottie_info) && Intrinsics.e(this.header_details, statusPill.header_details) && Intrinsics.e(this.animation_trigger_text, statusPill.animation_trigger_text) && Intrinsics.e(this.text_color, statusPill.text_color) && Intrinsics.e(this.subtext_color, statusPill.subtext_color);
        }

        @NotNull
        public final String getAnimation_trigger_text() {
            return this.animation_trigger_text;
        }

        public final LinearGradient getBackground_gradient_style() {
            return this.background_gradient_style;
        }

        public final LinearGradient getForeground_gradient_style() {
            return this.foreground_gradient_style;
        }

        public final HeaderInfo getHeader_details() {
            return this.header_details;
        }

        public final LotteInfoLayoutCard.LotteCardInfo getLottie_info() {
            return this.lottie_info;
        }

        @NotNull
        public final String getSubtext() {
            return this.subtext;
        }

        @NotNull
        public final String getSubtext_color() {
            return this.subtext_color;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.subtext);
            LinearGradient linearGradient = this.background_gradient_style;
            int iHashCode = (iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
            LinearGradient linearGradient2 = this.foreground_gradient_style;
            int iHashCode2 = (iHashCode + (linearGradient2 != null ? linearGradient2.hashCode() : 0)) * 37;
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
            int iHashCode3 = (iHashCode2 + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
            HeaderInfo headerInfo = this.header_details;
            int iHashCode4 = this.subtext_color.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode3 + (headerInfo != null ? headerInfo.hashCode() : 0)) * 37, 37, this.animation_trigger_text), 37, this.text_color);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
            LinearGradient linearGradient = this.background_gradient_style;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("background_gradient_style=", linearGradient, arrayList);
            }
            LinearGradient linearGradient2 = this.foreground_gradient_style;
            if (linearGradient2 != null) {
                com.appsflyer.internal.k.w("foreground_gradient_style=", linearGradient2, arrayList);
            }
            LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lottie_info;
            if (lotteCardInfo != null) {
                arrayList.add("lottie_info=" + lotteCardInfo);
            }
            HeaderInfo headerInfo = this.header_details;
            if (headerInfo != null) {
                arrayList.add("header_details=" + headerInfo);
            }
            com.google.android.gms.internal.ads.a.v("animation_trigger_text=", Internal.sanitize(this.animation_trigger_text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext_color=", Internal.sanitize(this.subtext_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "StatusPill{", "}", null, 56);
        }

        public StatusPill() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public StatusPill(@NotNull String str, @NotNull String str2, LinearGradient linearGradient, LinearGradient linearGradient2, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, HeaderInfo headerInfo, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.subtext = str2;
            this.background_gradient_style = linearGradient;
            this.foreground_gradient_style = linearGradient2;
            this.lottie_info = lotteCardInfo;
            this.header_details = headerInfo;
            this.animation_trigger_text = str3;
            this.text_color = str4;
            this.subtext_color = str5;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0097\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b&\u0010\"R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b(\u0010\u001aR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StatusCard$TwoCTACard;", "Lcom/squareup/wire/Message;", "", "", "primary_cta_start_image_id", "primary_cta_title", "primary_cta_subtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "primary_cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "primary_cta_analytics", "secondary_cta_overlapping_image1", "secondary_cta_overlapping_image2", "secondary_cta", "secondary_cta_analytics", "primary_cta_end_image_id", "", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$PillItems;", "pill_items", "primary_cta_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getPrimary_cta_start_image_id", "()Ljava/lang/String;", "getPrimary_cta_title", "getPrimary_cta_subtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getPrimary_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getPrimary_cta_analytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getSecondary_cta_overlapping_image1", "getSecondary_cta_overlapping_image2", "getSecondary_cta", "getSecondary_cta_analytics", "getPrimary_cta_end_image_id", "getPrimary_cta_color", "Ljava/util/List;", "getPill_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TwoCTACard extends Message {

        @NotNull
        public static final ProtoAdapter<TwoCTACard> ADAPTER = new vm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TwoCTACard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StatusCard.TwoCTACard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/status_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$PillItems#ADAPTER", jsonName = "pillItems", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
        @NotNull
        private final List<PillItems> pill_items;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "primaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Cta primary_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "primaryCtaAnalytics", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Analytics primary_cta_analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryCtaColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String primary_cta_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryCtaEndImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String primary_cta_end_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryCtaStartImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String primary_cta_start_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryCtaSubtitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String primary_cta_subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryCtaTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String primary_cta_title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Cta secondary_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "secondaryCtaAnalytics", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final Analytics secondary_cta_analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryCtaOverlappingImage1", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String secondary_cta_overlapping_image1;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryCtaOverlappingImage2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String secondary_cta_overlapping_image2;

        public TwoCTACard(String str, String str2, String str3, Cta cta, Analytics analytics, String str4, String str5, Cta cta2, Analytics analytics2, String str6, List list, String str7, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? null : cta2, (i2 & 256) == 0 ? analytics2 : null, (i2 & 512) != 0 ? "" : str6, (i2 & 1024) != 0 ? EmptyList.f87280a : list, (i2 & Barcode.FORMAT_PDF417) == 0 ? str7 : "", (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
        }

        public static TwoCTACard a(TwoCTACard twoCTACard, Cta cta, Analytics analytics, Cta cta2, Analytics analytics2, List list, ByteString byteString) {
            String str = twoCTACard.primary_cta_start_image_id;
            String str2 = twoCTACard.primary_cta_title;
            String str3 = twoCTACard.primary_cta_subtitle;
            String str4 = twoCTACard.secondary_cta_overlapping_image1;
            String str5 = twoCTACard.secondary_cta_overlapping_image2;
            String str6 = twoCTACard.primary_cta_end_image_id;
            String str7 = twoCTACard.primary_cta_color;
            twoCTACard.getClass();
            return new TwoCTACard(str, str2, str3, cta, analytics, str4, str5, cta2, analytics2, str6, list, str7, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TwoCTACard)) {
                return false;
            }
            TwoCTACard twoCTACard = (TwoCTACard) obj;
            return Intrinsics.e(unknownFields(), twoCTACard.unknownFields()) && Intrinsics.e(this.primary_cta_start_image_id, twoCTACard.primary_cta_start_image_id) && Intrinsics.e(this.primary_cta_title, twoCTACard.primary_cta_title) && Intrinsics.e(this.primary_cta_subtitle, twoCTACard.primary_cta_subtitle) && Intrinsics.e(this.primary_cta, twoCTACard.primary_cta) && Intrinsics.e(this.primary_cta_analytics, twoCTACard.primary_cta_analytics) && Intrinsics.e(this.secondary_cta_overlapping_image1, twoCTACard.secondary_cta_overlapping_image1) && Intrinsics.e(this.secondary_cta_overlapping_image2, twoCTACard.secondary_cta_overlapping_image2) && Intrinsics.e(this.secondary_cta, twoCTACard.secondary_cta) && Intrinsics.e(this.secondary_cta_analytics, twoCTACard.secondary_cta_analytics) && Intrinsics.e(this.primary_cta_end_image_id, twoCTACard.primary_cta_end_image_id) && Intrinsics.e(this.pill_items, twoCTACard.pill_items) && Intrinsics.e(this.primary_cta_color, twoCTACard.primary_cta_color);
        }

        @NotNull
        public final List<PillItems> getPill_items() {
            return this.pill_items;
        }

        public final Cta getPrimary_cta() {
            return this.primary_cta;
        }

        public final Analytics getPrimary_cta_analytics() {
            return this.primary_cta_analytics;
        }

        @NotNull
        public final String getPrimary_cta_color() {
            return this.primary_cta_color;
        }

        @NotNull
        public final String getPrimary_cta_end_image_id() {
            return this.primary_cta_end_image_id;
        }

        @NotNull
        public final String getPrimary_cta_start_image_id() {
            return this.primary_cta_start_image_id;
        }

        @NotNull
        public final String getPrimary_cta_subtitle() {
            return this.primary_cta_subtitle;
        }

        @NotNull
        public final String getPrimary_cta_title() {
            return this.primary_cta_title;
        }

        public final Cta getSecondary_cta() {
            return this.secondary_cta;
        }

        public final Analytics getSecondary_cta_analytics() {
            return this.secondary_cta_analytics;
        }

        @NotNull
        public final String getSecondary_cta_overlapping_image1() {
            return this.secondary_cta_overlapping_image1;
        }

        @NotNull
        public final String getSecondary_cta_overlapping_image2() {
            return this.secondary_cta_overlapping_image2;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.primary_cta_start_image_id), 37, this.primary_cta_title), 37, this.primary_cta_subtitle);
            Cta cta = this.primary_cta;
            int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.primary_cta_analytics;
            int iB2 = defpackage.w.b(defpackage.w.b((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.secondary_cta_overlapping_image1), 37, this.secondary_cta_overlapping_image2);
            Cta cta2 = this.secondary_cta;
            int iHashCode2 = (iB2 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
            Analytics analytics2 = this.secondary_cta_analytics;
            int iHashCode3 = this.primary_cta_color.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b((iHashCode2 + (analytics2 != null ? analytics2.hashCode() : 0)) * 37, 37, this.primary_cta_end_image_id), 37, this.pill_items);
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
            com.google.android.gms.internal.ads.a.v("primary_cta_start_image_id=", Internal.sanitize(this.primary_cta_start_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("primary_cta_title=", Internal.sanitize(this.primary_cta_title), arrayList);
            com.google.android.gms.internal.ads.a.v("primary_cta_subtitle=", Internal.sanitize(this.primary_cta_subtitle), arrayList);
            Cta cta = this.primary_cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("primary_cta=", cta, arrayList);
            }
            Analytics analytics = this.primary_cta_analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("primary_cta_analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("secondary_cta_overlapping_image1=", Internal.sanitize(this.secondary_cta_overlapping_image1), arrayList);
            com.google.android.gms.internal.ads.a.v("secondary_cta_overlapping_image2=", Internal.sanitize(this.secondary_cta_overlapping_image2), arrayList);
            Cta cta2 = this.secondary_cta;
            if (cta2 != null) {
                com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
            }
            Analytics analytics2 = this.secondary_cta_analytics;
            if (analytics2 != null) {
                com.google.android.gms.internal.ads.a.r("secondary_cta_analytics=", analytics2, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("primary_cta_end_image_id=", Internal.sanitize(this.primary_cta_end_image_id), arrayList);
            if (!this.pill_items.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("pill_items=", arrayList, this.pill_items);
            }
            com.google.android.gms.internal.ads.a.v("primary_cta_color=", Internal.sanitize(this.primary_cta_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "TwoCTACard{", "}", null, 56);
        }

        public TwoCTACard() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
        }

        public TwoCTACard(@NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, Analytics analytics, @NotNull String str4, @NotNull String str5, Cta cta2, Analytics analytics2, @NotNull String str6, @NotNull List<PillItems> list, @NotNull String str7, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.primary_cta_start_image_id = str;
            this.primary_cta_title = str2;
            this.primary_cta_subtitle = str3;
            this.primary_cta = cta;
            this.primary_cta_analytics = analytics;
            this.secondary_cta_overlapping_image1 = str4;
            this.secondary_cta_overlapping_image2 = str5;
            this.secondary_cta = cta2;
            this.secondary_cta_analytics = analytics2;
            this.primary_cta_end_image_id = str6;
            this.primary_cta_color = str7;
            this.pill_items = Internal.immutableCopyOf("pill_items", list);
        }
    }

    public StatusCard() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public StatusCard(HeaderSection headerSection, CoreSection coreSection, StatusPill statusPill, LoaderCard loaderCard, TwoCTACard twoCTACard, ChestOfDrawerCard chestOfDrawerCard, @NotNull String str, Padding padding, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, String str2, Analytics analytics, @NotNull Map<String, String> map, CollapsedStateHeaderSection collapsedStateHeaderSection, TwoTextCard twoTextCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_section = headerSection;
        this.core_section = coreSection;
        this.status_pill = statusPill;
        this.loader_card = loaderCard;
        this.two_cta_card = twoCTACard;
        this.chest_of_drawer_card = chestOfDrawerCard;
        this.id = str;
        this.widget_padding = padding;
        this.lottie_info = lotteCardInfo;
        this.image_id = str2;
        this.analytics = analytics;
        this.collapsed_state_header_section = collapsedStateHeaderSection;
        this.two_text_card = twoTextCard;
        this.meta = Internal.immutableCopyOf("meta", map);
        if (Internal.countNonNull(loaderCard, twoCTACard, chestOfDrawerCard) <= 1) {
            if (Internal.countNonNull(lotteCardInfo, str2) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of lottie_info, image_id may be non-null");
            throw null;
        }
        com.google.gson.internal.c.t("At most one of loader_card, two_cta_card, chest_of_drawer_card may be non-null");
        throw null;
    }
}
