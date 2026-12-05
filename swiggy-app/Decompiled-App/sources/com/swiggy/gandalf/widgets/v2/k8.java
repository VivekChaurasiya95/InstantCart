package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ThemeType themeTypeDecode = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FooterOverlay(textInfoDecode, textInfoDecode2, themeTypeDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FooterOverlay footerOverlay = (FooterOverlay) obj;
        if (footerOverlay.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, footerOverlay.getTitle());
        }
        if (footerOverlay.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, footerOverlay.getSubtitle());
        }
        if (!Intrinsics.e(footerOverlay.getTheme(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 3, footerOverlay.getTheme());
        }
        if (footerOverlay.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, footerOverlay.getCta());
        }
        protoWriter.writeBytes(footerOverlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FooterOverlay footerOverlay = (FooterOverlay) obj;
        int iE = footerOverlay.unknownFields().e();
        if (footerOverlay.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, footerOverlay.getTitle());
        }
        if (footerOverlay.getSubtitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, footerOverlay.getSubtitle());
        }
        if (!Intrinsics.e(footerOverlay.getTheme(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iE += ThemeType.ADAPTER.encodedSizeWithTag(3, footerOverlay.getTheme());
        }
        return footerOverlay.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, footerOverlay.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FooterOverlay footerOverlay = (FooterOverlay) obj;
        TextInfo title = footerOverlay.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = footerOverlay.getSubtitle();
        TextInfo textInfoRedact2 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        Cta cta = footerOverlay.getCta();
        return FooterOverlay.a(footerOverlay, textInfoRedact, textInfoRedact2, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FooterOverlay footerOverlay = (FooterOverlay) obj;
        reverseProtoWriter.writeBytes(footerOverlay.unknownFields());
        if (footerOverlay.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, footerOverlay.getCta());
        }
        if (!Intrinsics.e(footerOverlay.getTheme(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, footerOverlay.getTheme());
        }
        if (footerOverlay.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, footerOverlay.getSubtitle());
        }
        if (footerOverlay.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, footerOverlay.getTitle());
        }
    }
}
