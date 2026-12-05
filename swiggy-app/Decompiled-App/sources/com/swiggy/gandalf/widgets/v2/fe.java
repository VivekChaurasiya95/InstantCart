package com.swiggy.gandalf.widgets.v2;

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
public final class fe extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        StoreInfo storeInfoDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MartMenuItem(strDecode, zBooleanValue, zBooleanValue2, strDecode2, strDecode3, arrayList, storeInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 3:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(ItemVariation.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    storeInfoDecode = StoreInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MartMenuItem martMenuItem = (MartMenuItem) obj;
        if (!Intrinsics.e(martMenuItem.getDisplay_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, martMenuItem.getDisplay_name());
        }
        if (martMenuItem.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(martMenuItem.getIn_stock()));
        }
        if (martMenuItem.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(martMenuItem.getIs_avail()));
        }
        if (!Intrinsics.e(martMenuItem.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, martMenuItem.getProduct_id());
        }
        if (!Intrinsics.e(martMenuItem.getCategory_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, martMenuItem.getCategory_id());
        }
        ItemVariation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, martMenuItem.getVariations());
        if (martMenuItem.getStore_info() != null) {
            StoreInfo.ADAPTER.encodeWithTag(protoWriter, 7, martMenuItem.getStore_info());
        }
        protoWriter.writeBytes(martMenuItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MartMenuItem martMenuItem = (MartMenuItem) obj;
        int iE = martMenuItem.unknownFields().e();
        if (!Intrinsics.e(martMenuItem.getDisplay_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, martMenuItem.getDisplay_name());
        }
        if (martMenuItem.getIn_stock()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(martMenuItem.getIn_stock()));
        }
        if (martMenuItem.getIs_avail()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(martMenuItem.getIs_avail()));
        }
        if (!Intrinsics.e(martMenuItem.getProduct_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, martMenuItem.getProduct_id());
        }
        if (!Intrinsics.e(martMenuItem.getCategory_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, martMenuItem.getCategory_id());
        }
        int iEncodedSizeWithTag = ItemVariation.ADAPTER.asRepeated().encodedSizeWithTag(6, martMenuItem.getVariations()) + iE;
        return martMenuItem.getStore_info() != null ? StoreInfo.ADAPTER.encodedSizeWithTag(7, martMenuItem.getStore_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MartMenuItem martMenuItem = (MartMenuItem) obj;
        List listM256redactElements = Internal.m256redactElements(martMenuItem.getVariations(), ItemVariation.ADAPTER);
        StoreInfo store_info = martMenuItem.getStore_info();
        return MartMenuItem.a(martMenuItem, listM256redactElements, store_info != null ? StoreInfo.ADAPTER.redact(store_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MartMenuItem martMenuItem = (MartMenuItem) obj;
        reverseProtoWriter.writeBytes(martMenuItem.unknownFields());
        if (martMenuItem.getStore_info() != null) {
            StoreInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, martMenuItem.getStore_info());
        }
        ItemVariation.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, martMenuItem.getVariations());
        if (!Intrinsics.e(martMenuItem.getCategory_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, martMenuItem.getCategory_id());
        }
        if (!Intrinsics.e(martMenuItem.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, martMenuItem.getProduct_id());
        }
        if (martMenuItem.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(martMenuItem.getIs_avail()));
        }
        if (martMenuItem.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(martMenuItem.getIn_stock()));
        }
        if (Intrinsics.e(martMenuItem.getDisplay_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, martMenuItem.getDisplay_name());
    }
}
