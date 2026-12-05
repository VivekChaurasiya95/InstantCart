package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        Cta ctaDecode = null;
        AnimationConfig animationConfigDecode = null;
        String strDecode = "";
        Footer.FooterStyle footerStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Footer(anyMessageDecode, strDecode, footerStyleDecode, ctaDecode, animationConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                footerStyleDecode = Footer.FooterStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Footer footer = (Footer) obj;
        if (footer.getLabel_wrapper() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 1, footer.getLabel_wrapper());
        }
        if (!Intrinsics.e(footer.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, footer.getText());
        }
        if (footer.getFooter_styling() != null) {
            Footer.FooterStyle.ADAPTER.encodeWithTag(protoWriter, 3, footer.getFooter_styling());
        }
        if (footer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, footer.getCta());
        }
        if (footer.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 5, footer.getAnimation_config());
        }
        protoWriter.writeBytes(footer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Footer footer = (Footer) obj;
        int iE = footer.unknownFields().e();
        if (footer.getLabel_wrapper() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(1, footer.getLabel_wrapper());
        }
        if (!Intrinsics.e(footer.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, footer.getText());
        }
        if (footer.getFooter_styling() != null) {
            iE += Footer.FooterStyle.ADAPTER.encodedSizeWithTag(3, footer.getFooter_styling());
        }
        if (footer.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, footer.getCta());
        }
        return footer.getAnimation_config() != null ? AnimationConfig.ADAPTER.encodedSizeWithTag(5, footer.getAnimation_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Footer footer = (Footer) obj;
        AnyMessage label_wrapper = footer.getLabel_wrapper();
        AnyMessage anyMessageRedact = label_wrapper != null ? AnyMessage.ADAPTER.redact(label_wrapper) : null;
        Footer.FooterStyle footer_styling = footer.getFooter_styling();
        Footer.FooterStyle footerStyleRedact = footer_styling != null ? Footer.FooterStyle.ADAPTER.redact(footer_styling) : null;
        Cta cta = footer.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        AnimationConfig animation_config = footer.getAnimation_config();
        return Footer.a(footer, anyMessageRedact, footerStyleRedact, ctaRedact, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Footer footer = (Footer) obj;
        reverseProtoWriter.writeBytes(footer.unknownFields());
        if (footer.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, footer.getAnimation_config());
        }
        if (footer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, footer.getCta());
        }
        if (footer.getFooter_styling() != null) {
            Footer.FooterStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, footer.getFooter_styling());
        }
        if (!Intrinsics.e(footer.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, footer.getText());
        }
        if (footer.getLabel_wrapper() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, footer.getLabel_wrapper());
        }
    }
}
