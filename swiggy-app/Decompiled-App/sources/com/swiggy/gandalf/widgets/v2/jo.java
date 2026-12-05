package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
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
public final class jo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        Tag.DisplayType displayTypeDecode = Tag.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        AnimationConfig animationConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tag(arrayList, displayTypeDecode, animationConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Tag.TagItem.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                try {
                    displayTypeDecode = Tag.DisplayType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tag tag = (Tag) obj;
        Tag.TagItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, tag.getItems());
        if (!Intrinsics.e(tag.getDisplay_type(), Tag.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            Tag.DisplayType.ADAPTER.encodeWithTag(protoWriter, 2, tag.getDisplay_type());
        }
        if (tag.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 4, tag.getAnimation_config());
        }
        protoWriter.writeBytes(tag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tag tag = (Tag) obj;
        int iEncodedSizeWithTag = Tag.TagItem.ADAPTER.asRepeated().encodedSizeWithTag(1, tag.getItems()) + tag.unknownFields().e();
        if (!Intrinsics.e(tag.getDisplay_type(), Tag.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += Tag.DisplayType.ADAPTER.encodedSizeWithTag(2, tag.getDisplay_type());
        }
        return tag.getAnimation_config() != null ? AnimationConfig.ADAPTER.encodedSizeWithTag(4, tag.getAnimation_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Tag tag = (Tag) obj;
        List listM256redactElements = Internal.m256redactElements(tag.getItems(), Tag.TagItem.ADAPTER);
        AnimationConfig animation_config = tag.getAnimation_config();
        return Tag.a(tag, listM256redactElements, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tag tag = (Tag) obj;
        reverseProtoWriter.writeBytes(tag.unknownFields());
        if (tag.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tag.getAnimation_config());
        }
        if (!Intrinsics.e(tag.getDisplay_type(), Tag.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            Tag.DisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tag.getDisplay_type());
        }
        Tag.TagItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, tag.getItems());
    }
}
