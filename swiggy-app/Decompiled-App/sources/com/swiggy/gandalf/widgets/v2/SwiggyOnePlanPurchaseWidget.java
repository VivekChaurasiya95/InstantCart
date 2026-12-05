package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008d\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b\"\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b#\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b%\u0010\u001cR\u001a\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b&\u0010\u001cR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SwiggyOnePlanPurchaseWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MessageBar;", "header_", "", "image_id", "aspect_ratio", "bg_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "secondary_cta", "primary_cta", "footer", "footer_separator_color", "banner_id", "", "Lcom/swiggy/gandalf/widgets/v2/PlanDetails;", "plan_details", "border_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MessageBar;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/MessageBar;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MessageBar;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/MessageBar;", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getAspect_ratio", "getBg_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSecondary_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getPrimary_cta", "getFooter", "getFooter_separator_color", "getBanner_id", "getBorder_color", "Ljava/util/List;", "getPlan_details", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyOnePlanPurchaseWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SwiggyOnePlanPurchaseWidget> ADAPTER = new zn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SwiggyOnePlanPurchaseWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SwiggyOnePlanPurchaseWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String border_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MessageBar#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final MessageBar footer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "footerSeparatorColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String footer_separator_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MessageBar#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final MessageBar header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PlanDetails#ADAPTER", jsonName = "planDetails", label = WireField.Label.REPEATED, schemaIndex = 9, tag = 10)
    @NotNull
    private final List<PlanDetails> plan_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "primaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta primary_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta secondary_cta;

    public SwiggyOnePlanPurchaseWidget(MessageBar messageBar, String str, String str2, String str3, Cta cta, Cta cta2, MessageBar messageBar2, String str4, String str5, List list, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : messageBar, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : cta2, (i2 & 64) == 0 ? messageBar2 : null, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? EmptyList.f87280a : list, (i2 & 1024) == 0 ? str6 : "", (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static SwiggyOnePlanPurchaseWidget a(SwiggyOnePlanPurchaseWidget swiggyOnePlanPurchaseWidget, MessageBar messageBar, Cta cta, Cta cta2, MessageBar messageBar2, List list, ByteString byteString) {
        String str = swiggyOnePlanPurchaseWidget.image_id;
        String str2 = swiggyOnePlanPurchaseWidget.aspect_ratio;
        String str3 = swiggyOnePlanPurchaseWidget.bg_color;
        String str4 = swiggyOnePlanPurchaseWidget.footer_separator_color;
        String str5 = swiggyOnePlanPurchaseWidget.banner_id;
        String str6 = swiggyOnePlanPurchaseWidget.border_color;
        swiggyOnePlanPurchaseWidget.getClass();
        return new SwiggyOnePlanPurchaseWidget(messageBar, str, str2, str3, cta, cta2, messageBar2, str4, str5, list, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SwiggyOnePlanPurchaseWidget)) {
            return false;
        }
        SwiggyOnePlanPurchaseWidget swiggyOnePlanPurchaseWidget = (SwiggyOnePlanPurchaseWidget) obj;
        return Intrinsics.e(unknownFields(), swiggyOnePlanPurchaseWidget.unknownFields()) && Intrinsics.e(this.header_, swiggyOnePlanPurchaseWidget.header_) && Intrinsics.e(this.image_id, swiggyOnePlanPurchaseWidget.image_id) && Intrinsics.e(this.aspect_ratio, swiggyOnePlanPurchaseWidget.aspect_ratio) && Intrinsics.e(this.bg_color, swiggyOnePlanPurchaseWidget.bg_color) && Intrinsics.e(this.secondary_cta, swiggyOnePlanPurchaseWidget.secondary_cta) && Intrinsics.e(this.primary_cta, swiggyOnePlanPurchaseWidget.primary_cta) && Intrinsics.e(this.footer, swiggyOnePlanPurchaseWidget.footer) && Intrinsics.e(this.footer_separator_color, swiggyOnePlanPurchaseWidget.footer_separator_color) && Intrinsics.e(this.banner_id, swiggyOnePlanPurchaseWidget.banner_id) && Intrinsics.e(this.plan_details, swiggyOnePlanPurchaseWidget.plan_details) && Intrinsics.e(this.border_color, swiggyOnePlanPurchaseWidget.border_color);
    }

    @NotNull
    public final String getAspect_ratio() {
        return this.aspect_ratio;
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
    public final String getBorder_color() {
        return this.border_color;
    }

    public final MessageBar getFooter() {
        return this.footer;
    }

    @NotNull
    public final String getFooter_separator_color() {
        return this.footer_separator_color;
    }

    public final MessageBar getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final List<PlanDetails> getPlan_details() {
        return this.plan_details;
    }

    public final Cta getPrimary_cta() {
        return this.primary_cta;
    }

    public final Cta getSecondary_cta() {
        return this.secondary_cta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        MessageBar messageBar = this.header_;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (messageBar != null ? messageBar.hashCode() : 0)) * 37, 37, this.image_id), 37, this.aspect_ratio), 37, this.bg_color);
        Cta cta = this.secondary_cta;
        int iHashCode2 = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
        Cta cta2 = this.primary_cta;
        int iHashCode3 = (iHashCode2 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        MessageBar messageBar2 = this.footer;
        int iHashCode4 = this.border_color.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b((iHashCode3 + (messageBar2 != null ? messageBar2.hashCode() : 0)) * 37, 37, this.footer_separator_color), 37, this.banner_id), 37, this.plan_details);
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
        MessageBar messageBar = this.header_;
        if (messageBar != null) {
            arrayList.add("header_=" + messageBar);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("aspect_ratio=", Internal.sanitize(this.aspect_ratio), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_color=", Internal.sanitize(this.bg_color), arrayList);
        Cta cta = this.secondary_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("secondary_cta=", cta, arrayList);
        }
        Cta cta2 = this.primary_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("primary_cta=", cta2, arrayList);
        }
        MessageBar messageBar2 = this.footer;
        if (messageBar2 != null) {
            arrayList.add("footer=" + messageBar2);
        }
        com.google.android.gms.internal.ads.a.v("footer_separator_color=", Internal.sanitize(this.footer_separator_color), arrayList);
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        if (!this.plan_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("plan_details=", arrayList, this.plan_details);
        }
        com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SwiggyOnePlanPurchaseWidget{", "}", null, 56);
    }

    public SwiggyOnePlanPurchaseWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public SwiggyOnePlanPurchaseWidget(MessageBar messageBar, @NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, Cta cta2, MessageBar messageBar2, @NotNull String str4, @NotNull String str5, @NotNull List<PlanDetails> list, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = messageBar;
        this.image_id = str;
        this.aspect_ratio = str2;
        this.bg_color = str3;
        this.secondary_cta = cta;
        this.primary_cta = cta2;
        this.footer = messageBar2;
        this.footer_separator_color = str4;
        this.banner_id = str5;
        this.border_color = str6;
        this.plan_details = Internal.immutableCopyOf("plan_details", list);
    }
}
