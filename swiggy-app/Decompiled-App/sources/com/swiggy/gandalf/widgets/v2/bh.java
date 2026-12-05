package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        IconType iconTypeDecode = IconType.ICON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Orderability(zBooleanValue, zBooleanValue2, strDecode, iconTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    iconTypeDecode = IconType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Orderability orderability = (Orderability) obj;
        if (orderability.getServiceability()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(orderability.getServiceability()));
        }
        if (orderability.getAvailability()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(orderability.getAvailability()));
        }
        if (!Intrinsics.e(orderability.getDelivery_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderability.getDelivery_time());
        }
        if (!Intrinsics.e(orderability.getIcon_type(), IconType.ICON_TYPE_INVALID.INSTANCE)) {
            IconType.ADAPTER.encodeWithTag(protoWriter, 4, orderability.getIcon_type());
        }
        protoWriter.writeBytes(orderability.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Orderability orderability = (Orderability) obj;
        int iE = orderability.unknownFields().e();
        if (orderability.getServiceability()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(orderability.getServiceability()));
        }
        if (orderability.getAvailability()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(orderability.getAvailability()));
        }
        if (!Intrinsics.e(orderability.getDelivery_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderability.getDelivery_time());
        }
        return !Intrinsics.e(orderability.getIcon_type(), IconType.ICON_TYPE_INVALID.INSTANCE) ? IconType.ADAPTER.encodedSizeWithTag(4, orderability.getIcon_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Orderability.a((Orderability) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Orderability orderability = (Orderability) obj;
        reverseProtoWriter.writeBytes(orderability.unknownFields());
        if (!Intrinsics.e(orderability.getIcon_type(), IconType.ICON_TYPE_INVALID.INSTANCE)) {
            IconType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, orderability.getIcon_type());
        }
        if (!Intrinsics.e(orderability.getDelivery_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderability.getDelivery_time());
        }
        if (orderability.getAvailability()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(orderability.getAvailability()));
        }
        if (orderability.getServiceability()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(orderability.getServiceability()));
        }
    }
}
