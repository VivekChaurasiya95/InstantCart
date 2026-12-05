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
public final class ua extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26840a;

    public ua(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageConfig", syntax, (Object) null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
        this.f26840a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(14));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ViewConfig viewConfigDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageConfig(strDecode, linkedHashMap, viewConfigDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26840a.getF87262a()).decode(protoReader));
            } else if (iNextTag == 3) {
                viewConfigDecode = ViewConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageConfig imageConfig = (ImageConfig) obj;
        if (!Intrinsics.e(imageConfig.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageConfig.getUrl());
        }
        ((ProtoAdapter) this.f26840a.getF87262a()).encodeWithTag(protoWriter, 2, imageConfig.getImage_meta_info());
        if (imageConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 3, imageConfig.getView_config());
        }
        if (!Intrinsics.e(imageConfig.getTint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, imageConfig.getTint_color());
        }
        protoWriter.writeBytes(imageConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageConfig imageConfig = (ImageConfig) obj;
        int iE = imageConfig.unknownFields().e();
        if (!Intrinsics.e(imageConfig.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, imageConfig.getUrl());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26840a.getF87262a()).encodedSizeWithTag(2, imageConfig.getImage_meta_info()) + iE;
        if (imageConfig.getView_config() != null) {
            iEncodedSizeWithTag += ViewConfig.ADAPTER.encodedSizeWithTag(3, imageConfig.getView_config());
        }
        return !Intrinsics.e(imageConfig.getTint_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, imageConfig.getTint_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageConfig imageConfig = (ImageConfig) obj;
        ViewConfig view_config = imageConfig.getView_config();
        return ImageConfig.a(imageConfig, view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageConfig imageConfig = (ImageConfig) obj;
        reverseProtoWriter.writeBytes(imageConfig.unknownFields());
        if (!Intrinsics.e(imageConfig.getTint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, imageConfig.getTint_color());
        }
        if (imageConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, imageConfig.getView_config());
        }
        ((ProtoAdapter) this.f26840a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, imageConfig.getImage_meta_info());
        if (Intrinsics.e(imageConfig.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, imageConfig.getUrl());
    }
}
