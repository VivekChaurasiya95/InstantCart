package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        com.swiggy.gandalf.widgets.v2.ThemeType themeTypeDecode = com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            com.swiggy.gandalf.widgets.v2.ThemeType themeType = themeTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new MastheadPresentation(strDecode, creativeTypeDecode, strDecode2, strDecode3, themeType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 4) {
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag != 5) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    try {
                        themeTypeDecode = com.swiggy.gandalf.widgets.v2.ThemeType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MastheadPresentation mastheadPresentation = (MastheadPresentation) obj;
        if (!Intrinsics.e(mastheadPresentation.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mastheadPresentation.getCreative_id());
        }
        if (!Intrinsics.e(mastheadPresentation.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 2, mastheadPresentation.getCreative_type());
        }
        if (!Intrinsics.e(mastheadPresentation.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, mastheadPresentation.getThumbnail());
        }
        if (!Intrinsics.e(mastheadPresentation.getDuration(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, mastheadPresentation.getDuration());
        }
        if (!Intrinsics.e(mastheadPresentation.getTheme(), com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            com.swiggy.gandalf.widgets.v2.ThemeType.ADAPTER.encodeWithTag(protoWriter, 5, mastheadPresentation.getTheme());
        }
        protoWriter.writeBytes(mastheadPresentation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MastheadPresentation mastheadPresentation = (MastheadPresentation) obj;
        int iE = mastheadPresentation.unknownFields().e();
        if (!Intrinsics.e(mastheadPresentation.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mastheadPresentation.getCreative_id());
        }
        if (!Intrinsics.e(mastheadPresentation.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(2, mastheadPresentation.getCreative_type());
        }
        if (!Intrinsics.e(mastheadPresentation.getThumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, mastheadPresentation.getThumbnail());
        }
        if (!Intrinsics.e(mastheadPresentation.getDuration(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, mastheadPresentation.getDuration());
        }
        return !Intrinsics.e(mastheadPresentation.getTheme(), com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_INVALID.INSTANCE) ? com.swiggy.gandalf.widgets.v2.ThemeType.ADAPTER.encodedSizeWithTag(5, mastheadPresentation.getTheme()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MastheadPresentation.a((MastheadPresentation) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MastheadPresentation mastheadPresentation = (MastheadPresentation) obj;
        reverseProtoWriter.writeBytes(mastheadPresentation.unknownFields());
        if (!Intrinsics.e(mastheadPresentation.getTheme(), com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            com.swiggy.gandalf.widgets.v2.ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, mastheadPresentation.getTheme());
        }
        if (!Intrinsics.e(mastheadPresentation.getDuration(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, mastheadPresentation.getDuration());
        }
        if (!Intrinsics.e(mastheadPresentation.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, mastheadPresentation.getThumbnail());
        }
        if (!Intrinsics.e(mastheadPresentation.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mastheadPresentation.getCreative_type());
        }
        if (Intrinsics.e(mastheadPresentation.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mastheadPresentation.getCreative_id());
    }
}
