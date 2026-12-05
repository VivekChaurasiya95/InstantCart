package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B·\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b1\u0010*R\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b2\u0010*R\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b3\u0010*R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010@\u001a\u0004\b\u001c\u0010AR\u001a\u0010\u001d\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010@\u001a\u0004\bB\u0010AR \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatyWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "dismiss_button", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "periodic_frequency_capping", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "id", "offer_id", "", "delay_time_seconds", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "lotte_style", "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info", "", "is_auto_open_allowed", "hide_floaty", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/DismissButton;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Lcom/swiggy/gandalf/widgets/v2/Position;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Ljava/util/List;ZZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "getDismiss_button", "()Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "getPeriodic_frequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "getWidget_id", "getId", "getOffer_id", "J", "getDelay_time_seconds", "()J", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getLotte_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Z", "()Z", "getHide_floaty", "Ljava/util/List;", "getDynamic_info", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatyWidget extends Message {

    @NotNull
    public static final ProtoAdapter<FloatyWidget> ADAPTER = new d8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FloatyWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatyWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floaty_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "delayTimeSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final long delay_time_seconds;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DismissButton#ADAPTER", jsonName = "dismissButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DismissButton dismiss_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 12, tag = 13)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideFloaty", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean hide_floaty;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAutoOpenAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean is_auto_open_allowed;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "lotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final LotteInfoLayoutCard.LotteStyle lotte_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String offer_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo#ADAPTER", jsonName = "periodicFrequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final PeriodicFrequencyCappingInfo periodic_frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final ContainerStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String widget_id;

    public FloatyWidget(Cta cta, DismissButton dismissButton, String str, CreativeType creativeType, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, String str2, String str3, String str4, long j2, LotteInfoLayoutCard.LotteStyle lotteStyle, Position position, ContainerStyle containerStyle, List list, boolean z, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? null : dismissButton, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 16) != 0 ? null : periodicFrequencyCappingInfo, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) == 0 ? str4 : "", (i2 & 256) != 0 ? 0L : j2, (i2 & 512) != 0 ? null : lotteStyle, (i2 & 1024) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & Barcode.FORMAT_PDF417) == 0 ? containerStyle : null, (i2 & 4096) != 0 ? EmptyList.f87280a : list, (i2 & 8192) != 0 ? false : z, (i2 & 16384) == 0 ? z2 : false, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static FloatyWidget a(FloatyWidget floatyWidget, Cta cta, DismissButton dismissButton, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, LotteInfoLayoutCard.LotteStyle lotteStyle, ContainerStyle containerStyle, List list, ByteString byteString) {
        String str = floatyWidget.creative_id;
        CreativeType creativeType = floatyWidget.creative_type;
        String str2 = floatyWidget.widget_id;
        String str3 = floatyWidget.id;
        String str4 = floatyWidget.offer_id;
        long j2 = floatyWidget.delay_time_seconds;
        Position position = floatyWidget.position;
        boolean z = floatyWidget.is_auto_open_allowed;
        boolean z2 = floatyWidget.hide_floaty;
        floatyWidget.getClass();
        return new FloatyWidget(cta, dismissButton, str, creativeType, periodicFrequencyCappingInfo, str2, str3, str4, j2, lotteStyle, position, containerStyle, list, z, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatyWidget)) {
            return false;
        }
        FloatyWidget floatyWidget = (FloatyWidget) obj;
        return Intrinsics.e(unknownFields(), floatyWidget.unknownFields()) && Intrinsics.e(this.action, floatyWidget.action) && Intrinsics.e(this.dismiss_button, floatyWidget.dismiss_button) && Intrinsics.e(this.creative_id, floatyWidget.creative_id) && Intrinsics.e(this.creative_type, floatyWidget.creative_type) && Intrinsics.e(this.periodic_frequency_capping, floatyWidget.periodic_frequency_capping) && Intrinsics.e(this.widget_id, floatyWidget.widget_id) && Intrinsics.e(this.id, floatyWidget.id) && Intrinsics.e(this.offer_id, floatyWidget.offer_id) && this.delay_time_seconds == floatyWidget.delay_time_seconds && Intrinsics.e(this.lotte_style, floatyWidget.lotte_style) && Intrinsics.e(this.position, floatyWidget.position) && Intrinsics.e(this.style, floatyWidget.style) && Intrinsics.e(this.dynamic_info, floatyWidget.dynamic_info) && this.is_auto_open_allowed == floatyWidget.is_auto_open_allowed && this.hide_floaty == floatyWidget.hide_floaty;
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    public final long getDelay_time_seconds() {
        return this.delay_time_seconds;
    }

    public final DismissButton getDismiss_button() {
        return this.dismiss_button;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info() {
        return this.dynamic_info;
    }

    public final boolean getHide_floaty() {
        return this.hide_floaty;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final LotteInfoLayoutCard.LotteStyle getLotte_style() {
        return this.lotte_style;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    public final PeriodicFrequencyCappingInfo getPeriodic_frequency_capping() {
        return this.periodic_frequency_capping;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    public final ContainerStyle getStyle() {
        return this.style;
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
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.action;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        DismissButton dismissButton = this.dismiss_button;
        int iHashCode3 = (this.creative_type.hashCode() + defpackage.w.b((iHashCode2 + (dismissButton != null ? dismissButton.hashCode() : 0)) * 37, 37, this.creative_id)) * 37;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodic_frequency_capping;
        int iC = androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode3 + (periodicFrequencyCappingInfo != null ? periodicFrequencyCappingInfo.hashCode() : 0)) * 37, 37, this.widget_id), 37, this.id), 37, this.offer_id), 37, this.delay_time_seconds);
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lotte_style;
        int iHashCode4 = (this.position.hashCode() + ((iC + (lotteStyle != null ? lotteStyle.hashCode() : 0)) * 37)) * 37;
        ContainerStyle containerStyle = this.style;
        int iHashCode5 = Boolean.hashCode(this.hide_floaty) + defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode4 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37, 37, this.dynamic_info), 37, this.is_auto_open_allowed);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_auto_open_allowed, reason: from getter */
    public final boolean getIs_auto_open_allowed() {
        return this.is_auto_open_allowed;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        DismissButton dismissButton = this.dismiss_button;
        if (dismissButton != null) {
            arrayList.add("dismiss_button=" + dismissButton);
        }
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodic_frequency_capping;
        if (periodicFrequencyCappingInfo != null) {
            arrayList.add("periodic_frequency_capping=" + periodicFrequencyCappingInfo);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        com.google.android.gms.internal.ads.a.o(this.delay_time_seconds, "delay_time_seconds=", arrayList);
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lotte_style;
        if (lotteStyle != null) {
            arrayList.add("lotte_style=" + lotteStyle);
        }
        arrayList.add("position=" + this.position);
        ContainerStyle containerStyle = this.style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("style=", containerStyle, arrayList);
        }
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        com.appsflyer.internal.k.y("is_auto_open_allowed=", arrayList, this.is_auto_open_allowed);
        com.appsflyer.internal.k.y("hide_floaty=", arrayList, this.hide_floaty);
        return CollectionsKt.b0(arrayList, ", ", "FloatyWidget{", "}", null, 56);
    }

    public FloatyWidget() {
        this(null, null, null, null, null, null, null, null, 0L, null, null, null, null, false, false, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public FloatyWidget(Cta cta, DismissButton dismissButton, @NotNull String str, @NotNull CreativeType creativeType, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j2, LotteInfoLayoutCard.LotteStyle lotteStyle, @NotNull Position position, ContainerStyle containerStyle, @NotNull List<DynamicInfoV2> list, boolean z, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.action = cta;
        this.dismiss_button = dismissButton;
        this.creative_id = str;
        this.creative_type = creativeType;
        this.periodic_frequency_capping = periodicFrequencyCappingInfo;
        this.widget_id = str2;
        this.id = str3;
        this.offer_id = str4;
        this.delay_time_seconds = j2;
        this.lotte_style = lotteStyle;
        this.position = position;
        this.style = containerStyle;
        this.is_auto_open_allowed = z;
        this.hide_floaty = z2;
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list);
    }
}
