package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MediaConfig mediaConfigDecode = null;
        LinearGradient linearGradientDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard.Callout.SwitchCallout(mediaConfigDecode, strDecode, strDecode2, itemStyleDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard.Callout.SwitchCallout switchCallout = (ItemCollectionCard.Callout.SwitchCallout) obj;
        if (switchCallout.getLogo() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 1, switchCallout.getLogo());
        }
        if (!Intrinsics.e(switchCallout.getOverlay_image_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, switchCallout.getOverlay_image_text());
        }
        if (!Intrinsics.e(switchCallout.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, switchCallout.getText());
        }
        if (switchCallout.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, switchCallout.getImage_size());
        }
        if (switchCallout.getBackground() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 5, switchCallout.getBackground());
        }
        protoWriter.writeBytes(switchCallout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.Callout.SwitchCallout switchCallout = (ItemCollectionCard.Callout.SwitchCallout) obj;
        int iE = switchCallout.unknownFields().e();
        if (switchCallout.getLogo() != null) {
            iE += MediaConfig.ADAPTER.encodedSizeWithTag(1, switchCallout.getLogo());
        }
        if (!Intrinsics.e(switchCallout.getOverlay_image_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, switchCallout.getOverlay_image_text());
        }
        if (!Intrinsics.e(switchCallout.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, switchCallout.getText());
        }
        if (switchCallout.getImage_size() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, switchCallout.getImage_size());
        }
        return switchCallout.getBackground() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(5, switchCallout.getBackground()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionCard.Callout.SwitchCallout switchCallout = (ItemCollectionCard.Callout.SwitchCallout) obj;
        MediaConfig logo = switchCallout.getLogo();
        MediaConfig mediaConfigRedact = logo != null ? MediaConfig.ADAPTER.redact(logo) : null;
        ImageInfoLayoutCard.ItemStyle image_size = switchCallout.getImage_size();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = image_size != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_size) : null;
        LinearGradient background = switchCallout.getBackground();
        return ItemCollectionCard.Callout.SwitchCallout.a(switchCallout, mediaConfigRedact, itemStyleRedact, background != null ? LinearGradient.ADAPTER.redact(background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard.Callout.SwitchCallout switchCallout = (ItemCollectionCard.Callout.SwitchCallout) obj;
        reverseProtoWriter.writeBytes(switchCallout.unknownFields());
        if (switchCallout.getBackground() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 5, switchCallout.getBackground());
        }
        if (switchCallout.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, switchCallout.getImage_size());
        }
        if (!Intrinsics.e(switchCallout.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, switchCallout.getText());
        }
        if (!Intrinsics.e(switchCallout.getOverlay_image_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, switchCallout.getOverlay_image_text());
        }
        if (switchCallout.getLogo() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, switchCallout.getLogo());
        }
    }
}
