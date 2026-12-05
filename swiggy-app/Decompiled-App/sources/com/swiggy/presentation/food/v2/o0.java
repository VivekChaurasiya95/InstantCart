package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.HeaderWidget;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        HeaderWidget headerWidgetDecode = null;
        COCList.ContentList contentListDecode = null;
        Analytics analyticsDecode = null;
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new COCList.Collection(headerWidgetDecode, contentListDecode, analyticsDecode, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerWidgetDecode = HeaderWidget.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                contentListDecode = COCList.ContentList.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        COCList.Collection collection = (COCList.Collection) obj;
        if (collection.getHeader_() != null) {
            HeaderWidget.ADAPTER.encodeWithTag(protoWriter, 1, collection.getHeader_());
        }
        if (collection.getContent() != null) {
            COCList.ContentList.ADAPTER.encodeWithTag(protoWriter, 2, collection.getContent());
        }
        if (collection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, collection.getAnalytics());
        }
        if (collection.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, collection.getStyle());
        }
        protoWriter.writeBytes(collection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        COCList.Collection collection = (COCList.Collection) obj;
        int iE = collection.unknownFields().e();
        if (collection.getHeader_() != null) {
            iE += HeaderWidget.ADAPTER.encodedSizeWithTag(1, collection.getHeader_());
        }
        if (collection.getContent() != null) {
            iE += COCList.ContentList.ADAPTER.encodedSizeWithTag(2, collection.getContent());
        }
        if (collection.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, collection.getAnalytics());
        }
        return collection.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(4, collection.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        COCList.Collection collection = (COCList.Collection) obj;
        HeaderWidget header_ = collection.getHeader_();
        HeaderWidget headerWidgetRedact = header_ != null ? HeaderWidget.ADAPTER.redact(header_) : null;
        COCList.ContentList content = collection.getContent();
        COCList.ContentList contentListRedact = content != null ? COCList.ContentList.ADAPTER.redact(content) : null;
        Analytics analytics = collection.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Style style = collection.getStyle();
        return new COCList.Collection(headerWidgetRedact, contentListRedact, analyticsRedact, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        COCList.Collection collection = (COCList.Collection) obj;
        reverseProtoWriter.writeBytes(collection.unknownFields());
        if (collection.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, collection.getStyle());
        }
        if (collection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, collection.getAnalytics());
        }
        if (collection.getContent() != null) {
            COCList.ContentList.ADAPTER.encodeWithTag(reverseProtoWriter, 2, collection.getContent());
        }
        if (collection.getHeader_() != null) {
            HeaderWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 1, collection.getHeader_());
        }
    }
}
