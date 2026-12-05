package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddonCombination(strDecode, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddonCombination addonCombination = (AddonCombination) obj;
        if (!Intrinsics.e(addonCombination.getGroup_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addonCombination.getGroup_id());
        }
        if (!Intrinsics.e(addonCombination.getAddon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addonCombination.getAddon_id());
        }
        if (addonCombination.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(addonCombination.getIs_available()));
        }
        protoWriter.writeBytes(addonCombination.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddonCombination addonCombination = (AddonCombination) obj;
        int iE = addonCombination.unknownFields().e();
        if (!Intrinsics.e(addonCombination.getGroup_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addonCombination.getGroup_id());
        }
        if (!Intrinsics.e(addonCombination.getAddon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addonCombination.getAddon_id());
        }
        return addonCombination.getIs_available() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(addonCombination.getIs_available())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddonCombination.a((AddonCombination) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddonCombination addonCombination = (AddonCombination) obj;
        reverseProtoWriter.writeBytes(addonCombination.unknownFields());
        if (addonCombination.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(addonCombination.getIs_available()));
        }
        if (!Intrinsics.e(addonCombination.getAddon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addonCombination.getAddon_id());
        }
        if (Intrinsics.e(addonCombination.getGroup_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, addonCombination.getGroup_id());
    }
}
