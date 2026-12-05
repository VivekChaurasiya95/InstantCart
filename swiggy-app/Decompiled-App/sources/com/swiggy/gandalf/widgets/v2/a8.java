package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        BackgroundDetails backgroundDetailsDecode = null;
        BackgroundDetails backgroundDetailsDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingProgressButton.IconBackgroundConfig(backgroundDetailsDecode, backgroundDetailsDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                backgroundDetailsDecode = BackgroundDetails.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                backgroundDetailsDecode2 = BackgroundDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingProgressButton.IconBackgroundConfig iconBackgroundConfig = (FloatingProgressButton.IconBackgroundConfig) obj;
        if (iconBackgroundConfig.getIncomplete_progress() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 1, iconBackgroundConfig.getIncomplete_progress());
        }
        if (iconBackgroundConfig.getComplete_progress() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 2, iconBackgroundConfig.getComplete_progress());
        }
        protoWriter.writeBytes(iconBackgroundConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingProgressButton.IconBackgroundConfig iconBackgroundConfig = (FloatingProgressButton.IconBackgroundConfig) obj;
        int iE = iconBackgroundConfig.unknownFields().e();
        if (iconBackgroundConfig.getIncomplete_progress() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(1, iconBackgroundConfig.getIncomplete_progress());
        }
        return iconBackgroundConfig.getComplete_progress() != null ? BackgroundDetails.ADAPTER.encodedSizeWithTag(2, iconBackgroundConfig.getComplete_progress()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatingProgressButton.IconBackgroundConfig iconBackgroundConfig = (FloatingProgressButton.IconBackgroundConfig) obj;
        BackgroundDetails incomplete_progress = iconBackgroundConfig.getIncomplete_progress();
        BackgroundDetails backgroundDetailsRedact = incomplete_progress != null ? BackgroundDetails.ADAPTER.redact(incomplete_progress) : null;
        BackgroundDetails complete_progress = iconBackgroundConfig.getComplete_progress();
        return new FloatingProgressButton.IconBackgroundConfig(backgroundDetailsRedact, complete_progress != null ? BackgroundDetails.ADAPTER.redact(complete_progress) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingProgressButton.IconBackgroundConfig iconBackgroundConfig = (FloatingProgressButton.IconBackgroundConfig) obj;
        reverseProtoWriter.writeBytes(iconBackgroundConfig.unknownFields());
        if (iconBackgroundConfig.getComplete_progress() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, iconBackgroundConfig.getComplete_progress());
        }
        if (iconBackgroundConfig.getIncomplete_progress() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, iconBackgroundConfig.getIncomplete_progress());
        }
    }
}
