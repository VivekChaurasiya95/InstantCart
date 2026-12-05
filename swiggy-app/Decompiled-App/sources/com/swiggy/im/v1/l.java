package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        CardType.CARD_TYPE_INVALID card_type_invalid = CardType.CARD_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        MetaInfo metaInfoDecode = null;
        StateProperties statePropertiesDecode = null;
        StateProperties statePropertiesDecode2 = null;
        Cta ctaDecode = null;
        String strDecode = "";
        CardType cardTypeDecode = card_type_invalid;
        while (true) {
            CreativeType creativeType = creativeTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new CardInfo(strDecode, metaInfoDecode, statePropertiesDecode, statePropertiesDecode2, ctaDecode, creativeType, cardTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        metaInfoDecode = MetaInfo.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        statePropertiesDecode = StateProperties.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        statePropertiesDecode2 = StateProperties.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        ctaDecode = Cta.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        try {
                            creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 7:
                        try {
                            cardTypeDecode = CardType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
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
        CardInfo cardInfo = (CardInfo) obj;
        if (!Intrinsics.e(cardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cardInfo.getId());
        }
        if (cardInfo.getMeta_info() != null) {
            MetaInfo.ADAPTER.encodeWithTag(protoWriter, 2, cardInfo.getMeta_info());
        }
        if (cardInfo.getDefault_state() != null) {
            StateProperties.ADAPTER.encodeWithTag(protoWriter, 3, cardInfo.getDefault_state());
        }
        if (cardInfo.getToggled_state() != null) {
            StateProperties.ADAPTER.encodeWithTag(protoWriter, 4, cardInfo.getToggled_state());
        }
        if (cardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, cardInfo.getAction());
        }
        if (!Intrinsics.e(cardInfo.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 6, cardInfo.getAsset_media_type());
        }
        if (!Intrinsics.e(cardInfo.getCard_type(), CardType.CARD_TYPE_INVALID.INSTANCE)) {
            CardType.ADAPTER.encodeWithTag(protoWriter, 7, cardInfo.getCard_type());
        }
        protoWriter.writeBytes(cardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CardInfo cardInfo = (CardInfo) obj;
        int iE = cardInfo.unknownFields().e();
        if (!Intrinsics.e(cardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, cardInfo.getId());
        }
        if (cardInfo.getMeta_info() != null) {
            iE += MetaInfo.ADAPTER.encodedSizeWithTag(2, cardInfo.getMeta_info());
        }
        if (cardInfo.getDefault_state() != null) {
            iE += StateProperties.ADAPTER.encodedSizeWithTag(3, cardInfo.getDefault_state());
        }
        if (cardInfo.getToggled_state() != null) {
            iE += StateProperties.ADAPTER.encodedSizeWithTag(4, cardInfo.getToggled_state());
        }
        if (cardInfo.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, cardInfo.getAction());
        }
        if (!Intrinsics.e(cardInfo.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(6, cardInfo.getAsset_media_type());
        }
        return !Intrinsics.e(cardInfo.getCard_type(), CardType.CARD_TYPE_INVALID.INSTANCE) ? CardType.ADAPTER.encodedSizeWithTag(7, cardInfo.getCard_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CardInfo cardInfo = (CardInfo) obj;
        MetaInfo meta_info = cardInfo.getMeta_info();
        MetaInfo metaInfoRedact = meta_info != null ? MetaInfo.ADAPTER.redact(meta_info) : null;
        StateProperties default_state = cardInfo.getDefault_state();
        StateProperties statePropertiesRedact = default_state != null ? StateProperties.ADAPTER.redact(default_state) : null;
        StateProperties toggled_state = cardInfo.getToggled_state();
        StateProperties statePropertiesRedact2 = toggled_state != null ? StateProperties.ADAPTER.redact(toggled_state) : null;
        Cta action = cardInfo.getAction();
        return CardInfo.a(cardInfo, metaInfoRedact, statePropertiesRedact, statePropertiesRedact2, action != null ? Cta.ADAPTER.redact(action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CardInfo cardInfo = (CardInfo) obj;
        reverseProtoWriter.writeBytes(cardInfo.unknownFields());
        if (!Intrinsics.e(cardInfo.getCard_type(), CardType.CARD_TYPE_INVALID.INSTANCE)) {
            CardType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, cardInfo.getCard_type());
        }
        if (!Intrinsics.e(cardInfo.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, cardInfo.getAsset_media_type());
        }
        if (cardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, cardInfo.getAction());
        }
        if (cardInfo.getToggled_state() != null) {
            StateProperties.ADAPTER.encodeWithTag(reverseProtoWriter, 4, cardInfo.getToggled_state());
        }
        if (cardInfo.getDefault_state() != null) {
            StateProperties.ADAPTER.encodeWithTag(reverseProtoWriter, 3, cardInfo.getDefault_state());
        }
        if (cardInfo.getMeta_info() != null) {
            MetaInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, cardInfo.getMeta_info());
        }
        if (Intrinsics.e(cardInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, cardInfo.getId());
    }
}
