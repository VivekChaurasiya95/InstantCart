package com.swiggy.pos.service.grpc.v1;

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
public final class j extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27039a;
    public final Lazy b;

    public j(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.pos.service.grpc.v1.Button", syntax, (Object) null, "swiggy/pos/service/grpc/v1/track_order.proto");
        this.f27039a = LazyKt.lazy(new cp(6));
        this.b = LazyKt.lazy(new cp(7));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ActionType actionTypeDecode = ActionType.ACTION_TYPE_INVALID.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ButtonType.BUTTON_TYPE_INVALID button_type_invalid = ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        ButtonType buttonTypeDecode = button_type_invalid;
        while (true) {
            ActionType actionType = actionTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new Button(zBooleanValue, actionType, strDecode, linkedHashMap, buttonTypeDecode, linkedHashMap2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        break;
                    case 2:
                        try {
                            actionTypeDecode = ActionType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 3:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27039a.getF87262a()).decode(protoReader));
                        break;
                    case 5:
                        try {
                            buttonTypeDecode = ButtonType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 6:
                        linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
                        break;
                    case 7:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Button button = (Button) obj;
        if (button.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(button.getIs_enabled()));
        }
        if (!Intrinsics.e(button.getAction(), ActionType.ACTION_TYPE_INVALID.INSTANCE)) {
            ActionType.ADAPTER.encodeWithTag(protoWriter, 2, button.getAction());
        }
        if (!Intrinsics.e(button.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, button.getText());
        }
        ((ProtoAdapter) this.f27039a.getF87262a()).encodeWithTag(protoWriter, 4, button.getCss_properties());
        if (!Intrinsics.e(button.getType(), ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            ButtonType.ADAPTER.encodeWithTag(protoWriter, 5, button.getType());
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, 6, button.getMeta());
        if (!Intrinsics.e(button.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, button.getIcon());
        }
        protoWriter.writeBytes(button.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Button button = (Button) obj;
        int iE = button.unknownFields().e();
        if (button.getIs_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(button.getIs_enabled()));
        }
        if (!Intrinsics.e(button.getAction(), ActionType.ACTION_TYPE_INVALID.INSTANCE)) {
            iE += ActionType.ADAPTER.encodedSizeWithTag(2, button.getAction());
        }
        if (!Intrinsics.e(button.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, button.getText());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27039a.getF87262a()).encodedSizeWithTag(4, button.getCss_properties()) + iE;
        if (!Intrinsics.e(button.getType(), ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ButtonType.ADAPTER.encodedSizeWithTag(5, button.getType());
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(6, button.getMeta()) + iEncodedSizeWithTag;
        return !Intrinsics.e(button.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, button.getIcon()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Button.a((Button) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Button button = (Button) obj;
        reverseProtoWriter.writeBytes(button.unknownFields());
        if (!Intrinsics.e(button.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, button.getIcon());
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, 6, button.getMeta());
        if (!Intrinsics.e(button.getType(), ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            ButtonType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, button.getType());
        }
        ((ProtoAdapter) this.f27039a.getF87262a()).encodeWithTag(reverseProtoWriter, 4, button.getCss_properties());
        if (!Intrinsics.e(button.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, button.getText());
        }
        if (!Intrinsics.e(button.getAction(), ActionType.ACTION_TYPE_INVALID.INSTANCE)) {
            ActionType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, button.getAction());
        }
        if (button.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(button.getIs_enabled()));
        }
    }
}
