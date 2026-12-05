package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002;<B©\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b&\u0010%R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b0\u0010\u001fR\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b1\u0010\u001fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b5\u0010\u001fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b9\u0010\u001fR\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b:\u0010\u001f¨\u0006="}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBanner;", "Lcom/squareup/wire/Message;", "", "", "color", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "banner_type", "Lcom/swiggy/gandalf/widgets/v2/FYIBanner$RenderableInfo;", EntityTileTextContainer.TITLE, "subtitle", "", "cross_button", "Lcom/swiggy/gandalf/widgets/v2/FreeDeliveryInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "image_id", "right_image_id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "left_image_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "id", "inline_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;Lcom/swiggy/gandalf/widgets/v2/FYIBanner$RenderableInfo;Lcom/swiggy/gandalf/widgets/v2/FYIBanner$RenderableInfo;ZLcom/swiggy/gandalf/widgets/v2/FreeDeliveryInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "getBanner_type", "()Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "Lcom/swiggy/gandalf/widgets/v2/FYIBanner$RenderableInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/FYIBanner$RenderableInfo;", "getSubtitle", "Z", "getCross_button", "()Z", "Lcom/swiggy/gandalf/widgets/v2/FreeDeliveryInfo;", "getInfo", "()Lcom/swiggy/gandalf/widgets/v2/FreeDeliveryInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getImage_id", "getRight_image_id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getLeft_image_id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getId", "getInline_image_id", "TextStyle", "RenderableInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FYIBanner extends Message {

    @NotNull
    public static final ProtoAdapter<FYIBanner> ADAPTER = new o6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FYIBanner.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FYIBanner", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/fyi_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FYIBannerType#ADAPTER", jsonName = "bannerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final FYIBannerType banner_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "crossButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean cross_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FreeDeliveryInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final FreeDeliveryInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "inlineImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String inline_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leftImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String left_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rightImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String right_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FYIBanner$RenderableInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RenderableInfo subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FYIBanner$RenderableInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final RenderableInfo title;

    public /* synthetic */ FYIBanner(String str, FYIBannerType fYIBannerType, RenderableInfo renderableInfo, RenderableInfo renderableInfo2, boolean z, FreeDeliveryInfo freeDeliveryInfo, Cta cta, String str2, String str3, FrequencyCappingInfo frequencyCappingInfo, String str4, Analytics analytics, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? FYIBannerType.FYI_BANNER_TYPE_INVALID.INSTANCE : fYIBannerType, (i2 & 4) != 0 ? null : renderableInfo, (i2 & 8) != 0 ? null : renderableInfo2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : freeDeliveryInfo, (i2 & 64) != 0 ? null : cta, (i2 & 128) != 0 ? "" : str2, (i2 & 256) != 0 ? "" : str3, (i2 & 512) != 0 ? null : frequencyCappingInfo, (i2 & 1024) != 0 ? "" : str4, (i2 & Barcode.FORMAT_PDF417) == 0 ? analytics : null, (i2 & 4096) != 0 ? "" : str5, (i2 & 8192) == 0 ? str6 : "", (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static FYIBanner a(FYIBanner fYIBanner, RenderableInfo renderableInfo, RenderableInfo renderableInfo2, FreeDeliveryInfo freeDeliveryInfo, Cta cta, FrequencyCappingInfo frequencyCappingInfo, Analytics analytics, ByteString byteString) {
        String str = fYIBanner.color;
        FYIBannerType fYIBannerType = fYIBanner.banner_type;
        boolean z = fYIBanner.cross_button;
        String str2 = fYIBanner.image_id;
        String str3 = fYIBanner.right_image_id;
        String str4 = fYIBanner.left_image_id;
        String str5 = fYIBanner.id;
        String str6 = fYIBanner.inline_image_id;
        fYIBanner.getClass();
        return new FYIBanner(str, fYIBannerType, renderableInfo, renderableInfo2, z, freeDeliveryInfo, cta, str2, str3, frequencyCappingInfo, str4, analytics, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FYIBanner)) {
            return false;
        }
        FYIBanner fYIBanner = (FYIBanner) obj;
        return Intrinsics.e(unknownFields(), fYIBanner.unknownFields()) && Intrinsics.e(this.color, fYIBanner.color) && Intrinsics.e(this.banner_type, fYIBanner.banner_type) && Intrinsics.e(this.title, fYIBanner.title) && Intrinsics.e(this.subtitle, fYIBanner.subtitle) && this.cross_button == fYIBanner.cross_button && Intrinsics.e(this.info, fYIBanner.info) && Intrinsics.e(this.cta, fYIBanner.cta) && Intrinsics.e(this.image_id, fYIBanner.image_id) && Intrinsics.e(this.right_image_id, fYIBanner.right_image_id) && Intrinsics.e(this.frequency_capping_info, fYIBanner.frequency_capping_info) && Intrinsics.e(this.left_image_id, fYIBanner.left_image_id) && Intrinsics.e(this.analytics, fYIBanner.analytics) && Intrinsics.e(this.id, fYIBanner.id) && Intrinsics.e(this.inline_image_id, fYIBanner.inline_image_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final FYIBannerType getBanner_type() {
        return this.banner_type;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final boolean getCross_button() {
        return this.cross_button;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final FreeDeliveryInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final String getInline_image_id() {
        return this.inline_image_id;
    }

    @NotNull
    public final String getLeft_image_id() {
        return this.left_image_id;
    }

    @NotNull
    public final String getRight_image_id() {
        return this.right_image_id;
    }

    public final RenderableInfo getSubtitle() {
        return this.subtitle;
    }

    public final RenderableInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.banner_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.color)) * 37;
        RenderableInfo renderableInfo = this.title;
        int iHashCode2 = (iHashCode + (renderableInfo != null ? renderableInfo.hashCode() : 0)) * 37;
        RenderableInfo renderableInfo2 = this.subtitle;
        int iC = defpackage.w.c((iHashCode2 + (renderableInfo2 != null ? renderableInfo2.hashCode() : 0)) * 37, 37, this.cross_button);
        FreeDeliveryInfo freeDeliveryInfo = this.info;
        int iHashCode3 = (iC + (freeDeliveryInfo != null ? freeDeliveryInfo.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.image_id), 37, this.right_image_id);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iB2 = defpackage.w.b((iB + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37, 37, this.left_image_id);
        Analytics analytics = this.analytics;
        int iHashCode4 = this.inline_image_id.hashCode() + defpackage.w.b((iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.id);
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
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        arrayList.add("banner_type=" + this.banner_type);
        RenderableInfo renderableInfo = this.title;
        if (renderableInfo != null) {
            arrayList.add("title=" + renderableInfo);
        }
        RenderableInfo renderableInfo2 = this.subtitle;
        if (renderableInfo2 != null) {
            arrayList.add("subtitle=" + renderableInfo2);
        }
        com.appsflyer.internal.k.y("cross_button=", arrayList, this.cross_button);
        FreeDeliveryInfo freeDeliveryInfo = this.info;
        if (freeDeliveryInfo != null) {
            arrayList.add("info=" + freeDeliveryInfo);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("right_image_id=", Internal.sanitize(this.right_image_id), arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        com.google.android.gms.internal.ads.a.v("left_image_id=", Internal.sanitize(this.left_image_id), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("inline_image_id=", Internal.sanitize(this.inline_image_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FYIBanner{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBanner$TextStyle;", "Lcom/squareup/wire/Message;", "", "", "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TextStyle> ADAPTER = new q6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FYIBanner.TextStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/fyi_banner.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text_color;

        public /* synthetic */ TextStyle(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextStyle a(TextStyle textStyle, ByteString byteString) {
            String str = textStyle.text_color;
            textStyle.getClass();
            return new TextStyle(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) obj;
            return Intrinsics.e(unknownFields(), textStyle.unknownFields()) && Intrinsics.e(this.text_color, textStyle.text_color);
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
            int iHashCode = this.text_color.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "TextStyle{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TextStyle() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public TextStyle(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_color = str;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBanner$RenderableInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/FYIBanner$TextStyle;", "text_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FYIBanner$TextStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FYIBanner$TextStyle;", "getText_style", "()Lcom/swiggy/gandalf/widgets/v2/FYIBanner$TextStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RenderableInfo extends Message {

        @NotNull
        public static final ProtoAdapter<RenderableInfo> ADAPTER = new p6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RenderableInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FYIBanner.RenderableInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/fyi_banner.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FYIBanner$TextStyle#ADAPTER", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextStyle text_style;

        public /* synthetic */ RenderableInfo(String str, TextStyle textStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static RenderableInfo a(RenderableInfo renderableInfo, TextStyle textStyle, ByteString byteString) {
            String str = renderableInfo.text;
            renderableInfo.getClass();
            return new RenderableInfo(str, textStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RenderableInfo)) {
                return false;
            }
            RenderableInfo renderableInfo = (RenderableInfo) obj;
            return Intrinsics.e(unknownFields(), renderableInfo.unknownFields()) && Intrinsics.e(this.text, renderableInfo.text) && Intrinsics.e(this.text_style, renderableInfo.text_style);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final TextStyle getText_style() {
            return this.text_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
            TextStyle textStyle = this.text_style;
            int iHashCode = iB + (textStyle != null ? textStyle.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            TextStyle textStyle = this.text_style;
            if (textStyle != null) {
                arrayList.add("text_style=" + textStyle);
            }
            return CollectionsKt.b0(arrayList, ", ", "RenderableInfo{", "}", null, 56);
        }

        public RenderableInfo() {
            this(null, null, null, 7, null);
        }

        public RenderableInfo(@NotNull String str, TextStyle textStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_style = textStyle;
        }
    }

    public FYIBanner() {
        this(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public FYIBanner(@NotNull String str, @NotNull FYIBannerType fYIBannerType, RenderableInfo renderableInfo, RenderableInfo renderableInfo2, boolean z, FreeDeliveryInfo freeDeliveryInfo, Cta cta, @NotNull String str2, @NotNull String str3, FrequencyCappingInfo frequencyCappingInfo, @NotNull String str4, Analytics analytics, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.banner_type = fYIBannerType;
        this.title = renderableInfo;
        this.subtitle = renderableInfo2;
        this.cross_button = z;
        this.info = freeDeliveryInfo;
        this.cta = cta;
        this.image_id = str2;
        this.right_image_id = str3;
        this.frequency_capping_info = frequencyCappingInfo;
        this.left_image_id = str4;
        this.analytics = analytics;
        this.id = str5;
        this.inline_image_id = str6;
    }
}
