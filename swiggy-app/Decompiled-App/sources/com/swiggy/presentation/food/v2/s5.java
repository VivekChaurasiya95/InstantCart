package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemBulletPoint(strDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemBulletPoint itemBulletPoint = (ItemBulletPoint) obj;
        if (!Intrinsics.e(itemBulletPoint.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemBulletPoint.getTitle());
        }
        if (itemBulletPoint.getCollapsible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(itemBulletPoint.getCollapsible()));
        }
        protoWriter.writeBytes(itemBulletPoint.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemBulletPoint itemBulletPoint = (ItemBulletPoint) obj;
        int iE = itemBulletPoint.unknownFields().e();
        if (!Intrinsics.e(itemBulletPoint.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemBulletPoint.getTitle());
        }
        return itemBulletPoint.getCollapsible() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(itemBulletPoint.getCollapsible())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemBulletPoint.a((ItemBulletPoint) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemBulletPoint itemBulletPoint = (ItemBulletPoint) obj;
        reverseProtoWriter.writeBytes(itemBulletPoint.unknownFields());
        if (itemBulletPoint.getCollapsible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(itemBulletPoint.getCollapsible()));
        }
        if (Intrinsics.e(itemBulletPoint.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemBulletPoint.getTitle());
    }
}
