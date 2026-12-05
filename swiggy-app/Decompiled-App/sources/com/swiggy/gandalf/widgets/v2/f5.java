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
public final class f5 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26824a;

    public f5(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.Crouton", syntax, (Object) null, "swiggy/gandalf/widgets/v2/crouton.proto");
        this.f26824a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(10));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Crouton(strDecode, strDecode2, strDecode3, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26824a.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Crouton crouton = (Crouton) obj;
        if (!Intrinsics.e(crouton.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, crouton.getText());
        }
        if (!Intrinsics.e(crouton.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, crouton.getTitle());
        }
        if (!Intrinsics.e(crouton.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, crouton.getImage_id());
        }
        ((ProtoAdapter) this.f26824a.getF87262a()).encodeWithTag(protoWriter, 4, crouton.getMeta_info());
        protoWriter.writeBytes(crouton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Crouton crouton = (Crouton) obj;
        int iE = crouton.unknownFields().e();
        if (!Intrinsics.e(crouton.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, crouton.getText());
        }
        if (!Intrinsics.e(crouton.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, crouton.getTitle());
        }
        if (!Intrinsics.e(crouton.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, crouton.getImage_id());
        }
        return ((ProtoAdapter) this.f26824a.getF87262a()).encodedSizeWithTag(4, crouton.getMeta_info()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Crouton.a((Crouton) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Crouton crouton = (Crouton) obj;
        reverseProtoWriter.writeBytes(crouton.unknownFields());
        ((ProtoAdapter) this.f26824a.getF87262a()).encodeWithTag(reverseProtoWriter, 4, crouton.getMeta_info());
        if (!Intrinsics.e(crouton.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, crouton.getImage_id());
        }
        if (!Intrinsics.e(crouton.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, crouton.getTitle());
        }
        if (Intrinsics.e(crouton.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, crouton.getText());
    }
}
