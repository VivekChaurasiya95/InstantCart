package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class aa extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Padding paddingDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode2 = null;
        String strDecode = "";
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Header.SectionIntro(textInfoDecode, textInfoDecode2, strDecode, itemStyleDecode, paddingDecode, itemStyleDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    itemStyleDecode2 = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Header.SectionIntro sectionIntro = (Header.SectionIntro) obj;
        if (sectionIntro.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, sectionIntro.getText());
        }
        if (sectionIntro.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, sectionIntro.getSubtext());
        }
        if (!Intrinsics.e(sectionIntro.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, sectionIntro.getImage_id());
        }
        if (sectionIntro.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, sectionIntro.getImage_size());
        }
        if (sectionIntro.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 5, sectionIntro.getPadding());
        }
        if (sectionIntro.getDimension() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 6, sectionIntro.getDimension());
        }
        protoWriter.writeBytes(sectionIntro.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Header.SectionIntro sectionIntro = (Header.SectionIntro) obj;
        int iE = sectionIntro.unknownFields().e();
        if (sectionIntro.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, sectionIntro.getText());
        }
        if (sectionIntro.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, sectionIntro.getSubtext());
        }
        if (!Intrinsics.e(sectionIntro.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, sectionIntro.getImage_id());
        }
        if (sectionIntro.getImage_size() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, sectionIntro.getImage_size());
        }
        if (sectionIntro.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(5, sectionIntro.getPadding());
        }
        return sectionIntro.getDimension() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(6, sectionIntro.getDimension()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Header.SectionIntro sectionIntro = (Header.SectionIntro) obj;
        TextInfo text = sectionIntro.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = sectionIntro.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        ImageInfoLayoutCard.ItemStyle image_size = sectionIntro.getImage_size();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = image_size != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_size) : null;
        Padding padding = sectionIntro.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        ImageInfoLayoutCard.ItemStyle dimension = sectionIntro.getDimension();
        return Header.SectionIntro.a(sectionIntro, textInfoRedact, textInfoRedact2, itemStyleRedact, paddingRedact, dimension != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(dimension) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Header.SectionIntro sectionIntro = (Header.SectionIntro) obj;
        reverseProtoWriter.writeBytes(sectionIntro.unknownFields());
        if (sectionIntro.getDimension() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, sectionIntro.getDimension());
        }
        if (sectionIntro.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 5, sectionIntro.getPadding());
        }
        if (sectionIntro.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, sectionIntro.getImage_size());
        }
        if (!Intrinsics.e(sectionIntro.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, sectionIntro.getImage_id());
        }
        if (sectionIntro.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, sectionIntro.getSubtext());
        }
        if (sectionIntro.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, sectionIntro.getText());
        }
    }
}
