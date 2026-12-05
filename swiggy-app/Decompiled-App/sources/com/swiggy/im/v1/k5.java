package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k5 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26885a;

    public k5(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.im.v1.TabularCard", syntax, (Object) null, "swiggy/im/v1/tabular_card.proto");
        this.f26885a = LazyKt.lazy(new cp(2));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TabularCard(strDecode, linkedHashMap, zBooleanValue, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26885a.getF87262a()).decode(protoReader));
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TabularCard tabularCard = (TabularCard) obj;
        if (!Intrinsics.e(tabularCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tabularCard.getTitle());
        }
        ((ProtoAdapter) this.f26885a.getF87262a()).encodeWithTag(protoWriter, 2, tabularCard.getContent());
        if (tabularCard.getExpand()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(tabularCard.getExpand()));
        }
        if (tabularCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, tabularCard.getAnalytics());
        }
        protoWriter.writeBytes(tabularCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TabularCard tabularCard = (TabularCard) obj;
        int iE = tabularCard.unknownFields().e();
        if (!Intrinsics.e(tabularCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tabularCard.getTitle());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26885a.getF87262a()).encodedSizeWithTag(2, tabularCard.getContent()) + iE;
        if (tabularCard.getExpand()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(tabularCard.getExpand()));
        }
        return tabularCard.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, tabularCard.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TabularCard tabularCard = (TabularCard) obj;
        Map mapM257redactElements = Internal.m257redactElements(tabularCard.getContent(), Content.ADAPTER);
        Analytics analytics = tabularCard.getAnalytics();
        return TabularCard.a(tabularCard, mapM257redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TabularCard tabularCard = (TabularCard) obj;
        reverseProtoWriter.writeBytes(tabularCard.unknownFields());
        if (tabularCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, tabularCard.getAnalytics());
        }
        if (tabularCard.getExpand()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(tabularCard.getExpand()));
        }
        ((ProtoAdapter) this.f26885a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, tabularCard.getContent());
        if (Intrinsics.e(tabularCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tabularCard.getTitle());
    }
}
