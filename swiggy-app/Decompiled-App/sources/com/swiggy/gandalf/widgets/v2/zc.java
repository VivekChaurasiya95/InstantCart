package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout.Theme.ThemeInfo themeInfoDecode = null;
        Layout.Theme.ThemeInfo themeInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.Theme(themeInfoDecode, themeInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                themeInfoDecode = Layout.Theme.ThemeInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                themeInfoDecode2 = Layout.Theme.ThemeInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.Theme theme = (Layout.Theme) obj;
        if (theme.getDefault_mode() != null) {
            Layout.Theme.ThemeInfo.ADAPTER.encodeWithTag(protoWriter, 1, theme.getDefault_mode());
        }
        if (theme.getDark_mode() != null) {
            Layout.Theme.ThemeInfo.ADAPTER.encodeWithTag(protoWriter, 2, theme.getDark_mode());
        }
        protoWriter.writeBytes(theme.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.Theme theme = (Layout.Theme) obj;
        int iE = theme.unknownFields().e();
        if (theme.getDefault_mode() != null) {
            iE += Layout.Theme.ThemeInfo.ADAPTER.encodedSizeWithTag(1, theme.getDefault_mode());
        }
        return theme.getDark_mode() != null ? Layout.Theme.ThemeInfo.ADAPTER.encodedSizeWithTag(2, theme.getDark_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout.Theme theme = (Layout.Theme) obj;
        Layout.Theme.ThemeInfo default_mode = theme.getDefault_mode();
        Layout.Theme.ThemeInfo themeInfoRedact = default_mode != null ? Layout.Theme.ThemeInfo.ADAPTER.redact(default_mode) : null;
        Layout.Theme.ThemeInfo dark_mode = theme.getDark_mode();
        return new Layout.Theme(themeInfoRedact, dark_mode != null ? Layout.Theme.ThemeInfo.ADAPTER.redact(dark_mode) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.Theme theme = (Layout.Theme) obj;
        reverseProtoWriter.writeBytes(theme.unknownFields());
        if (theme.getDark_mode() != null) {
            Layout.Theme.ThemeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, theme.getDark_mode());
        }
        if (theme.getDefault_mode() != null) {
            Layout.Theme.ThemeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, theme.getDefault_mode());
        }
    }
}
