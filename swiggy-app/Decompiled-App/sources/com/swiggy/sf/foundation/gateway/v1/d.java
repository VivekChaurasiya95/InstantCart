package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DashLaunchInfo dashLaunchInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Dash(dashLaunchInfoDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dashLaunchInfoDecode = DashLaunchInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Dash dash = (Dash) obj;
        if (dash.getInfo() != null) {
            DashLaunchInfo.ADAPTER.encodeWithTag(protoWriter, 1, dash.getInfo());
        }
        if (!Intrinsics.e(dash.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dash.getTid());
        }
        if (!Intrinsics.e(dash.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dash.getSid());
        }
        if (!Intrinsics.e(dash.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dash.getDevice_id());
        }
        protoWriter.writeBytes(dash.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Dash dash = (Dash) obj;
        int iE = dash.unknownFields().e();
        if (dash.getInfo() != null) {
            iE += DashLaunchInfo.ADAPTER.encodedSizeWithTag(1, dash.getInfo());
        }
        if (!Intrinsics.e(dash.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dash.getTid());
        }
        if (!Intrinsics.e(dash.getSid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dash.getSid());
        }
        return !Intrinsics.e(dash.getDevice_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, dash.getDevice_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Dash dash = (Dash) obj;
        DashLaunchInfo info = dash.getInfo();
        return Dash.a(dash, info != null ? DashLaunchInfo.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Dash dash = (Dash) obj;
        reverseProtoWriter.writeBytes(dash.unknownFields());
        if (!Intrinsics.e(dash.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dash.getDevice_id());
        }
        if (!Intrinsics.e(dash.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dash.getSid());
        }
        if (!Intrinsics.e(dash.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dash.getTid());
        }
        if (dash.getInfo() != null) {
            DashLaunchInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dash.getInfo());
        }
    }
}
