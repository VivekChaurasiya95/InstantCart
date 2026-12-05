package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        Badge.Shape shapeDecode = Badge.Shape.SHAPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Badge.Icon iconDecode = null;
        AnimationConfig animationConfigDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Badge(strDecode3, strDecode, strDecode2, iconDecode, animationConfigDecode, arrayList, shapeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    iconDecode = Badge.Icon.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 7:
                    try {
                        shapeDecode = Badge.Shape.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Badge badge = (Badge) obj;
        if (!Intrinsics.e(badge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, badge.getText_color());
        }
        if (badge.getIcon() != null) {
            Badge.Icon.ADAPTER.encodeWithTag(protoWriter, 4, badge.getIcon());
        }
        if (badge.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 5, badge.getAnimation_config());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 6, badge.getBorder_gradient());
        if (!Intrinsics.e(badge.getShape(), Badge.Shape.SHAPE_INVALID.INSTANCE)) {
            Badge.Shape.ADAPTER.encodeWithTag(protoWriter, 7, badge.getShape());
        }
        protoWriter.writeBytes(badge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Badge badge = (Badge) obj;
        int iE = badge.unknownFields().e();
        if (!Intrinsics.e(badge.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, badge.getText_color());
        }
        if (badge.getIcon() != null) {
            iE += Badge.Icon.ADAPTER.encodedSizeWithTag(4, badge.getIcon());
        }
        if (badge.getAnimation_config() != null) {
            iE += AnimationConfig.ADAPTER.encodedSizeWithTag(5, badge.getAnimation_config());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(6, badge.getBorder_gradient()) + iE;
        return !Intrinsics.e(badge.getShape(), Badge.Shape.SHAPE_INVALID.INSTANCE) ? Badge.Shape.ADAPTER.encodedSizeWithTag(7, badge.getShape()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Badge badge = (Badge) obj;
        Badge.Icon icon = badge.getIcon();
        Badge.Icon iconRedact = icon != null ? Badge.Icon.ADAPTER.redact(icon) : null;
        AnimationConfig animation_config = badge.getAnimation_config();
        return Badge.a(badge, iconRedact, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Badge badge = (Badge) obj;
        reverseProtoWriter.writeBytes(badge.unknownFields());
        if (!Intrinsics.e(badge.getShape(), Badge.Shape.SHAPE_INVALID.INSTANCE)) {
            Badge.Shape.ADAPTER.encodeWithTag(reverseProtoWriter, 7, badge.getShape());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, badge.getBorder_gradient());
        if (badge.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, badge.getAnimation_config());
        }
        if (badge.getIcon() != null) {
            Badge.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 4, badge.getIcon());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, badge.getText_color());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, badge.getBackground_color());
        }
        if (Intrinsics.e(badge.getText(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, badge.getText());
    }
}
