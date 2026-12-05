package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Layout.CornerRadius cornerRadiusDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Gallery(strDecode, strDecode4, strDecode2, arrayList, strDecode3, cornerRadiusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList.add(MediaCard.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Gallery gallery = (Gallery) obj;
        if (!Intrinsics.e(gallery.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, gallery.getTitle());
        }
        if (!Intrinsics.e(gallery.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, gallery.getDescription());
        }
        if (!Intrinsics.e(gallery.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, gallery.getRestaurant_name());
        }
        MediaCard.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, gallery.getMedia_cards());
        if (!Intrinsics.e(gallery.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, gallery.getTheme());
        }
        if (gallery.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 6, gallery.getCorner_radius());
        }
        protoWriter.writeBytes(gallery.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Gallery gallery = (Gallery) obj;
        int iE = gallery.unknownFields().e();
        if (!Intrinsics.e(gallery.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, gallery.getTitle());
        }
        if (!Intrinsics.e(gallery.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, gallery.getDescription());
        }
        if (!Intrinsics.e(gallery.getRestaurant_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, gallery.getRestaurant_name());
        }
        int iEncodedSizeWithTag = MediaCard.ADAPTER.asRepeated().encodedSizeWithTag(4, gallery.getMedia_cards()) + iE;
        if (!Intrinsics.e(gallery.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, gallery.getTheme());
        }
        return gallery.getCorner_radius() != null ? Layout.CornerRadius.ADAPTER.encodedSizeWithTag(6, gallery.getCorner_radius()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Gallery gallery = (Gallery) obj;
        List listM256redactElements = Internal.m256redactElements(gallery.getMedia_cards(), MediaCard.ADAPTER);
        Layout.CornerRadius corner_radius = gallery.getCorner_radius();
        return Gallery.a(gallery, listM256redactElements, corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Gallery gallery = (Gallery) obj;
        reverseProtoWriter.writeBytes(gallery.unknownFields());
        if (gallery.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 6, gallery.getCorner_radius());
        }
        if (!Intrinsics.e(gallery.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, gallery.getTheme());
        }
        MediaCard.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, gallery.getMedia_cards());
        if (!Intrinsics.e(gallery.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, gallery.getRestaurant_name());
        }
        if (!Intrinsics.e(gallery.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, gallery.getDescription());
        }
        if (Intrinsics.e(gallery.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, gallery.getTitle());
    }
}
