package com.swiggy.gandalf.widgets.v2;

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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CouponMetaInfo;", "Lcom/squareup/wire/Message;", "", "", "max_coupon_selection_allowed_per_section", "", "coupon_selection_style", "Lcom/swiggy/gandalf/widgets/v2/FooterImage;", "footer_image", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FooterImage;Lokio/ByteString;)V", "I", "getMax_coupon_selection_allowed_per_section", "()I", "Ljava/lang/String;", "getCoupon_selection_style", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FooterImage;", "getFooter_image", "()Lcom/swiggy/gandalf/widgets/v2/FooterImage;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CouponMetaInfo extends Message {

    @NotNull
    public static final ProtoAdapter<CouponMetaInfo> ADAPTER = new r4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CouponMetaInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CouponMetaInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/coupons.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponSelectionStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String coupon_selection_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FooterImage#ADAPTER", jsonName = "footerImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FooterImage footer_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxCouponSelectionAllowedPerSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int max_coupon_selection_allowed_per_section;

    public /* synthetic */ CouponMetaInfo(int i2, String str, FooterImage footerImage, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : footerImage, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CouponMetaInfo a(CouponMetaInfo couponMetaInfo, FooterImage footerImage, ByteString byteString) {
        int i2 = couponMetaInfo.max_coupon_selection_allowed_per_section;
        String str = couponMetaInfo.coupon_selection_style;
        couponMetaInfo.getClass();
        return new CouponMetaInfo(i2, str, footerImage, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CouponMetaInfo)) {
            return false;
        }
        CouponMetaInfo couponMetaInfo = (CouponMetaInfo) obj;
        return Intrinsics.e(unknownFields(), couponMetaInfo.unknownFields()) && this.max_coupon_selection_allowed_per_section == couponMetaInfo.max_coupon_selection_allowed_per_section && Intrinsics.e(this.coupon_selection_style, couponMetaInfo.coupon_selection_style) && Intrinsics.e(this.footer_image, couponMetaInfo.footer_image);
    }

    @NotNull
    public final String getCoupon_selection_style() {
        return this.coupon_selection_style;
    }

    public final FooterImage getFooter_image() {
        return this.footer_image;
    }

    public final int getMax_coupon_selection_allowed_per_section() {
        return this.max_coupon_selection_allowed_per_section;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_coupon_selection_allowed_per_section, unknownFields().hashCode() * 37, 37), 37, this.coupon_selection_style);
        FooterImage footerImage = this.footer_image;
        int iHashCode = iB + (footerImage != null ? footerImage.hashCode() : 0);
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
        com.appsflyer.internal.k.q(this.max_coupon_selection_allowed_per_section, "max_coupon_selection_allowed_per_section=", arrayList);
        com.google.android.gms.internal.ads.a.v("coupon_selection_style=", Internal.sanitize(this.coupon_selection_style), arrayList);
        FooterImage footerImage = this.footer_image;
        if (footerImage != null) {
            arrayList.add("footer_image=" + footerImage);
        }
        return CollectionsKt.b0(arrayList, ", ", "CouponMetaInfo{", "}", null, 56);
    }

    public CouponMetaInfo() {
        this(0, null, null, null, 15, null);
    }

    public CouponMetaInfo(int i2, @NotNull String str, FooterImage footerImage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.max_coupon_selection_allowed_per_section = i2;
        this.coupon_selection_style = str;
        this.footer_image = footerImage;
    }
}
