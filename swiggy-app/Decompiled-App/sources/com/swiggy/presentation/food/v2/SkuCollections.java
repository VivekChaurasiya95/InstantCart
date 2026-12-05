package com.swiggy.presentation.food.v2;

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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/SkuCollections;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Sku;", "skus", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/presentation/food/v2/VendorInfo;", "vendor_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/Style;Lcom/swiggy/presentation/food/v2/VendorInfo;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "Lcom/swiggy/presentation/food/v2/VendorInfo;", "getVendor_info", "()Lcom/swiggy/presentation/food/v2/VendorInfo;", "Ljava/util/List;", "getSkus", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SkuCollections extends Message {

    @NotNull
    public static final ProtoAdapter<SkuCollections> ADAPTER = new ib(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SkuCollections.class), "type.googleapis.com/swiggy.presentation.food.v2.SkuCollections", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Sku#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Sku> skus;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Style style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VendorInfo#ADAPTER", jsonName = "vendorInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final VendorInfo vendor_info;

    public SkuCollections(List list, Style style, VendorInfo vendorInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? null : vendorInfo, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SkuCollections)) {
            return false;
        }
        SkuCollections skuCollections = (SkuCollections) obj;
        return Intrinsics.e(unknownFields(), skuCollections.unknownFields()) && Intrinsics.e(this.skus, skuCollections.skus) && Intrinsics.e(this.style, skuCollections.style) && Intrinsics.e(this.vendor_info, skuCollections.vendor_info);
    }

    @NotNull
    public final List<Sku> getSkus() {
        return this.skus;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final VendorInfo getVendor_info() {
        return this.vendor_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.skus);
        Style style = this.style;
        int iHashCode = (iD + (style != null ? style.hashCode() : 0)) * 37;
        VendorInfo vendorInfo = this.vendor_info;
        int iHashCode2 = iHashCode + (vendorInfo != null ? vendorInfo.hashCode() : 0);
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
        if (!this.skus.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("skus=", arrayList, this.skus);
        }
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        VendorInfo vendorInfo = this.vendor_info;
        if (vendorInfo != null) {
            arrayList.add("vendor_info=" + vendorInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "SkuCollections{", "}", null, 56);
    }

    public SkuCollections(@NotNull List<Sku> list, Style style, VendorInfo vendorInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = style;
        this.vendor_info = vendorInfo;
        this.skus = Internal.immutableCopyOf("skus", list);
    }

    public SkuCollections() {
        this(null, null, null, null, 15, null);
    }
}
