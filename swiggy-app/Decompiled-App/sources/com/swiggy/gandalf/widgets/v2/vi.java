package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions checkboxOptions = (PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions) obj;
        if (!Intrinsics.e(checkboxOptions.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, checkboxOptions.getText());
        }
        if (!Intrinsics.e(checkboxOptions.getField_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, checkboxOptions.getField_());
        }
        protoWriter.writeBytes(checkboxOptions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions checkboxOptions = (PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions) obj;
        int iE = checkboxOptions.unknownFields().e();
        if (!Intrinsics.e(checkboxOptions.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, checkboxOptions.getText());
        }
        return !Intrinsics.e(checkboxOptions.getField_(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, checkboxOptions.getField_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions.a((PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions checkboxOptions = (PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions) obj;
        reverseProtoWriter.writeBytes(checkboxOptions.unknownFields());
        if (!Intrinsics.e(checkboxOptions.getField_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, checkboxOptions.getField_());
        }
        if (Intrinsics.e(checkboxOptions.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, checkboxOptions.getText());
    }
}
