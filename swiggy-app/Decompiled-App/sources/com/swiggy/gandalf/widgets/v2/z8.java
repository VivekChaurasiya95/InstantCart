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
public final class z8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        GlobalAutoSuggestion.Badge.BadgeType badgeTypeDecode = GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalAutoSuggestion.Badge(badgeTypeDecode, strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    badgeTypeDecode = GlobalAutoSuggestion.Badge.BadgeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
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
        GlobalAutoSuggestion.Badge badge = (GlobalAutoSuggestion.Badge) obj;
        if (!Intrinsics.e(badge.getType(), GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            GlobalAutoSuggestion.Badge.BadgeType.ADAPTER.encodeWithTag(protoWriter, 1, badge.getType());
        }
        if (!Intrinsics.e(badge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, badge.getText_color());
        }
        if (!Intrinsics.e(badge.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, badge.getIcon());
        }
        protoWriter.writeBytes(badge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalAutoSuggestion.Badge badge = (GlobalAutoSuggestion.Badge) obj;
        int iE = badge.unknownFields().e();
        if (!Intrinsics.e(badge.getType(), GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            iE += GlobalAutoSuggestion.Badge.BadgeType.ADAPTER.encodedSizeWithTag(1, badge.getType());
        }
        if (!Intrinsics.e(badge.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, badge.getText_color());
        }
        return !Intrinsics.e(badge.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, badge.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GlobalAutoSuggestion.Badge.a((GlobalAutoSuggestion.Badge) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalAutoSuggestion.Badge badge = (GlobalAutoSuggestion.Badge) obj;
        reverseProtoWriter.writeBytes(badge.unknownFields());
        if (!Intrinsics.e(badge.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, badge.getIcon());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, badge.getText_color());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, badge.getText());
        }
        if (Intrinsics.e(badge.getType(), GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        GlobalAutoSuggestion.Badge.BadgeType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, badge.getType());
    }
}
