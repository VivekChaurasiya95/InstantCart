package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        Serviceability serviceabilityDecode = null;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Station(strDecode, strDecode3, strDecode4, zBooleanValue, strDecode2, serviceabilityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    serviceabilityDecode = Serviceability.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Station station = (Station) obj;
        if (!Intrinsics.e(station.getStation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, station.getStation_id());
        }
        if (!Intrinsics.e(station.getStation_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, station.getStation_name());
        }
        if (!Intrinsics.e(station.getArrival_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, station.getArrival_timestamp());
        }
        if (station.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(station.getIs_selected()));
        }
        if (!Intrinsics.e(station.getFavourite_badge(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, station.getFavourite_badge());
        }
        if (station.getServiceability() != null) {
            Serviceability.ADAPTER.encodeWithTag(protoWriter, 6, station.getServiceability());
        }
        protoWriter.writeBytes(station.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Station station = (Station) obj;
        int iE = station.unknownFields().e();
        if (!Intrinsics.e(station.getStation_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, station.getStation_id());
        }
        if (!Intrinsics.e(station.getStation_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, station.getStation_name());
        }
        if (!Intrinsics.e(station.getArrival_timestamp(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, station.getArrival_timestamp());
        }
        if (station.getIs_selected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(station.getIs_selected()));
        }
        if (!Intrinsics.e(station.getFavourite_badge(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, station.getFavourite_badge());
        }
        return station.getServiceability() != null ? Serviceability.ADAPTER.encodedSizeWithTag(6, station.getServiceability()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Station station = (Station) obj;
        Serviceability serviceability = station.getServiceability();
        return Station.a(station, serviceability != null ? Serviceability.ADAPTER.redact(serviceability) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Station station = (Station) obj;
        reverseProtoWriter.writeBytes(station.unknownFields());
        if (station.getServiceability() != null) {
            Serviceability.ADAPTER.encodeWithTag(reverseProtoWriter, 6, station.getServiceability());
        }
        if (!Intrinsics.e(station.getFavourite_badge(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, station.getFavourite_badge());
        }
        if (station.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(station.getIs_selected()));
        }
        if (!Intrinsics.e(station.getArrival_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, station.getArrival_timestamp());
        }
        if (!Intrinsics.e(station.getStation_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, station.getStation_name());
        }
        if (Intrinsics.e(station.getStation_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, station.getStation_id());
    }
}
