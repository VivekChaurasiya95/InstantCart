package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Badge;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Badge badgeDecode = null;
        AnimationConfig animationConfigDecode = null;
        String strDecode = "";
        TextInfo textInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityShortInfo.Callout(badgeDecode, textInfoDecode, strDecode, animationConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                badgeDecode = Badge.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo.Callout callout = (EntityShortInfo.Callout) obj;
        if (callout.getBadge() != null) {
            Badge.ADAPTER.encodeWithTag(protoWriter, 1, callout.getBadge());
        }
        if (callout.getInfo() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, callout.getInfo());
        }
        if (!Intrinsics.e(callout.getBackground(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, callout.getBackground());
        }
        if (callout.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 4, callout.getAnimation_config());
        }
        protoWriter.writeBytes(callout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo.Callout callout = (EntityShortInfo.Callout) obj;
        int iE = callout.unknownFields().e();
        if (callout.getBadge() != null) {
            iE += Badge.ADAPTER.encodedSizeWithTag(1, callout.getBadge());
        }
        if (callout.getInfo() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, callout.getInfo());
        }
        if (!Intrinsics.e(callout.getBackground(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, callout.getBackground());
        }
        return callout.getAnimation_config() != null ? AnimationConfig.ADAPTER.encodedSizeWithTag(4, callout.getAnimation_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityShortInfo.Callout callout = (EntityShortInfo.Callout) obj;
        Badge badge = callout.getBadge();
        Badge badgeRedact = badge != null ? Badge.ADAPTER.redact(badge) : null;
        TextInfo info = callout.getInfo();
        TextInfo textInfoRedact = info != null ? TextInfo.ADAPTER.redact(info) : null;
        AnimationConfig animation_config = callout.getAnimation_config();
        return EntityShortInfo.Callout.a(callout, badgeRedact, textInfoRedact, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo.Callout callout = (EntityShortInfo.Callout) obj;
        reverseProtoWriter.writeBytes(callout.unknownFields());
        if (callout.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, callout.getAnimation_config());
        }
        if (!Intrinsics.e(callout.getBackground(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, callout.getBackground());
        }
        if (callout.getInfo() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, callout.getInfo());
        }
        if (callout.getBadge() != null) {
            Badge.ADAPTER.encodeWithTag(reverseProtoWriter, 1, callout.getBadge());
        }
    }
}
