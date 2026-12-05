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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b*\u0010)R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b+\u0010)¨\u0006,"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/DishInfo;", "dish", "", "subtitle", "Lcom/swiggy/presentation/food/v2/ItemAddButton;", "add_button", "", "Lcom/swiggy/presentation/food/v2/ItemBulletPoint;", "bullet_points", "Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "special_category_tag", "", "show_more_details", "Lcom/swiggy/presentation/food/v2/ItemTags;", "other_item_tag", "Lcom/swiggy/presentation/food/v2/MenuItemInfoTags;", "item_info_tags", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/DishInfo;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ItemAddButton;Ljava/util/List;Ljava/util/List;ZLcom/swiggy/presentation/food/v2/ItemTags;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DishInfo;", "getDish", "()Lcom/swiggy/presentation/food/v2/DishInfo;", "Ljava/lang/String;", "getSubtitle", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/ItemAddButton;", "getAdd_button", "()Lcom/swiggy/presentation/food/v2/ItemAddButton;", "Z", "getShow_more_details", "()Z", "Lcom/swiggy/presentation/food/v2/ItemTags;", "getOther_item_tag", "()Lcom/swiggy/presentation/food/v2/ItemTags;", "Ljava/util/List;", "getBullet_points", "()Ljava/util/List;", "getSpecial_category_tag", "getItem_info_tags", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuItem extends Message {

    @NotNull
    public static final ProtoAdapter<MenuItem> ADAPTER = new c7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuItem.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuItem", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemAddButton#ADAPTER", jsonName = "addButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ItemAddButton add_button;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemBulletPoint#ADAPTER", jsonName = "bulletPoints", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<ItemBulletPoint> bullet_points;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DishInfo dish;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuItemInfoTags#ADAPTER", jsonName = "itemInfoTags", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<MenuItemInfoTags> item_info_tags;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemTags#ADAPTER", jsonName = "otherItemTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ItemTags other_item_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showMoreDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean show_more_details;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SpecialCategoryTag#ADAPTER", jsonName = "specialCategoryTag", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<SpecialCategoryTag> special_category_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    public MenuItem(DishInfo dishInfo, String str, ItemAddButton itemAddButton, List list, List list2, boolean z, ItemTags itemTags, List list3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dishInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : itemAddButton, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : itemTags, (i2 & 128) != 0 ? EmptyList.f87280a : list3, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuItem a(MenuItem menuItem, DishInfo dishInfo, ItemAddButton itemAddButton, List list, List list2, ItemTags itemTags, List list3, ByteString byteString) {
        String str = menuItem.subtitle;
        boolean z = menuItem.show_more_details;
        menuItem.getClass();
        return new MenuItem(dishInfo, str, itemAddButton, list, list2, z, itemTags, list3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuItem)) {
            return false;
        }
        MenuItem menuItem = (MenuItem) obj;
        return Intrinsics.e(unknownFields(), menuItem.unknownFields()) && Intrinsics.e(this.dish, menuItem.dish) && Intrinsics.e(this.subtitle, menuItem.subtitle) && Intrinsics.e(this.add_button, menuItem.add_button) && Intrinsics.e(this.bullet_points, menuItem.bullet_points) && Intrinsics.e(this.special_category_tag, menuItem.special_category_tag) && this.show_more_details == menuItem.show_more_details && Intrinsics.e(this.other_item_tag, menuItem.other_item_tag) && Intrinsics.e(this.item_info_tags, menuItem.item_info_tags);
    }

    public final ItemAddButton getAdd_button() {
        return this.add_button;
    }

    @NotNull
    public final List<ItemBulletPoint> getBullet_points() {
        return this.bullet_points;
    }

    public final DishInfo getDish() {
        return this.dish;
    }

    @NotNull
    public final List<MenuItemInfoTags> getItem_info_tags() {
        return this.item_info_tags;
    }

    public final ItemTags getOther_item_tag() {
        return this.other_item_tag;
    }

    public final boolean getShow_more_details() {
        return this.show_more_details;
    }

    @NotNull
    public final List<SpecialCategoryTag> getSpecial_category_tag() {
        return this.special_category_tag;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DishInfo dishInfo = this.dish;
        int iB = defpackage.w.b((iHashCode + (dishInfo != null ? dishInfo.hashCode() : 0)) * 37, 37, this.subtitle);
        ItemAddButton itemAddButton = this.add_button;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iB + (itemAddButton != null ? itemAddButton.hashCode() : 0)) * 37, 37, this.bullet_points), 37, this.special_category_tag), 37, this.show_more_details);
        ItemTags itemTags = this.other_item_tag;
        int iHashCode2 = this.item_info_tags.hashCode() + ((iC + (itemTags != null ? itemTags.hashCode() : 0)) * 37);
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
        DishInfo dishInfo = this.dish;
        if (dishInfo != null) {
            arrayList.add("dish=" + dishInfo);
        }
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        ItemAddButton itemAddButton = this.add_button;
        if (itemAddButton != null) {
            arrayList.add("add_button=" + itemAddButton);
        }
        if (!this.bullet_points.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("bullet_points=", arrayList, this.bullet_points);
        }
        if (!this.special_category_tag.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("special_category_tag=", arrayList, this.special_category_tag);
        }
        com.appsflyer.internal.k.y("show_more_details=", arrayList, this.show_more_details);
        ItemTags itemTags = this.other_item_tag;
        if (itemTags != null) {
            arrayList.add("other_item_tag=" + itemTags);
        }
        if (!this.item_info_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_info_tags=", arrayList, this.item_info_tags);
        }
        return CollectionsKt.b0(arrayList, ", ", "MenuItem{", "}", null, 56);
    }

    public MenuItem() {
        this(null, null, null, null, null, false, null, null, null, 511, null);
    }

    public MenuItem(DishInfo dishInfo, @NotNull String str, ItemAddButton itemAddButton, @NotNull List<ItemBulletPoint> list, @NotNull List<SpecialCategoryTag> list2, boolean z, ItemTags itemTags, @NotNull List<MenuItemInfoTags> list3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.dish = dishInfo;
        this.subtitle = str;
        this.add_button = itemAddButton;
        this.show_more_details = z;
        this.other_item_tag = itemTags;
        this.bullet_points = Internal.immutableCopyOf("bullet_points", list);
        this.special_category_tag = Internal.immutableCopyOf("special_category_tag", list2);
        this.item_info_tags = Internal.immutableCopyOf("item_info_tags", list3);
    }
}
