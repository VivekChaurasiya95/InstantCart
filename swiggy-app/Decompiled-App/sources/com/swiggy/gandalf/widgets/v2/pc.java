package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MediaConfig mediaConfigDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        float fFloatValue = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.BackgroundInfo(zBooleanValue, zBooleanValue2, fFloatValue, mediaConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.BackgroundInfo backgroundInfo = (Layout.BackgroundInfo) obj;
        if (backgroundInfo.getFetch_asset_from_child()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(backgroundInfo.getFetch_asset_from_child()));
        }
        if (backgroundInfo.getEnable_blur()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(backgroundInfo.getEnable_blur()));
        }
        if (!Float.valueOf(backgroundInfo.getOpacity()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(backgroundInfo.getOpacity()));
        }
        if (backgroundInfo.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 4, backgroundInfo.getMedia_config());
        }
        protoWriter.writeBytes(backgroundInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.BackgroundInfo backgroundInfo = (Layout.BackgroundInfo) obj;
        int iE = backgroundInfo.unknownFields().e();
        if (backgroundInfo.getFetch_asset_from_child()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(backgroundInfo.getFetch_asset_from_child()));
        }
        if (backgroundInfo.getEnable_blur()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(backgroundInfo.getEnable_blur()));
        }
        if (!Float.valueOf(backgroundInfo.getOpacity()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(backgroundInfo.getOpacity()));
        }
        return backgroundInfo.getMedia_config() != null ? MediaConfig.ADAPTER.encodedSizeWithTag(4, backgroundInfo.getMedia_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout.BackgroundInfo backgroundInfo = (Layout.BackgroundInfo) obj;
        MediaConfig media_config = backgroundInfo.getMedia_config();
        return Layout.BackgroundInfo.a(backgroundInfo, media_config != null ? MediaConfig.ADAPTER.redact(media_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.BackgroundInfo backgroundInfo = (Layout.BackgroundInfo) obj;
        reverseProtoWriter.writeBytes(backgroundInfo.unknownFields());
        if (backgroundInfo.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, backgroundInfo.getMedia_config());
        }
        if (!Float.valueOf(backgroundInfo.getOpacity()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(backgroundInfo.getOpacity()));
        }
        if (backgroundInfo.getEnable_blur()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(backgroundInfo.getEnable_blur()));
        }
        if (backgroundInfo.getFetch_asset_from_child()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(backgroundInfo.getFetch_asset_from_child()));
        }
    }
}
