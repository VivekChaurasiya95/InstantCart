package com.swiggy.assure.v1;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributeOption;", "Lcom/squareup/wire/Message;", "", "", "id", "image_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "hex_color", "Lcom/swiggy/assure/v1/Variation$Price;", "price", "subtext", "Lcom/swiggy/assure/v1/InventoryStatus;", "inventory_status", "", "spin_ids", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/assure/v1/Variation$Price;Ljava/lang/String;Lcom/swiggy/assure/v1/InventoryStatus;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getImage_id", "getText", "getHex_color", "Lcom/swiggy/assure/v1/Variation$Price;", "getPrice", "()Lcom/swiggy/assure/v1/Variation$Price;", "getSubtext", "Lcom/swiggy/assure/v1/InventoryStatus;", "getInventory_status", "()Lcom/swiggy/assure/v1/InventoryStatus;", "Ljava/util/List;", "getSpin_ids", "()Ljava/util/List;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantAttributeOption extends Message {

    @NotNull
    public static final ProtoAdapter<VariantAttributeOption> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantAttributeOption.class), "type.googleapis.com/swiggy.assure.v1.VariantAttributeOption", Syntax.PROTO_3, null, "swiggy/assure/v1/item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "hexColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String hex_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.assure.v1.InventoryStatus#ADAPTER", jsonName = "inventoryStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final InventoryStatus inventory_status;

    @WireField(adapter = "com.swiggy.assure.v1.Variation$Price#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Variation.Price price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spinIds", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<String> spin_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String subtext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    public VariantAttributeOption(String str, String str2, String str3, String str4, Variation.Price price, String str5, InventoryStatus inventoryStatus, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : price, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? InventoryStatus.INVENTORY_STATUS_INVALID.INSTANCE : inventoryStatus, (i2 & 128) != 0 ? EmptyList.f87280a : list, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantAttributeOption a(VariantAttributeOption variantAttributeOption, Variation.Price price, ByteString byteString) {
        String str = variantAttributeOption.id;
        String str2 = variantAttributeOption.image_id;
        String str3 = variantAttributeOption.text;
        String str4 = variantAttributeOption.hex_color;
        String str5 = variantAttributeOption.subtext;
        InventoryStatus inventoryStatus = variantAttributeOption.inventory_status;
        List<String> list = variantAttributeOption.spin_ids;
        variantAttributeOption.getClass();
        return new VariantAttributeOption(str, str2, str3, str4, price, str5, inventoryStatus, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantAttributeOption)) {
            return false;
        }
        VariantAttributeOption variantAttributeOption = (VariantAttributeOption) obj;
        return Intrinsics.e(unknownFields(), variantAttributeOption.unknownFields()) && Intrinsics.e(this.id, variantAttributeOption.id) && Intrinsics.e(this.image_id, variantAttributeOption.image_id) && Intrinsics.e(this.text, variantAttributeOption.text) && Intrinsics.e(this.hex_color, variantAttributeOption.hex_color) && Intrinsics.e(this.price, variantAttributeOption.price) && Intrinsics.e(this.subtext, variantAttributeOption.subtext) && Intrinsics.e(this.inventory_status, variantAttributeOption.inventory_status) && Intrinsics.e(this.spin_ids, variantAttributeOption.spin_ids);
    }

    @NotNull
    public final String getHex_color() {
        return this.hex_color;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final InventoryStatus getInventory_status() {
        return this.inventory_status;
    }

    public final Variation.Price getPrice() {
        return this.price;
    }

    @NotNull
    public final List<String> getSpin_ids() {
        return this.spin_ids;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.image_id), 37, this.text), 37, this.hex_color);
        Variation.Price price = this.price;
        int iHashCode = this.spin_ids.hashCode() + ((this.inventory_status.hashCode() + defpackage.w.b((iB + (price != null ? price.hashCode() : 0)) * 37, 37, this.subtext)) * 37);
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
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("hex_color=", Internal.sanitize(this.hex_color), arrayList);
        Variation.Price price = this.price;
        if (price != null) {
            arrayList.add("price=" + price);
        }
        com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
        arrayList.add("inventory_status=" + this.inventory_status);
        if (!this.spin_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("spin_ids=", Internal.sanitize(this.spin_ids), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "VariantAttributeOption{", "}", null, 56);
    }

    public VariantAttributeOption() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public VariantAttributeOption(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Variation.Price price, @NotNull String str5, @NotNull InventoryStatus inventoryStatus, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.image_id = str2;
        this.text = str3;
        this.hex_color = str4;
        this.price = price;
        this.subtext = str5;
        this.inventory_status = inventoryStatus;
        this.spin_ids = Internal.immutableCopyOf("spin_ids", list);
    }
}
