package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u009b\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b-\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b7\u0010\u001fR\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b8\u0010\u001fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "offer_callout", "Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "popup_config", "Lcom/swiggy/gandalf/widgets/v2/PollConfig;", "poll_config", "", "offer_end_timestamp", "banner_id", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "floaty_type", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "business_line", "", "hide_timer", "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PopupConfig;Lcom/swiggy/gandalf/widgets/v2/PollConfig;JLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getOffer_callout", "Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "getPopup_config", "()Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "Lcom/swiggy/gandalf/widgets/v2/PollConfig;", "getPoll_config", "()Lcom/swiggy/gandalf/widgets/v2/PollConfig;", "J", "getOffer_end_timestamp", "()J", "getBanner_id", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "getFloaty_type", "()Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getBusiness_line", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "Z", "getHide_timer", "()Z", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "FloatyType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IplFloatyWidget extends Message {

    @NotNull
    public static final ProtoAdapter<IplFloatyWidget> ADAPTER = new xb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IplFloatyWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IplFloatyWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ipl_floaty_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final BusinessLine business_line;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IplFloatyWidget$FloatyType#ADAPTER", jsonName = "floatyType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final FloatyType floaty_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean hide_timer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String offer_callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "offerEndTimestamp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long offer_end_timestamp;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PollConfig#ADAPTER", jsonName = "pollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final PollConfig poll_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopupConfig#ADAPTER", jsonName = "popupConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final PopupConfig popup_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ IplFloatyWidget(String str, Cta cta, String str2, PopupConfig popupConfig, PollConfig pollConfig, long j2, String str3, FloatyType floatyType, BusinessLine businessLine, boolean z, String str4, String str5, FrequencyCapping frequencyCapping, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : popupConfig, (i2 & 16) != 0 ? null : pollConfig, (i2 & 32) != 0 ? 0L : j2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? FloatyType.FLOATY_TYPE_INVALID.INSTANCE : floatyType, (i2 & 256) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? "" : str4, (i2 & Barcode.FORMAT_PDF417) == 0 ? str5 : "", (i2 & 4096) == 0 ? frequencyCapping : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static IplFloatyWidget a(IplFloatyWidget iplFloatyWidget, Cta cta, PopupConfig popupConfig, PollConfig pollConfig, FrequencyCapping frequencyCapping, ByteString byteString) {
        String str = iplFloatyWidget.widget_id;
        String str2 = iplFloatyWidget.offer_callout;
        long j2 = iplFloatyWidget.offer_end_timestamp;
        String str3 = iplFloatyWidget.banner_id;
        FloatyType floatyType = iplFloatyWidget.floaty_type;
        BusinessLine businessLine = iplFloatyWidget.business_line;
        boolean z = iplFloatyWidget.hide_timer;
        String str4 = iplFloatyWidget.entity_id;
        String str5 = iplFloatyWidget.entity_type;
        iplFloatyWidget.getClass();
        return new IplFloatyWidget(str, cta, str2, popupConfig, pollConfig, j2, str3, floatyType, businessLine, z, str4, str5, frequencyCapping, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IplFloatyWidget)) {
            return false;
        }
        IplFloatyWidget iplFloatyWidget = (IplFloatyWidget) obj;
        return Intrinsics.e(unknownFields(), iplFloatyWidget.unknownFields()) && Intrinsics.e(this.widget_id, iplFloatyWidget.widget_id) && Intrinsics.e(this.action, iplFloatyWidget.action) && Intrinsics.e(this.offer_callout, iplFloatyWidget.offer_callout) && Intrinsics.e(this.popup_config, iplFloatyWidget.popup_config) && Intrinsics.e(this.poll_config, iplFloatyWidget.poll_config) && this.offer_end_timestamp == iplFloatyWidget.offer_end_timestamp && Intrinsics.e(this.banner_id, iplFloatyWidget.banner_id) && Intrinsics.e(this.floaty_type, iplFloatyWidget.floaty_type) && Intrinsics.e(this.business_line, iplFloatyWidget.business_line) && this.hide_timer == iplFloatyWidget.hide_timer && Intrinsics.e(this.entity_id, iplFloatyWidget.entity_id) && Intrinsics.e(this.entity_type, iplFloatyWidget.entity_type) && Intrinsics.e(this.frequency_capping, iplFloatyWidget.frequency_capping);
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    @NotNull
    public final BusinessLine getBusiness_line() {
        return this.business_line;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    @NotNull
    public final FloatyType getFloaty_type() {
        return this.floaty_type;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    public final boolean getHide_timer() {
        return this.hide_timer;
    }

    @NotNull
    public final String getOffer_callout() {
        return this.offer_callout;
    }

    public final long getOffer_end_timestamp() {
        return this.offer_end_timestamp;
    }

    public final PollConfig getPoll_config() {
        return this.poll_config;
    }

    public final PopupConfig getPopup_config() {
        return this.popup_config;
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
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id);
        Cta cta = this.action;
        int iB2 = defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.offer_callout);
        PopupConfig popupConfig = this.popup_config;
        int iHashCode = (iB2 + (popupConfig != null ? popupConfig.hashCode() : 0)) * 37;
        PollConfig pollConfig = this.poll_config;
        int iB3 = defpackage.w.b(defpackage.w.b(defpackage.w.c((this.business_line.hashCode() + ((this.floaty_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.c((iHashCode + (pollConfig != null ? pollConfig.hashCode() : 0)) * 37, 37, this.offer_end_timestamp), 37, this.banner_id)) * 37)) * 37, 37, this.hide_timer), 37, this.entity_id), 37, this.entity_type);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iHashCode2 = iB3 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("offer_callout=", Internal.sanitize(this.offer_callout), arrayList);
        PopupConfig popupConfig = this.popup_config;
        if (popupConfig != null) {
            arrayList.add("popup_config=" + popupConfig);
        }
        PollConfig pollConfig = this.poll_config;
        if (pollConfig != null) {
            arrayList.add("poll_config=" + pollConfig);
        }
        com.google.android.gms.internal.ads.a.o(this.offer_end_timestamp, "offer_end_timestamp=", arrayList);
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        arrayList.add("floaty_type=" + this.floaty_type);
        arrayList.add("business_line=" + this.business_line);
        com.appsflyer.internal.k.y("hide_timer=", arrayList, this.hide_timer);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "IplFloatyWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FLOATY_TYPE_INVALID", "FLOATY_TYPE_DEFAULT", "FLOATY_TYPE_IPL", "FLOATY_TYPE_INSTARUSH", "FLOATY_TYPE_TIMED_FREE_CASH", "FLOATY_TYPE_FOOD_DEALS", "FLOATY_TYPE_IPL_IM_SIXES", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_FOOD_DEALS;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_INSTARUSH;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_IPL;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_IPL_IM_SIXES;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_TIMED_FREE_CASH;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FloatyType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FloatyType> ADAPTER = new yb(kotlin.jvm.internal.q.a(FloatyType.class), Syntax.PROTO_3, FLOATY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26751a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_DEFAULT extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_DEFAULT INSTANCE = new FLOATY_TYPE_DEFAULT();

            private FLOATY_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return 2055031954;
            }

            public final String toString() {
                return "FLOATY_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_FOOD_DEALS;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_FOOD_DEALS extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_FOOD_DEALS INSTANCE = new FLOATY_TYPE_FOOD_DEALS();

            private FLOATY_TYPE_FOOD_DEALS() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_FOOD_DEALS);
            }

            public final int hashCode() {
                return 1151858229;
            }

            public final String toString() {
                return "FLOATY_TYPE_FOOD_DEALS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_INSTARUSH;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_INSTARUSH extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_INSTARUSH INSTANCE = new FLOATY_TYPE_INSTARUSH();

            private FLOATY_TYPE_INSTARUSH() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_INSTARUSH);
            }

            public final int hashCode() {
                return 732116804;
            }

            public final String toString() {
                return "FLOATY_TYPE_INSTARUSH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_INVALID extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_INVALID INSTANCE = new FLOATY_TYPE_INVALID();

            private FLOATY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1824954296;
            }

            public final String toString() {
                return "FLOATY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_IPL;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_IPL extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_IPL INSTANCE = new FLOATY_TYPE_IPL();

            private FLOATY_TYPE_IPL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_IPL);
            }

            public final int hashCode() {
                return -556800266;
            }

            public final String toString() {
                return "FLOATY_TYPE_IPL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_IPL_IM_SIXES;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_IPL_IM_SIXES extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_IPL_IM_SIXES INSTANCE = new FLOATY_TYPE_IPL_IM_SIXES();

            private FLOATY_TYPE_IPL_IM_SIXES() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_IPL_IM_SIXES);
            }

            public final int hashCode() {
                return 1223745854;
            }

            public final String toString() {
                return "FLOATY_TYPE_IPL_IM_SIXES";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$FLOATY_TYPE_TIMED_FREE_CASH;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FLOATY_TYPE_TIMED_FREE_CASH extends FloatyType {

            @NotNull
            public static final FLOATY_TYPE_TIMED_FREE_CASH INSTANCE = new FLOATY_TYPE_TIMED_FREE_CASH();

            private FLOATY_TYPE_TIMED_FREE_CASH() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FLOATY_TYPE_TIMED_FREE_CASH);
            }

            public final int hashCode() {
                return 2093908847;
            }

            public final String toString() {
                return "FLOATY_TYPE_TIMED_FREE_CASH";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FloatyType {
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

            @Override // com.swiggy.gandalf.widgets.v2.IplFloatyWidget.FloatyType, com.squareup.wire.WireEnum
            public final int getValue() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FloatyType(int i2) {
            this.f26751a = i2;
        }

        @NotNull
        public static final FloatyType fromValue(int i2) {
            switch (i2) {
                case 0:
                    return FLOATY_TYPE_INVALID.INSTANCE;
                case 1:
                    return FLOATY_TYPE_DEFAULT.INSTANCE;
                case 2:
                    return FLOATY_TYPE_IPL.INSTANCE;
                case 3:
                    return FLOATY_TYPE_INSTARUSH.INSTANCE;
                case 4:
                    return FLOATY_TYPE_TIMED_FREE_CASH.INSTANCE;
                case 5:
                    return FLOATY_TYPE_FOOD_DEALS.INSTANCE;
                case 6:
                    return FLOATY_TYPE_IPL_IM_SIXES.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.f26751a;
        }

        public /* synthetic */ FloatyType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public IplFloatyWidget() {
        this(null, null, null, null, null, 0L, null, null, null, false, null, null, null, null, 16383, null);
    }

    public IplFloatyWidget(@NotNull String str, Cta cta, @NotNull String str2, PopupConfig popupConfig, PollConfig pollConfig, long j2, @NotNull String str3, @NotNull FloatyType floatyType, @NotNull BusinessLine businessLine, boolean z, @NotNull String str4, @NotNull String str5, FrequencyCapping frequencyCapping, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.action = cta;
        this.offer_callout = str2;
        this.popup_config = popupConfig;
        this.poll_config = pollConfig;
        this.offer_end_timestamp = j2;
        this.banner_id = str3;
        this.floaty_type = floatyType;
        this.business_line = businessLine;
        this.hide_timer = z;
        this.entity_id = str4;
        this.entity_type = str5;
        this.frequency_capping = frequencyCapping;
    }
}
