package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ContainerStyle containerStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCategory.TitleFont(strDecode, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCategory.TitleFont titleFont = (ItemCategory.TitleFont) obj;
        if (!Intrinsics.e(titleFont.getFont_image_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, titleFont.getFont_image_url());
        }
        if (titleFont.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 2, titleFont.getContainer_style());
        }
        protoWriter.writeBytes(titleFont.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCategory.TitleFont titleFont = (ItemCategory.TitleFont) obj;
        int iE = titleFont.unknownFields().e();
        if (!Intrinsics.e(titleFont.getFont_image_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, titleFont.getFont_image_url());
        }
        return titleFont.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(2, titleFont.getContainer_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCategory.TitleFont titleFont = (ItemCategory.TitleFont) obj;
        ContainerStyle container_style = titleFont.getContainer_style();
        return ItemCategory.TitleFont.a(titleFont, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCategory.TitleFont titleFont = (ItemCategory.TitleFont) obj;
        reverseProtoWriter.writeBytes(titleFont.unknownFields());
        if (titleFont.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, titleFont.getContainer_style());
        }
        if (Intrinsics.e(titleFont.getFont_image_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, titleFont.getFont_image_url());
    }
}
