package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuItemInfoTags(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuItemInfoTags menuItemInfoTags = (MenuItemInfoTags) obj;
        if (!Intrinsics.e(menuItemInfoTags.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuItemInfoTags.getTitle());
        }
        if (!Intrinsics.e(menuItemInfoTags.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuItemInfoTags.getSubtitle());
        }
        protoWriter.writeBytes(menuItemInfoTags.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuItemInfoTags menuItemInfoTags = (MenuItemInfoTags) obj;
        int iE = menuItemInfoTags.unknownFields().e();
        if (!Intrinsics.e(menuItemInfoTags.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuItemInfoTags.getTitle());
        }
        return !Intrinsics.e(menuItemInfoTags.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, menuItemInfoTags.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MenuItemInfoTags.a((MenuItemInfoTags) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuItemInfoTags menuItemInfoTags = (MenuItemInfoTags) obj;
        reverseProtoWriter.writeBytes(menuItemInfoTags.unknownFields());
        if (!Intrinsics.e(menuItemInfoTags.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuItemInfoTags.getSubtitle());
        }
        if (Intrinsics.e(menuItemInfoTags.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuItemInfoTags.getTitle());
    }
}
