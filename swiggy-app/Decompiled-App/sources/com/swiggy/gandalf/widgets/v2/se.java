package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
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
public final class se extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        MediaInfoLayoutCard.MediaInfoWidgetType mediaInfoWidgetTypeDecode = MediaInfoLayoutCard.MediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        MediaInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Layout.Theme themeDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaInfoLayoutCard(arrayList, itemStyleDecode, strDecode, mediaInfoWidgetTypeDecode, iIntValue, themeDecode, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    itemStyleDecode = MediaInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    try {
                        mediaInfoWidgetTypeDecode = MediaInfoLayoutCard.MediaInfoWidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, mediaInfoLayoutCard.getInfo());
        if (mediaInfoLayoutCard.getStyle() != null) {
            MediaInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, mediaInfoLayoutCard.getStyle());
        }
        if (!Intrinsics.e(mediaInfoLayoutCard.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, mediaInfoLayoutCard.getAspect_ratio());
        }
        if (!Intrinsics.e(mediaInfoLayoutCard.getMedia_grid_layout_type(), MediaInfoLayoutCard.MediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE)) {
            MediaInfoLayoutCard.MediaInfoWidgetType.ADAPTER.encodeWithTag(protoWriter, 4, mediaInfoLayoutCard.getMedia_grid_layout_type());
        }
        if (mediaInfoLayoutCard.getFab_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(mediaInfoLayoutCard.getFab_timer()));
        }
        if (mediaInfoLayoutCard.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 6, mediaInfoLayoutCard.getTheme());
        }
        if (mediaInfoLayoutCard.getInitial_banner_position() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(mediaInfoLayoutCard.getInitial_banner_position()));
        }
        protoWriter.writeBytes(mediaInfoLayoutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, mediaInfoLayoutCard.getInfo()) + mediaInfoLayoutCard.unknownFields().e();
        if (mediaInfoLayoutCard.getStyle() != null) {
            iEncodedSizeWithTag += MediaInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, mediaInfoLayoutCard.getStyle());
        }
        if (!Intrinsics.e(mediaInfoLayoutCard.getAspect_ratio(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, mediaInfoLayoutCard.getAspect_ratio());
        }
        if (!Intrinsics.e(mediaInfoLayoutCard.getMedia_grid_layout_type(), MediaInfoLayoutCard.MediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += MediaInfoLayoutCard.MediaInfoWidgetType.ADAPTER.encodedSizeWithTag(4, mediaInfoLayoutCard.getMedia_grid_layout_type());
        }
        if (mediaInfoLayoutCard.getFab_timer() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(mediaInfoLayoutCard.getFab_timer()));
        }
        if (mediaInfoLayoutCard.getTheme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(6, mediaInfoLayoutCard.getTheme());
        }
        return mediaInfoLayoutCard.getInitial_banner_position() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(mediaInfoLayoutCard.getInitial_banner_position())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        List listM256redactElements = Internal.m256redactElements(mediaInfoLayoutCard.getInfo(), AnyMessage.ADAPTER);
        MediaInfoLayoutCard.ItemStyle style = mediaInfoLayoutCard.getStyle();
        MediaInfoLayoutCard.ItemStyle itemStyleRedact = style != null ? MediaInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null;
        Layout.Theme theme = mediaInfoLayoutCard.getTheme();
        return MediaInfoLayoutCard.a(mediaInfoLayoutCard, listM256redactElements, itemStyleRedact, theme != null ? Layout.Theme.ADAPTER.redact(theme) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        reverseProtoWriter.writeBytes(mediaInfoLayoutCard.unknownFields());
        if (mediaInfoLayoutCard.getInitial_banner_position() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(mediaInfoLayoutCard.getInitial_banner_position()));
        }
        if (mediaInfoLayoutCard.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 6, mediaInfoLayoutCard.getTheme());
        }
        if (mediaInfoLayoutCard.getFab_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(mediaInfoLayoutCard.getFab_timer()));
        }
        if (!Intrinsics.e(mediaInfoLayoutCard.getMedia_grid_layout_type(), MediaInfoLayoutCard.MediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE)) {
            MediaInfoLayoutCard.MediaInfoWidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mediaInfoLayoutCard.getMedia_grid_layout_type());
        }
        if (!Intrinsics.e(mediaInfoLayoutCard.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, mediaInfoLayoutCard.getAspect_ratio());
        }
        if (mediaInfoLayoutCard.getStyle() != null) {
            MediaInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaInfoLayoutCard.getStyle());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, mediaInfoLayoutCard.getInfo());
    }
}
