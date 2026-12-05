package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        ErrorInfo errorInfoDecode = null;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TablePin(strDecode, strDecode7, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, errorInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    errorInfoDecode = ErrorInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TablePin tablePin = (TablePin) obj;
        if (!Intrinsics.e(tablePin.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tablePin.getStatus());
        }
        if (!Intrinsics.e(tablePin.getPin(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tablePin.getPin());
        }
        if (!Intrinsics.e(tablePin.getTable_no(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tablePin.getTable_no());
        }
        if (!Intrinsics.e(tablePin.getHost_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tablePin.getHost_name());
        }
        if (!Intrinsics.e(tablePin.getRestaurant_flow(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, tablePin.getRestaurant_flow());
        }
        if (!Intrinsics.e(tablePin.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, tablePin.getMessage());
        }
        if (!Intrinsics.e(tablePin.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, tablePin.getParent_order_id());
        }
        if (tablePin.getError_info() != null) {
            ErrorInfo.ADAPTER.encodeWithTag(protoWriter, 8, tablePin.getError_info());
        }
        protoWriter.writeBytes(tablePin.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TablePin tablePin = (TablePin) obj;
        int iE = tablePin.unknownFields().e();
        if (!Intrinsics.e(tablePin.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tablePin.getStatus());
        }
        if (!Intrinsics.e(tablePin.getPin(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tablePin.getPin());
        }
        if (!Intrinsics.e(tablePin.getTable_no(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tablePin.getTable_no());
        }
        if (!Intrinsics.e(tablePin.getHost_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tablePin.getHost_name());
        }
        if (!Intrinsics.e(tablePin.getRestaurant_flow(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, tablePin.getRestaurant_flow());
        }
        if (!Intrinsics.e(tablePin.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, tablePin.getMessage());
        }
        if (!Intrinsics.e(tablePin.getParent_order_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, tablePin.getParent_order_id());
        }
        return tablePin.getError_info() != null ? ErrorInfo.ADAPTER.encodedSizeWithTag(8, tablePin.getError_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TablePin tablePin = (TablePin) obj;
        ErrorInfo error_info = tablePin.getError_info();
        return TablePin.a(tablePin, error_info != null ? ErrorInfo.ADAPTER.redact(error_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TablePin tablePin = (TablePin) obj;
        reverseProtoWriter.writeBytes(tablePin.unknownFields());
        if (tablePin.getError_info() != null) {
            ErrorInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, tablePin.getError_info());
        }
        if (!Intrinsics.e(tablePin.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, tablePin.getParent_order_id());
        }
        if (!Intrinsics.e(tablePin.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, tablePin.getMessage());
        }
        if (!Intrinsics.e(tablePin.getRestaurant_flow(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, tablePin.getRestaurant_flow());
        }
        if (!Intrinsics.e(tablePin.getHost_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tablePin.getHost_name());
        }
        if (!Intrinsics.e(tablePin.getTable_no(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tablePin.getTable_no());
        }
        if (!Intrinsics.e(tablePin.getPin(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tablePin.getPin());
        }
        if (Intrinsics.e(tablePin.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tablePin.getStatus());
    }
}
