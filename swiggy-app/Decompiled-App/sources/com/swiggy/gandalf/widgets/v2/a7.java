package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FacetWidget.FtueBehaviour(zBooleanValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FacetWidget.FtueBehaviour ftueBehaviour = (FacetWidget.FtueBehaviour) obj;
        if (ftueBehaviour.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(ftueBehaviour.getEnabled()));
        }
        if (ftueBehaviour.getShould_auto_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(ftueBehaviour.getShould_auto_scroll()));
        }
        protoWriter.writeBytes(ftueBehaviour.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FacetWidget.FtueBehaviour ftueBehaviour = (FacetWidget.FtueBehaviour) obj;
        int iE = ftueBehaviour.unknownFields().e();
        if (ftueBehaviour.getEnabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(ftueBehaviour.getEnabled()));
        }
        return ftueBehaviour.getShould_auto_scroll() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(ftueBehaviour.getShould_auto_scroll())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FacetWidget.FtueBehaviour.a((FacetWidget.FtueBehaviour) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FacetWidget.FtueBehaviour ftueBehaviour = (FacetWidget.FtueBehaviour) obj;
        reverseProtoWriter.writeBytes(ftueBehaviour.unknownFields());
        if (ftueBehaviour.getShould_auto_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(ftueBehaviour.getShould_auto_scroll()));
        }
        if (ftueBehaviour.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(ftueBehaviour.getEnabled()));
        }
    }
}
