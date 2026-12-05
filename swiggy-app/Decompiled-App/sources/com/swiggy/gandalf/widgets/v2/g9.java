package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalPmmWidget.StoryWidget(strDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(DynamicInfoV2.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GlobalPmmWidget.StoryWidget storyWidget = (GlobalPmmWidget.StoryWidget) obj;
        if (!Intrinsics.e(storyWidget.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storyWidget.getLottie_url());
        }
        if (!Intrinsics.e(storyWidget.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, storyWidget.getBackground_image());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, storyWidget.getDynamic_info_v2());
        protoWriter.writeBytes(storyWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalPmmWidget.StoryWidget storyWidget = (GlobalPmmWidget.StoryWidget) obj;
        int iE = storyWidget.unknownFields().e();
        if (!Intrinsics.e(storyWidget.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storyWidget.getLottie_url());
        }
        if (!Intrinsics.e(storyWidget.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, storyWidget.getBackground_image());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(3, storyWidget.getDynamic_info_v2()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GlobalPmmWidget.StoryWidget storyWidget = (GlobalPmmWidget.StoryWidget) obj;
        return GlobalPmmWidget.StoryWidget.a(storyWidget, Internal.m256redactElements(storyWidget.getDynamic_info_v2(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalPmmWidget.StoryWidget storyWidget = (GlobalPmmWidget.StoryWidget) obj;
        reverseProtoWriter.writeBytes(storyWidget.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, storyWidget.getDynamic_info_v2());
        if (!Intrinsics.e(storyWidget.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, storyWidget.getBackground_image());
        }
        if (Intrinsics.e(storyWidget.getLottie_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storyWidget.getLottie_url());
    }
}
