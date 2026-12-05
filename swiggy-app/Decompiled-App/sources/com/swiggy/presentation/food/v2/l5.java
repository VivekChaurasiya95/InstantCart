package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ImageView imageViewDecode = ImageView.IMAGE_VIEW_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageViewToggle(zBooleanValue, imageViewDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                try {
                    imageViewDecode = ImageView.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageViewToggle imageViewToggle = (ImageViewToggle) obj;
        if (imageViewToggle.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(imageViewToggle.getIs_selected()));
        }
        if (!Intrinsics.e(imageViewToggle.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            ImageView.ADAPTER.encodeWithTag(protoWriter, 2, imageViewToggle.getImage_view());
        }
        if (!Intrinsics.e(imageViewToggle.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, imageViewToggle.getDisplay_text());
        }
        protoWriter.writeBytes(imageViewToggle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageViewToggle imageViewToggle = (ImageViewToggle) obj;
        int iE = imageViewToggle.unknownFields().e();
        if (imageViewToggle.getIs_selected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(imageViewToggle.getIs_selected()));
        }
        if (!Intrinsics.e(imageViewToggle.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            iE += ImageView.ADAPTER.encodedSizeWithTag(2, imageViewToggle.getImage_view());
        }
        return !Intrinsics.e(imageViewToggle.getDisplay_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, imageViewToggle.getDisplay_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ImageViewToggle.a((ImageViewToggle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageViewToggle imageViewToggle = (ImageViewToggle) obj;
        reverseProtoWriter.writeBytes(imageViewToggle.unknownFields());
        if (!Intrinsics.e(imageViewToggle.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, imageViewToggle.getDisplay_text());
        }
        if (!Intrinsics.e(imageViewToggle.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            ImageView.ADAPTER.encodeWithTag(reverseProtoWriter, 2, imageViewToggle.getImage_view());
        }
        if (imageViewToggle.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(imageViewToggle.getIs_selected()));
        }
    }
}
