package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ScrollStyling scrollStylingDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PageScrollBar(iIntValue, strDecode, iIntValue2, iIntValue3, zBooleanValue, scrollStylingDecode, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    scrollStylingDecode = ScrollStyling.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PageScrollBar pageScrollBar = (PageScrollBar) obj;
        if (pageScrollBar.getPage_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(pageScrollBar.getPage_count()));
        }
        if (!Intrinsics.e(pageScrollBar.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, pageScrollBar.getText_color());
        }
        if (pageScrollBar.getIndicator_width() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(pageScrollBar.getIndicator_width()));
        }
        if (pageScrollBar.getIndicator_height() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(pageScrollBar.getIndicator_height()));
        }
        if (pageScrollBar.getIndicator_animation_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(pageScrollBar.getIndicator_animation_enabled()));
        }
        if (pageScrollBar.getScroll_styling() != null) {
            ScrollStyling.ADAPTER.encodeWithTag(protoWriter, 6, pageScrollBar.getScroll_styling());
        }
        if (pageScrollBar.getHas_scroll_styling()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(pageScrollBar.getHas_scroll_styling()));
        }
        protoWriter.writeBytes(pageScrollBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PageScrollBar pageScrollBar = (PageScrollBar) obj;
        int iE = pageScrollBar.unknownFields().e();
        if (pageScrollBar.getPage_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(pageScrollBar.getPage_count()));
        }
        if (!Intrinsics.e(pageScrollBar.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, pageScrollBar.getText_color());
        }
        if (pageScrollBar.getIndicator_width() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(pageScrollBar.getIndicator_width()));
        }
        if (pageScrollBar.getIndicator_height() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(pageScrollBar.getIndicator_height()));
        }
        if (pageScrollBar.getIndicator_animation_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(pageScrollBar.getIndicator_animation_enabled()));
        }
        if (pageScrollBar.getScroll_styling() != null) {
            iE += ScrollStyling.ADAPTER.encodedSizeWithTag(6, pageScrollBar.getScroll_styling());
        }
        return pageScrollBar.getHas_scroll_styling() ? ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(pageScrollBar.getHas_scroll_styling())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PageScrollBar pageScrollBar = (PageScrollBar) obj;
        ScrollStyling scroll_styling = pageScrollBar.getScroll_styling();
        return PageScrollBar.a(pageScrollBar, scroll_styling != null ? ScrollStyling.ADAPTER.redact(scroll_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PageScrollBar pageScrollBar = (PageScrollBar) obj;
        reverseProtoWriter.writeBytes(pageScrollBar.unknownFields());
        if (pageScrollBar.getHas_scroll_styling()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(pageScrollBar.getHas_scroll_styling()));
        }
        if (pageScrollBar.getScroll_styling() != null) {
            ScrollStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 6, pageScrollBar.getScroll_styling());
        }
        if (pageScrollBar.getIndicator_animation_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(pageScrollBar.getIndicator_animation_enabled()));
        }
        if (pageScrollBar.getIndicator_height() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(pageScrollBar.getIndicator_height()));
        }
        if (pageScrollBar.getIndicator_width() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(pageScrollBar.getIndicator_width()));
        }
        if (!Intrinsics.e(pageScrollBar.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, pageScrollBar.getText_color());
        }
        if (pageScrollBar.getPage_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(pageScrollBar.getPage_count()));
        }
    }
}
