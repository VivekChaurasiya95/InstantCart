package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ma extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Address addressDecode = null;
        IrctcHeaderAction irctcHeaderActionDecode = null;
        IrctcOrderMetaInfo irctcOrderMetaInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IRCTCHeader(strDecode, strDecode3, addressDecode, irctcHeaderActionDecode, irctcOrderMetaInfoDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    addressDecode = Address.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    irctcHeaderActionDecode = IrctcHeaderAction.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    irctcOrderMetaInfoDecode = IrctcOrderMetaInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(Station.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        if (!Intrinsics.e(iRCTCHeader.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, iRCTCHeader.getId());
        }
        if (!Intrinsics.e(iRCTCHeader.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, iRCTCHeader.getBackground_color());
        }
        if (iRCTCHeader.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(protoWriter, 3, iRCTCHeader.getAddress());
        }
        if (iRCTCHeader.getAction() != null) {
            IrctcHeaderAction.ADAPTER.encodeWithTag(protoWriter, 4, iRCTCHeader.getAction());
        }
        if (iRCTCHeader.getIrctc_order_metainfo() != null) {
            IrctcOrderMetaInfo.ADAPTER.encodeWithTag(protoWriter, 5, iRCTCHeader.getIrctc_order_metainfo());
        }
        if (!Intrinsics.e(iRCTCHeader.getView_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, iRCTCHeader.getView_type());
        }
        Station.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, iRCTCHeader.getStation_list());
        protoWriter.writeBytes(iRCTCHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        int iE = iRCTCHeader.unknownFields().e();
        if (!Intrinsics.e(iRCTCHeader.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, iRCTCHeader.getId());
        }
        if (!Intrinsics.e(iRCTCHeader.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, iRCTCHeader.getBackground_color());
        }
        if (iRCTCHeader.getAddress() != null) {
            iE += Address.ADAPTER.encodedSizeWithTag(3, iRCTCHeader.getAddress());
        }
        if (iRCTCHeader.getAction() != null) {
            iE += IrctcHeaderAction.ADAPTER.encodedSizeWithTag(4, iRCTCHeader.getAction());
        }
        if (iRCTCHeader.getIrctc_order_metainfo() != null) {
            iE += IrctcOrderMetaInfo.ADAPTER.encodedSizeWithTag(5, iRCTCHeader.getIrctc_order_metainfo());
        }
        if (!Intrinsics.e(iRCTCHeader.getView_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, iRCTCHeader.getView_type());
        }
        return Station.ADAPTER.asRepeated().encodedSizeWithTag(7, iRCTCHeader.getStation_list()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        Address address = iRCTCHeader.getAddress();
        Address addressRedact = address != null ? Address.ADAPTER.redact(address) : null;
        IrctcHeaderAction action = iRCTCHeader.getAction();
        IrctcHeaderAction irctcHeaderActionRedact = action != null ? IrctcHeaderAction.ADAPTER.redact(action) : null;
        IrctcOrderMetaInfo irctc_order_metainfo = iRCTCHeader.getIrctc_order_metainfo();
        return IRCTCHeader.a(iRCTCHeader, addressRedact, irctcHeaderActionRedact, irctc_order_metainfo != null ? IrctcOrderMetaInfo.ADAPTER.redact(irctc_order_metainfo) : null, Internal.m256redactElements(iRCTCHeader.getStation_list(), Station.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        reverseProtoWriter.writeBytes(iRCTCHeader.unknownFields());
        Station.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, iRCTCHeader.getStation_list());
        if (!Intrinsics.e(iRCTCHeader.getView_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, iRCTCHeader.getView_type());
        }
        if (iRCTCHeader.getIrctc_order_metainfo() != null) {
            IrctcOrderMetaInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, iRCTCHeader.getIrctc_order_metainfo());
        }
        if (iRCTCHeader.getAction() != null) {
            IrctcHeaderAction.ADAPTER.encodeWithTag(reverseProtoWriter, 4, iRCTCHeader.getAction());
        }
        if (iRCTCHeader.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(reverseProtoWriter, 3, iRCTCHeader.getAddress());
        }
        if (!Intrinsics.e(iRCTCHeader.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, iRCTCHeader.getBackground_color());
        }
        if (Intrinsics.e(iRCTCHeader.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, iRCTCHeader.getId());
    }
}
