package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BillInputType billInputTypeDecode = BillInputType.BILL_INPUT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        BillInput.Validation validationDecode = null;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        BillInput.Bill billDecode = null;
        Header headerDecode = null;
        ContainerStyle containerStyleDecode = null;
        String strDecode = "";
        while (true) {
            BillInputType billInputType = billInputTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new BillInput(strDecode, validationDecode, textInfoDecode, textInfoDecode2, billDecode, headerDecode, billInputType, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        validationDecode = BillInput.Validation.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        billDecode = BillInput.Bill.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        headerDecode = Header.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        try {
                            billInputTypeDecode = BillInputType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 8:
                        containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BillInput billInput = (BillInput) obj;
        if (!Intrinsics.e(billInput.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, billInput.getPlaceholder());
        }
        if (billInput.getValidation() != null) {
            BillInput.Validation.ADAPTER.encodeWithTag(protoWriter, 2, billInput.getValidation());
        }
        if (billInput.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, billInput.getDescription());
        }
        if (billInput.getCallout() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, billInput.getCallout());
        }
        if (billInput.getBill() != null) {
            BillInput.Bill.ADAPTER.encodeWithTag(protoWriter, 5, billInput.getBill());
        }
        if (billInput.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 6, billInput.getHeader_());
        }
        if (!Intrinsics.e(billInput.getType(), BillInputType.BILL_INPUT_TYPE_INVALID.INSTANCE)) {
            BillInputType.ADAPTER.encodeWithTag(protoWriter, 7, billInput.getType());
        }
        if (billInput.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 8, billInput.getContainer_style());
        }
        protoWriter.writeBytes(billInput.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BillInput billInput = (BillInput) obj;
        int iE = billInput.unknownFields().e();
        if (!Intrinsics.e(billInput.getPlaceholder(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, billInput.getPlaceholder());
        }
        if (billInput.getValidation() != null) {
            iE += BillInput.Validation.ADAPTER.encodedSizeWithTag(2, billInput.getValidation());
        }
        if (billInput.getDescription() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, billInput.getDescription());
        }
        if (billInput.getCallout() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, billInput.getCallout());
        }
        if (billInput.getBill() != null) {
            iE += BillInput.Bill.ADAPTER.encodedSizeWithTag(5, billInput.getBill());
        }
        if (billInput.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(6, billInput.getHeader_());
        }
        if (!Intrinsics.e(billInput.getType(), BillInputType.BILL_INPUT_TYPE_INVALID.INSTANCE)) {
            iE += BillInputType.ADAPTER.encodedSizeWithTag(7, billInput.getType());
        }
        return billInput.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(8, billInput.getContainer_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BillInput billInput = (BillInput) obj;
        BillInput.Validation validation = billInput.getValidation();
        BillInput.Validation validationRedact = validation != null ? BillInput.Validation.ADAPTER.redact(validation) : null;
        TextInfo description = billInput.getDescription();
        TextInfo textInfoRedact = description != null ? TextInfo.ADAPTER.redact(description) : null;
        TextInfo callout = billInput.getCallout();
        TextInfo textInfoRedact2 = callout != null ? TextInfo.ADAPTER.redact(callout) : null;
        BillInput.Bill bill = billInput.getBill();
        BillInput.Bill billRedact = bill != null ? BillInput.Bill.ADAPTER.redact(bill) : null;
        Header header_ = billInput.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        ContainerStyle container_style = billInput.getContainer_style();
        return BillInput.a(billInput, validationRedact, textInfoRedact, textInfoRedact2, billRedact, headerRedact, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BillInput billInput = (BillInput) obj;
        reverseProtoWriter.writeBytes(billInput.unknownFields());
        if (billInput.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, billInput.getContainer_style());
        }
        if (!Intrinsics.e(billInput.getType(), BillInputType.BILL_INPUT_TYPE_INVALID.INSTANCE)) {
            BillInputType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, billInput.getType());
        }
        if (billInput.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 6, billInput.getHeader_());
        }
        if (billInput.getBill() != null) {
            BillInput.Bill.ADAPTER.encodeWithTag(reverseProtoWriter, 5, billInput.getBill());
        }
        if (billInput.getCallout() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, billInput.getCallout());
        }
        if (billInput.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, billInput.getDescription());
        }
        if (billInput.getValidation() != null) {
            BillInput.Validation.ADAPTER.encodeWithTag(reverseProtoWriter, 2, billInput.getValidation());
        }
        if (Intrinsics.e(billInput.getPlaceholder(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, billInput.getPlaceholder());
    }
}
