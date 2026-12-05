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
public final class m7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FastestOutletViewType fastestOutletViewTypeDecode = FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        SiblingOutletInfo siblingOutletInfoDecode = null;
        GeneralCommunication generalCommunicationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NearestOutletNudge(siblingOutletInfoDecode, generalCommunicationDecode, fastestOutletViewTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                siblingOutletInfoDecode = SiblingOutletInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                generalCommunicationDecode = GeneralCommunication.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    fastestOutletViewTypeDecode = FastestOutletViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NearestOutletNudge nearestOutletNudge = (NearestOutletNudge) obj;
        if (nearestOutletNudge.getNearest_outlet_info() != null) {
            SiblingOutletInfo.ADAPTER.encodeWithTag(protoWriter, 1, nearestOutletNudge.getNearest_outlet_info());
        }
        if (nearestOutletNudge.getNearest_outlet_comms() != null) {
            GeneralCommunication.ADAPTER.encodeWithTag(protoWriter, 2, nearestOutletNudge.getNearest_outlet_comms());
        }
        if (!Intrinsics.e(nearestOutletNudge.getFastest_outlet_view_type(), FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE)) {
            FastestOutletViewType.ADAPTER.encodeWithTag(protoWriter, 3, nearestOutletNudge.getFastest_outlet_view_type());
        }
        protoWriter.writeBytes(nearestOutletNudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NearestOutletNudge nearestOutletNudge = (NearestOutletNudge) obj;
        int iE = nearestOutletNudge.unknownFields().e();
        if (nearestOutletNudge.getNearest_outlet_info() != null) {
            iE += SiblingOutletInfo.ADAPTER.encodedSizeWithTag(1, nearestOutletNudge.getNearest_outlet_info());
        }
        if (nearestOutletNudge.getNearest_outlet_comms() != null) {
            iE += GeneralCommunication.ADAPTER.encodedSizeWithTag(2, nearestOutletNudge.getNearest_outlet_comms());
        }
        return !Intrinsics.e(nearestOutletNudge.getFastest_outlet_view_type(), FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE) ? FastestOutletViewType.ADAPTER.encodedSizeWithTag(3, nearestOutletNudge.getFastest_outlet_view_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NearestOutletNudge nearestOutletNudge = (NearestOutletNudge) obj;
        SiblingOutletInfo nearest_outlet_info = nearestOutletNudge.getNearest_outlet_info();
        SiblingOutletInfo siblingOutletInfoRedact = nearest_outlet_info != null ? SiblingOutletInfo.ADAPTER.redact(nearest_outlet_info) : null;
        GeneralCommunication nearest_outlet_comms = nearestOutletNudge.getNearest_outlet_comms();
        return NearestOutletNudge.a(nearestOutletNudge, siblingOutletInfoRedact, nearest_outlet_comms != null ? GeneralCommunication.ADAPTER.redact(nearest_outlet_comms) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NearestOutletNudge nearestOutletNudge = (NearestOutletNudge) obj;
        reverseProtoWriter.writeBytes(nearestOutletNudge.unknownFields());
        if (!Intrinsics.e(nearestOutletNudge.getFastest_outlet_view_type(), FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE)) {
            FastestOutletViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, nearestOutletNudge.getFastest_outlet_view_type());
        }
        if (nearestOutletNudge.getNearest_outlet_comms() != null) {
            GeneralCommunication.ADAPTER.encodeWithTag(reverseProtoWriter, 2, nearestOutletNudge.getNearest_outlet_comms());
        }
        if (nearestOutletNudge.getNearest_outlet_info() != null) {
            SiblingOutletInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, nearestOutletNudge.getNearest_outlet_info());
        }
    }
}
