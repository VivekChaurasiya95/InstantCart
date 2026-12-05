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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/food/v2/VariantsV2;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/VariantGroup;", "variant_groups", "Lcom/swiggy/presentation/food/v2/VariantPricing;", "pricing_models", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getVariant_groups", "()Ljava/util/List;", "getPricing_models", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantsV2 extends Message {

    @NotNull
    public static final ProtoAdapter<VariantsV2> ADAPTER = new vd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantsV2.class), "type.googleapis.com/swiggy.presentation.food.v2.VariantsV2", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantPricing#ADAPTER", jsonName = "pricingModels", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<VariantPricing> pricing_models;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantGroup#ADAPTER", jsonName = "variantGroups", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<VariantGroup> variant_groups;

    public VariantsV2(@NotNull List<VariantGroup> list, @NotNull List<VariantPricing> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.variant_groups = Internal.immutableCopyOf("variant_groups", list);
        this.pricing_models = Internal.immutableCopyOf("pricing_models", list2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantsV2)) {
            return false;
        }
        VariantsV2 variantsV2 = (VariantsV2) obj;
        return Intrinsics.e(unknownFields(), variantsV2.unknownFields()) && Intrinsics.e(this.variant_groups, variantsV2.variant_groups) && Intrinsics.e(this.pricing_models, variantsV2.pricing_models);
    }

    @NotNull
    public final List<VariantPricing> getPricing_models() {
        return this.pricing_models;
    }

    @NotNull
    public final List<VariantGroup> getVariant_groups() {
        return this.variant_groups;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.pricing_models.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.variant_groups);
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
        if (!this.variant_groups.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variant_groups=", arrayList, this.variant_groups);
        }
        if (!this.pricing_models.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("pricing_models=", arrayList, this.pricing_models);
        }
        return CollectionsKt.b0(arrayList, ", ", "VariantsV2{", "}", null, 56);
    }

    public VariantsV2() {
        this(null, null, null, 7, null);
    }

    public VariantsV2(List list, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }
}
