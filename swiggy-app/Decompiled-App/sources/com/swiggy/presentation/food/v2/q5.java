package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemAddButtonAction itemAddButtonActionDecode = ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemAddButton(strDecode, itemAddButtonActionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    itemAddButtonActionDecode = ItemAddButtonAction.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemAddButton itemAddButton = (ItemAddButton) obj;
        if (!Intrinsics.e(itemAddButton.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemAddButton.getTitle());
        }
        if (!Intrinsics.e(itemAddButton.getAction(), ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_INVALID.INSTANCE)) {
            ItemAddButtonAction.ADAPTER.encodeWithTag(protoWriter, 2, itemAddButton.getAction());
        }
        protoWriter.writeBytes(itemAddButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemAddButton itemAddButton = (ItemAddButton) obj;
        int iE = itemAddButton.unknownFields().e();
        if (!Intrinsics.e(itemAddButton.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemAddButton.getTitle());
        }
        return !Intrinsics.e(itemAddButton.getAction(), ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_INVALID.INSTANCE) ? ItemAddButtonAction.ADAPTER.encodedSizeWithTag(2, itemAddButton.getAction()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemAddButton.a((ItemAddButton) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemAddButton itemAddButton = (ItemAddButton) obj;
        reverseProtoWriter.writeBytes(itemAddButton.unknownFields());
        if (!Intrinsics.e(itemAddButton.getAction(), ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_INVALID.INSTANCE)) {
            ItemAddButtonAction.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemAddButton.getAction());
        }
        if (Intrinsics.e(itemAddButton.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemAddButton.getTitle());
    }
}
