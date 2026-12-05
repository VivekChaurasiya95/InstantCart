package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27042a;

    public y(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.pos.service.grpc.v1.NextBasedAction", syntax, (Object) null, "swiggy/pos/service/grpc/v1/track_order.proto");
        this.f27042a = LazyKt.lazy(new cp(10));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NextBasedAction(strDecode, strDecode4, strDecode2, zBooleanValue, strDecode3, arrayList, zBooleanValue2, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(Button.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 8:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27042a.getF87262a()).decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NextBasedAction nextBasedAction = (NextBasedAction) obj;
        if (!Intrinsics.e(nextBasedAction.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nextBasedAction.getType());
        }
        if (!Intrinsics.e(nextBasedAction.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nextBasedAction.getTitle());
        }
        if (!Intrinsics.e(nextBasedAction.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, nextBasedAction.getDescription());
        }
        if (nextBasedAction.getAsk_confirmation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(nextBasedAction.getAsk_confirmation()));
        }
        if (!Intrinsics.e(nextBasedAction.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, nextBasedAction.getIcon());
        }
        Button.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, nextBasedAction.getButtons());
        if (nextBasedAction.getIs_blocking()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(nextBasedAction.getIs_blocking()));
        }
        ((ProtoAdapter) this.f27042a.getF87262a()).encodeWithTag(protoWriter, 8, nextBasedAction.getMeta());
        protoWriter.writeBytes(nextBasedAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NextBasedAction nextBasedAction = (NextBasedAction) obj;
        int iE = nextBasedAction.unknownFields().e();
        if (!Intrinsics.e(nextBasedAction.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nextBasedAction.getType());
        }
        if (!Intrinsics.e(nextBasedAction.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nextBasedAction.getTitle());
        }
        if (!Intrinsics.e(nextBasedAction.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, nextBasedAction.getDescription());
        }
        if (nextBasedAction.getAsk_confirmation()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(nextBasedAction.getAsk_confirmation()));
        }
        if (!Intrinsics.e(nextBasedAction.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, nextBasedAction.getIcon());
        }
        int iEncodedSizeWithTag = Button.ADAPTER.asRepeated().encodedSizeWithTag(6, nextBasedAction.getButtons()) + iE;
        if (nextBasedAction.getIs_blocking()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(nextBasedAction.getIs_blocking()));
        }
        return ((ProtoAdapter) this.f27042a.getF87262a()).encodedSizeWithTag(8, nextBasedAction.getMeta()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NextBasedAction nextBasedAction = (NextBasedAction) obj;
        return NextBasedAction.copy$default(nextBasedAction, null, null, null, false, null, Internal.m256redactElements(nextBasedAction.getButtons(), Button.ADAPTER), false, null, ByteString.f88811d, 223, null);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NextBasedAction nextBasedAction = (NextBasedAction) obj;
        reverseProtoWriter.writeBytes(nextBasedAction.unknownFields());
        ((ProtoAdapter) this.f27042a.getF87262a()).encodeWithTag(reverseProtoWriter, 8, nextBasedAction.getMeta());
        if (nextBasedAction.getIs_blocking()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(nextBasedAction.getIs_blocking()));
        }
        Button.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, nextBasedAction.getButtons());
        if (!Intrinsics.e(nextBasedAction.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, nextBasedAction.getIcon());
        }
        if (nextBasedAction.getAsk_confirmation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(nextBasedAction.getAsk_confirmation()));
        }
        if (!Intrinsics.e(nextBasedAction.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, nextBasedAction.getDescription());
        }
        if (!Intrinsics.e(nextBasedAction.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nextBasedAction.getTitle());
        }
        if (Intrinsics.e(nextBasedAction.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nextBasedAction.getType());
    }
}
