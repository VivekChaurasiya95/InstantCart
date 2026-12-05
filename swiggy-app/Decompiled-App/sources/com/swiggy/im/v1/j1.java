package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Item.CalloutInfo.LpgCallout.LpgType lpgTypeDecode = Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        MediaConfig mediaConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Item.CalloutInfo.LpgCallout(mediaConfigDecode, itemStyleDecode, strDecode, strDecode2, lpgTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    lpgTypeDecode = Item.CalloutInfo.LpgCallout.LpgType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Item.CalloutInfo.LpgCallout lpgCallout = (Item.CalloutInfo.LpgCallout) obj;
        if (lpgCallout.getLogo() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 1, lpgCallout.getLogo());
        }
        if (lpgCallout.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, lpgCallout.getImage_size());
        }
        if (!Intrinsics.e(lpgCallout.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, lpgCallout.getTitle());
        }
        if (!Intrinsics.e(lpgCallout.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, lpgCallout.getSub_title());
        }
        if (!Intrinsics.e(lpgCallout.getLpg_type(), Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_INVALID.INSTANCE)) {
            Item.CalloutInfo.LpgCallout.LpgType.ADAPTER.encodeWithTag(protoWriter, 5, lpgCallout.getLpg_type());
        }
        protoWriter.writeBytes(lpgCallout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Item.CalloutInfo.LpgCallout lpgCallout = (Item.CalloutInfo.LpgCallout) obj;
        int iE = lpgCallout.unknownFields().e();
        if (lpgCallout.getLogo() != null) {
            iE += MediaConfig.ADAPTER.encodedSizeWithTag(1, lpgCallout.getLogo());
        }
        if (lpgCallout.getImage_size() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, lpgCallout.getImage_size());
        }
        if (!Intrinsics.e(lpgCallout.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, lpgCallout.getTitle());
        }
        if (!Intrinsics.e(lpgCallout.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, lpgCallout.getSub_title());
        }
        return !Intrinsics.e(lpgCallout.getLpg_type(), Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_INVALID.INSTANCE) ? Item.CalloutInfo.LpgCallout.LpgType.ADAPTER.encodedSizeWithTag(5, lpgCallout.getLpg_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Item.CalloutInfo.LpgCallout lpgCallout = (Item.CalloutInfo.LpgCallout) obj;
        MediaConfig logo = lpgCallout.getLogo();
        MediaConfig mediaConfigRedact = logo != null ? MediaConfig.ADAPTER.redact(logo) : null;
        ImageInfoLayoutCard.ItemStyle image_size = lpgCallout.getImage_size();
        return Item.CalloutInfo.LpgCallout.a(lpgCallout, mediaConfigRedact, image_size != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_size) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Item.CalloutInfo.LpgCallout lpgCallout = (Item.CalloutInfo.LpgCallout) obj;
        reverseProtoWriter.writeBytes(lpgCallout.unknownFields());
        if (!Intrinsics.e(lpgCallout.getLpg_type(), Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_INVALID.INSTANCE)) {
            Item.CalloutInfo.LpgCallout.LpgType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, lpgCallout.getLpg_type());
        }
        if (!Intrinsics.e(lpgCallout.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, lpgCallout.getSub_title());
        }
        if (!Intrinsics.e(lpgCallout.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, lpgCallout.getTitle());
        }
        if (lpgCallout.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lpgCallout.getImage_size());
        }
        if (lpgCallout.getLogo() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, lpgCallout.getLogo());
        }
    }
}
