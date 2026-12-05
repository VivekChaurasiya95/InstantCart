package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ViewType viewTypeDecode = ViewType.VIEW_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MapViewInfo(viewTypeDecode, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    viewTypeDecode = ViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Button.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MapViewInfo mapViewInfo = (MapViewInfo) obj;
        if (!Intrinsics.e(mapViewInfo.getDefault_view_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ViewType.ADAPTER.encodeWithTag(protoWriter, 1, mapViewInfo.getDefault_view_type());
        }
        if (!Intrinsics.e(mapViewInfo.getStatus_view_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, mapViewInfo.getStatus_view_image_id());
        }
        Button.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, mapViewInfo.getButtons());
        protoWriter.writeBytes(mapViewInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MapViewInfo mapViewInfo = (MapViewInfo) obj;
        int iE = mapViewInfo.unknownFields().e();
        if (!Intrinsics.e(mapViewInfo.getDefault_view_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += ViewType.ADAPTER.encodedSizeWithTag(1, mapViewInfo.getDefault_view_type());
        }
        if (!Intrinsics.e(mapViewInfo.getStatus_view_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, mapViewInfo.getStatus_view_image_id());
        }
        return Button.ADAPTER.asRepeated().encodedSizeWithTag(3, mapViewInfo.getButtons()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MapViewInfo mapViewInfo = (MapViewInfo) obj;
        return MapViewInfo.a(mapViewInfo, Internal.m256redactElements(mapViewInfo.getButtons(), Button.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MapViewInfo mapViewInfo = (MapViewInfo) obj;
        reverseProtoWriter.writeBytes(mapViewInfo.unknownFields());
        Button.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, mapViewInfo.getButtons());
        if (!Intrinsics.e(mapViewInfo.getStatus_view_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, mapViewInfo.getStatus_view_image_id());
        }
        if (Intrinsics.e(mapViewInfo.getDefault_view_type(), ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return;
        }
        ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mapViewInfo.getDefault_view_type());
    }
}
