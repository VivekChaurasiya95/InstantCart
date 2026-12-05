package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ti extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        PrimaryFacetWidget.SeeAllFacet.GridStyle gridStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.SeeAllFacet.HalfCardDetails(headerDecode, gridStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = Header.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                gridStyleDecode = PrimaryFacetWidget.SeeAllFacet.GridStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails halfCardDetails = (PrimaryFacetWidget.SeeAllFacet.HalfCardDetails) obj;
        if (halfCardDetails.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, halfCardDetails.getHeader_());
        }
        if (halfCardDetails.getGrid_style() != null) {
            PrimaryFacetWidget.SeeAllFacet.GridStyle.ADAPTER.encodeWithTag(protoWriter, 2, halfCardDetails.getGrid_style());
        }
        protoWriter.writeBytes(halfCardDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails halfCardDetails = (PrimaryFacetWidget.SeeAllFacet.HalfCardDetails) obj;
        int iE = halfCardDetails.unknownFields().e();
        if (halfCardDetails.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, halfCardDetails.getHeader_());
        }
        return halfCardDetails.getGrid_style() != null ? PrimaryFacetWidget.SeeAllFacet.GridStyle.ADAPTER.encodedSizeWithTag(2, halfCardDetails.getGrid_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails halfCardDetails = (PrimaryFacetWidget.SeeAllFacet.HalfCardDetails) obj;
        Header header_ = halfCardDetails.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        PrimaryFacetWidget.SeeAllFacet.GridStyle grid_style = halfCardDetails.getGrid_style();
        return new PrimaryFacetWidget.SeeAllFacet.HalfCardDetails(headerRedact, grid_style != null ? PrimaryFacetWidget.SeeAllFacet.GridStyle.ADAPTER.redact(grid_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails halfCardDetails = (PrimaryFacetWidget.SeeAllFacet.HalfCardDetails) obj;
        reverseProtoWriter.writeBytes(halfCardDetails.unknownFields());
        if (halfCardDetails.getGrid_style() != null) {
            PrimaryFacetWidget.SeeAllFacet.GridStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, halfCardDetails.getGrid_style());
        }
        if (halfCardDetails.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, halfCardDetails.getHeader_());
        }
    }
}
