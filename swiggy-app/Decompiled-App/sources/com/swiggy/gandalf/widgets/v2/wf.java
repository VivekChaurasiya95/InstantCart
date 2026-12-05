package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class wf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextContentWidget$ContentBlock textContentWidget$ContentBlockDecode = null;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        LiteMedia liteMediaDecode = null;
        SuperButton superButtonDecode = null;
        LiteMedia liteMediaDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NBAWidgetV2(textContentWidget$ContentBlockDecode, textInfoDecode, textInfoDecode2, ctaDecode, liteMediaDecode, superButtonDecode, liteMediaDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textContentWidget$ContentBlockDecode = TextContentWidget$ContentBlock.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    liteMediaDecode = LiteMedia.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    superButtonDecode = SuperButton.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    liteMediaDecode2 = LiteMedia.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NBAWidgetV2 nBAWidgetV2 = (NBAWidgetV2) obj;
        if (nBAWidgetV2.getHeader_() != null) {
            TextContentWidget$ContentBlock.ADAPTER.encodeWithTag(protoWriter, 1, nBAWidgetV2.getHeader_());
        }
        if (nBAWidgetV2.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, nBAWidgetV2.getTitle());
        }
        if (nBAWidgetV2.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, nBAWidgetV2.getSub_title());
        }
        if (nBAWidgetV2.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, nBAWidgetV2.getCta());
        }
        if (nBAWidgetV2.getMedia() != null) {
            LiteMedia.ADAPTER.encodeWithTag(protoWriter, 5, nBAWidgetV2.getMedia());
        }
        SuperButton.ADAPTER.encodeWithTag(protoWriter, 6, nBAWidgetV2.getPrimary_button());
        LiteMedia.ADAPTER.encodeWithTag(protoWriter, 7, nBAWidgetV2.getAction_image());
        protoWriter.writeBytes(nBAWidgetV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NBAWidgetV2 nBAWidgetV2 = (NBAWidgetV2) obj;
        int iE = nBAWidgetV2.unknownFields().e();
        if (nBAWidgetV2.getHeader_() != null) {
            iE += TextContentWidget$ContentBlock.ADAPTER.encodedSizeWithTag(1, nBAWidgetV2.getHeader_());
        }
        if (nBAWidgetV2.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, nBAWidgetV2.getTitle());
        }
        if (nBAWidgetV2.getSub_title() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, nBAWidgetV2.getSub_title());
        }
        if (nBAWidgetV2.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, nBAWidgetV2.getCta());
        }
        if (nBAWidgetV2.getMedia() != null) {
            iE += LiteMedia.ADAPTER.encodedSizeWithTag(5, nBAWidgetV2.getMedia());
        }
        return LiteMedia.ADAPTER.encodedSizeWithTag(7, nBAWidgetV2.getAction_image()) + SuperButton.ADAPTER.encodedSizeWithTag(6, nBAWidgetV2.getPrimary_button()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NBAWidgetV2 nBAWidgetV2 = (NBAWidgetV2) obj;
        TextContentWidget$ContentBlock header_ = nBAWidgetV2.getHeader_();
        TextContentWidget$ContentBlock textContentWidget$ContentBlockRedact = header_ != null ? TextContentWidget$ContentBlock.ADAPTER.redact(header_) : null;
        TextInfo title = nBAWidgetV2.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo sub_title = nBAWidgetV2.getSub_title();
        TextInfo textInfoRedact2 = sub_title != null ? TextInfo.ADAPTER.redact(sub_title) : null;
        Cta cta = nBAWidgetV2.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        LiteMedia media = nBAWidgetV2.getMedia();
        LiteMedia liteMediaRedact = media != null ? LiteMedia.ADAPTER.redact(media) : null;
        SuperButton primary_button = nBAWidgetV2.getPrimary_button();
        SuperButton superButtonRedact = primary_button != null ? SuperButton.ADAPTER.redact(primary_button) : null;
        LiteMedia action_image = nBAWidgetV2.getAction_image();
        return new NBAWidgetV2(textContentWidget$ContentBlockRedact, textInfoRedact, textInfoRedact2, ctaRedact, liteMediaRedact, superButtonRedact, action_image != null ? LiteMedia.ADAPTER.redact(action_image) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NBAWidgetV2 nBAWidgetV2 = (NBAWidgetV2) obj;
        reverseProtoWriter.writeBytes(nBAWidgetV2.unknownFields());
        ProtoAdapter<LiteMedia> protoAdapter = LiteMedia.ADAPTER;
        protoAdapter.encodeWithTag(reverseProtoWriter, 7, nBAWidgetV2.getAction_image());
        SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 6, nBAWidgetV2.getPrimary_button());
        if (nBAWidgetV2.getMedia() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, nBAWidgetV2.getMedia());
        }
        if (nBAWidgetV2.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, nBAWidgetV2.getCta());
        }
        if (nBAWidgetV2.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, nBAWidgetV2.getSub_title());
        }
        if (nBAWidgetV2.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, nBAWidgetV2.getTitle());
        }
        if (nBAWidgetV2.getHeader_() != null) {
            TextContentWidget$ContentBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 1, nBAWidgetV2.getHeader_());
        }
    }
}
