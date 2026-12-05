package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.CreativeInfo;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import j$.time.Duration;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bÿ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R\"\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b3\u0010'R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b4\u0010'R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b5\u0010'R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b6\u0010'R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b7\u0010'R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b8\u0010'R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010%\u001a\u0004\b9\u0010'R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\b=\u0010<R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b>\u0010'R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b?\u0010'R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b@\u0010'R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010D\u001a\u0004\bE\u0010FR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010D\u001a\u0004\bG\u0010FR\u001a\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\bH\u0010'¨\u0006I"}, d2 = {"Lcom/swiggy/presentation/food/v2/TrackCrouton;", "Lcom/squareup/wire/Message;", "", "", "order_id", "subtitle", EntityTileTextContainer.TITLE, "Lcom/swiggy/platform/shared/marketplace/v2/BusinessLine;", "business_line", "j$/time/Duration", "Lcom/squareup/wire/Duration;", "polling_duration", "", "progress_percentage", "eta_text", "icon", "cta", in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "header_", "header_color", "header_icon", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "eta_pill_color", "eta_pill_background_color", "title_trailing_icon", "return_id", "image_id", "", "remove_trailing_icon", "Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "expanded_prefix_creative_info", "collapsed_prefix_creative_info", "status_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/platform/shared/marketplace/v2/BusinessLine;Lj$/time/Duration;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/CreativeInfo;Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getSubtitle", "getTitle", "Lcom/swiggy/platform/shared/marketplace/v2/BusinessLine;", "getBusiness_line", "()Lcom/swiggy/platform/shared/marketplace/v2/BusinessLine;", "Lj$/time/Duration;", "getPolling_duration", "()Lj$/time/Duration;", "J", "getProgress_percentage", "()J", "getEta_text", "getIcon", "getCta", "getOrder_status", "getHeader_", "getHeader_color", "getHeader_icon", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getEta_pill_color", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getEta_pill_background_color", "getTitle_trailing_icon", "getReturn_id", "getImage_id", "Z", "getRemove_trailing_icon", "()Z", "Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "getExpanded_prefix_creative_info", "()Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "getCollapsed_prefix_creative_info", "getStatus_color", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackCrouton extends Message {

    @NotNull
    public static final ProtoAdapter<TrackCrouton> ADAPTER = new jd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackCrouton.class), "type.googleapis.com/swiggy.presentation.food.v2.TrackCrouton", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/track_crouton.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v2.BusinessLine#ADAPTER", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final BusinessLine business_line;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeInfo#ADAPTER", jsonName = "collapsedPrefixCreativeInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final CreativeInfo collapsed_prefix_creative_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "etaPillBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final LinearGradient eta_pill_background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "etaPillColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final LinearGradient eta_pill_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "etaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String eta_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeInfo#ADAPTER", jsonName = "expandedPrefixCreativeInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final CreativeInfo expanded_prefix_creative_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String header_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String header_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String order_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DURATION", jsonName = "pollingDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Duration polling_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "progressPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long progress_percentage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "removeTrailingIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final boolean remove_trailing_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "returnId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String return_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final String status_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleTrailingIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String title_trailing_icon;

    public /* synthetic */ TrackCrouton(String str, String str2, String str3, BusinessLine businessLine, Duration duration, long j2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, LinearGradient linearGradient, LinearGradient linearGradient2, String str11, String str12, String str13, boolean z, CreativeInfo creativeInfo, CreativeInfo creativeInfo2, String str14, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : businessLine, (i2 & 16) != 0 ? null : duration, (i2 & 32) != 0 ? 0L : j2, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, (i2 & 4096) != 0 ? "" : str10, (i2 & 8192) != 0 ? null : linearGradient, (i2 & 16384) != 0 ? null : linearGradient2, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str11, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str12, (i2 & 131072) != 0 ? "" : str13, (i2 & 262144) != 0 ? false : z, (i2 & 524288) != 0 ? null : creativeInfo, (i2 & 1048576) != 0 ? null : creativeInfo2, (i2 & 2097152) == 0 ? str14 : "", (i2 & 4194304) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackCrouton a(TrackCrouton trackCrouton, BusinessLine businessLine, Duration duration, LinearGradient linearGradient, LinearGradient linearGradient2, CreativeInfo creativeInfo, CreativeInfo creativeInfo2, ByteString byteString) {
        String str = trackCrouton.order_id;
        String str2 = trackCrouton.subtitle;
        String str3 = trackCrouton.title;
        long j2 = trackCrouton.progress_percentage;
        String str4 = trackCrouton.eta_text;
        String str5 = trackCrouton.icon;
        String str6 = trackCrouton.cta;
        String str7 = trackCrouton.order_status;
        String str8 = trackCrouton.header_;
        String str9 = trackCrouton.header_color;
        String str10 = trackCrouton.header_icon;
        String str11 = trackCrouton.title_trailing_icon;
        String str12 = trackCrouton.return_id;
        String str13 = trackCrouton.image_id;
        boolean z = trackCrouton.remove_trailing_icon;
        String str14 = trackCrouton.status_color;
        trackCrouton.getClass();
        return new TrackCrouton(str, str2, str3, businessLine, duration, j2, str4, str5, str6, str7, str8, str9, str10, linearGradient, linearGradient2, str11, str12, str13, z, creativeInfo, creativeInfo2, str14, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackCrouton)) {
            return false;
        }
        TrackCrouton trackCrouton = (TrackCrouton) obj;
        return Intrinsics.e(unknownFields(), trackCrouton.unknownFields()) && Intrinsics.e(this.order_id, trackCrouton.order_id) && Intrinsics.e(this.subtitle, trackCrouton.subtitle) && Intrinsics.e(this.title, trackCrouton.title) && Intrinsics.e(this.business_line, trackCrouton.business_line) && Intrinsics.e(this.polling_duration, trackCrouton.polling_duration) && this.progress_percentage == trackCrouton.progress_percentage && Intrinsics.e(this.eta_text, trackCrouton.eta_text) && Intrinsics.e(this.icon, trackCrouton.icon) && Intrinsics.e(this.cta, trackCrouton.cta) && Intrinsics.e(this.order_status, trackCrouton.order_status) && Intrinsics.e(this.header_, trackCrouton.header_) && Intrinsics.e(this.header_color, trackCrouton.header_color) && Intrinsics.e(this.header_icon, trackCrouton.header_icon) && Intrinsics.e(this.eta_pill_color, trackCrouton.eta_pill_color) && Intrinsics.e(this.eta_pill_background_color, trackCrouton.eta_pill_background_color) && Intrinsics.e(this.title_trailing_icon, trackCrouton.title_trailing_icon) && Intrinsics.e(this.return_id, trackCrouton.return_id) && Intrinsics.e(this.image_id, trackCrouton.image_id) && this.remove_trailing_icon == trackCrouton.remove_trailing_icon && Intrinsics.e(this.expanded_prefix_creative_info, trackCrouton.expanded_prefix_creative_info) && Intrinsics.e(this.collapsed_prefix_creative_info, trackCrouton.collapsed_prefix_creative_info) && Intrinsics.e(this.status_color, trackCrouton.status_color);
    }

    public final BusinessLine getBusiness_line() {
        return this.business_line;
    }

    public final CreativeInfo getCollapsed_prefix_creative_info() {
        return this.collapsed_prefix_creative_info;
    }

    @NotNull
    public final String getCta() {
        return this.cta;
    }

    public final LinearGradient getEta_pill_background_color() {
        return this.eta_pill_background_color;
    }

    public final LinearGradient getEta_pill_color() {
        return this.eta_pill_color;
    }

    @NotNull
    public final String getEta_text() {
        return this.eta_text;
    }

    public final CreativeInfo getExpanded_prefix_creative_info() {
        return this.expanded_prefix_creative_info;
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getHeader_color() {
        return this.header_color;
    }

    @NotNull
    public final String getHeader_icon() {
        return this.header_icon;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final String getOrder_status() {
        return this.order_status;
    }

    public final Duration getPolling_duration() {
        return this.polling_duration;
    }

    public final long getProgress_percentage() {
        return this.progress_percentage;
    }

    public final boolean getRemove_trailing_icon() {
        return this.remove_trailing_icon;
    }

    @NotNull
    public final String getReturn_id() {
        return this.return_id;
    }

    @NotNull
    public final String getStatus_color() {
        return this.status_color;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_trailing_icon() {
        return this.title_trailing_icon;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.subtitle), 37, this.title);
        BusinessLine businessLine = this.business_line;
        int iHashCode = (iB + (businessLine != null ? businessLine.hashCode() : 0)) * 37;
        Duration duration = this.polling_duration;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c((iHashCode + (duration != null ? duration.hashCode() : 0)) * 37, 37, this.progress_percentage), 37, this.eta_text), 37, this.icon), 37, this.cta), 37, this.order_status), 37, this.header_), 37, this.header_color), 37, this.header_icon);
        LinearGradient linearGradient = this.eta_pill_color;
        int iHashCode2 = (iB2 + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
        LinearGradient linearGradient2 = this.eta_pill_background_color;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode2 + (linearGradient2 != null ? linearGradient2.hashCode() : 0)) * 37, 37, this.title_trailing_icon), 37, this.return_id), 37, this.image_id), 37, this.remove_trailing_icon);
        CreativeInfo creativeInfo = this.expanded_prefix_creative_info;
        int iHashCode3 = (iC + (creativeInfo != null ? creativeInfo.hashCode() : 0)) * 37;
        CreativeInfo creativeInfo2 = this.collapsed_prefix_creative_info;
        int iHashCode4 = this.status_color.hashCode() + ((iHashCode3 + (creativeInfo2 != null ? creativeInfo2.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        BusinessLine businessLine = this.business_line;
        if (businessLine != null) {
            arrayList.add("business_line=" + businessLine);
        }
        Duration duration = this.polling_duration;
        if (duration != null) {
            arrayList.add("polling_duration=" + duration);
        }
        com.google.android.gms.internal.ads.a.o(this.progress_percentage, "progress_percentage=", arrayList);
        com.google.android.gms.internal.ads.a.v("eta_text=", Internal.sanitize(this.eta_text), arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.v("cta=", Internal.sanitize(this.cta), arrayList);
        com.google.android.gms.internal.ads.a.v("order_status=", Internal.sanitize(this.order_status), arrayList);
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        com.google.android.gms.internal.ads.a.v("header_color=", Internal.sanitize(this.header_color), arrayList);
        com.google.android.gms.internal.ads.a.v("header_icon=", Internal.sanitize(this.header_icon), arrayList);
        LinearGradient linearGradient = this.eta_pill_color;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("eta_pill_color=", linearGradient, arrayList);
        }
        LinearGradient linearGradient2 = this.eta_pill_background_color;
        if (linearGradient2 != null) {
            com.appsflyer.internal.k.w("eta_pill_background_color=", linearGradient2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title_trailing_icon=", Internal.sanitize(this.title_trailing_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("return_id=", Internal.sanitize(this.return_id), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.appsflyer.internal.k.y("remove_trailing_icon=", arrayList, this.remove_trailing_icon);
        CreativeInfo creativeInfo = this.expanded_prefix_creative_info;
        if (creativeInfo != null) {
            arrayList.add("expanded_prefix_creative_info=" + creativeInfo);
        }
        CreativeInfo creativeInfo2 = this.collapsed_prefix_creative_info;
        if (creativeInfo2 != null) {
            arrayList.add("collapsed_prefix_creative_info=" + creativeInfo2);
        }
        com.google.android.gms.internal.ads.a.v("status_color=", Internal.sanitize(this.status_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TrackCrouton{", "}", null, 56);
    }

    public TrackCrouton() {
        this(null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 8388607, null);
    }

    public TrackCrouton(@NotNull String str, @NotNull String str2, @NotNull String str3, BusinessLine businessLine, Duration duration, long j2, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, LinearGradient linearGradient, LinearGradient linearGradient2, @NotNull String str11, @NotNull String str12, @NotNull String str13, boolean z, CreativeInfo creativeInfo, CreativeInfo creativeInfo2, @NotNull String str14, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.subtitle = str2;
        this.title = str3;
        this.business_line = businessLine;
        this.polling_duration = duration;
        this.progress_percentage = j2;
        this.eta_text = str4;
        this.icon = str5;
        this.cta = str6;
        this.order_status = str7;
        this.header_ = str8;
        this.header_color = str9;
        this.header_icon = str10;
        this.eta_pill_color = linearGradient;
        this.eta_pill_background_color = linearGradient2;
        this.title_trailing_icon = str11;
        this.return_id = str12;
        this.image_id = str13;
        this.remove_trailing_icon = z;
        this.expanded_prefix_creative_info = creativeInfo;
        this.collapsed_prefix_creative_info = creativeInfo2;
        this.status_color = str14;
    }
}
