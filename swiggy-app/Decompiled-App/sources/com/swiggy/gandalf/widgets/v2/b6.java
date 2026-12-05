package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = null;
        TimerInfo timerInfoDecode = null;
        ProgressBar progressBarDecode = null;
        ImageInfo imageInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicValue(strDecode, timerInfoDecode, progressBarDecode, imageInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                timerInfoDecode = TimerInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                progressBarDecode = ProgressBar.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                imageInfoDecode = ImageInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicValue dynamicValue = (DynamicValue) obj;
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dynamicValue.getValue_());
        TimerInfo.ADAPTER.encodeWithTag(protoWriter, 2, dynamicValue.getTimer_info());
        ProgressBar.ADAPTER.encodeWithTag(protoWriter, 3, dynamicValue.getProgress_bar());
        ImageInfo.ADAPTER.encodeWithTag(protoWriter, 4, dynamicValue.getImage_info());
        protoWriter.writeBytes(dynamicValue.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicValue dynamicValue = (DynamicValue) obj;
        return ImageInfo.ADAPTER.encodedSizeWithTag(4, dynamicValue.getImage_info()) + ProgressBar.ADAPTER.encodedSizeWithTag(3, dynamicValue.getProgress_bar()) + TimerInfo.ADAPTER.encodedSizeWithTag(2, dynamicValue.getTimer_info()) + ProtoAdapter.STRING.encodedSizeWithTag(1, dynamicValue.getValue_()) + dynamicValue.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicValue dynamicValue = (DynamicValue) obj;
        TimerInfo timer_info = dynamicValue.getTimer_info();
        TimerInfo timerInfoRedact = timer_info != null ? TimerInfo.ADAPTER.redact(timer_info) : null;
        ProgressBar progress_bar = dynamicValue.getProgress_bar();
        ProgressBar progressBarRedact = progress_bar != null ? ProgressBar.ADAPTER.redact(progress_bar) : null;
        ImageInfo image_info = dynamicValue.getImage_info();
        return DynamicValue.a(dynamicValue, timerInfoRedact, progressBarRedact, image_info != null ? ImageInfo.ADAPTER.redact(image_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicValue dynamicValue = (DynamicValue) obj;
        reverseProtoWriter.writeBytes(dynamicValue.unknownFields());
        ImageInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dynamicValue.getImage_info());
        ProgressBar.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dynamicValue.getProgress_bar());
        TimerInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicValue.getTimer_info());
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dynamicValue.getValue_());
    }
}
