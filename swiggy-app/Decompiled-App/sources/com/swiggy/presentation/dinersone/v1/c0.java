package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Media;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = "";
        Media mediaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DigitalMenu(zBooleanValue, strDecode, strDecode3, mediaDecode, arrayList, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    mediaDecode = Media.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(Media.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DigitalMenu digitalMenu = (DigitalMenu) obj;
        if (digitalMenu.getIs_digital_menu_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(digitalMenu.getIs_digital_menu_enabled()));
        }
        if (!Intrinsics.e(digitalMenu.getRestaurant_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, digitalMenu.getRestaurant_type());
        }
        if (!Intrinsics.e(digitalMenu.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, digitalMenu.getDescription());
        }
        if (digitalMenu.getIcon() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 4, digitalMenu.getIcon());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, digitalMenu.getMedia_files());
        if (!Intrinsics.e(digitalMenu.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, digitalMenu.getBackground_color());
        }
        protoWriter.writeBytes(digitalMenu.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DigitalMenu digitalMenu = (DigitalMenu) obj;
        int iE = digitalMenu.unknownFields().e();
        if (digitalMenu.getIs_digital_menu_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(digitalMenu.getIs_digital_menu_enabled()));
        }
        if (!Intrinsics.e(digitalMenu.getRestaurant_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, digitalMenu.getRestaurant_type());
        }
        if (!Intrinsics.e(digitalMenu.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, digitalMenu.getDescription());
        }
        if (digitalMenu.getIcon() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(4, digitalMenu.getIcon());
        }
        int iEncodedSizeWithTag = Media.ADAPTER.asRepeated().encodedSizeWithTag(5, digitalMenu.getMedia_files()) + iE;
        return !Intrinsics.e(digitalMenu.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, digitalMenu.getBackground_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DigitalMenu digitalMenu = (DigitalMenu) obj;
        Media icon = digitalMenu.getIcon();
        return DigitalMenu.a(digitalMenu, icon != null ? Media.ADAPTER.redact(icon) : null, Internal.m256redactElements(digitalMenu.getMedia_files(), Media.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DigitalMenu digitalMenu = (DigitalMenu) obj;
        reverseProtoWriter.writeBytes(digitalMenu.unknownFields());
        if (!Intrinsics.e(digitalMenu.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, digitalMenu.getBackground_color());
        }
        ProtoAdapter<Media> protoAdapter = Media.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, digitalMenu.getMedia_files());
        if (digitalMenu.getIcon() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, digitalMenu.getIcon());
        }
        if (!Intrinsics.e(digitalMenu.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, digitalMenu.getDescription());
        }
        if (!Intrinsics.e(digitalMenu.getRestaurant_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, digitalMenu.getRestaurant_type());
        }
        if (digitalMenu.getIs_digital_menu_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(digitalMenu.getIs_digital_menu_enabled()));
        }
    }
}
