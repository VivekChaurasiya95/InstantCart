package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lcom/swiggy/presentation/food/v2/AggregatedDiscountInfo;", "Lcom/squareup/wire/Message;", "", "", "header_", "", "Lcom/swiggy/presentation/food/v2/DiscountMeta;", "short_description_list", "description_list", "coupon_details_cta", "", "visible", "sub_header", "Lcom/swiggy/presentation/food/v2/HeaderType;", "header_type", "super_free_del", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/presentation/food/v2/HeaderType;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeader_", "()Ljava/lang/String;", "getCoupon_details_cta", "Z", "getVisible", "()Z", "getSub_header", "Lcom/swiggy/presentation/food/v2/HeaderType;", "getHeader_type", "()Lcom/swiggy/presentation/food/v2/HeaderType;", "getSuper_free_del", "Ljava/util/List;", "getShort_description_list", "()Ljava/util/List;", "getDescription_list", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfo extends Message {

    @NotNull
    public static final ProtoAdapter<AggregatedDiscountInfo> ADAPTER = new q(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AggregatedDiscountInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.AggregatedDiscountInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponDetailsCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String coupon_details_cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscountMeta#ADAPTER", jsonName = "descriptionList", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<DiscountMeta> description_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HeaderType#ADAPTER", jsonName = "headerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final HeaderType header_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscountMeta#ADAPTER", jsonName = "shortDescriptionList", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<DiscountMeta> short_description_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sub_header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superFreeDel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String super_free_del;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean visible;

    public AggregatedDiscountInfo(String str, List list, List list2, String str2, boolean z, String str3, HeaderType headerType, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? HeaderType.HEADER_TYPE_INVALID.INSTANCE : headerType, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static AggregatedDiscountInfo a(AggregatedDiscountInfo aggregatedDiscountInfo, List list, List list2, ByteString byteString) {
        String str = aggregatedDiscountInfo.header_;
        String str2 = aggregatedDiscountInfo.coupon_details_cta;
        boolean z = aggregatedDiscountInfo.visible;
        String str3 = aggregatedDiscountInfo.sub_header;
        HeaderType headerType = aggregatedDiscountInfo.header_type;
        String str4 = aggregatedDiscountInfo.super_free_del;
        aggregatedDiscountInfo.getClass();
        return new AggregatedDiscountInfo(str, list, list2, str2, z, str3, headerType, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AggregatedDiscountInfo)) {
            return false;
        }
        AggregatedDiscountInfo aggregatedDiscountInfo = (AggregatedDiscountInfo) obj;
        return Intrinsics.e(unknownFields(), aggregatedDiscountInfo.unknownFields()) && Intrinsics.e(this.header_, aggregatedDiscountInfo.header_) && Intrinsics.e(this.short_description_list, aggregatedDiscountInfo.short_description_list) && Intrinsics.e(this.description_list, aggregatedDiscountInfo.description_list) && Intrinsics.e(this.coupon_details_cta, aggregatedDiscountInfo.coupon_details_cta) && this.visible == aggregatedDiscountInfo.visible && Intrinsics.e(this.sub_header, aggregatedDiscountInfo.sub_header) && Intrinsics.e(this.header_type, aggregatedDiscountInfo.header_type) && Intrinsics.e(this.super_free_del, aggregatedDiscountInfo.super_free_del);
    }

    @NotNull
    public final String getCoupon_details_cta() {
        return this.coupon_details_cta;
    }

    @NotNull
    public final List<DiscountMeta> getDescription_list() {
        return this.description_list;
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    @NotNull
    public final HeaderType getHeader_type() {
        return this.header_type;
    }

    @NotNull
    public final List<DiscountMeta> getShort_description_list() {
        return this.short_description_list;
    }

    @NotNull
    public final String getSub_header() {
        return this.sub_header;
    }

    @NotNull
    public final String getSuper_free_del() {
        return this.super_free_del;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.super_free_del.hashCode() + ((this.header_type.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.header_), 37, this.short_description_list), 37, this.description_list), 37, this.coupon_details_cta), 37, this.visible), 37, this.sub_header)) * 37);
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
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        if (!this.short_description_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("short_description_list=", arrayList, this.short_description_list);
        }
        if (!this.description_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("description_list=", arrayList, this.description_list);
        }
        com.google.android.gms.internal.ads.a.v("coupon_details_cta=", Internal.sanitize(this.coupon_details_cta), arrayList);
        com.appsflyer.internal.k.y("visible=", arrayList, this.visible);
        com.google.android.gms.internal.ads.a.v("sub_header=", Internal.sanitize(this.sub_header), arrayList);
        arrayList.add("header_type=" + this.header_type);
        com.google.android.gms.internal.ads.a.v("super_free_del=", Internal.sanitize(this.super_free_del), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AggregatedDiscountInfo{", "}", null, 56);
    }

    public AggregatedDiscountInfo() {
        this(null, null, null, null, false, null, null, null, null, 511, null);
    }

    public AggregatedDiscountInfo(@NotNull String str, @NotNull List<DiscountMeta> list, @NotNull List<DiscountMeta> list2, @NotNull String str2, boolean z, @NotNull String str3, @NotNull HeaderType headerType, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = str;
        this.coupon_details_cta = str2;
        this.visible = z;
        this.sub_header = str3;
        this.header_type = headerType;
        this.super_free_del = str4;
        this.short_description_list = Internal.immutableCopyOf("short_description_list", list);
        this.description_list = Internal.immutableCopyOf("description_list", list2);
    }
}
