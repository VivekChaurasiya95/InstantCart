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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StoreDetails;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "image_id", "", "max_allowed_items_in_cart", "max_allowed_weight_in_grams", "max_allowed_cart_voulme_in_cc", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getImage_id", "J", "getMax_allowed_items_in_cart", "()J", "getMax_allowed_weight_in_grams", "getMax_allowed_cart_voulme_in_cc", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreDetails extends Message {

    @NotNull
    public static final ProtoAdapter<StoreDetails> ADAPTER = new xm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StoreDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StoreDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/store_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "maxAllowedCartVoulmeInCc", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long max_allowed_cart_voulme_in_cc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "maxAllowedItemsInCart", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long max_allowed_items_in_cart;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "maxAllowedWeightInGrams", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final long max_allowed_weight_in_grams;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    public /* synthetic */ StoreDetails(String str, String str2, String str3, long j2, long j3, long j4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0L : j2, (i2 & 16) != 0 ? 0L : j3, (i2 & 32) != 0 ? 0L : j4, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoreDetails a(StoreDetails storeDetails, ByteString byteString) {
        String str = storeDetails.id;
        String str2 = storeDetails.name;
        String str3 = storeDetails.image_id;
        long j2 = storeDetails.max_allowed_items_in_cart;
        long j3 = storeDetails.max_allowed_weight_in_grams;
        long j4 = storeDetails.max_allowed_cart_voulme_in_cc;
        storeDetails.getClass();
        return new StoreDetails(str, str2, str3, j2, j3, j4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoreDetails)) {
            return false;
        }
        StoreDetails storeDetails = (StoreDetails) obj;
        return Intrinsics.e(unknownFields(), storeDetails.unknownFields()) && Intrinsics.e(this.id, storeDetails.id) && Intrinsics.e(this.name, storeDetails.name) && Intrinsics.e(this.image_id, storeDetails.image_id) && this.max_allowed_items_in_cart == storeDetails.max_allowed_items_in_cart && this.max_allowed_weight_in_grams == storeDetails.max_allowed_weight_in_grams && this.max_allowed_cart_voulme_in_cc == storeDetails.max_allowed_cart_voulme_in_cc;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final long getMax_allowed_cart_voulme_in_cc() {
        return this.max_allowed_cart_voulme_in_cc;
    }

    public final long getMax_allowed_items_in_cart() {
        return this.max_allowed_items_in_cart;
    }

    public final long getMax_allowed_weight_in_grams() {
        return this.max_allowed_weight_in_grams;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.max_allowed_cart_voulme_in_cc) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.image_id), 37, this.max_allowed_items_in_cart), 37, this.max_allowed_weight_in_grams);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.o(this.max_allowed_items_in_cart, "max_allowed_items_in_cart=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.max_allowed_weight_in_grams, "max_allowed_weight_in_grams=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.max_allowed_cart_voulme_in_cc, "max_allowed_cart_voulme_in_cc=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StoreDetails{", "}", null, 56);
    }

    public StoreDetails() {
        this(null, null, null, 0L, 0L, 0L, null, 127, null);
    }

    public StoreDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, long j2, long j3, long j4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.image_id = str3;
        this.max_allowed_items_in_cart = j2;
        this.max_allowed_weight_in_grams = j3;
        this.max_allowed_cart_voulme_in_cc = j4;
    }
}
