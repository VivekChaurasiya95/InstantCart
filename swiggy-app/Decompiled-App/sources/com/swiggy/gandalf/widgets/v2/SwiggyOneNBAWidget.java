package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B±\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010 R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010 R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b$\u0010 R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b&\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b*\u0010 R\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b+\u0010 R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b/\u0010 R\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b0\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SwiggyOneNBAWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "logo_lottie", "", "logo_image", "header_text", "header_text_color", "bg_color", "sub_text", "sub_text_color", "image_button", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "banner_id", "bg_image", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "pre_logo_text", "pre_logo_text_color", "Lcom/swiggy/gandalf/widgets/v2/PlanDetails;", "plan_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PlanDetails;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "getLogo_lottie", "()Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "Ljava/lang/String;", "getLogo_image", "()Ljava/lang/String;", "getHeader_text", "getHeader_text_color", "getBg_color", "getSub_text", "getSub_text_color", "getImage_button", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBanner_id", "getBg_image", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getPre_logo_text", "getPre_logo_text_color", "Lcom/swiggy/gandalf/widgets/v2/PlanDetails;", "getPlan_details", "()Lcom/swiggy/gandalf/widgets/v2/PlanDetails;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyOneNBAWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SwiggyOneNBAWidget> ADAPTER = new yn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SwiggyOneNBAWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SwiggyOneNBAWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String bg_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String header_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String header_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String image_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoImage", oneofName = "logo_details", schemaIndex = 1, tag = 2)
    private final String logo_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteCardInfo#ADAPTER", jsonName = "logoLottie", oneofName = "logo_details", schemaIndex = 0, tag = 1)
    private final LotteCardInfo logo_lottie;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PlanDetails#ADAPTER", jsonName = "planDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final PlanDetails plan_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "preLogoText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String pre_logo_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "preLogoTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String pre_logo_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String sub_text_color;

    public /* synthetic */ SwiggyOneNBAWidget(LotteCardInfo lotteCardInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, Cta cta, String str8, String str9, FrequencyCappingInfo frequencyCappingInfo, String str10, String str11, PlanDetails planDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lotteCardInfo, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? null : cta, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : frequencyCappingInfo, (i2 & 4096) != 0 ? "" : str10, (i2 & 8192) == 0 ? str11 : "", (i2 & 16384) != 0 ? null : planDetails, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static SwiggyOneNBAWidget a(SwiggyOneNBAWidget swiggyOneNBAWidget, LotteCardInfo lotteCardInfo, Cta cta, FrequencyCappingInfo frequencyCappingInfo, PlanDetails planDetails, ByteString byteString) {
        String str = swiggyOneNBAWidget.logo_image;
        String str2 = swiggyOneNBAWidget.header_text;
        String str3 = swiggyOneNBAWidget.header_text_color;
        String str4 = swiggyOneNBAWidget.bg_color;
        String str5 = swiggyOneNBAWidget.sub_text;
        String str6 = swiggyOneNBAWidget.sub_text_color;
        String str7 = swiggyOneNBAWidget.image_button;
        String str8 = swiggyOneNBAWidget.banner_id;
        String str9 = swiggyOneNBAWidget.bg_image;
        String str10 = swiggyOneNBAWidget.pre_logo_text;
        String str11 = swiggyOneNBAWidget.pre_logo_text_color;
        swiggyOneNBAWidget.getClass();
        return new SwiggyOneNBAWidget(lotteCardInfo, str, str2, str3, str4, str5, str6, str7, cta, str8, str9, frequencyCappingInfo, str10, str11, planDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SwiggyOneNBAWidget)) {
            return false;
        }
        SwiggyOneNBAWidget swiggyOneNBAWidget = (SwiggyOneNBAWidget) obj;
        return Intrinsics.e(unknownFields(), swiggyOneNBAWidget.unknownFields()) && Intrinsics.e(this.logo_lottie, swiggyOneNBAWidget.logo_lottie) && Intrinsics.e(this.logo_image, swiggyOneNBAWidget.logo_image) && Intrinsics.e(this.header_text, swiggyOneNBAWidget.header_text) && Intrinsics.e(this.header_text_color, swiggyOneNBAWidget.header_text_color) && Intrinsics.e(this.bg_color, swiggyOneNBAWidget.bg_color) && Intrinsics.e(this.sub_text, swiggyOneNBAWidget.sub_text) && Intrinsics.e(this.sub_text_color, swiggyOneNBAWidget.sub_text_color) && Intrinsics.e(this.image_button, swiggyOneNBAWidget.image_button) && Intrinsics.e(this.cta, swiggyOneNBAWidget.cta) && Intrinsics.e(this.banner_id, swiggyOneNBAWidget.banner_id) && Intrinsics.e(this.bg_image, swiggyOneNBAWidget.bg_image) && Intrinsics.e(this.frequency_capping_info, swiggyOneNBAWidget.frequency_capping_info) && Intrinsics.e(this.pre_logo_text, swiggyOneNBAWidget.pre_logo_text) && Intrinsics.e(this.pre_logo_text_color, swiggyOneNBAWidget.pre_logo_text_color) && Intrinsics.e(this.plan_details, swiggyOneNBAWidget.plan_details);
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    @NotNull
    public final String getBg_color() {
        return this.bg_color;
    }

    @NotNull
    public final String getBg_image() {
        return this.bg_image;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    @NotNull
    public final String getHeader_text() {
        return this.header_text;
    }

    @NotNull
    public final String getHeader_text_color() {
        return this.header_text_color;
    }

    @NotNull
    public final String getImage_button() {
        return this.image_button;
    }

    public final String getLogo_image() {
        return this.logo_image;
    }

    public final LotteCardInfo getLogo_lottie() {
        return this.logo_lottie;
    }

    public final PlanDetails getPlan_details() {
        return this.plan_details;
    }

    @NotNull
    public final String getPre_logo_text() {
        return this.pre_logo_text;
    }

    @NotNull
    public final String getPre_logo_text_color() {
        return this.pre_logo_text_color;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getSub_text_color() {
        return this.sub_text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LotteCardInfo lotteCardInfo = this.logo_lottie;
        int iHashCode2 = (iHashCode + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
        String str = this.logo_image;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 37, 37, this.header_text), 37, this.header_text_color), 37, this.bg_color), 37, this.sub_text), 37, this.sub_text_color), 37, this.image_button);
        Cta cta = this.cta;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.banner_id), 37, this.bg_image);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iB3 = defpackage.w.b(defpackage.w.b((iB2 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37, 37, this.pre_logo_text), 37, this.pre_logo_text_color);
        PlanDetails planDetails = this.plan_details;
        int iHashCode3 = iB3 + (planDetails != null ? planDetails.hashCode() : 0);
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
        LotteCardInfo lotteCardInfo = this.logo_lottie;
        if (lotteCardInfo != null) {
            arrayList.add("logo_lottie=" + lotteCardInfo);
        }
        String str = this.logo_image;
        if (str != null) {
            com.google.android.gms.internal.ads.a.v("logo_image=", Internal.sanitize(str), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("header_text=", Internal.sanitize(this.header_text), arrayList);
        com.google.android.gms.internal.ads.a.v("header_text_color=", Internal.sanitize(this.header_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_color=", Internal.sanitize(this.bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("image_button=", Internal.sanitize(this.image_button), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_image=", Internal.sanitize(this.bg_image), arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        com.google.android.gms.internal.ads.a.v("pre_logo_text=", Internal.sanitize(this.pre_logo_text), arrayList);
        com.google.android.gms.internal.ads.a.v("pre_logo_text_color=", Internal.sanitize(this.pre_logo_text_color), arrayList);
        PlanDetails planDetails = this.plan_details;
        if (planDetails != null) {
            arrayList.add("plan_details=" + planDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "SwiggyOneNBAWidget{", "}", null, 56);
    }

    public SwiggyOneNBAWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public SwiggyOneNBAWidget(LotteCardInfo lotteCardInfo, String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, Cta cta, @NotNull String str8, @NotNull String str9, FrequencyCappingInfo frequencyCappingInfo, @NotNull String str10, @NotNull String str11, PlanDetails planDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.logo_lottie = lotteCardInfo;
        this.logo_image = str;
        this.header_text = str2;
        this.header_text_color = str3;
        this.bg_color = str4;
        this.sub_text = str5;
        this.sub_text_color = str6;
        this.image_button = str7;
        this.cta = cta;
        this.banner_id = str8;
        this.bg_image = str9;
        this.frequency_capping_info = frequencyCappingInfo;
        this.pre_logo_text = str10;
        this.pre_logo_text_color = str11;
        this.plan_details = planDetails;
        if (Internal.countNonNull(lotteCardInfo, str) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of logo_lottie, logo_image may be non-null");
        throw null;
    }
}
