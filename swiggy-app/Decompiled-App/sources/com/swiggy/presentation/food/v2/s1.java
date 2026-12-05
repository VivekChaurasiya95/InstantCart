package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s1 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27142a;
    public final Lazy b;

    public s1(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.CrossSellPerItem", syntax, (Object) null, "swiggy/presentation/food/v2/item_cross_sell.proto");
        this.f27142a = LazyKt.lazy(new cp(19));
        this.b = LazyKt.lazy(new cp(20));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CrossSellPerItem(linkedHashMap, linkedHashMap2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27142a.getF87262a()).decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CrossSellPerItem crossSellPerItem = (CrossSellPerItem) obj;
        ((ProtoAdapter) this.f27142a.getF87262a()).encodeWithTag(protoWriter, 1, crossSellPerItem.getCross_sell_map());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, 2, crossSellPerItem.getEnriched_items_map());
        protoWriter.writeBytes(crossSellPerItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CrossSellPerItem crossSellPerItem = (CrossSellPerItem) obj;
        return ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(2, crossSellPerItem.getEnriched_items_map()) + ((ProtoAdapter) this.f27142a.getF87262a()).encodedSizeWithTag(1, crossSellPerItem.getCross_sell_map()) + crossSellPerItem.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CrossSellPerItem crossSellPerItem = (CrossSellPerItem) obj;
        return new CrossSellPerItem(Internal.m257redactElements(crossSellPerItem.getCross_sell_map(), RawCrossSellItems.ADAPTER), Internal.m257redactElements(crossSellPerItem.getEnriched_items_map(), EnrichedItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CrossSellPerItem crossSellPerItem = (CrossSellPerItem) obj;
        reverseProtoWriter.writeBytes(crossSellPerItem.unknownFields());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, 2, crossSellPerItem.getEnriched_items_map());
        ((ProtoAdapter) this.f27142a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, crossSellPerItem.getCross_sell_map());
    }
}
