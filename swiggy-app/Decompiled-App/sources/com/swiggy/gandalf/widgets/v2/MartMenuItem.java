package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0007\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MartMenuItem;", "Lcom/squareup/wire/Message;", "", "", "display_name", "", "in_stock", "is_avail", "product_id", "category_id", "", "Lcom/swiggy/gandalf/widgets/v2/ItemVariation;", "variations", "Lcom/swiggy/gandalf/widgets/v2/StoreInfo;", "store_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/StoreInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getDisplay_name", "()Ljava/lang/String;", "Z", "getIn_stock", "()Z", "getProduct_id", "getCategory_id", "Lcom/swiggy/gandalf/widgets/v2/StoreInfo;", "getStore_info", "()Lcom/swiggy/gandalf/widgets/v2/StoreInfo;", "Ljava/util/List;", "getVariations", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MartMenuItem extends Message {

    @NotNull
    public static final ProtoAdapter<MartMenuItem> ADAPTER = new fe(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MartMenuItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MartMenuItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/mart_menu_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String category_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String display_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_avail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "productId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String product_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StoreInfo#ADAPTER", jsonName = "storeInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final StoreInfo store_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ItemVariation#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<ItemVariation> variations;

    public MartMenuItem(String str, boolean z, boolean z2, String str2, String str3, List list, StoreInfo storeInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : storeInfo, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static MartMenuItem a(MartMenuItem martMenuItem, List list, StoreInfo storeInfo, ByteString byteString) {
        String str = martMenuItem.display_name;
        boolean z = martMenuItem.in_stock;
        boolean z2 = martMenuItem.is_avail;
        String str2 = martMenuItem.product_id;
        String str3 = martMenuItem.category_id;
        martMenuItem.getClass();
        return new MartMenuItem(str, z, z2, str2, str3, list, storeInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MartMenuItem)) {
            return false;
        }
        MartMenuItem martMenuItem = (MartMenuItem) obj;
        return Intrinsics.e(unknownFields(), martMenuItem.unknownFields()) && Intrinsics.e(this.display_name, martMenuItem.display_name) && this.in_stock == martMenuItem.in_stock && this.is_avail == martMenuItem.is_avail && Intrinsics.e(this.product_id, martMenuItem.product_id) && Intrinsics.e(this.category_id, martMenuItem.category_id) && Intrinsics.e(this.variations, martMenuItem.variations) && Intrinsics.e(this.store_info, martMenuItem.store_info);
    }

    @NotNull
    public final String getCategory_id() {
        return this.category_id;
    }

    @NotNull
    public final String getDisplay_name() {
        return this.display_name;
    }

    public final boolean getIn_stock() {
        return this.in_stock;
    }

    @NotNull
    public final String getProduct_id() {
        return this.product_id;
    }

    public final StoreInfo getStore_info() {
        return this.store_info;
    }

    @NotNull
    public final List<ItemVariation> getVariations() {
        return this.variations;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.display_name), 37, this.in_stock), 37, this.is_avail), 37, this.product_id), 37, this.category_id), 37, this.variations);
        StoreInfo storeInfo = this.store_info;
        int iHashCode = iD + (storeInfo != null ? storeInfo.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_avail, reason: from getter */
    public final boolean getIs_avail() {
        return this.is_avail;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("display_name=", Internal.sanitize(this.display_name), arrayList);
        com.appsflyer.internal.k.y("in_stock=", arrayList, this.in_stock);
        com.appsflyer.internal.k.y("is_avail=", arrayList, this.is_avail);
        com.google.android.gms.internal.ads.a.v("product_id=", Internal.sanitize(this.product_id), arrayList);
        com.google.android.gms.internal.ads.a.v("category_id=", Internal.sanitize(this.category_id), arrayList);
        if (!this.variations.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variations=", arrayList, this.variations);
        }
        StoreInfo storeInfo = this.store_info;
        if (storeInfo != null) {
            arrayList.add("store_info=" + storeInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "MartMenuItem{", "}", null, 56);
    }

    public MartMenuItem() {
        this(null, false, false, null, null, null, null, null, 255, null);
    }

    public MartMenuItem(@NotNull String str, boolean z, boolean z2, @NotNull String str2, @NotNull String str3, @NotNull List<ItemVariation> list, StoreInfo storeInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_name = str;
        this.in_stock = z;
        this.is_avail = z2;
        this.product_id = str2;
        this.category_id = str3;
        this.store_info = storeInfo;
        this.variations = Internal.immutableCopyOf("variations", list);
    }
}
