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
public final class xf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ThemeType themeTypeDecode = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NavBarConfig(themeTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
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
        NavBarConfig navBarConfig = (NavBarConfig) obj;
        if (!Intrinsics.e(navBarConfig.getTheme(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 1, navBarConfig.getTheme());
        }
        protoWriter.writeBytes(navBarConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NavBarConfig navBarConfig = (NavBarConfig) obj;
        int iE = navBarConfig.unknownFields().e();
        return !Intrinsics.e(navBarConfig.getTheme(), ThemeType.THEME_TYPE_INVALID.INSTANCE) ? ThemeType.ADAPTER.encodedSizeWithTag(1, navBarConfig.getTheme()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NavBarConfig.a((NavBarConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NavBarConfig navBarConfig = (NavBarConfig) obj;
        reverseProtoWriter.writeBytes(navBarConfig.unknownFields());
        if (Intrinsics.e(navBarConfig.getTheme(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            return;
        }
        ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, navBarConfig.getTheme());
    }
}
