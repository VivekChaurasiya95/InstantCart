package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w3 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27066a;

    public w3(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.dinersone.v1.TileCaptionSection", syntax, (Object) null, "swiggy/presentation/dinersone/v1/entity_tile.proto");
        this.f27066a = LazyKt.lazy(new cp(15));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        ContainerStyle containerStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TileCaptionSection(linkedHashMap, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27066a.getF87262a()).decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TileCaptionSection tileCaptionSection = (TileCaptionSection) obj;
        ((ProtoAdapter) this.f27066a.getF87262a()).encodeWithTag(protoWriter, 1, tileCaptionSection.getText_containers());
        if (tileCaptionSection.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 2, tileCaptionSection.getContainer_style());
        }
        protoWriter.writeBytes(tileCaptionSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TileCaptionSection tileCaptionSection = (TileCaptionSection) obj;
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27066a.getF87262a()).encodedSizeWithTag(1, tileCaptionSection.getText_containers()) + tileCaptionSection.unknownFields().e();
        return tileCaptionSection.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(2, tileCaptionSection.getContainer_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TileCaptionSection tileCaptionSection = (TileCaptionSection) obj;
        Map mapM257redactElements = Internal.m257redactElements(tileCaptionSection.getText_containers(), TextContainer.ADAPTER);
        ContainerStyle container_style = tileCaptionSection.getContainer_style();
        return new TileCaptionSection(mapM257redactElements, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TileCaptionSection tileCaptionSection = (TileCaptionSection) obj;
        reverseProtoWriter.writeBytes(tileCaptionSection.unknownFields());
        if (tileCaptionSection.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tileCaptionSection.getContainer_style());
        }
        ((ProtoAdapter) this.f27066a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, tileCaptionSection.getText_containers());
    }
}
