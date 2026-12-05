package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/swiggy/im/v1/CartConstraints;", "Lcom/squareup/wire/Message;", "", "", "max_allowed_item_count", "", "max_allowed_weight_in_grams", "max_allowed_volume_in_cc", "Lcom/swiggy/im/v1/CartConstraints$BulkCartConstraints;", "bulk_cart_constraints", "Lokio/ByteString;", "unknownFields", "<init>", "(IFFLcom/swiggy/im/v1/CartConstraints$BulkCartConstraints;Lokio/ByteString;)V", "I", "getMax_allowed_item_count", "()I", "F", "getMax_allowed_weight_in_grams", "()F", "getMax_allowed_volume_in_cc", "Lcom/swiggy/im/v1/CartConstraints$BulkCartConstraints;", "getBulk_cart_constraints", "()Lcom/swiggy/im/v1/CartConstraints$BulkCartConstraints;", "BulkCartConstraints", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartConstraints extends Message {

    @NotNull
    public static final ProtoAdapter<CartConstraints> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CartConstraints.class), "type.googleapis.com/swiggy.im.v1.CartConstraints", Syntax.PROTO_3, null, "swiggy/im/v1/pod_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.CartConstraints$BulkCartConstraints#ADAPTER", jsonName = "bulkCartConstraints", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final BulkCartConstraints bulk_cart_constraints;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAllowedItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int max_allowed_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "maxAllowedVolumeInCc", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float max_allowed_volume_in_cc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "maxAllowedWeightInGrams", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float max_allowed_weight_in_grams;

    public /* synthetic */ CartConstraints(int i2, float f2, float f3, BulkCartConstraints bulkCartConstraints, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? 0.0f : f2, (i3 & 4) != 0 ? 0.0f : f3, (i3 & 8) != 0 ? null : bulkCartConstraints, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CartConstraints a(CartConstraints cartConstraints, BulkCartConstraints bulkCartConstraints, ByteString byteString) {
        int i2 = cartConstraints.max_allowed_item_count;
        float f2 = cartConstraints.max_allowed_weight_in_grams;
        float f3 = cartConstraints.max_allowed_volume_in_cc;
        cartConstraints.getClass();
        return new CartConstraints(i2, f2, f3, bulkCartConstraints, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CartConstraints)) {
            return false;
        }
        CartConstraints cartConstraints = (CartConstraints) obj;
        return Intrinsics.e(unknownFields(), cartConstraints.unknownFields()) && this.max_allowed_item_count == cartConstraints.max_allowed_item_count && this.max_allowed_weight_in_grams == cartConstraints.max_allowed_weight_in_grams && this.max_allowed_volume_in_cc == cartConstraints.max_allowed_volume_in_cc && Intrinsics.e(this.bulk_cart_constraints, cartConstraints.bulk_cart_constraints);
    }

    public final BulkCartConstraints getBulk_cart_constraints() {
        return this.bulk_cart_constraints;
    }

    public final int getMax_allowed_item_count() {
        return this.max_allowed_item_count;
    }

    public final float getMax_allowed_volume_in_cc() {
        return this.max_allowed_volume_in_cc;
    }

    public final float getMax_allowed_weight_in_grams() {
        return this.max_allowed_weight_in_grams;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.appcompat.widget.a1.c(this.max_allowed_volume_in_cc, androidx.appcompat.widget.a1.c(this.max_allowed_weight_in_grams, androidx.camera.camera2.internal.l.b(this.max_allowed_item_count, unknownFields().hashCode() * 37, 37), 37), 37);
        BulkCartConstraints bulkCartConstraints = this.bulk_cart_constraints;
        int iHashCode = iC + (bulkCartConstraints != null ? bulkCartConstraints.hashCode() : 0);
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
        com.appsflyer.internal.k.q(this.max_allowed_item_count, "max_allowed_item_count=", arrayList);
        com.google.android.gms.internal.ads.a.p("max_allowed_weight_in_grams=", this.max_allowed_weight_in_grams, arrayList);
        com.google.android.gms.internal.ads.a.p("max_allowed_volume_in_cc=", this.max_allowed_volume_in_cc, arrayList);
        BulkCartConstraints bulkCartConstraints = this.bulk_cart_constraints;
        if (bulkCartConstraints != null) {
            arrayList.add("bulk_cart_constraints=" + bulkCartConstraints);
        }
        return CollectionsKt.b0(arrayList, ", ", "CartConstraints{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/CartConstraints$BulkCartConstraints;", "Lcom/squareup/wire/Message;", "", "", "min_item_count", "", "min_weight_in_grams", "Lokio/ByteString;", "unknownFields", "<init>", "(IFLokio/ByteString;)V", "I", "getMin_item_count", "()I", "F", "getMin_weight_in_grams", "()F", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BulkCartConstraints extends Message {

        @NotNull
        public static final ProtoAdapter<BulkCartConstraints> ADAPTER = new n(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BulkCartConstraints.class), "type.googleapis.com/swiggy.im.v1.CartConstraints.BulkCartConstraints", Syntax.PROTO_3, null, "swiggy/im/v1/pod_details.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int min_item_count;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "minWeightInGrams", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float min_weight_in_grams;

        public /* synthetic */ BulkCartConstraints(int i2, float f2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static BulkCartConstraints a(BulkCartConstraints bulkCartConstraints, ByteString byteString) {
            int i2 = bulkCartConstraints.min_item_count;
            float f2 = bulkCartConstraints.min_weight_in_grams;
            bulkCartConstraints.getClass();
            return new BulkCartConstraints(i2, f2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkCartConstraints)) {
                return false;
            }
            BulkCartConstraints bulkCartConstraints = (BulkCartConstraints) obj;
            return Intrinsics.e(unknownFields(), bulkCartConstraints.unknownFields()) && this.min_item_count == bulkCartConstraints.min_item_count && this.min_weight_in_grams == bulkCartConstraints.min_weight_in_grams;
        }

        public final int getMin_item_count() {
            return this.min_item_count;
        }

        public final float getMin_weight_in_grams() {
            return this.min_weight_in_grams;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.min_weight_in_grams) + androidx.camera.camera2.internal.l.b(this.min_item_count, unknownFields().hashCode() * 37, 37);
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
            com.appsflyer.internal.k.q(this.min_item_count, "min_item_count=", arrayList);
            com.google.android.gms.internal.ads.a.p("min_weight_in_grams=", this.min_weight_in_grams, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "BulkCartConstraints{", "}", null, 56);
        }

        public BulkCartConstraints() {
            this(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
        }

        public BulkCartConstraints(int i2, float f2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.min_item_count = i2;
            this.min_weight_in_grams = f2;
        }
    }

    public CartConstraints() {
        this(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 31, null);
    }

    public CartConstraints(int i2, float f2, float f3, BulkCartConstraints bulkCartConstraints, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.max_allowed_item_count = i2;
        this.max_allowed_weight_in_grams = f2;
        this.max_allowed_volume_in_cc = f3;
        this.bulk_cart_constraints = bulkCartConstraints;
    }
}
