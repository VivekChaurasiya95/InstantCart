package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b$\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV3;", "Lcom/squareup/wire/Message;", "", "", "header_", "sub_header", "discount_tag", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "header_type_v2", "secondary_discount_callout", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountCalloutInfo;", "discount_callout_info", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "logo_ctx", "footer_text", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "secondary_header_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountCalloutInfo;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeader_", "()Ljava/lang/String;", "getSub_header", "getDiscount_tag", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "getHeader_type_v2", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "getSecondary_discount_callout", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountCalloutInfo;", "getDiscount_callout_info", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountCalloutInfo;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getFooter_text", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "getSecondary_header_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfoV3 extends Message {

    @NotNull
    public static final ProtoAdapter<AggregatedDiscountInfoV3> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(AggregatedDiscountInfoV3.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.DiscountCalloutInfo#ADAPTER", jsonName = "discountCalloutInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final DiscountCalloutInfo discount_callout_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "discountTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String discount_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "footerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String footer_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.HeaderTypeV2#ADAPTER", jsonName = "headerTypeV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final HeaderTypeV2 header_type_v2;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LogoCtx logo_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryDiscountCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String secondary_discount_callout;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.SecondaryHeaderType#ADAPTER", jsonName = "secondaryHeaderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final SecondaryHeaderType secondary_header_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_header;

    public /* synthetic */ AggregatedDiscountInfoV3(String str, String str2, String str3, HeaderTypeV2 headerTypeV2, String str4, DiscountCalloutInfo discountCalloutInfo, LogoCtx logoCtx, String str5, SecondaryHeaderType secondaryHeaderType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE : headerTypeV2, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : discountCalloutInfo, (i2 & 64) != 0 ? null : logoCtx, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID.INSTANCE : secondaryHeaderType, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static AggregatedDiscountInfoV3 a(AggregatedDiscountInfoV3 aggregatedDiscountInfoV3, DiscountCalloutInfo discountCalloutInfo, LogoCtx logoCtx, ByteString byteString) {
        String str = aggregatedDiscountInfoV3.header_;
        String str2 = aggregatedDiscountInfoV3.sub_header;
        String str3 = aggregatedDiscountInfoV3.discount_tag;
        HeaderTypeV2 headerTypeV2 = aggregatedDiscountInfoV3.header_type_v2;
        String str4 = aggregatedDiscountInfoV3.secondary_discount_callout;
        String str5 = aggregatedDiscountInfoV3.footer_text;
        SecondaryHeaderType secondaryHeaderType = aggregatedDiscountInfoV3.secondary_header_type;
        aggregatedDiscountInfoV3.getClass();
        return new AggregatedDiscountInfoV3(str, str2, str3, headerTypeV2, str4, discountCalloutInfo, logoCtx, str5, secondaryHeaderType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AggregatedDiscountInfoV3)) {
            return false;
        }
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        return Intrinsics.e(unknownFields(), aggregatedDiscountInfoV3.unknownFields()) && Intrinsics.e(this.header_, aggregatedDiscountInfoV3.header_) && Intrinsics.e(this.sub_header, aggregatedDiscountInfoV3.sub_header) && Intrinsics.e(this.discount_tag, aggregatedDiscountInfoV3.discount_tag) && Intrinsics.e(this.header_type_v2, aggregatedDiscountInfoV3.header_type_v2) && Intrinsics.e(this.secondary_discount_callout, aggregatedDiscountInfoV3.secondary_discount_callout) && Intrinsics.e(this.discount_callout_info, aggregatedDiscountInfoV3.discount_callout_info) && Intrinsics.e(this.logo_ctx, aggregatedDiscountInfoV3.logo_ctx) && Intrinsics.e(this.footer_text, aggregatedDiscountInfoV3.footer_text) && Intrinsics.e(this.secondary_header_type, aggregatedDiscountInfoV3.secondary_header_type);
    }

    public final DiscountCalloutInfo getDiscount_callout_info() {
        return this.discount_callout_info;
    }

    @NotNull
    public final String getDiscount_tag() {
        return this.discount_tag;
    }

    @NotNull
    public final String getFooter_text() {
        return this.footer_text;
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    @NotNull
    public final HeaderTypeV2 getHeader_type_v2() {
        return this.header_type_v2;
    }

    public final LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    @NotNull
    public final String getSecondary_discount_callout() {
        return this.secondary_discount_callout;
    }

    @NotNull
    public final SecondaryHeaderType getSecondary_header_type() {
        return this.secondary_header_type;
    }

    @NotNull
    public final String getSub_header() {
        return this.sub_header;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = w.b((this.header_type_v2.hashCode() + w.b(w.b(w.b(unknownFields().hashCode() * 37, 37, this.header_), 37, this.sub_header), 37, this.discount_tag)) * 37, 37, this.secondary_discount_callout);
        DiscountCalloutInfo discountCalloutInfo = this.discount_callout_info;
        int iHashCode = (iB + (discountCalloutInfo != null ? discountCalloutInfo.hashCode() : 0)) * 37;
        LogoCtx logoCtx = this.logo_ctx;
        int iHashCode2 = this.secondary_header_type.hashCode() + w.b((iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.footer_text);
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
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_header=", Internal.sanitize(this.sub_header), arrayList);
        com.google.android.gms.internal.ads.a.v("discount_tag=", Internal.sanitize(this.discount_tag), arrayList);
        arrayList.add("header_type_v2=" + this.header_type_v2);
        com.google.android.gms.internal.ads.a.v("secondary_discount_callout=", Internal.sanitize(this.secondary_discount_callout), arrayList);
        DiscountCalloutInfo discountCalloutInfo = this.discount_callout_info;
        if (discountCalloutInfo != null) {
            arrayList.add("discount_callout_info=" + discountCalloutInfo);
        }
        LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("footer_text=", Internal.sanitize(this.footer_text), arrayList);
        arrayList.add("secondary_header_type=" + this.secondary_header_type);
        return CollectionsKt.b0(arrayList, ", ", "AggregatedDiscountInfoV3{", "}", null, 56);
    }

    public AggregatedDiscountInfoV3() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public AggregatedDiscountInfoV3(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull HeaderTypeV2 headerTypeV2, @NotNull String str4, DiscountCalloutInfo discountCalloutInfo, LogoCtx logoCtx, @NotNull String str5, @NotNull SecondaryHeaderType secondaryHeaderType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = str;
        this.sub_header = str2;
        this.discount_tag = str3;
        this.header_type_v2 = headerTypeV2;
        this.secondary_discount_callout = str4;
        this.discount_callout_info = discountCalloutInfo;
        this.logo_ctx = logoCtx;
        this.footer_text = str5;
        this.secondary_header_type = secondaryHeaderType;
    }
}
