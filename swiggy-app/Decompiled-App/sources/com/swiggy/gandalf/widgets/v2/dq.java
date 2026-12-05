package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackToolbarWidget.HamburgerMenu(arrayList, strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ActionableInfoItem.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackToolbarWidget.HamburgerMenu hamburgerMenu = (TrackToolbarWidget.HamburgerMenu) obj;
        ActionableInfoItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, hamburgerMenu.getAction_item());
        if (!Intrinsics.e(hamburgerMenu.getSeparator_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, hamburgerMenu.getSeparator_color());
        }
        if (!Intrinsics.e(hamburgerMenu.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, hamburgerMenu.getBackground_color());
        }
        if (!Intrinsics.e(hamburgerMenu.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, hamburgerMenu.getImage_id());
        }
        if (!Intrinsics.e(hamburgerMenu.getDark_mode_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, hamburgerMenu.getDark_mode_image_id());
        }
        protoWriter.writeBytes(hamburgerMenu.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackToolbarWidget.HamburgerMenu hamburgerMenu = (TrackToolbarWidget.HamburgerMenu) obj;
        int iEncodedSizeWithTag = ActionableInfoItem.ADAPTER.asRepeated().encodedSizeWithTag(1, hamburgerMenu.getAction_item()) + hamburgerMenu.unknownFields().e();
        if (!Intrinsics.e(hamburgerMenu.getSeparator_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, hamburgerMenu.getSeparator_color());
        }
        if (!Intrinsics.e(hamburgerMenu.getBackground_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, hamburgerMenu.getBackground_color());
        }
        if (!Intrinsics.e(hamburgerMenu.getImage_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, hamburgerMenu.getImage_id());
        }
        return !Intrinsics.e(hamburgerMenu.getDark_mode_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, hamburgerMenu.getDark_mode_image_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackToolbarWidget.HamburgerMenu hamburgerMenu = (TrackToolbarWidget.HamburgerMenu) obj;
        return TrackToolbarWidget.HamburgerMenu.a(hamburgerMenu, Internal.m256redactElements(hamburgerMenu.getAction_item(), ActionableInfoItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackToolbarWidget.HamburgerMenu hamburgerMenu = (TrackToolbarWidget.HamburgerMenu) obj;
        reverseProtoWriter.writeBytes(hamburgerMenu.unknownFields());
        if (!Intrinsics.e(hamburgerMenu.getDark_mode_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, hamburgerMenu.getDark_mode_image_id());
        }
        if (!Intrinsics.e(hamburgerMenu.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, hamburgerMenu.getImage_id());
        }
        if (!Intrinsics.e(hamburgerMenu.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, hamburgerMenu.getBackground_color());
        }
        if (!Intrinsics.e(hamburgerMenu.getSeparator_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, hamburgerMenu.getSeparator_color());
        }
        ActionableInfoItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, hamburgerMenu.getAction_item());
    }
}
