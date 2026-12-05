package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26839a;

    public s(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.Analytics", syntax, (Object) null, "swiggy/gandalf/widgets/v2/analytics.proto");
        this.f26839a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(8));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        int iIntValue = 0;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Analytics(strDecode, strDecode6, strDecode2, strDecode3, strDecode4, strDecode5, linkedHashMap, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26839a.getF87262a()).decode(protoReader));
                    break;
                case 8:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Analytics analytics = (Analytics) obj;
        if (!Intrinsics.e(analytics.getScreen_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, analytics.getScreen_name());
        }
        if (!Intrinsics.e(analytics.getContext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, analytics.getContext());
        }
        if (!Intrinsics.e(analytics.getObject_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, analytics.getObject_value());
        }
        if (!Intrinsics.e(analytics.getImpression_object_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, analytics.getImpression_object_name());
        }
        if (!Intrinsics.e(analytics.getClick_object_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, analytics.getClick_object_name());
        }
        if (!Intrinsics.e(analytics.getAttribution_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, analytics.getAttribution_context());
        }
        ((ProtoAdapter) this.f26839a.getF87262a()).encodeWithTag(protoWriter, 7, analytics.getExtra_fields());
        if (analytics.getPosition() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(analytics.getPosition()));
        }
        protoWriter.writeBytes(analytics.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Analytics analytics = (Analytics) obj;
        int iE = analytics.unknownFields().e();
        if (!Intrinsics.e(analytics.getScreen_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, analytics.getScreen_name());
        }
        if (!Intrinsics.e(analytics.getContext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, analytics.getContext());
        }
        if (!Intrinsics.e(analytics.getObject_value(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, analytics.getObject_value());
        }
        if (!Intrinsics.e(analytics.getImpression_object_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, analytics.getImpression_object_name());
        }
        if (!Intrinsics.e(analytics.getClick_object_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, analytics.getClick_object_name());
        }
        if (!Intrinsics.e(analytics.getAttribution_context(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, analytics.getAttribution_context());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26839a.getF87262a()).encodedSizeWithTag(7, analytics.getExtra_fields()) + iE;
        return analytics.getPosition() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(analytics.getPosition())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Analytics.a((Analytics) obj, ByteString.f88811d, 255);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Analytics analytics = (Analytics) obj;
        reverseProtoWriter.writeBytes(analytics.unknownFields());
        if (analytics.getPosition() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(analytics.getPosition()));
        }
        ((ProtoAdapter) this.f26839a.getF87262a()).encodeWithTag(reverseProtoWriter, 7, analytics.getExtra_fields());
        if (!Intrinsics.e(analytics.getAttribution_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, analytics.getAttribution_context());
        }
        if (!Intrinsics.e(analytics.getClick_object_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, analytics.getClick_object_name());
        }
        if (!Intrinsics.e(analytics.getImpression_object_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, analytics.getImpression_object_name());
        }
        if (!Intrinsics.e(analytics.getObject_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, analytics.getObject_value());
        }
        if (!Intrinsics.e(analytics.getContext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, analytics.getContext());
        }
        if (Intrinsics.e(analytics.getScreen_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, analytics.getScreen_name());
    }
}
