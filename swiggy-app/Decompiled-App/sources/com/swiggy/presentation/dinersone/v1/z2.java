package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantInfo.Distance(textInfoDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantInfo.Distance distance = (RestaurantInfo.Distance) obj;
        if (distance.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, distance.getText());
        }
        if (!Intrinsics.e(distance.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, distance.getIcon());
        }
        protoWriter.writeBytes(distance.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantInfo.Distance distance = (RestaurantInfo.Distance) obj;
        int iE = distance.unknownFields().e();
        if (distance.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, distance.getText());
        }
        return !Intrinsics.e(distance.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, distance.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantInfo.Distance distance = (RestaurantInfo.Distance) obj;
        TextInfo text = distance.getText();
        return RestaurantInfo.Distance.a(distance, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantInfo.Distance distance = (RestaurantInfo.Distance) obj;
        reverseProtoWriter.writeBytes(distance.unknownFields());
        if (!Intrinsics.e(distance.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, distance.getIcon());
        }
        if (distance.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, distance.getText());
        }
    }
}
