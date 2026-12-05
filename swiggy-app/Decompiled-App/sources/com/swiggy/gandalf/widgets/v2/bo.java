package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tab.Badge(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tab.Badge badge = (Tab.Badge) obj;
        if (!Intrinsics.e(badge.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, badge.getIcon_url());
        }
        if (!Intrinsics.e(badge.getSelected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, badge.getSelected_bg_color());
        }
        if (!Intrinsics.e(badge.getUnselected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, badge.getUnselected_bg_color());
        }
        if (!Intrinsics.e(badge.getSelected_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, badge.getSelected_icon_color());
        }
        if (!Intrinsics.e(badge.getUnselected_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, badge.getUnselected_icon_color());
        }
        protoWriter.writeBytes(badge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tab.Badge badge = (Tab.Badge) obj;
        int iE = badge.unknownFields().e();
        if (!Intrinsics.e(badge.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, badge.getIcon_url());
        }
        if (!Intrinsics.e(badge.getSelected_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, badge.getSelected_bg_color());
        }
        if (!Intrinsics.e(badge.getUnselected_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, badge.getUnselected_bg_color());
        }
        if (!Intrinsics.e(badge.getSelected_icon_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, badge.getSelected_icon_color());
        }
        return !Intrinsics.e(badge.getUnselected_icon_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, badge.getUnselected_icon_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Tab.Badge.a((Tab.Badge) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tab.Badge badge = (Tab.Badge) obj;
        reverseProtoWriter.writeBytes(badge.unknownFields());
        if (!Intrinsics.e(badge.getUnselected_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, badge.getUnselected_icon_color());
        }
        if (!Intrinsics.e(badge.getSelected_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, badge.getSelected_icon_color());
        }
        if (!Intrinsics.e(badge.getUnselected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, badge.getUnselected_bg_color());
        }
        if (!Intrinsics.e(badge.getSelected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, badge.getSelected_bg_color());
        }
        if (Intrinsics.e(badge.getIcon_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, badge.getIcon_url());
    }
}
