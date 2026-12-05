package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Dimension dimensionDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantInfo.Background(strDecode, strDecode2, dimensionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantInfo.Background background = (RestaurantInfo.Background) obj;
        if (!Intrinsics.e(background.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, background.getImage());
        }
        if (!Intrinsics.e(background.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, background.getColor());
        }
        if (background.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 3, background.getHeight());
        }
        protoWriter.writeBytes(background.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantInfo.Background background = (RestaurantInfo.Background) obj;
        int iE = background.unknownFields().e();
        if (!Intrinsics.e(background.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, background.getImage());
        }
        if (!Intrinsics.e(background.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, background.getColor());
        }
        return background.getHeight() != null ? Dimension.ADAPTER.encodedSizeWithTag(3, background.getHeight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantInfo.Background background = (RestaurantInfo.Background) obj;
        Dimension height = background.getHeight();
        return RestaurantInfo.Background.a(background, height != null ? Dimension.ADAPTER.redact(height) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantInfo.Background background = (RestaurantInfo.Background) obj;
        reverseProtoWriter.writeBytes(background.unknownFields());
        if (background.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 3, background.getHeight());
        }
        if (!Intrinsics.e(background.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, background.getColor());
        }
        if (Intrinsics.e(background.getImage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, background.getImage());
    }
}
