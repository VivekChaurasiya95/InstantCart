package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        DishInfo dishInfoDecode = null;
        String strDecode = "";
        boolean zBooleanValue = false;
        ItemAddButton itemAddButtonDecode = null;
        ItemTags itemTagsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuItem(dishInfoDecode, strDecode, itemAddButtonDecode, arrayList, arrayList2, zBooleanValue, itemTagsDecode, arrayList3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dishInfoDecode = DishInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    itemAddButtonDecode = ItemAddButton.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    arrayList.add(ItemBulletPoint.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    arrayList2.add(SpecialCategoryTag.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    itemTagsDecode = ItemTags.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    arrayList3.add(MenuItemInfoTags.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuItem menuItem = (MenuItem) obj;
        if (menuItem.getDish() != null) {
            DishInfo.ADAPTER.encodeWithTag(protoWriter, 1, menuItem.getDish());
        }
        if (!Intrinsics.e(menuItem.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuItem.getSubtitle());
        }
        if (menuItem.getAdd_button() != null) {
            ItemAddButton.ADAPTER.encodeWithTag(protoWriter, 3, menuItem.getAdd_button());
        }
        ItemBulletPoint.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, menuItem.getBullet_points());
        SpecialCategoryTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, menuItem.getSpecial_category_tag());
        if (menuItem.getShow_more_details()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(menuItem.getShow_more_details()));
        }
        if (menuItem.getOther_item_tag() != null) {
            ItemTags.ADAPTER.encodeWithTag(protoWriter, 7, menuItem.getOther_item_tag());
        }
        MenuItemInfoTags.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, menuItem.getItem_info_tags());
        protoWriter.writeBytes(menuItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuItem menuItem = (MenuItem) obj;
        int iE = menuItem.unknownFields().e();
        if (menuItem.getDish() != null) {
            iE += DishInfo.ADAPTER.encodedSizeWithTag(1, menuItem.getDish());
        }
        if (!Intrinsics.e(menuItem.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuItem.getSubtitle());
        }
        if (menuItem.getAdd_button() != null) {
            iE += ItemAddButton.ADAPTER.encodedSizeWithTag(3, menuItem.getAdd_button());
        }
        int iEncodedSizeWithTag = SpecialCategoryTag.ADAPTER.asRepeated().encodedSizeWithTag(5, menuItem.getSpecial_category_tag()) + ItemBulletPoint.ADAPTER.asRepeated().encodedSizeWithTag(4, menuItem.getBullet_points()) + iE;
        if (menuItem.getShow_more_details()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(menuItem.getShow_more_details()));
        }
        if (menuItem.getOther_item_tag() != null) {
            iEncodedSizeWithTag += ItemTags.ADAPTER.encodedSizeWithTag(7, menuItem.getOther_item_tag());
        }
        return MenuItemInfoTags.ADAPTER.asRepeated().encodedSizeWithTag(8, menuItem.getItem_info_tags()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuItem menuItem = (MenuItem) obj;
        DishInfo dish = menuItem.getDish();
        DishInfo dishInfoRedact = dish != null ? DishInfo.ADAPTER.redact(dish) : null;
        ItemAddButton add_button = menuItem.getAdd_button();
        ItemAddButton itemAddButtonRedact = add_button != null ? ItemAddButton.ADAPTER.redact(add_button) : null;
        List listM256redactElements = Internal.m256redactElements(menuItem.getBullet_points(), ItemBulletPoint.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(menuItem.getSpecial_category_tag(), SpecialCategoryTag.ADAPTER);
        ItemTags other_item_tag = menuItem.getOther_item_tag();
        return MenuItem.a(menuItem, dishInfoRedact, itemAddButtonRedact, listM256redactElements, listM256redactElements2, other_item_tag != null ? ItemTags.ADAPTER.redact(other_item_tag) : null, Internal.m256redactElements(menuItem.getItem_info_tags(), MenuItemInfoTags.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuItem menuItem = (MenuItem) obj;
        reverseProtoWriter.writeBytes(menuItem.unknownFields());
        MenuItemInfoTags.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 8, menuItem.getItem_info_tags());
        if (menuItem.getOther_item_tag() != null) {
            ItemTags.ADAPTER.encodeWithTag(reverseProtoWriter, 7, menuItem.getOther_item_tag());
        }
        if (menuItem.getShow_more_details()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(menuItem.getShow_more_details()));
        }
        SpecialCategoryTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, menuItem.getSpecial_category_tag());
        ItemBulletPoint.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, menuItem.getBullet_points());
        if (menuItem.getAdd_button() != null) {
            ItemAddButton.ADAPTER.encodeWithTag(reverseProtoWriter, 3, menuItem.getAdd_button());
        }
        if (!Intrinsics.e(menuItem.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuItem.getSubtitle());
        }
        if (menuItem.getDish() != null) {
            DishInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, menuItem.getDish());
        }
    }
}
