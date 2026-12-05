package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Media;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TileMedia(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Media.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TileMedia tileMedia = (TileMedia) obj;
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, tileMedia.getMedia_files());
        protoWriter.writeBytes(tileMedia.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TileMedia tileMedia = (TileMedia) obj;
        return Media.ADAPTER.asRepeated().encodedSizeWithTag(1, tileMedia.getMedia_files()) + tileMedia.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new TileMedia(Internal.m256redactElements(((TileMedia) obj).getMedia_files(), Media.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TileMedia tileMedia = (TileMedia) obj;
        reverseProtoWriter.writeBytes(tileMedia.unknownFields());
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, tileMedia.getMedia_files());
    }
}
