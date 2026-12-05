package com.swiggy.tns.duplix.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CloningSignals(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, strDecode, zBooleanValue5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 2:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 3:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CloningSignals cloningSignals = (CloningSignals) obj;
        if (cloningSignals.getApp_files_dir_path_invalid()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(cloningSignals.getApp_files_dir_path_invalid()));
        }
        if (cloningSignals.getWork_profile_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(cloningSignals.getWork_profile_enabled()));
        }
        if (cloningSignals.getDevice_model_vmos()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(cloningSignals.getDevice_model_vmos()));
        }
        if (cloningSignals.getDeveloper_mode_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(cloningSignals.getDeveloper_mode_enabled()));
        }
        if (!Intrinsics.e(cloningSignals.getPackage_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, cloningSignals.getPackage_name());
        }
        if (cloningSignals.getEmulator_status()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(cloningSignals.getEmulator_status()));
        }
        protoWriter.writeBytes(cloningSignals.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CloningSignals cloningSignals = (CloningSignals) obj;
        int iE = cloningSignals.unknownFields().e();
        if (cloningSignals.getApp_files_dir_path_invalid()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(cloningSignals.getApp_files_dir_path_invalid()));
        }
        if (cloningSignals.getWork_profile_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(cloningSignals.getWork_profile_enabled()));
        }
        if (cloningSignals.getDevice_model_vmos()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(cloningSignals.getDevice_model_vmos()));
        }
        if (cloningSignals.getDeveloper_mode_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(cloningSignals.getDeveloper_mode_enabled()));
        }
        if (!Intrinsics.e(cloningSignals.getPackage_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, cloningSignals.getPackage_name());
        }
        return cloningSignals.getEmulator_status() ? ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(cloningSignals.getEmulator_status())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CloningSignals.a((CloningSignals) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CloningSignals cloningSignals = (CloningSignals) obj;
        reverseProtoWriter.writeBytes(cloningSignals.unknownFields());
        if (cloningSignals.getEmulator_status()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(cloningSignals.getEmulator_status()));
        }
        if (!Intrinsics.e(cloningSignals.getPackage_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, cloningSignals.getPackage_name());
        }
        if (cloningSignals.getDeveloper_mode_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(cloningSignals.getDeveloper_mode_enabled()));
        }
        if (cloningSignals.getDevice_model_vmos()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(cloningSignals.getDevice_model_vmos()));
        }
        if (cloningSignals.getWork_profile_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(cloningSignals.getWork_profile_enabled()));
        }
        if (cloningSignals.getApp_files_dir_path_invalid()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(cloningSignals.getApp_files_dir_path_invalid()));
        }
    }
}
