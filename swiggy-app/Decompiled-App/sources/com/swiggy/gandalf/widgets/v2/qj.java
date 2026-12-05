package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        ProgressBarConfig progressBarConfigDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RefreshConfig(strDecode, strDecode4, strDecode2, strDecode3, progressBarConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                progressBarConfigDecode = ProgressBarConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RefreshConfig refreshConfig = (RefreshConfig) obj;
        if (!Intrinsics.e(refreshConfig.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, refreshConfig.getLottie_url());
        }
        if (!Intrinsics.e(refreshConfig.getEndpoint(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, refreshConfig.getEndpoint());
        }
        if (!Intrinsics.e(refreshConfig.getPlaceholder_key(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, refreshConfig.getPlaceholder_key());
        }
        if (!Intrinsics.e(refreshConfig.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, refreshConfig.getImage_url());
        }
        if (refreshConfig.getProgress_bar_config() != null) {
            ProgressBarConfig.ADAPTER.encodeWithTag(protoWriter, 5, refreshConfig.getProgress_bar_config());
        }
        protoWriter.writeBytes(refreshConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RefreshConfig refreshConfig = (RefreshConfig) obj;
        int iE = refreshConfig.unknownFields().e();
        if (!Intrinsics.e(refreshConfig.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, refreshConfig.getLottie_url());
        }
        if (!Intrinsics.e(refreshConfig.getEndpoint(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, refreshConfig.getEndpoint());
        }
        if (!Intrinsics.e(refreshConfig.getPlaceholder_key(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, refreshConfig.getPlaceholder_key());
        }
        if (!Intrinsics.e(refreshConfig.getImage_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, refreshConfig.getImage_url());
        }
        return refreshConfig.getProgress_bar_config() != null ? ProgressBarConfig.ADAPTER.encodedSizeWithTag(5, refreshConfig.getProgress_bar_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RefreshConfig refreshConfig = (RefreshConfig) obj;
        ProgressBarConfig progress_bar_config = refreshConfig.getProgress_bar_config();
        return RefreshConfig.a(refreshConfig, progress_bar_config != null ? ProgressBarConfig.ADAPTER.redact(progress_bar_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RefreshConfig refreshConfig = (RefreshConfig) obj;
        reverseProtoWriter.writeBytes(refreshConfig.unknownFields());
        if (refreshConfig.getProgress_bar_config() != null) {
            ProgressBarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, refreshConfig.getProgress_bar_config());
        }
        if (!Intrinsics.e(refreshConfig.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, refreshConfig.getImage_url());
        }
        if (!Intrinsics.e(refreshConfig.getPlaceholder_key(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, refreshConfig.getPlaceholder_key());
        }
        if (!Intrinsics.e(refreshConfig.getEndpoint(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, refreshConfig.getEndpoint());
        }
        if (Intrinsics.e(refreshConfig.getLottie_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, refreshConfig.getLottie_url());
    }
}
