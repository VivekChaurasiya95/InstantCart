package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Style;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Layout.CornerRadius cornerRadiusDecode = null;
        AnimationConfig animationConfigDecode = null;
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityShortInfo.EntityInfoStyle(strDecode, cornerRadiusDecode, animationConfigDecode, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo.EntityInfoStyle entityInfoStyle = (EntityShortInfo.EntityInfoStyle) obj;
        if (!Intrinsics.e(entityInfoStyle.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityInfoStyle.getBackground_colour());
        }
        if (entityInfoStyle.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 2, entityInfoStyle.getCorner_radius());
        }
        if (entityInfoStyle.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 3, entityInfoStyle.getAnimation_config());
        }
        if (entityInfoStyle.getDimension() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, entityInfoStyle.getDimension());
        }
        protoWriter.writeBytes(entityInfoStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo.EntityInfoStyle entityInfoStyle = (EntityShortInfo.EntityInfoStyle) obj;
        int iE = entityInfoStyle.unknownFields().e();
        if (!Intrinsics.e(entityInfoStyle.getBackground_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityInfoStyle.getBackground_colour());
        }
        if (entityInfoStyle.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(2, entityInfoStyle.getCorner_radius());
        }
        if (entityInfoStyle.getAnimation_config() != null) {
            iE += AnimationConfig.ADAPTER.encodedSizeWithTag(3, entityInfoStyle.getAnimation_config());
        }
        return entityInfoStyle.getDimension() != null ? Style.ADAPTER.encodedSizeWithTag(4, entityInfoStyle.getDimension()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityShortInfo.EntityInfoStyle entityInfoStyle = (EntityShortInfo.EntityInfoStyle) obj;
        Layout.CornerRadius corner_radius = entityInfoStyle.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        AnimationConfig animation_config = entityInfoStyle.getAnimation_config();
        AnimationConfig animationConfigRedact = animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null;
        Style dimension = entityInfoStyle.getDimension();
        return EntityShortInfo.EntityInfoStyle.a(entityInfoStyle, cornerRadiusRedact, animationConfigRedact, dimension != null ? Style.ADAPTER.redact(dimension) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo.EntityInfoStyle entityInfoStyle = (EntityShortInfo.EntityInfoStyle) obj;
        reverseProtoWriter.writeBytes(entityInfoStyle.unknownFields());
        if (entityInfoStyle.getDimension() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, entityInfoStyle.getDimension());
        }
        if (entityInfoStyle.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, entityInfoStyle.getAnimation_config());
        }
        if (entityInfoStyle.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityInfoStyle.getCorner_radius());
        }
        if (Intrinsics.e(entityInfoStyle.getBackground_colour(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityInfoStyle.getBackground_colour());
    }
}
