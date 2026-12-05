package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SelectionOption(strDecode, strDecode6, strDecode2, strDecode3, strDecode4, strDecode5, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SelectionOption selectionOption = (SelectionOption) obj;
        if (!Intrinsics.e(selectionOption.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, selectionOption.getValue_());
        }
        if (!Intrinsics.e(selectionOption.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, selectionOption.getIcon());
        }
        if (!Intrinsics.e(selectionOption.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, selectionOption.getText());
        }
        if (!Intrinsics.e(selectionOption.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, selectionOption.getSubtext());
        }
        if (!Intrinsics.e(selectionOption.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, selectionOption.getSelected_icon());
        }
        if (!Intrinsics.e(selectionOption.getSelected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, selectionOption.getSelected_border_color());
        }
        if (selectionOption.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(selectionOption.getIs_selected()));
        }
        protoWriter.writeBytes(selectionOption.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SelectionOption selectionOption = (SelectionOption) obj;
        int iE = selectionOption.unknownFields().e();
        if (!Intrinsics.e(selectionOption.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, selectionOption.getValue_());
        }
        if (!Intrinsics.e(selectionOption.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, selectionOption.getIcon());
        }
        if (!Intrinsics.e(selectionOption.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, selectionOption.getText());
        }
        if (!Intrinsics.e(selectionOption.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, selectionOption.getSubtext());
        }
        if (!Intrinsics.e(selectionOption.getSelected_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, selectionOption.getSelected_icon());
        }
        if (!Intrinsics.e(selectionOption.getSelected_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, selectionOption.getSelected_border_color());
        }
        return selectionOption.getIs_selected() ? ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(selectionOption.getIs_selected())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SelectionOption.a((SelectionOption) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SelectionOption selectionOption = (SelectionOption) obj;
        reverseProtoWriter.writeBytes(selectionOption.unknownFields());
        if (selectionOption.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(selectionOption.getIs_selected()));
        }
        if (!Intrinsics.e(selectionOption.getSelected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, selectionOption.getSelected_border_color());
        }
        if (!Intrinsics.e(selectionOption.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, selectionOption.getSelected_icon());
        }
        if (!Intrinsics.e(selectionOption.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, selectionOption.getSubtext());
        }
        if (!Intrinsics.e(selectionOption.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, selectionOption.getText());
        }
        if (!Intrinsics.e(selectionOption.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, selectionOption.getIcon());
        }
        if (Intrinsics.e(selectionOption.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, selectionOption.getValue_());
    }
}
