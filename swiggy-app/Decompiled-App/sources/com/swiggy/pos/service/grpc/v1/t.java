package com.swiggy.pos.service.grpc.v1;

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
public final class t extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Button buttonDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HalfCardInfo(strDecode, strDecode4, strDecode2, buttonDecode, arrayList, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    buttonDecode = Button.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(ActionItem.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        if (!Intrinsics.e(halfCardInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, halfCardInfo.getIcon());
        }
        if (!Intrinsics.e(halfCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, halfCardInfo.getTitle());
        }
        if (!Intrinsics.e(halfCardInfo.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, halfCardInfo.getBody());
        }
        if (halfCardInfo.getButton() != null) {
            Button.ADAPTER.encodeWithTag(protoWriter, 4, halfCardInfo.getButton());
        }
        ActionItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, halfCardInfo.getAction_items());
        if (!Intrinsics.e(halfCardInfo.getAnalytics_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, halfCardInfo.getAnalytics_context());
        }
        protoWriter.writeBytes(halfCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        int iE = halfCardInfo.unknownFields().e();
        if (!Intrinsics.e(halfCardInfo.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, halfCardInfo.getIcon());
        }
        if (!Intrinsics.e(halfCardInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, halfCardInfo.getTitle());
        }
        if (!Intrinsics.e(halfCardInfo.getBody(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, halfCardInfo.getBody());
        }
        if (halfCardInfo.getButton() != null) {
            iE += Button.ADAPTER.encodedSizeWithTag(4, halfCardInfo.getButton());
        }
        int iEncodedSizeWithTag = ActionItem.ADAPTER.asRepeated().encodedSizeWithTag(5, halfCardInfo.getAction_items()) + iE;
        return !Intrinsics.e(halfCardInfo.getAnalytics_context(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, halfCardInfo.getAnalytics_context()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        Button button = halfCardInfo.getButton();
        return HalfCardInfo.a(halfCardInfo, button != null ? Button.ADAPTER.redact(button) : null, Internal.m256redactElements(halfCardInfo.getAction_items(), ActionItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        reverseProtoWriter.writeBytes(halfCardInfo.unknownFields());
        if (!Intrinsics.e(halfCardInfo.getAnalytics_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, halfCardInfo.getAnalytics_context());
        }
        ActionItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, halfCardInfo.getAction_items());
        if (halfCardInfo.getButton() != null) {
            Button.ADAPTER.encodeWithTag(reverseProtoWriter, 4, halfCardInfo.getButton());
        }
        if (!Intrinsics.e(halfCardInfo.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, halfCardInfo.getBody());
        }
        if (!Intrinsics.e(halfCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, halfCardInfo.getTitle());
        }
        if (Intrinsics.e(halfCardInfo.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, halfCardInfo.getIcon());
    }
}
