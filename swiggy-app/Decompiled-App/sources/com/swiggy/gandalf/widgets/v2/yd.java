package com.swiggy.gandalf.widgets.v2;

import com.google.type.LatLng;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LatLng latLngDecode = null;
        Cta ctaDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MapMarker(strDecode, strDecode2, latLngDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                latLngDecode = LatLng.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MapMarker mapMarker = (MapMarker) obj;
        if (!Intrinsics.e(mapMarker.getMarker_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mapMarker.getMarker_image_id());
        }
        if (!Intrinsics.e(mapMarker.getMarker_annotation(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, mapMarker.getMarker_annotation());
        }
        if (mapMarker.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 3, mapMarker.getLocation());
        }
        if (mapMarker.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, mapMarker.getCta());
        }
        protoWriter.writeBytes(mapMarker.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MapMarker mapMarker = (MapMarker) obj;
        int iE = mapMarker.unknownFields().e();
        if (!Intrinsics.e(mapMarker.getMarker_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mapMarker.getMarker_image_id());
        }
        if (!Intrinsics.e(mapMarker.getMarker_annotation(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, mapMarker.getMarker_annotation());
        }
        if (mapMarker.getLocation() != null) {
            iE += LatLng.ADAPTER.encodedSizeWithTag(3, mapMarker.getLocation());
        }
        return mapMarker.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, mapMarker.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MapMarker mapMarker = (MapMarker) obj;
        LatLng location = mapMarker.getLocation();
        LatLng latLngRedact = location != null ? LatLng.ADAPTER.redact(location) : null;
        Cta cta = mapMarker.getCta();
        return MapMarker.a(mapMarker, latLngRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MapMarker mapMarker = (MapMarker) obj;
        reverseProtoWriter.writeBytes(mapMarker.unknownFields());
        if (mapMarker.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mapMarker.getCta());
        }
        if (mapMarker.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mapMarker.getLocation());
        }
        if (!Intrinsics.e(mapMarker.getMarker_annotation(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, mapMarker.getMarker_annotation());
        }
        if (Intrinsics.e(mapMarker.getMarker_image_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mapMarker.getMarker_image_id());
    }
}
