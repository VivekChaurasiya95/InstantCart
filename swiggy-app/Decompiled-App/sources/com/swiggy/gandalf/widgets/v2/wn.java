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
public final class wn extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26842a;

    public wn(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.SvgConfig", syntax, (Object) null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
        this.f26842a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(29));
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
                return new SvgConfig(strDecode, linkedHashMap, viewConfigDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26842a.getF87262a()).decode(protoReader));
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
        SvgConfig svgConfig = (SvgConfig) obj;
        if (!Intrinsics.e(svgConfig.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, svgConfig.getUrl());
        }
        ((ProtoAdapter) this.f26842a.getF87262a()).encodeWithTag(protoWriter, 2, svgConfig.getMeta_info());
        if (svgConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 3, svgConfig.getView_config());
        }
        if (!Intrinsics.e(svgConfig.getTint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, svgConfig.getTint_color());
        }
        protoWriter.writeBytes(svgConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SvgConfig svgConfig = (SvgConfig) obj;
        int iE = svgConfig.unknownFields().e();
        if (!Intrinsics.e(svgConfig.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, svgConfig.getUrl());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26842a.getF87262a()).encodedSizeWithTag(2, svgConfig.getMeta_info()) + iE;
        if (svgConfig.getView_config() != null) {
            iEncodedSizeWithTag += ViewConfig.ADAPTER.encodedSizeWithTag(3, svgConfig.getView_config());
        }
        return !Intrinsics.e(svgConfig.getTint_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, svgConfig.getTint_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SvgConfig svgConfig = (SvgConfig) obj;
        ViewConfig view_config = svgConfig.getView_config();
        return SvgConfig.a(svgConfig, view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SvgConfig svgConfig = (SvgConfig) obj;
        reverseProtoWriter.writeBytes(svgConfig.unknownFields());
        if (!Intrinsics.e(svgConfig.getTint_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, svgConfig.getTint_color());
        }
        if (svgConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, svgConfig.getView_config());
        }
        ((ProtoAdapter) this.f26842a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, svgConfig.getMeta_info());
        if (Intrinsics.e(svgConfig.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, svgConfig.getUrl());
    }
}
