package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        MultiTypeCreativeInfoWithStyle.Callout calloutDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeInfoWithStyle.RenderableInfo(strDecode, strDecode2, ctaDecode, calloutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                calloutDecode = MultiTypeCreativeInfoWithStyle.Callout.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderableInfo = (MultiTypeCreativeInfoWithStyle.RenderableInfo) obj;
        if (!Intrinsics.e(renderableInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, renderableInfo.getTitle());
        }
        if (!Intrinsics.e(renderableInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, renderableInfo.getSubtitle());
        }
        if (renderableInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, renderableInfo.getAction());
        }
        if (renderableInfo.getCallout() != null) {
            MultiTypeCreativeInfoWithStyle.Callout.ADAPTER.encodeWithTag(protoWriter, 4, renderableInfo.getCallout());
        }
        protoWriter.writeBytes(renderableInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderableInfo = (MultiTypeCreativeInfoWithStyle.RenderableInfo) obj;
        int iE = renderableInfo.unknownFields().e();
        if (!Intrinsics.e(renderableInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, renderableInfo.getTitle());
        }
        if (!Intrinsics.e(renderableInfo.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, renderableInfo.getSubtitle());
        }
        if (renderableInfo.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, renderableInfo.getAction());
        }
        return renderableInfo.getCallout() != null ? MultiTypeCreativeInfoWithStyle.Callout.ADAPTER.encodedSizeWithTag(4, renderableInfo.getCallout()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderableInfo = (MultiTypeCreativeInfoWithStyle.RenderableInfo) obj;
        Cta action = renderableInfo.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        MultiTypeCreativeInfoWithStyle.Callout callout = renderableInfo.getCallout();
        return MultiTypeCreativeInfoWithStyle.RenderableInfo.a(renderableInfo, ctaRedact, callout != null ? MultiTypeCreativeInfoWithStyle.Callout.ADAPTER.redact(callout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderableInfo = (MultiTypeCreativeInfoWithStyle.RenderableInfo) obj;
        reverseProtoWriter.writeBytes(renderableInfo.unknownFields());
        if (renderableInfo.getCallout() != null) {
            MultiTypeCreativeInfoWithStyle.Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 4, renderableInfo.getCallout());
        }
        if (renderableInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, renderableInfo.getAction());
        }
        if (!Intrinsics.e(renderableInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, renderableInfo.getSubtitle());
        }
        if (Intrinsics.e(renderableInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, renderableInfo.getTitle());
    }
}
