package com.swiggy.im.v1;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        NavigationCard.Tab.ColorGradient colorGradientDecode = null;
        TabStyle tabStyleDecode = null;
        int iIntValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NavigationCard.Tab(strDecode, strDecode2, colorGradientDecode, strDecode3, arrayList, iIntValue, tabStyleDecode, zBooleanValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    colorGradientDecode = NavigationCard.Tab.ColorGradient.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    tabStyleDecode = TabStyle.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NavigationCard.Tab tab = (NavigationCard.Tab) obj;
        if (!Intrinsics.e(tab.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tab.getName());
        }
        if (!Intrinsics.e(tab.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tab.getImage_id());
        }
        if (tab.getColor_gradient() != null) {
            NavigationCard.Tab.ColorGradient.ADAPTER.encodeWithTag(protoWriter, 3, tab.getColor_gradient());
        }
        if (!Intrinsics.e(tab.getDeep_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tab.getDeep_link());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, tab.getCards());
        if (tab.getEntity_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(tab.getEntity_count()));
        }
        if (tab.getStyle() != null) {
            TabStyle.ADAPTER.encodeWithTag(protoWriter, 7, tab.getStyle());
        }
        if (tab.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(tab.getSelected()));
        }
        if (tab.getIs_fbt_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(tab.getIs_fbt_disabled()));
        }
        protoWriter.writeBytes(tab.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NavigationCard.Tab tab = (NavigationCard.Tab) obj;
        int iE = tab.unknownFields().e();
        if (!Intrinsics.e(tab.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tab.getName());
        }
        if (!Intrinsics.e(tab.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tab.getImage_id());
        }
        if (tab.getColor_gradient() != null) {
            iE += NavigationCard.Tab.ColorGradient.ADAPTER.encodedSizeWithTag(3, tab.getColor_gradient());
        }
        if (!Intrinsics.e(tab.getDeep_link(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tab.getDeep_link());
        }
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(5, tab.getCards()) + iE;
        if (tab.getEntity_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(tab.getEntity_count()));
        }
        if (tab.getStyle() != null) {
            iEncodedSizeWithTag += TabStyle.ADAPTER.encodedSizeWithTag(7, tab.getStyle());
        }
        if (tab.getSelected()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(tab.getSelected()));
        }
        return tab.getIs_fbt_disabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(tab.getIs_fbt_disabled())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NavigationCard.Tab tab = (NavigationCard.Tab) obj;
        NavigationCard.Tab.ColorGradient color_gradient = tab.getColor_gradient();
        NavigationCard.Tab.ColorGradient colorGradientRedact = color_gradient != null ? NavigationCard.Tab.ColorGradient.ADAPTER.redact(color_gradient) : null;
        List listM256redactElements = Internal.m256redactElements(tab.getCards(), AnyMessage.ADAPTER);
        TabStyle style = tab.getStyle();
        return NavigationCard.Tab.a(tab, colorGradientRedact, listM256redactElements, style != null ? TabStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NavigationCard.Tab tab = (NavigationCard.Tab) obj;
        reverseProtoWriter.writeBytes(tab.unknownFields());
        if (tab.getIs_fbt_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(tab.getIs_fbt_disabled()));
        }
        if (tab.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(tab.getSelected()));
        }
        if (tab.getStyle() != null) {
            TabStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, tab.getStyle());
        }
        if (tab.getEntity_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(tab.getEntity_count()));
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, tab.getCards());
        if (!Intrinsics.e(tab.getDeep_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tab.getDeep_link());
        }
        if (tab.getColor_gradient() != null) {
            NavigationCard.Tab.ColorGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, tab.getColor_gradient());
        }
        if (!Intrinsics.e(tab.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tab.getImage_id());
        }
        if (Intrinsics.e(tab.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tab.getName());
    }
}
