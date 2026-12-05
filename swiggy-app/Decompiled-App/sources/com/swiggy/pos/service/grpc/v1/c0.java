package com.swiggy.pos.service.grpc.v1;

import com.google.type.LatLng;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LatLng latLngDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Annotation annotationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OutletDetails(latLngDecode, annotationDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                latLngDecode = LatLng.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                annotationDecode = Annotation.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OutletDetails outletDetails = (OutletDetails) obj;
        if (outletDetails.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 1, outletDetails.getLocation());
        }
        if (outletDetails.getAnnotation_() != null) {
            Annotation.ADAPTER.encodeWithTag(protoWriter, 2, outletDetails.getAnnotation_());
        }
        if (!Intrinsics.e(outletDetails.getContact_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, outletDetails.getContact_number());
        }
        if (!Intrinsics.e(outletDetails.getOutlet_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, outletDetails.getOutlet_id());
        }
        if (!Intrinsics.e(outletDetails.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, outletDetails.getImage_url());
        }
        protoWriter.writeBytes(outletDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OutletDetails outletDetails = (OutletDetails) obj;
        int iE = outletDetails.unknownFields().e();
        if (outletDetails.getLocation() != null) {
            iE += LatLng.ADAPTER.encodedSizeWithTag(1, outletDetails.getLocation());
        }
        if (outletDetails.getAnnotation_() != null) {
            iE += Annotation.ADAPTER.encodedSizeWithTag(2, outletDetails.getAnnotation_());
        }
        if (!Intrinsics.e(outletDetails.getContact_number(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, outletDetails.getContact_number());
        }
        if (!Intrinsics.e(outletDetails.getOutlet_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, outletDetails.getOutlet_id());
        }
        return !Intrinsics.e(outletDetails.getImage_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, outletDetails.getImage_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OutletDetails outletDetails = (OutletDetails) obj;
        LatLng location = outletDetails.getLocation();
        LatLng latLngRedact = location != null ? LatLng.ADAPTER.redact(location) : null;
        Annotation annotation_ = outletDetails.getAnnotation_();
        return OutletDetails.a(outletDetails, latLngRedact, annotation_ != null ? Annotation.ADAPTER.redact(annotation_) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OutletDetails outletDetails = (OutletDetails) obj;
        reverseProtoWriter.writeBytes(outletDetails.unknownFields());
        if (!Intrinsics.e(outletDetails.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, outletDetails.getImage_url());
        }
        if (!Intrinsics.e(outletDetails.getOutlet_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, outletDetails.getOutlet_id());
        }
        if (!Intrinsics.e(outletDetails.getContact_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, outletDetails.getContact_number());
        }
        if (outletDetails.getAnnotation_() != null) {
            Annotation.ADAPTER.encodeWithTag(reverseProtoWriter, 2, outletDetails.getAnnotation_());
        }
        if (outletDetails.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 1, outletDetails.getLocation());
        }
    }
}
