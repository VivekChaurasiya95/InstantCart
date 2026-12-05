package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        CPPopupWidget.RenderableInfo renderableInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SubHeaderInfo(renderableInfoDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                renderableInfoDecode = CPPopupWidget.RenderableInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(HalfCardSectionInfo.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        if (subHeaderInfo.getTitle() != null) {
            CPPopupWidget.RenderableInfo.ADAPTER.encodeWithTag(protoWriter, 1, subHeaderInfo.getTitle());
        }
        HalfCardSectionInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, subHeaderInfo.getBullet_info());
        protoWriter.writeBytes(subHeaderInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        int iE = subHeaderInfo.unknownFields().e();
        if (subHeaderInfo.getTitle() != null) {
            iE += CPPopupWidget.RenderableInfo.ADAPTER.encodedSizeWithTag(1, subHeaderInfo.getTitle());
        }
        return HalfCardSectionInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, subHeaderInfo.getBullet_info()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        CPPopupWidget.RenderableInfo title = subHeaderInfo.getTitle();
        return new SubHeaderInfo(title != null ? CPPopupWidget.RenderableInfo.ADAPTER.redact(title) : null, Internal.m256redactElements(subHeaderInfo.getBullet_info(), HalfCardSectionInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        reverseProtoWriter.writeBytes(subHeaderInfo.unknownFields());
        HalfCardSectionInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, subHeaderInfo.getBullet_info());
        if (subHeaderInfo.getTitle() != null) {
            CPPopupWidget.RenderableInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, subHeaderInfo.getTitle());
        }
    }
}
