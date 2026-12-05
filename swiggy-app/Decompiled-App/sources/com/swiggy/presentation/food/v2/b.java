package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AddButtonIcon addButtonIconDecode = AddButtonIcon.ADD_BUTTON_ICON_INVALID.INSTANCE;
        AddButtonActionType addButtonActionTypeDecode = AddButtonActionType.ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            AddButtonActionType addButtonActionType = addButtonActionTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new AddButtonConfiguration(strDecode, addButtonIconDecode, zBooleanValue, addButtonActionType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        addButtonIconDecode = AddButtonIcon.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                } else if (iNextTag != 4) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    try {
                        addButtonActionTypeDecode = AddButtonActionType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddButtonConfiguration addButtonConfiguration = (AddButtonConfiguration) obj;
        if (!Intrinsics.e(addButtonConfiguration.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addButtonConfiguration.getText());
        }
        if (!Intrinsics.e(addButtonConfiguration.getIcon(), AddButtonIcon.ADD_BUTTON_ICON_INVALID.INSTANCE)) {
            AddButtonIcon.ADAPTER.encodeWithTag(protoWriter, 2, addButtonConfiguration.getIcon());
        }
        if (addButtonConfiguration.getHidden()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(addButtonConfiguration.getHidden()));
        }
        if (!Intrinsics.e(addButtonConfiguration.getAction(), AddButtonActionType.ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE)) {
            AddButtonActionType.ADAPTER.encodeWithTag(protoWriter, 4, addButtonConfiguration.getAction());
        }
        protoWriter.writeBytes(addButtonConfiguration.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddButtonConfiguration addButtonConfiguration = (AddButtonConfiguration) obj;
        int iE = addButtonConfiguration.unknownFields().e();
        if (!Intrinsics.e(addButtonConfiguration.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addButtonConfiguration.getText());
        }
        if (!Intrinsics.e(addButtonConfiguration.getIcon(), AddButtonIcon.ADD_BUTTON_ICON_INVALID.INSTANCE)) {
            iE += AddButtonIcon.ADAPTER.encodedSizeWithTag(2, addButtonConfiguration.getIcon());
        }
        if (addButtonConfiguration.getHidden()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(addButtonConfiguration.getHidden()));
        }
        return !Intrinsics.e(addButtonConfiguration.getAction(), AddButtonActionType.ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE) ? AddButtonActionType.ADAPTER.encodedSizeWithTag(4, addButtonConfiguration.getAction()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddButtonConfiguration.a((AddButtonConfiguration) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddButtonConfiguration addButtonConfiguration = (AddButtonConfiguration) obj;
        reverseProtoWriter.writeBytes(addButtonConfiguration.unknownFields());
        if (!Intrinsics.e(addButtonConfiguration.getAction(), AddButtonActionType.ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE)) {
            AddButtonActionType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, addButtonConfiguration.getAction());
        }
        if (addButtonConfiguration.getHidden()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(addButtonConfiguration.getHidden()));
        }
        if (!Intrinsics.e(addButtonConfiguration.getIcon(), AddButtonIcon.ADD_BUTTON_ICON_INVALID.INSTANCE)) {
            AddButtonIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, addButtonConfiguration.getIcon());
        }
        if (Intrinsics.e(addButtonConfiguration.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, addButtonConfiguration.getText());
    }
}
