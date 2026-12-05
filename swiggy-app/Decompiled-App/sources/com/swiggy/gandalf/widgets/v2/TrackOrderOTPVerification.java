package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u0087\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackOrderOTPVerification;", "Lcom/squareup/wire/Message;", "", "", "id", "", "Lcom/swiggy/gandalf/widgets/v2/TrackOrderOTPVerification$TrackOrderOTPItem;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", EntityTileTextContainer.TITLE, "subtitle", "section_title", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "primary_value", "primary_image_id", "", "show_summary_divider", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_context", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getSubtitle", "getSection_title", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getPrimary_value", "()Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getPrimary_image_id", "Z", "getShow_summary_divider", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_context", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "TrackOrderOTPItem", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackOrderOTPVerification extends Message {

    @NotNull
    public static final ProtoAdapter<TrackOrderOTPVerification> ADAPTER = new zp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackOrderOTPVerification.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackOrderOTPVerification", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_order_otp_verification.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackOrderOTPVerification$TrackOrderOTPItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<TrackOrderOTPItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String primary_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", jsonName = "primaryValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final SuperButton primary_value;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "sectionTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final StylizedText section_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSummaryDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean show_summary_divider;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StylizedText subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StylizedText title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Padding widget_padding;

    public TrackOrderOTPVerification(String str, List list, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, SuperButton superButton, String str2, boolean z, Analytics analytics, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : stylizedText, (i2 & 8) != 0 ? null : stylizedText2, (i2 & 16) != 0 ? null : stylizedText3, (i2 & 32) != 0 ? null : superButton, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : analytics, (i2 & 512) != 0 ? null : padding, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackOrderOTPVerification a(TrackOrderOTPVerification trackOrderOTPVerification, List list, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, SuperButton superButton, Analytics analytics, Padding padding, ByteString byteString) {
        String str = trackOrderOTPVerification.id;
        String str2 = trackOrderOTPVerification.primary_image_id;
        boolean z = trackOrderOTPVerification.show_summary_divider;
        trackOrderOTPVerification.getClass();
        return new TrackOrderOTPVerification(str, list, stylizedText, stylizedText2, stylizedText3, superButton, str2, z, analytics, padding, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackOrderOTPVerification)) {
            return false;
        }
        TrackOrderOTPVerification trackOrderOTPVerification = (TrackOrderOTPVerification) obj;
        return Intrinsics.e(unknownFields(), trackOrderOTPVerification.unknownFields()) && Intrinsics.e(this.id, trackOrderOTPVerification.id) && Intrinsics.e(this.items, trackOrderOTPVerification.items) && Intrinsics.e(this.title, trackOrderOTPVerification.title) && Intrinsics.e(this.subtitle, trackOrderOTPVerification.subtitle) && Intrinsics.e(this.section_title, trackOrderOTPVerification.section_title) && Intrinsics.e(this.primary_value, trackOrderOTPVerification.primary_value) && Intrinsics.e(this.primary_image_id, trackOrderOTPVerification.primary_image_id) && this.show_summary_divider == trackOrderOTPVerification.show_summary_divider && Intrinsics.e(this.analytics_context, trackOrderOTPVerification.analytics_context) && Intrinsics.e(this.widget_padding, trackOrderOTPVerification.widget_padding);
    }

    public final Analytics getAnalytics_context() {
        return this.analytics_context;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<TrackOrderOTPItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getPrimary_image_id() {
        return this.primary_image_id;
    }

    public final SuperButton getPrimary_value() {
        return this.primary_value;
    }

    public final StylizedText getSection_title() {
        return this.section_title;
    }

    public final boolean getShow_summary_divider() {
        return this.show_summary_divider;
    }

    public final StylizedText getSubtitle() {
        return this.subtitle;
    }

    public final StylizedText getTitle() {
        return this.title;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.items);
        StylizedText stylizedText = this.title;
        int iHashCode = (iD + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.subtitle;
        int iHashCode2 = (iHashCode + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37;
        StylizedText stylizedText3 = this.section_title;
        int iHashCode3 = (iHashCode2 + (stylizedText3 != null ? stylizedText3.hashCode() : 0)) * 37;
        SuperButton superButton = this.primary_value;
        int iC = defpackage.w.c(defpackage.w.b((iHashCode3 + (superButton != null ? superButton.hashCode() : 0)) * 37, 37, this.primary_image_id), 37, this.show_summary_divider);
        Analytics analytics = this.analytics_context;
        int iHashCode4 = (iC + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Padding padding = this.widget_padding;
        int iHashCode5 = iHashCode4 + (padding != null ? padding.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        StylizedText stylizedText = this.title;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("title=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.subtitle;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("subtitle=", stylizedText2, arrayList);
        }
        StylizedText stylizedText3 = this.section_title;
        if (stylizedText3 != null) {
            com.google.android.gms.internal.ads.a.u("section_title=", stylizedText3, arrayList);
        }
        SuperButton superButton = this.primary_value;
        if (superButton != null) {
            arrayList.add("primary_value=" + superButton);
        }
        com.google.android.gms.internal.ads.a.v("primary_image_id=", Internal.sanitize(this.primary_image_id), arrayList);
        com.appsflyer.internal.k.y("show_summary_divider=", arrayList, this.show_summary_divider);
        Analytics analytics = this.analytics_context;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_context=", analytics, arrayList);
        }
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "TrackOrderOTPVerification{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackOrderOTPVerification$TrackOrderOTPItem;", "Lcom/squareup/wire/Message;", "", "", "item_id", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", EntityTileTextContainer.TITLE, "subtitle", "otp", "item_image_id", "background_image_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_context", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta_link", "otp_status", "", "show_item_divider", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getItem_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getSubtitle", "getOtp", "getItem_image_id", "getBackground_image_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_context", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta_link", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getOtp_status", "Z", "getShow_item_divider", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TrackOrderOTPItem extends Message {

        @NotNull
        public static final ProtoAdapter<TrackOrderOTPItem> ADAPTER = new aq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackOrderOTPItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackOrderOTPVerification.TrackOrderOTPItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_order_otp_verification.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Analytics analytics_context;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String background_image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "ctaLink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Cta cta_link;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String item_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String item_image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final StylizedText otp;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "otpStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String otp_status;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showItemDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        private final boolean show_item_divider;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final StylizedText subtitle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final StylizedText title;

        public /* synthetic */ TrackOrderOTPItem(String str, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, String str2, String str3, Analytics analytics, Cta cta, String str4, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : stylizedText, (i2 & 4) != 0 ? null : stylizedText2, (i2 & 8) != 0 ? null : stylizedText3, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? "" : str4, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
        }

        public static TrackOrderOTPItem a(TrackOrderOTPItem trackOrderOTPItem, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, Analytics analytics, Cta cta, ByteString byteString) {
            String str = trackOrderOTPItem.item_id;
            String str2 = trackOrderOTPItem.item_image_id;
            String str3 = trackOrderOTPItem.background_image_id;
            String str4 = trackOrderOTPItem.otp_status;
            boolean z = trackOrderOTPItem.show_item_divider;
            trackOrderOTPItem.getClass();
            return new TrackOrderOTPItem(str, stylizedText, stylizedText2, stylizedText3, str2, str3, analytics, cta, str4, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TrackOrderOTPItem)) {
                return false;
            }
            TrackOrderOTPItem trackOrderOTPItem = (TrackOrderOTPItem) obj;
            return Intrinsics.e(unknownFields(), trackOrderOTPItem.unknownFields()) && Intrinsics.e(this.item_id, trackOrderOTPItem.item_id) && Intrinsics.e(this.title, trackOrderOTPItem.title) && Intrinsics.e(this.subtitle, trackOrderOTPItem.subtitle) && Intrinsics.e(this.otp, trackOrderOTPItem.otp) && Intrinsics.e(this.item_image_id, trackOrderOTPItem.item_image_id) && Intrinsics.e(this.background_image_id, trackOrderOTPItem.background_image_id) && Intrinsics.e(this.analytics_context, trackOrderOTPItem.analytics_context) && Intrinsics.e(this.cta_link, trackOrderOTPItem.cta_link) && Intrinsics.e(this.otp_status, trackOrderOTPItem.otp_status) && this.show_item_divider == trackOrderOTPItem.show_item_divider;
        }

        public final Analytics getAnalytics_context() {
            return this.analytics_context;
        }

        @NotNull
        public final String getBackground_image_id() {
            return this.background_image_id;
        }

        public final Cta getCta_link() {
            return this.cta_link;
        }

        @NotNull
        public final String getItem_id() {
            return this.item_id;
        }

        @NotNull
        public final String getItem_image_id() {
            return this.item_image_id;
        }

        public final StylizedText getOtp() {
            return this.otp;
        }

        @NotNull
        public final String getOtp_status() {
            return this.otp_status;
        }

        public final boolean getShow_item_divider() {
            return this.show_item_divider;
        }

        public final StylizedText getSubtitle() {
            return this.subtitle;
        }

        public final StylizedText getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.item_id);
            StylizedText stylizedText = this.title;
            int iHashCode = (iB + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
            StylizedText stylizedText2 = this.subtitle;
            int iHashCode2 = (iHashCode + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37;
            StylizedText stylizedText3 = this.otp;
            int iB2 = defpackage.w.b(defpackage.w.b((iHashCode2 + (stylizedText3 != null ? stylizedText3.hashCode() : 0)) * 37, 37, this.item_image_id), 37, this.background_image_id);
            Analytics analytics = this.analytics_context;
            int iHashCode3 = (iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
            Cta cta = this.cta_link;
            int iHashCode4 = Boolean.hashCode(this.show_item_divider) + defpackage.w.b((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.otp_status);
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
            com.google.android.gms.internal.ads.a.v("item_id=", Internal.sanitize(this.item_id), arrayList);
            StylizedText stylizedText = this.title;
            if (stylizedText != null) {
                com.google.android.gms.internal.ads.a.u("title=", stylizedText, arrayList);
            }
            StylizedText stylizedText2 = this.subtitle;
            if (stylizedText2 != null) {
                com.google.android.gms.internal.ads.a.u("subtitle=", stylizedText2, arrayList);
            }
            StylizedText stylizedText3 = this.otp;
            if (stylizedText3 != null) {
                com.google.android.gms.internal.ads.a.u("otp=", stylizedText3, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("item_image_id=", Internal.sanitize(this.item_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("background_image_id=", Internal.sanitize(this.background_image_id), arrayList);
            Analytics analytics = this.analytics_context;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics_context=", analytics, arrayList);
            }
            Cta cta = this.cta_link;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta_link=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("otp_status=", Internal.sanitize(this.otp_status), arrayList);
            com.appsflyer.internal.k.y("show_item_divider=", arrayList, this.show_item_divider);
            return CollectionsKt.b0(arrayList, ", ", "TrackOrderOTPItem{", "}", null, 56);
        }

        public TrackOrderOTPItem() {
            this(null, null, null, null, null, null, null, null, null, false, null, 2047, null);
        }

        public TrackOrderOTPItem(@NotNull String str, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, @NotNull String str2, @NotNull String str3, Analytics analytics, Cta cta, @NotNull String str4, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.item_id = str;
            this.title = stylizedText;
            this.subtitle = stylizedText2;
            this.otp = stylizedText3;
            this.item_image_id = str2;
            this.background_image_id = str3;
            this.analytics_context = analytics;
            this.cta_link = cta;
            this.otp_status = str4;
            this.show_item_divider = z;
        }
    }

    public TrackOrderOTPVerification() {
        this(null, null, null, null, null, null, null, false, null, null, null, 2047, null);
    }

    public TrackOrderOTPVerification(@NotNull String str, @NotNull List<TrackOrderOTPItem> list, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, SuperButton superButton, @NotNull String str2, boolean z, Analytics analytics, Padding padding, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = stylizedText;
        this.subtitle = stylizedText2;
        this.section_title = stylizedText3;
        this.primary_value = superButton;
        this.primary_image_id = str2;
        this.show_summary_divider = z;
        this.analytics_context = analytics;
        this.widget_padding = padding;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
