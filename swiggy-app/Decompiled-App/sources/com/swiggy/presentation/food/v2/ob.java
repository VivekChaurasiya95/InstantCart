package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ob extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout.SeparatorConfig separatorConfigDecode = null;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidget.CtaDetail(separatorConfigDecode, ctaDecode, ctaDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                separatorConfigDecode = Layout.SeparatorConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode2 = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.CtaDetail ctaDetail = (StackedWidget.CtaDetail) obj;
        if (ctaDetail.getCta_separator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(protoWriter, 1, ctaDetail.getCta_separator_config());
        }
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 2, ctaDetail.getText_cta());
        protoAdapter.encodeWithTag(protoWriter, 3, ctaDetail.getImage_cta());
        protoWriter.writeBytes(ctaDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.CtaDetail ctaDetail = (StackedWidget.CtaDetail) obj;
        int iE = ctaDetail.unknownFields().e();
        if (ctaDetail.getCta_separator_config() != null) {
            iE += Layout.SeparatorConfig.ADAPTER.encodedSizeWithTag(1, ctaDetail.getCta_separator_config());
        }
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        return protoAdapter.encodedSizeWithTag(3, ctaDetail.getImage_cta()) + protoAdapter.encodedSizeWithTag(2, ctaDetail.getText_cta()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.CtaDetail ctaDetail = (StackedWidget.CtaDetail) obj;
        Layout.SeparatorConfig cta_separator_config = ctaDetail.getCta_separator_config();
        Layout.SeparatorConfig separatorConfigRedact = cta_separator_config != null ? Layout.SeparatorConfig.ADAPTER.redact(cta_separator_config) : null;
        Cta text_cta = ctaDetail.getText_cta();
        Cta ctaRedact = text_cta != null ? Cta.ADAPTER.redact(text_cta) : null;
        Cta image_cta = ctaDetail.getImage_cta();
        return new StackedWidget.CtaDetail(separatorConfigRedact, ctaRedact, image_cta != null ? Cta.ADAPTER.redact(image_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.CtaDetail ctaDetail = (StackedWidget.CtaDetail) obj;
        reverseProtoWriter.writeBytes(ctaDetail.unknownFields());
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        protoAdapter.encodeWithTag(reverseProtoWriter, 3, ctaDetail.getImage_cta());
        protoAdapter.encodeWithTag(reverseProtoWriter, 2, ctaDetail.getText_cta());
        if (ctaDetail.getCta_separator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ctaDetail.getCta_separator_config());
        }
    }
}
