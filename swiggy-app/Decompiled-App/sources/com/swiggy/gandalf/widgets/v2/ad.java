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
public final class ad extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Layout.Theme.ThemeInfo.ThemeType themeTypeDecode = Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE;
        Layout.Theme.ThemeInfo.ThemeVariant themeVariantDecode = Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.Theme.ThemeInfo(strDecode, themeTypeDecode, themeVariantDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    themeTypeDecode = Layout.Theme.ThemeInfo.ThemeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    themeVariantDecode = Layout.Theme.ThemeInfo.ThemeVariant.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.Theme.ThemeInfo themeInfo = (Layout.Theme.ThemeInfo) obj;
        if (!Intrinsics.e(themeInfo.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, themeInfo.getBackground_colour());
        }
        if (!Intrinsics.e(themeInfo.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            Layout.Theme.ThemeInfo.ThemeType.ADAPTER.encodeWithTag(protoWriter, 2, themeInfo.getTheme());
        }
        if (!Intrinsics.e(themeInfo.getTheme_variant(), Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_INVALID.INSTANCE)) {
            Layout.Theme.ThemeInfo.ThemeVariant.ADAPTER.encodeWithTag(protoWriter, 3, themeInfo.getTheme_variant());
        }
        protoWriter.writeBytes(themeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.Theme.ThemeInfo themeInfo = (Layout.Theme.ThemeInfo) obj;
        int iE = themeInfo.unknownFields().e();
        if (!Intrinsics.e(themeInfo.getBackground_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, themeInfo.getBackground_colour());
        }
        if (!Intrinsics.e(themeInfo.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iE += Layout.Theme.ThemeInfo.ThemeType.ADAPTER.encodedSizeWithTag(2, themeInfo.getTheme());
        }
        return !Intrinsics.e(themeInfo.getTheme_variant(), Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_INVALID.INSTANCE) ? Layout.Theme.ThemeInfo.ThemeVariant.ADAPTER.encodedSizeWithTag(3, themeInfo.getTheme_variant()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Layout.Theme.ThemeInfo.a((Layout.Theme.ThemeInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.Theme.ThemeInfo themeInfo = (Layout.Theme.ThemeInfo) obj;
        reverseProtoWriter.writeBytes(themeInfo.unknownFields());
        if (!Intrinsics.e(themeInfo.getTheme_variant(), Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_INVALID.INSTANCE)) {
            Layout.Theme.ThemeInfo.ThemeVariant.ADAPTER.encodeWithTag(reverseProtoWriter, 3, themeInfo.getTheme_variant());
        }
        if (!Intrinsics.e(themeInfo.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            Layout.Theme.ThemeInfo.ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, themeInfo.getTheme());
        }
        if (Intrinsics.e(themeInfo.getBackground_colour(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, themeInfo.getBackground_colour());
    }
}
