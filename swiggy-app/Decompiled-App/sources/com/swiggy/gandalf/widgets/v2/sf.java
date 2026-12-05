package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MxNSwiggyOneNBAWidget(arrayList, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(SwiggyOneNBAWidget.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MxNSwiggyOneNBAWidget mxNSwiggyOneNBAWidget = (MxNSwiggyOneNBAWidget) obj;
        SwiggyOneNBAWidget.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, mxNSwiggyOneNBAWidget.getInfo());
        if (mxNSwiggyOneNBAWidget.getStyle() != null) {
            ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, mxNSwiggyOneNBAWidget.getStyle());
        }
        protoWriter.writeBytes(mxNSwiggyOneNBAWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MxNSwiggyOneNBAWidget mxNSwiggyOneNBAWidget = (MxNSwiggyOneNBAWidget) obj;
        int iEncodedSizeWithTag = SwiggyOneNBAWidget.ADAPTER.asRepeated().encodedSizeWithTag(1, mxNSwiggyOneNBAWidget.getInfo()) + mxNSwiggyOneNBAWidget.unknownFields().e();
        return mxNSwiggyOneNBAWidget.getStyle() != null ? ItemStyle.ADAPTER.encodedSizeWithTag(2, mxNSwiggyOneNBAWidget.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MxNSwiggyOneNBAWidget mxNSwiggyOneNBAWidget = (MxNSwiggyOneNBAWidget) obj;
        List listM256redactElements = Internal.m256redactElements(mxNSwiggyOneNBAWidget.getInfo(), SwiggyOneNBAWidget.ADAPTER);
        ItemStyle style = mxNSwiggyOneNBAWidget.getStyle();
        return new MxNSwiggyOneNBAWidget(listM256redactElements, style != null ? ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MxNSwiggyOneNBAWidget mxNSwiggyOneNBAWidget = (MxNSwiggyOneNBAWidget) obj;
        reverseProtoWriter.writeBytes(mxNSwiggyOneNBAWidget.unknownFields());
        if (mxNSwiggyOneNBAWidget.getStyle() != null) {
            ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mxNSwiggyOneNBAWidget.getStyle());
        }
        SwiggyOneNBAWidget.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, mxNSwiggyOneNBAWidget.getInfo());
    }
}
