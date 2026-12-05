package com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002d. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InstructionStage instructionStage;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        InstructionType instructionTypeDecode = InstructionType.INSTRUCTION_TYPE_INVALID.INSTANCE;
        InstructionStage.INSTRUCTION_STAGE_INVALID instruction_stage_invalid = InstructionStage.INSTRUCTION_STAGE_INVALID.INSTANCE;
        InstructorType.INSTRUCTOR_TYPE_INVALID instructor_type_invalid = InstructorType.INSTRUCTOR_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        InstructorType instructorTypeDecode = instructor_type_invalid;
        String strDecode8 = strDecode7;
        InstructionStage instructionStageDecode = instruction_stage_invalid;
        while (true) {
            InstructionType instructionType = instructionTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Instruction(strDecode8, strDecode, strDecode2, strDecode3, zBooleanValue, zBooleanValue2, arrayList, strDecode4, strDecode5, strDecode6, zBooleanValue3, instructionType, strDecode7, instructionStageDecode, instructorTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    instructionTypeDecode = instructionType;
                    break;
                case 6:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    instructionTypeDecode = instructionType;
                    break;
                case 7:
                    instructionStage = instructionStageDecode;
                    str = strDecode8;
                    str2 = strDecode;
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    instructionTypeDecode = instructionType;
                    instructionStageDecode = instructionStage;
                    strDecode8 = str;
                    strDecode = str2;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 11:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    instructionTypeDecode = instructionType;
                    break;
                case 12:
                    instructionStage = instructionStageDecode;
                    str = strDecode8;
                    str2 = strDecode;
                    try {
                        instructionTypeDecode = InstructionType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        instructionTypeDecode = instructionType;
                    }
                    instructionStageDecode = instructionStage;
                    strDecode8 = str;
                    strDecode = str2;
                    break;
                case 13:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    instructionTypeDecode = instructionType;
                    break;
                case 14:
                    instructionStage = instructionStageDecode;
                    str = strDecode8;
                    str2 = strDecode;
                    try {
                        instructionStageDecode = InstructionStage.ADAPTER.decode(protoReader);
                        strDecode8 = str;
                        strDecode = str2;
                        instructionTypeDecode = instructionType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        instructionTypeDecode = instructionType;
                        instructionStageDecode = instructionStage;
                        strDecode8 = str;
                        strDecode = str2;
                    }
                    break;
                case 15:
                    try {
                        instructorTypeDecode = InstructorType.ADAPTER.decode(protoReader);
                        instructionTypeDecode = instructionType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        instructionStage = instructionStageDecode;
                        str = strDecode8;
                        str2 = strDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        instructionTypeDecode = instructionType;
                        instructionStageDecode = instructionStage;
                        strDecode8 = str;
                        strDecode = str2;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    instructionStage = instructionStageDecode;
                    str = strDecode8;
                    str2 = strDecode;
                    instructionTypeDecode = instructionType;
                    instructionStageDecode = instructionStage;
                    strDecode8 = str;
                    strDecode = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Instruction instruction = (Instruction) obj;
        if (!Intrinsics.e(instruction.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, instruction.getId());
        }
        if (!Intrinsics.e(instruction.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, instruction.getTitle());
        }
        if (!Intrinsics.e(instruction.getInstruction_summary(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, instruction.getInstruction_summary());
        }
        if (!Intrinsics.e(instruction.getInstructor_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, instruction.getInstructor_text());
        }
        if (instruction.getPreferred()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(instruction.getPreferred()));
        }
        if (instruction.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(instruction.getSelected()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, instruction.getIncompatible_instruction_ids());
        if (!Intrinsics.e(instruction.getActive_icon_url_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 8, instruction.getActive_icon_url_id());
        }
        if (!Intrinsics.e(instruction.getInactive_icon_url_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 9, instruction.getInactive_icon_url_id());
        }
        if (!Intrinsics.e(instruction.getConditional_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, instruction.getConditional_text());
        }
        if (instruction.getEligible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(instruction.getEligible()));
        }
        if (!Intrinsics.e(instruction.getType(), InstructionType.INSTRUCTION_TYPE_INVALID.INSTANCE)) {
            InstructionType.ADAPTER.encodeWithTag(protoWriter, 12, instruction.getType());
        }
        if (!Intrinsics.e(instruction.getRider_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 13, instruction.getRider_text());
        }
        if (!Intrinsics.e(instruction.getStage(), InstructionStage.INSTRUCTION_STAGE_INVALID.INSTANCE)) {
            InstructionStage.ADAPTER.encodeWithTag(protoWriter, 14, instruction.getStage());
        }
        if (!Intrinsics.e(instruction.getInstructor_type(), InstructorType.INSTRUCTOR_TYPE_INVALID.INSTANCE)) {
            InstructorType.ADAPTER.encodeWithTag(protoWriter, 15, instruction.getInstructor_type());
        }
        protoWriter.writeBytes(instruction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Instruction instruction = (Instruction) obj;
        int iE = instruction.unknownFields().e();
        if (!Intrinsics.e(instruction.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, instruction.getId());
        }
        if (!Intrinsics.e(instruction.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, instruction.getTitle());
        }
        if (!Intrinsics.e(instruction.getInstruction_summary(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, instruction.getInstruction_summary());
        }
        if (!Intrinsics.e(instruction.getInstructor_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, instruction.getInstructor_text());
        }
        if (instruction.getPreferred()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(instruction.getPreferred()));
        }
        if (instruction.getSelected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(instruction.getSelected()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(7, instruction.getIncompatible_instruction_ids()) + iE;
        if (!Intrinsics.e(instruction.getActive_icon_url_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, instruction.getActive_icon_url_id());
        }
        if (!Intrinsics.e(instruction.getInactive_icon_url_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(9, instruction.getInactive_icon_url_id());
        }
        if (!Intrinsics.e(instruction.getConditional_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, instruction.getConditional_text());
        }
        if (instruction.getEligible()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(instruction.getEligible()));
        }
        if (!Intrinsics.e(instruction.getType(), InstructionType.INSTRUCTION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += InstructionType.ADAPTER.encodedSizeWithTag(12, instruction.getType());
        }
        if (!Intrinsics.e(instruction.getRider_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(13, instruction.getRider_text());
        }
        if (!Intrinsics.e(instruction.getStage(), InstructionStage.INSTRUCTION_STAGE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += InstructionStage.ADAPTER.encodedSizeWithTag(14, instruction.getStage());
        }
        return !Intrinsics.e(instruction.getInstructor_type(), InstructorType.INSTRUCTOR_TYPE_INVALID.INSTANCE) ? InstructorType.ADAPTER.encodedSizeWithTag(15, instruction.getInstructor_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Instruction.a((Instruction) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Instruction instruction = (Instruction) obj;
        reverseProtoWriter.writeBytes(instruction.unknownFields());
        if (!Intrinsics.e(instruction.getInstructor_type(), InstructorType.INSTRUCTOR_TYPE_INVALID.INSTANCE)) {
            InstructorType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, instruction.getInstructor_type());
        }
        if (!Intrinsics.e(instruction.getStage(), InstructionStage.INSTRUCTION_STAGE_INVALID.INSTANCE)) {
            InstructionStage.ADAPTER.encodeWithTag(reverseProtoWriter, 14, instruction.getStage());
        }
        if (!Intrinsics.e(instruction.getRider_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, instruction.getRider_text());
        }
        if (!Intrinsics.e(instruction.getType(), InstructionType.INSTRUCTION_TYPE_INVALID.INSTANCE)) {
            InstructionType.ADAPTER.encodeWithTag(reverseProtoWriter, 12, instruction.getType());
        }
        if (instruction.getEligible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(instruction.getEligible()));
        }
        if (!Intrinsics.e(instruction.getConditional_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, instruction.getConditional_text());
        }
        if (!Intrinsics.e(instruction.getInactive_icon_url_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, instruction.getInactive_icon_url_id());
        }
        if (!Intrinsics.e(instruction.getActive_icon_url_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, instruction.getActive_icon_url_id());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, instruction.getIncompatible_instruction_ids());
        if (instruction.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(instruction.getSelected()));
        }
        if (instruction.getPreferred()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(instruction.getPreferred()));
        }
        if (!Intrinsics.e(instruction.getInstructor_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, instruction.getInstructor_text());
        }
        if (!Intrinsics.e(instruction.getInstruction_summary(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, instruction.getInstruction_summary());
        }
        if (!Intrinsics.e(instruction.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, instruction.getTitle());
        }
        if (Intrinsics.e(instruction.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, instruction.getId());
    }
}
