package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ThemeInfo.Theme themeDecode = ThemeInfo.Theme.THEME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ThemeInfo(themeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    themeDecode = ThemeInfo.Theme.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ThemeInfo themeInfo = (ThemeInfo) obj;
        if (!Intrinsics.e(themeInfo.getTheme(), ThemeInfo.Theme.THEME_INVALID.INSTANCE)) {
            ThemeInfo.Theme.ADAPTER.encodeWithTag(protoWriter, 1, themeInfo.getTheme());
        }
        protoWriter.writeBytes(themeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThemeInfo themeInfo = (ThemeInfo) obj;
        int iE = themeInfo.unknownFields().e();
        return !Intrinsics.e(themeInfo.getTheme(), ThemeInfo.Theme.THEME_INVALID.INSTANCE) ? ThemeInfo.Theme.ADAPTER.encodedSizeWithTag(1, themeInfo.getTheme()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ThemeInfo.a((ThemeInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThemeInfo themeInfo = (ThemeInfo) obj;
        reverseProtoWriter.writeBytes(themeInfo.unknownFields());
        if (Intrinsics.e(themeInfo.getTheme(), ThemeInfo.Theme.THEME_INVALID.INSTANCE)) {
            return;
        }
        ThemeInfo.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 1, themeInfo.getTheme());
    }
}
