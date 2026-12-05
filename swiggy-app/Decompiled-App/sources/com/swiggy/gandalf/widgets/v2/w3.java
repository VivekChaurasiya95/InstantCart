package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ImageTooltipInfo imageTooltipInfoDecode = null;
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Container.Background(strDecode, strDecode2, iIntValue, imageTooltipInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                imageTooltipInfoDecode = ImageTooltipInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Container.Background background = (Container.Background) obj;
        if (!Intrinsics.e(background.getLotte_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, background.getLotte_url());
        }
        if (!Intrinsics.e(background.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, background.getImage());
        }
        if (background.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(background.getFrequency_capping()));
        }
        if (background.getImage_tooltip() != null) {
            ImageTooltipInfo.ADAPTER.encodeWithTag(protoWriter, 4, background.getImage_tooltip());
        }
        protoWriter.writeBytes(background.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Container.Background background = (Container.Background) obj;
        int iE = background.unknownFields().e();
        if (!Intrinsics.e(background.getLotte_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, background.getLotte_url());
        }
        if (!Intrinsics.e(background.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, background.getImage());
        }
        if (background.getFrequency_capping() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(background.getFrequency_capping()));
        }
        return background.getImage_tooltip() != null ? ImageTooltipInfo.ADAPTER.encodedSizeWithTag(4, background.getImage_tooltip()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Container.Background background = (Container.Background) obj;
        ImageTooltipInfo image_tooltip = background.getImage_tooltip();
        return Container.Background.a(background, image_tooltip != null ? ImageTooltipInfo.ADAPTER.redact(image_tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Container.Background background = (Container.Background) obj;
        reverseProtoWriter.writeBytes(background.unknownFields());
        if (background.getImage_tooltip() != null) {
            ImageTooltipInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, background.getImage_tooltip());
        }
        if (background.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(background.getFrequency_capping()));
        }
        if (!Intrinsics.e(background.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, background.getImage());
        }
        if (Intrinsics.e(background.getLotte_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, background.getLotte_url());
    }
}
