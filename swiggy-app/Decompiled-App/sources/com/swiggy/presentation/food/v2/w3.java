package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExcludeVariantGroup(strDecode, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ExcludeVariantGroup excludeVariantGroup = (ExcludeVariantGroup) obj;
        if (!Intrinsics.e(excludeVariantGroup.getGroup_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, excludeVariantGroup.getGroup_id());
        }
        if (!Intrinsics.e(excludeVariantGroup.getVariation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, excludeVariantGroup.getVariation_id());
        }
        if (excludeVariantGroup.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(excludeVariantGroup.getIs_selected()));
        }
        protoWriter.writeBytes(excludeVariantGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExcludeVariantGroup excludeVariantGroup = (ExcludeVariantGroup) obj;
        int iE = excludeVariantGroup.unknownFields().e();
        if (!Intrinsics.e(excludeVariantGroup.getGroup_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, excludeVariantGroup.getGroup_id());
        }
        if (!Intrinsics.e(excludeVariantGroup.getVariation_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, excludeVariantGroup.getVariation_id());
        }
        return excludeVariantGroup.getIs_selected() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(excludeVariantGroup.getIs_selected())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ExcludeVariantGroup.a((ExcludeVariantGroup) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExcludeVariantGroup excludeVariantGroup = (ExcludeVariantGroup) obj;
        reverseProtoWriter.writeBytes(excludeVariantGroup.unknownFields());
        if (excludeVariantGroup.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(excludeVariantGroup.getIs_selected()));
        }
        if (!Intrinsics.e(excludeVariantGroup.getVariation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, excludeVariantGroup.getVariation_id());
        }
        if (Intrinsics.e(excludeVariantGroup.getGroup_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, excludeVariantGroup.getGroup_id());
    }
}
