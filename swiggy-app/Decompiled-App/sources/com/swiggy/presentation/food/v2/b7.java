package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        FrequencyCapping frequencyCappingDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuHeaderLottie(strDecode, strDecode3, strDecode2, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        if (!Intrinsics.e(menuHeaderLottie.getMenu_header_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuHeaderLottie.getMenu_header_lottie());
        }
        if (!Intrinsics.e(menuHeaderLottie.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuHeaderLottie.getEntity_id());
        }
        if (!Intrinsics.e(menuHeaderLottie.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, menuHeaderLottie.getEntity_type());
        }
        if (menuHeaderLottie.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 4, menuHeaderLottie.getFrequency_capping());
        }
        protoWriter.writeBytes(menuHeaderLottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        int iE = menuHeaderLottie.unknownFields().e();
        if (!Intrinsics.e(menuHeaderLottie.getMenu_header_lottie(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuHeaderLottie.getMenu_header_lottie());
        }
        if (!Intrinsics.e(menuHeaderLottie.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuHeaderLottie.getEntity_id());
        }
        if (!Intrinsics.e(menuHeaderLottie.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, menuHeaderLottie.getEntity_type());
        }
        return menuHeaderLottie.getFrequency_capping() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(4, menuHeaderLottie.getFrequency_capping()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        FrequencyCapping frequency_capping = menuHeaderLottie.getFrequency_capping();
        return MenuHeaderLottie.a(menuHeaderLottie, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        reverseProtoWriter.writeBytes(menuHeaderLottie.unknownFields());
        if (menuHeaderLottie.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 4, menuHeaderLottie.getFrequency_capping());
        }
        if (!Intrinsics.e(menuHeaderLottie.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, menuHeaderLottie.getEntity_type());
        }
        if (!Intrinsics.e(menuHeaderLottie.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuHeaderLottie.getEntity_id());
        }
        if (Intrinsics.e(menuHeaderLottie.getMenu_header_lottie(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuHeaderLottie.getMenu_header_lottie());
    }
}
