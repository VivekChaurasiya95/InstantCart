package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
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
public final class sq extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002c. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VideoPopup.VideoPopupType videoPopupType;
        String str;
        String str2;
        VideoPopup.Position positionDecode = VideoPopup.Position.POSITION_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_INVALID video_popup_type_invalid = VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        float fFloatValue = 0.0f;
        String strDecode = "";
        String strDecode2 = strDecode;
        VideoPopup.VideoPopupType videoPopupTypeDecode = video_popup_type_invalid;
        while (true) {
            VideoPopup.Position position = positionDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VideoPopup(strDecode, zBooleanValue, fFloatValue, position, iIntValue, iIntValue2, zBooleanValue2, zBooleanValue3, arrayList, zBooleanValue4, zBooleanValue5, iIntValue3, iIntValue4, strDecode2, videoPopupTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    positionDecode = position;
                    break;
                case 3:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    positionDecode = position;
                    break;
                case 4:
                    videoPopupType = videoPopupTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    try {
                        positionDecode = VideoPopup.Position.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        positionDecode = position;
                    }
                    videoPopupTypeDecode = videoPopupType;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    positionDecode = position;
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    positionDecode = position;
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    positionDecode = position;
                    break;
                case 8:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    positionDecode = position;
                    break;
                case 9:
                    videoPopupType = videoPopupTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    arrayList.add(Videos.ADAPTER.decode(protoReader));
                    positionDecode = position;
                    videoPopupTypeDecode = videoPopupType;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 10:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    positionDecode = position;
                    break;
                case 11:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    positionDecode = position;
                    break;
                case 12:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    positionDecode = position;
                    break;
                case 13:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    positionDecode = position;
                    break;
                case 14:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 15:
                    try {
                        videoPopupTypeDecode = VideoPopup.VideoPopupType.ADAPTER.decode(protoReader);
                        positionDecode = position;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        videoPopupType = videoPopupTypeDecode;
                        str = strDecode;
                        str2 = strDecode2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        positionDecode = position;
                        videoPopupTypeDecode = videoPopupType;
                        strDecode = str;
                        strDecode2 = str2;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    videoPopupType = videoPopupTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    positionDecode = position;
                    videoPopupTypeDecode = videoPopupType;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VideoPopup videoPopup = (VideoPopup) obj;
        if (!Intrinsics.e(videoPopup.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, videoPopup.getThumbnail());
        }
        if (videoPopup.getCan_expand()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(videoPopup.getCan_expand()));
        }
        if (!Float.valueOf(videoPopup.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(videoPopup.getAspect_ratio()));
        }
        if (!Intrinsics.e(videoPopup.getPosition(), VideoPopup.Position.POSITION_INVALID.INSTANCE)) {
            VideoPopup.Position.ADAPTER.encodeWithTag(protoWriter, 4, videoPopup.getPosition());
        }
        if (videoPopup.getHorizontal_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(videoPopup.getHorizontal_margin()));
        }
        if (videoPopup.getVertical_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(videoPopup.getVertical_margin()));
        }
        if (videoPopup.getAuto_play()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(videoPopup.getAuto_play()));
        }
        if (videoPopup.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(videoPopup.getMute()));
        }
        Videos.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, videoPopup.getVideos());
        if (videoPopup.getAuto_dismiss()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(videoPopup.getAuto_dismiss()));
        }
        if (videoPopup.getShould_loop()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(videoPopup.getShould_loop()));
        }
        if (videoPopup.getMax_count_per_day() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, Integer.valueOf(videoPopup.getMax_count_per_day()));
        }
        if (videoPopup.getMax_allowed_videos() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 13, Integer.valueOf(videoPopup.getMax_allowed_videos()));
        }
        if (!Intrinsics.e(videoPopup.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, videoPopup.getWidget_id());
        }
        if (!Intrinsics.e(videoPopup.getVideo_popup_type(), VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_INVALID.INSTANCE)) {
            VideoPopup.VideoPopupType.ADAPTER.encodeWithTag(protoWriter, 15, videoPopup.getVideo_popup_type());
        }
        protoWriter.writeBytes(videoPopup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VideoPopup videoPopup = (VideoPopup) obj;
        int iE = videoPopup.unknownFields().e();
        if (!Intrinsics.e(videoPopup.getThumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, videoPopup.getThumbnail());
        }
        if (videoPopup.getCan_expand()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(videoPopup.getCan_expand()));
        }
        if (!Float.valueOf(videoPopup.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(videoPopup.getAspect_ratio()));
        }
        if (!Intrinsics.e(videoPopup.getPosition(), VideoPopup.Position.POSITION_INVALID.INSTANCE)) {
            iE += VideoPopup.Position.ADAPTER.encodedSizeWithTag(4, videoPopup.getPosition());
        }
        if (videoPopup.getHorizontal_margin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(videoPopup.getHorizontal_margin()));
        }
        if (videoPopup.getVertical_margin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(videoPopup.getVertical_margin()));
        }
        if (videoPopup.getAuto_play()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(videoPopup.getAuto_play()));
        }
        if (videoPopup.getMute()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(videoPopup.getMute()));
        }
        int iEncodedSizeWithTag = Videos.ADAPTER.asRepeated().encodedSizeWithTag(9, videoPopup.getVideos()) + iE;
        if (videoPopup.getAuto_dismiss()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(videoPopup.getAuto_dismiss()));
        }
        if (videoPopup.getShould_loop()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(videoPopup.getShould_loop()));
        }
        if (videoPopup.getMax_count_per_day() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(12, Integer.valueOf(videoPopup.getMax_count_per_day()));
        }
        if (videoPopup.getMax_allowed_videos() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(13, Integer.valueOf(videoPopup.getMax_allowed_videos()));
        }
        if (!Intrinsics.e(videoPopup.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, videoPopup.getWidget_id());
        }
        return !Intrinsics.e(videoPopup.getVideo_popup_type(), VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_INVALID.INSTANCE) ? VideoPopup.VideoPopupType.ADAPTER.encodedSizeWithTag(15, videoPopup.getVideo_popup_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VideoPopup videoPopup = (VideoPopup) obj;
        return VideoPopup.a(videoPopup, Internal.m256redactElements(videoPopup.getVideos(), Videos.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VideoPopup videoPopup = (VideoPopup) obj;
        reverseProtoWriter.writeBytes(videoPopup.unknownFields());
        if (!Intrinsics.e(videoPopup.getVideo_popup_type(), VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_INVALID.INSTANCE)) {
            VideoPopup.VideoPopupType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, videoPopup.getVideo_popup_type());
        }
        if (!Intrinsics.e(videoPopup.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, videoPopup.getWidget_id());
        }
        if (videoPopup.getMax_allowed_videos() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 13, Integer.valueOf(videoPopup.getMax_allowed_videos()));
        }
        if (videoPopup.getMax_count_per_day() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 12, Integer.valueOf(videoPopup.getMax_count_per_day()));
        }
        if (videoPopup.getShould_loop()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(videoPopup.getShould_loop()));
        }
        if (videoPopup.getAuto_dismiss()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(videoPopup.getAuto_dismiss()));
        }
        Videos.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 9, videoPopup.getVideos());
        if (videoPopup.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(videoPopup.getMute()));
        }
        if (videoPopup.getAuto_play()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(videoPopup.getAuto_play()));
        }
        if (videoPopup.getVertical_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(videoPopup.getVertical_margin()));
        }
        if (videoPopup.getHorizontal_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(videoPopup.getHorizontal_margin()));
        }
        if (!Intrinsics.e(videoPopup.getPosition(), VideoPopup.Position.POSITION_INVALID.INSTANCE)) {
            VideoPopup.Position.ADAPTER.encodeWithTag(reverseProtoWriter, 4, videoPopup.getPosition());
        }
        if (!Float.valueOf(videoPopup.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(videoPopup.getAspect_ratio()));
        }
        if (videoPopup.getCan_expand()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(videoPopup.getCan_expand()));
        }
        if (Intrinsics.e(videoPopup.getThumbnail(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, videoPopup.getThumbnail());
    }
}
