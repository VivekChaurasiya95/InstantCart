package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class oa extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DLSIconType dLSIconTypeDecode = DLSIconType.DLS_ICON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ViewConfig viewConfigDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IconConfig(dLSIconTypeDecode, viewConfigDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    dLSIconTypeDecode = DLSIconType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                viewConfigDecode = ViewConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IconConfig iconConfig = (IconConfig) obj;
        if (!Intrinsics.e(iconConfig.getIcon(), DLSIconType.DLS_ICON_TYPE_INVALID.INSTANCE)) {
            DLSIconType.ADAPTER.encodeWithTag(protoWriter, 1, iconConfig.getIcon());
        }
        if (iconConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 2, iconConfig.getView_config());
        }
        if (!Intrinsics.e(iconConfig.getTint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, iconConfig.getTint_color());
        }
        protoWriter.writeBytes(iconConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IconConfig iconConfig = (IconConfig) obj;
        int iE = iconConfig.unknownFields().e();
        if (!Intrinsics.e(iconConfig.getIcon(), DLSIconType.DLS_ICON_TYPE_INVALID.INSTANCE)) {
            iE += DLSIconType.ADAPTER.encodedSizeWithTag(1, iconConfig.getIcon());
        }
        if (iconConfig.getView_config() != null) {
            iE += ViewConfig.ADAPTER.encodedSizeWithTag(2, iconConfig.getView_config());
        }
        return !Intrinsics.e(iconConfig.getTint_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, iconConfig.getTint_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IconConfig iconConfig = (IconConfig) obj;
        ViewConfig view_config = iconConfig.getView_config();
        return IconConfig.a(iconConfig, view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IconConfig iconConfig = (IconConfig) obj;
        reverseProtoWriter.writeBytes(iconConfig.unknownFields());
        if (!Intrinsics.e(iconConfig.getTint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, iconConfig.getTint_color());
        }
        if (iconConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, iconConfig.getView_config());
        }
        if (Intrinsics.e(iconConfig.getIcon(), DLSIconType.DLS_ICON_TYPE_INVALID.INSTANCE)) {
            return;
        }
        DLSIconType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, iconConfig.getIcon());
    }
}
