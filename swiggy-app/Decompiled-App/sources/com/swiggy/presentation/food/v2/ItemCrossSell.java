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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCrossSell;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/MenuItem;", "item", "", "cross_sell_title", "cross_sell_message", "cross_sell_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCross_sell_title", "()Ljava/lang/String;", "getCross_sell_message", "getCross_sell_type", "Ljava/util/List;", "getItem", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCrossSell extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCrossSell> ADAPTER = new a6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCrossSell.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemCrossSell", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_cross_sell.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "crossSellMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String cross_sell_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "crossSellTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String cross_sell_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "crossSellType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String cross_sell_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<MenuItem> item;

    public ItemCrossSell(List list, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemCrossSell a(ItemCrossSell itemCrossSell, List list, ByteString byteString) {
        String str = itemCrossSell.cross_sell_title;
        String str2 = itemCrossSell.cross_sell_message;
        String str3 = itemCrossSell.cross_sell_type;
        itemCrossSell.getClass();
        return new ItemCrossSell(list, str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCrossSell)) {
            return false;
        }
        ItemCrossSell itemCrossSell = (ItemCrossSell) obj;
        return Intrinsics.e(unknownFields(), itemCrossSell.unknownFields()) && Intrinsics.e(this.item, itemCrossSell.item) && Intrinsics.e(this.cross_sell_title, itemCrossSell.cross_sell_title) && Intrinsics.e(this.cross_sell_message, itemCrossSell.cross_sell_message) && Intrinsics.e(this.cross_sell_type, itemCrossSell.cross_sell_type);
    }

    @NotNull
    public final String getCross_sell_message() {
        return this.cross_sell_message;
    }

    @NotNull
    public final String getCross_sell_title() {
        return this.cross_sell_title;
    }

    @NotNull
    public final String getCross_sell_type() {
        return this.cross_sell_type;
    }

    @NotNull
    public final List<MenuItem> getItem() {
        return this.item;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.cross_sell_type.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.item), 37, this.cross_sell_title), 37, this.cross_sell_message);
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
        if (!this.item.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item=", arrayList, this.item);
        }
        com.google.android.gms.internal.ads.a.v("cross_sell_title=", Internal.sanitize(this.cross_sell_title), arrayList);
        com.google.android.gms.internal.ads.a.v("cross_sell_message=", Internal.sanitize(this.cross_sell_message), arrayList);
        com.google.android.gms.internal.ads.a.v("cross_sell_type=", Internal.sanitize(this.cross_sell_type), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ItemCrossSell{", "}", null, 56);
    }

    public ItemCrossSell(@NotNull List<MenuItem> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cross_sell_title = str;
        this.cross_sell_message = str2;
        this.cross_sell_type = str3;
        this.item = Internal.immutableCopyOf("item", list);
    }

    public ItemCrossSell() {
        this(null, null, null, null, null, 31, null);
    }
}
