package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class al extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ScrollStyling scrollStylingDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScrollBar(strDecode, strDecode2, iIntValue, iIntValue2, zBooleanValue, scrollStylingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    scrollStylingDecode = ScrollStyling.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScrollBar scrollBar = (ScrollBar) obj;
        if (!Intrinsics.e(scrollBar.getScroll_thumb_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, scrollBar.getScroll_thumb_color());
        }
        if (!Intrinsics.e(scrollBar.getScroll_track_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, scrollBar.getScroll_track_color());
        }
        if (scrollBar.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(scrollBar.getWidth()));
        }
        if (scrollBar.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(scrollBar.getHeight()));
        }
        if (scrollBar.getIndicator_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(scrollBar.getIndicator_animation()));
        }
        if (scrollBar.getScroll_styling() != null) {
            ScrollStyling.ADAPTER.encodeWithTag(protoWriter, 6, scrollBar.getScroll_styling());
        }
        protoWriter.writeBytes(scrollBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScrollBar scrollBar = (ScrollBar) obj;
        int iE = scrollBar.unknownFields().e();
        if (!Intrinsics.e(scrollBar.getScroll_thumb_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, scrollBar.getScroll_thumb_color());
        }
        if (!Intrinsics.e(scrollBar.getScroll_track_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, scrollBar.getScroll_track_color());
        }
        if (scrollBar.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(scrollBar.getWidth()));
        }
        if (scrollBar.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(scrollBar.getHeight()));
        }
        if (scrollBar.getIndicator_animation()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(scrollBar.getIndicator_animation()));
        }
        return scrollBar.getScroll_styling() != null ? ScrollStyling.ADAPTER.encodedSizeWithTag(6, scrollBar.getScroll_styling()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ScrollBar scrollBar = (ScrollBar) obj;
        ScrollStyling scroll_styling = scrollBar.getScroll_styling();
        return ScrollBar.a(scrollBar, scroll_styling != null ? ScrollStyling.ADAPTER.redact(scroll_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScrollBar scrollBar = (ScrollBar) obj;
        reverseProtoWriter.writeBytes(scrollBar.unknownFields());
        if (scrollBar.getScroll_styling() != null) {
            ScrollStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 6, scrollBar.getScroll_styling());
        }
        if (scrollBar.getIndicator_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(scrollBar.getIndicator_animation()));
        }
        if (scrollBar.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(scrollBar.getHeight()));
        }
        if (scrollBar.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(scrollBar.getWidth()));
        }
        if (!Intrinsics.e(scrollBar.getScroll_track_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, scrollBar.getScroll_track_color());
        }
        if (Intrinsics.e(scrollBar.getScroll_thumb_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, scrollBar.getScroll_thumb_color());
    }
}
