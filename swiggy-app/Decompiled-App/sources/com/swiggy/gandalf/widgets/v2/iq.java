package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class iq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpgradeComms(strDecode, arrayList, zBooleanValue, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpgradeComms upgradeComms = (UpgradeComms) obj;
        if (!Intrinsics.e(upgradeComms.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, upgradeComms.getTitle());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, upgradeComms.getLine_items());
        if (upgradeComms.getIs_upgrade_icon_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(upgradeComms.getIs_upgrade_icon_required()));
        }
        if (upgradeComms.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, upgradeComms.getCta());
        }
        protoWriter.writeBytes(upgradeComms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpgradeComms upgradeComms = (UpgradeComms) obj;
        int iE = upgradeComms.unknownFields().e();
        if (!Intrinsics.e(upgradeComms.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, upgradeComms.getTitle());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, upgradeComms.getLine_items()) + iE;
        if (upgradeComms.getIs_upgrade_icon_required()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(upgradeComms.getIs_upgrade_icon_required()));
        }
        return upgradeComms.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, upgradeComms.getCta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UpgradeComms upgradeComms = (UpgradeComms) obj;
        Cta cta = upgradeComms.getCta();
        return UpgradeComms.a(upgradeComms, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpgradeComms upgradeComms = (UpgradeComms) obj;
        reverseProtoWriter.writeBytes(upgradeComms.unknownFields());
        if (upgradeComms.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, upgradeComms.getCta());
        }
        if (upgradeComms.getIs_upgrade_icon_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(upgradeComms.getIs_upgrade_icon_required()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, upgradeComms.getLine_items());
        if (Intrinsics.e(upgradeComms.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, upgradeComms.getTitle());
    }
}
