package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dc extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27136a;

    public dc(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetOffer", syntax, (Object) null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
        this.f27136a = LazyKt.lazy(new cp(29));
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
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetOffer(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, linkedHashMap, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27136a.getF87262a()).decode(protoReader));
                    break;
                case 8:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetOffer stackedWidgetOffer = (StackedWidgetOffer) obj;
        if (!Intrinsics.e(stackedWidgetOffer.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetOffer.getId());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetOffer.getValue_());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedWidgetOffer.getType());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stackedWidgetOffer.getTitle());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, stackedWidgetOffer.getSubtitle());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getSlot_str(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, stackedWidgetOffer.getSlot_str());
        }
        ((ProtoAdapter) this.f27136a.getF87262a()).encodeWithTag(protoWriter, 7, stackedWidgetOffer.getMeta());
        if (!Intrinsics.e(stackedWidgetOffer.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, stackedWidgetOffer.getTheme());
        }
        protoWriter.writeBytes(stackedWidgetOffer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOffer stackedWidgetOffer = (StackedWidgetOffer) obj;
        int iE = stackedWidgetOffer.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetOffer.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetOffer.getId());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetOffer.getValue_());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stackedWidgetOffer.getType());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, stackedWidgetOffer.getTitle());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, stackedWidgetOffer.getSubtitle());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getSlot_str(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, stackedWidgetOffer.getSlot_str());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27136a.getF87262a()).encodedSizeWithTag(7, stackedWidgetOffer.getMeta()) + iE;
        return !Intrinsics.e(stackedWidgetOffer.getTheme(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, stackedWidgetOffer.getTheme()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StackedWidgetOffer.a((StackedWidgetOffer) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOffer stackedWidgetOffer = (StackedWidgetOffer) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOffer.unknownFields());
        if (!Intrinsics.e(stackedWidgetOffer.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, stackedWidgetOffer.getTheme());
        }
        ((ProtoAdapter) this.f27136a.getF87262a()).encodeWithTag(reverseProtoWriter, 7, stackedWidgetOffer.getMeta());
        if (!Intrinsics.e(stackedWidgetOffer.getSlot_str(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, stackedWidgetOffer.getSlot_str());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, stackedWidgetOffer.getSubtitle());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, stackedWidgetOffer.getTitle());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedWidgetOffer.getType());
        }
        if (!Intrinsics.e(stackedWidgetOffer.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOffer.getValue_());
        }
        if (Intrinsics.e(stackedWidgetOffer.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetOffer.getId());
    }
}
