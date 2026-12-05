package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.ugc.rnr.v1.ModuleType;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ModuleType moduleTypeDecode = ModuleType.MODULE_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ModuleV2(moduleTypeDecode, strDecode2, strDecode, zBooleanValue, zBooleanValue2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        moduleTypeDecode = ModuleType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    arrayList.add(MetaEntity.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ModuleV2 moduleV2 = (ModuleV2) obj;
        if (!Intrinsics.e(moduleV2.getModule_type(), ModuleType.MODULE_TYPE_INVALID.INSTANCE)) {
            ModuleType.ADAPTER.encodeWithTag(protoWriter, 1, moduleV2.getModule_type());
        }
        if (!Intrinsics.e(moduleV2.getHeading(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, moduleV2.getHeading());
        }
        if (!Intrinsics.e(moduleV2.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, moduleV2.getDescription());
        }
        if (moduleV2.getAlready_rated()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(moduleV2.getAlready_rated()));
        }
        if (moduleV2.getRe_rating_allowed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(moduleV2.getRe_rating_allowed()));
        }
        MetaEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, moduleV2.getEntities());
        protoWriter.writeBytes(moduleV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ModuleV2 moduleV2 = (ModuleV2) obj;
        int iE = moduleV2.unknownFields().e();
        if (!Intrinsics.e(moduleV2.getModule_type(), ModuleType.MODULE_TYPE_INVALID.INSTANCE)) {
            iE += ModuleType.ADAPTER.encodedSizeWithTag(1, moduleV2.getModule_type());
        }
        if (!Intrinsics.e(moduleV2.getHeading(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, moduleV2.getHeading());
        }
        if (!Intrinsics.e(moduleV2.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, moduleV2.getDescription());
        }
        if (moduleV2.getAlready_rated()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(moduleV2.getAlready_rated()));
        }
        if (moduleV2.getRe_rating_allowed()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(moduleV2.getRe_rating_allowed()));
        }
        return MetaEntity.ADAPTER.asRepeated().encodedSizeWithTag(6, moduleV2.getEntities()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ModuleV2 moduleV2 = (ModuleV2) obj;
        return ModuleV2.a(moduleV2, Internal.m256redactElements(moduleV2.getEntities(), MetaEntity.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ModuleV2 moduleV2 = (ModuleV2) obj;
        reverseProtoWriter.writeBytes(moduleV2.unknownFields());
        MetaEntity.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, moduleV2.getEntities());
        if (moduleV2.getRe_rating_allowed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(moduleV2.getRe_rating_allowed()));
        }
        if (moduleV2.getAlready_rated()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(moduleV2.getAlready_rated()));
        }
        if (!Intrinsics.e(moduleV2.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, moduleV2.getDescription());
        }
        if (!Intrinsics.e(moduleV2.getHeading(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, moduleV2.getHeading());
        }
        if (Intrinsics.e(moduleV2.getModule_type(), ModuleType.MODULE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        ModuleType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, moduleV2.getModule_type());
    }
}
