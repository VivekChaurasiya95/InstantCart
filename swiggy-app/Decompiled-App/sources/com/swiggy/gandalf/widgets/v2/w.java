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
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AnimationConfig.AnimationType animationTypeDecode = AnimationConfig.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE;
        AnimationConfig.Interpolator interpolatorDecode = AnimationConfig.Interpolator.INTERPOLATOR_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        while (true) {
            AnimationConfig.Interpolator interpolator = interpolatorDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new AnimationConfig(animationTypeDecode, iIntValue, iIntValue2, interpolator, iIntValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        animationTypeDecode = AnimationConfig.AnimationType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 2) {
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                } else if (iNextTag == 3) {
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                } else if (iNextTag == 4) {
                    try {
                        interpolatorDecode = AnimationConfig.Interpolator.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else if (iNextTag != 5) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AnimationConfig animationConfig = (AnimationConfig) obj;
        if (!Intrinsics.e(animationConfig.getType(), AnimationConfig.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            AnimationConfig.AnimationType.ADAPTER.encodeWithTag(protoWriter, 1, animationConfig.getType());
        }
        if (animationConfig.getStart_delay() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(animationConfig.getStart_delay()));
        }
        if (animationConfig.getDuration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(animationConfig.getDuration()));
        }
        if (!Intrinsics.e(animationConfig.getInterpolator(), AnimationConfig.Interpolator.INTERPOLATOR_INVALID.INSTANCE)) {
            AnimationConfig.Interpolator.ADAPTER.encodeWithTag(protoWriter, 4, animationConfig.getInterpolator());
        }
        if (animationConfig.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(animationConfig.getFrequency_capping()));
        }
        protoWriter.writeBytes(animationConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AnimationConfig animationConfig = (AnimationConfig) obj;
        int iE = animationConfig.unknownFields().e();
        if (!Intrinsics.e(animationConfig.getType(), AnimationConfig.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            iE += AnimationConfig.AnimationType.ADAPTER.encodedSizeWithTag(1, animationConfig.getType());
        }
        if (animationConfig.getStart_delay() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(animationConfig.getStart_delay()));
        }
        if (animationConfig.getDuration() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(animationConfig.getDuration()));
        }
        if (!Intrinsics.e(animationConfig.getInterpolator(), AnimationConfig.Interpolator.INTERPOLATOR_INVALID.INSTANCE)) {
            iE += AnimationConfig.Interpolator.ADAPTER.encodedSizeWithTag(4, animationConfig.getInterpolator());
        }
        return animationConfig.getFrequency_capping() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(animationConfig.getFrequency_capping())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AnimationConfig.a((AnimationConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AnimationConfig animationConfig = (AnimationConfig) obj;
        reverseProtoWriter.writeBytes(animationConfig.unknownFields());
        if (animationConfig.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(animationConfig.getFrequency_capping()));
        }
        if (!Intrinsics.e(animationConfig.getInterpolator(), AnimationConfig.Interpolator.INTERPOLATOR_INVALID.INSTANCE)) {
            AnimationConfig.Interpolator.ADAPTER.encodeWithTag(reverseProtoWriter, 4, animationConfig.getInterpolator());
        }
        if (animationConfig.getDuration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(animationConfig.getDuration()));
        }
        if (animationConfig.getStart_delay() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(animationConfig.getStart_delay()));
        }
        if (Intrinsics.e(animationConfig.getType(), AnimationConfig.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            return;
        }
        AnimationConfig.AnimationType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, animationConfig.getType());
    }
}
