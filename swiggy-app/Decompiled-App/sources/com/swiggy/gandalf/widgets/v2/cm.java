package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Layout layoutDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        Analytics analyticsDecode = null;
        SelectionConfig selectionConfigDecode = null;
        AnimationConfig animationConfigDecode = null;
        String strDecode = "";
        Header headerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StaggeredGrid(arrayList, layoutDecode, strDecode, headerDecode, scrollAnchorDecode, analyticsDecode, selectionConfigDecode, animationConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(StaggeredMediaLayoutCard.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    selectionConfigDecode = SelectionConfig.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StaggeredGrid staggeredGrid = (StaggeredGrid) obj;
        StaggeredMediaLayoutCard.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, staggeredGrid.getInfo());
        if (staggeredGrid.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, staggeredGrid.getLayout());
        }
        if (!Intrinsics.e(staggeredGrid.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, staggeredGrid.getId());
        }
        if (staggeredGrid.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 4, staggeredGrid.getHeader_());
        }
        if (staggeredGrid.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 5, staggeredGrid.getScroll_anchor());
        }
        if (staggeredGrid.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, staggeredGrid.getAnalytics());
        }
        if (staggeredGrid.getSelect_config() != null) {
            SelectionConfig.ADAPTER.encodeWithTag(protoWriter, 7, staggeredGrid.getSelect_config());
        }
        if (staggeredGrid.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 8, staggeredGrid.getAnimation_config());
        }
        protoWriter.writeBytes(staggeredGrid.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StaggeredGrid staggeredGrid = (StaggeredGrid) obj;
        int iEncodedSizeWithTag = StaggeredMediaLayoutCard.ADAPTER.asRepeated().encodedSizeWithTag(1, staggeredGrid.getInfo()) + staggeredGrid.unknownFields().e();
        if (staggeredGrid.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(2, staggeredGrid.getLayout());
        }
        if (!Intrinsics.e(staggeredGrid.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, staggeredGrid.getId());
        }
        if (staggeredGrid.getHeader_() != null) {
            iEncodedSizeWithTag += Header.ADAPTER.encodedSizeWithTag(4, staggeredGrid.getHeader_());
        }
        if (staggeredGrid.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(5, staggeredGrid.getScroll_anchor());
        }
        if (staggeredGrid.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(6, staggeredGrid.getAnalytics());
        }
        if (staggeredGrid.getSelect_config() != null) {
            iEncodedSizeWithTag += SelectionConfig.ADAPTER.encodedSizeWithTag(7, staggeredGrid.getSelect_config());
        }
        return staggeredGrid.getAnimation_config() != null ? AnimationConfig.ADAPTER.encodedSizeWithTag(8, staggeredGrid.getAnimation_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StaggeredGrid staggeredGrid = (StaggeredGrid) obj;
        List listM256redactElements = Internal.m256redactElements(staggeredGrid.getInfo(), StaggeredMediaLayoutCard.ADAPTER);
        Layout layout = staggeredGrid.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        Header header_ = staggeredGrid.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        ScrollAnchor scroll_anchor = staggeredGrid.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        Analytics analytics = staggeredGrid.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        SelectionConfig select_config = staggeredGrid.getSelect_config();
        SelectionConfig selectionConfigRedact = select_config != null ? SelectionConfig.ADAPTER.redact(select_config) : null;
        AnimationConfig animation_config = staggeredGrid.getAnimation_config();
        return StaggeredGrid.a(staggeredGrid, listM256redactElements, layoutRedact, headerRedact, scrollAnchorRedact, analyticsRedact, selectionConfigRedact, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StaggeredGrid staggeredGrid = (StaggeredGrid) obj;
        reverseProtoWriter.writeBytes(staggeredGrid.unknownFields());
        if (staggeredGrid.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 8, staggeredGrid.getAnimation_config());
        }
        if (staggeredGrid.getSelect_config() != null) {
            SelectionConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 7, staggeredGrid.getSelect_config());
        }
        if (staggeredGrid.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, staggeredGrid.getAnalytics());
        }
        if (staggeredGrid.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 5, staggeredGrid.getScroll_anchor());
        }
        if (staggeredGrid.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 4, staggeredGrid.getHeader_());
        }
        if (!Intrinsics.e(staggeredGrid.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, staggeredGrid.getId());
        }
        if (staggeredGrid.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, staggeredGrid.getLayout());
        }
        StaggeredMediaLayoutCard.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, staggeredGrid.getInfo());
    }
}
