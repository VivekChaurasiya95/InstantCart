package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ag extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26820a;

    public ag(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.Navigation", syntax, (Object) null, "swiggy/gandalf/widgets/v2/navigation.proto");
        this.f26820a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(17));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NavigationViewType navigationViewTypeDecode = NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            NavigationViewType navigationViewType = navigationViewTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new Navigation(arrayList, arrayList2, zBooleanValue, linkedHashMap, strDecode, navigationViewType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        arrayList.add(Tab.ADAPTER.decode(protoReader));
                        break;
                    case 2:
                        arrayList2.add(CategorySelection.ADAPTER.decode(protoReader));
                        break;
                    case 3:
                        zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        break;
                    case 4:
                        linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26820a.getF87262a()).decode(protoReader));
                        break;
                    case 5:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        try {
                            navigationViewTypeDecode = NavigationViewType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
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
        Navigation navigation = (Navigation) obj;
        Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, navigation.getTab());
        CategorySelection.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, navigation.getCategories());
        if (navigation.getHide_tab()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(navigation.getHide_tab()));
        }
        ((ProtoAdapter) this.f26820a.getF87262a()).encodeWithTag(protoWriter, 4, navigation.getMeta());
        if (!Intrinsics.e(navigation.getInactive_tab_text_color_on_badge_selection(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, navigation.getInactive_tab_text_color_on_badge_selection());
        }
        if (!Intrinsics.e(navigation.getNavigation_view_type(), NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE)) {
            NavigationViewType.ADAPTER.encodeWithTag(protoWriter, 6, navigation.getNavigation_view_type());
        }
        protoWriter.writeBytes(navigation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Navigation navigation = (Navigation) obj;
        int iEncodedSizeWithTag = CategorySelection.ADAPTER.asRepeated().encodedSizeWithTag(2, navigation.getCategories()) + Tab.ADAPTER.asRepeated().encodedSizeWithTag(1, navigation.getTab()) + navigation.unknownFields().e();
        if (navigation.getHide_tab()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(navigation.getHide_tab()));
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.f26820a.getF87262a()).encodedSizeWithTag(4, navigation.getMeta()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(navigation.getInactive_tab_text_color_on_badge_selection(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(5, navigation.getInactive_tab_text_color_on_badge_selection());
        }
        return !Intrinsics.e(navigation.getNavigation_view_type(), NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE) ? NavigationViewType.ADAPTER.encodedSizeWithTag(6, navigation.getNavigation_view_type()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Navigation navigation = (Navigation) obj;
        return Navigation.a(navigation, Internal.m256redactElements(navigation.getTab(), Tab.ADAPTER), Internal.m256redactElements(navigation.getCategories(), CategorySelection.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Navigation navigation = (Navigation) obj;
        reverseProtoWriter.writeBytes(navigation.unknownFields());
        if (!Intrinsics.e(navigation.getNavigation_view_type(), NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE)) {
            NavigationViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, navigation.getNavigation_view_type());
        }
        if (!Intrinsics.e(navigation.getInactive_tab_text_color_on_badge_selection(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, navigation.getInactive_tab_text_color_on_badge_selection());
        }
        ((ProtoAdapter) this.f26820a.getF87262a()).encodeWithTag(reverseProtoWriter, 4, navigation.getMeta());
        if (navigation.getHide_tab()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(navigation.getHide_tab()));
        }
        CategorySelection.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, navigation.getCategories());
        Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, navigation.getTab());
    }
}
