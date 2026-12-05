package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ThemeSelector themeSelectorDecode = null;
        GiftCardMessage giftCardMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CustomizeGiftCardItemWidget(themeSelectorDecode, arrayList, giftCardMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                themeSelectorDecode = ThemeSelector.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(RecipientOption.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                giftCardMessageDecode = GiftCardMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CustomizeGiftCardItemWidget customizeGiftCardItemWidget = (CustomizeGiftCardItemWidget) obj;
        if (customizeGiftCardItemWidget.getTheme_selector() != null) {
            ThemeSelector.ADAPTER.encodeWithTag(protoWriter, 1, customizeGiftCardItemWidget.getTheme_selector());
        }
        RecipientOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, customizeGiftCardItemWidget.getRecipient_options());
        if (customizeGiftCardItemWidget.getMessage() != null) {
            GiftCardMessage.ADAPTER.encodeWithTag(protoWriter, 3, customizeGiftCardItemWidget.getMessage());
        }
        protoWriter.writeBytes(customizeGiftCardItemWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomizeGiftCardItemWidget customizeGiftCardItemWidget = (CustomizeGiftCardItemWidget) obj;
        int iE = customizeGiftCardItemWidget.unknownFields().e();
        if (customizeGiftCardItemWidget.getTheme_selector() != null) {
            iE += ThemeSelector.ADAPTER.encodedSizeWithTag(1, customizeGiftCardItemWidget.getTheme_selector());
        }
        int iEncodedSizeWithTag = RecipientOption.ADAPTER.asRepeated().encodedSizeWithTag(2, customizeGiftCardItemWidget.getRecipient_options()) + iE;
        return customizeGiftCardItemWidget.getMessage() != null ? GiftCardMessage.ADAPTER.encodedSizeWithTag(3, customizeGiftCardItemWidget.getMessage()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CustomizeGiftCardItemWidget customizeGiftCardItemWidget = (CustomizeGiftCardItemWidget) obj;
        ThemeSelector theme_selector = customizeGiftCardItemWidget.getTheme_selector();
        ThemeSelector themeSelectorRedact = theme_selector != null ? ThemeSelector.ADAPTER.redact(theme_selector) : null;
        List listM256redactElements = Internal.m256redactElements(customizeGiftCardItemWidget.getRecipient_options(), RecipientOption.ADAPTER);
        GiftCardMessage message = customizeGiftCardItemWidget.getMessage();
        return new CustomizeGiftCardItemWidget(themeSelectorRedact, listM256redactElements, message != null ? GiftCardMessage.ADAPTER.redact(message) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomizeGiftCardItemWidget customizeGiftCardItemWidget = (CustomizeGiftCardItemWidget) obj;
        reverseProtoWriter.writeBytes(customizeGiftCardItemWidget.unknownFields());
        if (customizeGiftCardItemWidget.getMessage() != null) {
            GiftCardMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 3, customizeGiftCardItemWidget.getMessage());
        }
        RecipientOption.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, customizeGiftCardItemWidget.getRecipient_options());
        if (customizeGiftCardItemWidget.getTheme_selector() != null) {
            ThemeSelector.ADAPTER.encodeWithTag(reverseProtoWriter, 1, customizeGiftCardItemWidget.getTheme_selector());
        }
    }
}
