package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        UserPassWidget.Theme theme;
        BackgroundDetails backgroundDetails;
        UserPassWidget.ViewType.VIEW_TYPE_INVALID view_type_invalid = UserPassWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        UserPassWidget.Theme.THEME_INVALID theme_invalid = UserPassWidget.Theme.THEME_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        UserPassWidget.UserPassInfo userPassInfoDecode = null;
        Item itemDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        UserPassWidget.Theme themeDecode = theme_invalid;
        BackgroundDetails backgroundDetailsDecode = null;
        UserPassWidget.ViewType viewTypeDecode = view_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserPassWidget(viewTypeDecode, backgroundDetailsDecode, userPassInfoDecode, itemDecode, analyticsDecode, strDecode, strDecode2, themeDecode, strDecode3, ctaDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    theme = themeDecode;
                    backgroundDetails = backgroundDetailsDecode;
                    try {
                        viewTypeDecode = UserPassWidget.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        viewTypeDecode = viewTypeDecode;
                    }
                    backgroundDetailsDecode = backgroundDetails;
                    themeDecode = theme;
                    break;
                case 2:
                    backgroundDetailsDecode = BackgroundDetails.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    userPassInfoDecode = UserPassWidget.UserPassInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    itemDecode = Item.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    try {
                        themeDecode = UserPassWidget.Theme.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        theme = themeDecode;
                        backgroundDetails = backgroundDetailsDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        viewTypeDecode = viewTypeDecode;
                        backgroundDetailsDecode = backgroundDetails;
                        themeDecode = theme;
                    }
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    arrayList.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                    theme = themeDecode;
                    backgroundDetails = backgroundDetailsDecode;
                    viewTypeDecode = viewTypeDecode;
                    backgroundDetailsDecode = backgroundDetails;
                    themeDecode = theme;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    theme = themeDecode;
                    backgroundDetails = backgroundDetailsDecode;
                    viewTypeDecode = viewTypeDecode;
                    backgroundDetailsDecode = backgroundDetails;
                    themeDecode = theme;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserPassWidget userPassWidget = (UserPassWidget) obj;
        if (!Intrinsics.e(userPassWidget.getView_type(), UserPassWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            UserPassWidget.ViewType.ADAPTER.encodeWithTag(protoWriter, 1, userPassWidget.getView_type());
        }
        if (userPassWidget.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 2, userPassWidget.getBackground());
        }
        if (userPassWidget.getPass_details() != null) {
            UserPassWidget.UserPassInfo.ADAPTER.encodeWithTag(protoWriter, 3, userPassWidget.getPass_details());
        }
        if (userPassWidget.getItem() != null) {
            Item.ADAPTER.encodeWithTag(protoWriter, 4, userPassWidget.getItem());
        }
        if (userPassWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, userPassWidget.getAnalytics());
        }
        if (!Intrinsics.e(userPassWidget.getLogo_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, userPassWidget.getLogo_url());
        }
        if (!Intrinsics.e(userPassWidget.getProgress_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, userPassWidget.getProgress_bar_color());
        }
        if (!Intrinsics.e(userPassWidget.getTheme(), UserPassWidget.Theme.THEME_INVALID.INSTANCE)) {
            UserPassWidget.Theme.ADAPTER.encodeWithTag(protoWriter, 8, userPassWidget.getTheme());
        }
        if (!Intrinsics.e(userPassWidget.getProgress_bar_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, userPassWidget.getProgress_bar_text());
        }
        if (userPassWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 10, userPassWidget.getCta());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, userPassWidget.getDynamic_info());
        protoWriter.writeBytes(userPassWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserPassWidget userPassWidget = (UserPassWidget) obj;
        int iE = userPassWidget.unknownFields().e();
        if (!Intrinsics.e(userPassWidget.getView_type(), UserPassWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += UserPassWidget.ViewType.ADAPTER.encodedSizeWithTag(1, userPassWidget.getView_type());
        }
        if (userPassWidget.getBackground() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(2, userPassWidget.getBackground());
        }
        if (userPassWidget.getPass_details() != null) {
            iE += UserPassWidget.UserPassInfo.ADAPTER.encodedSizeWithTag(3, userPassWidget.getPass_details());
        }
        if (userPassWidget.getItem() != null) {
            iE += Item.ADAPTER.encodedSizeWithTag(4, userPassWidget.getItem());
        }
        if (userPassWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, userPassWidget.getAnalytics());
        }
        if (!Intrinsics.e(userPassWidget.getLogo_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, userPassWidget.getLogo_url());
        }
        if (!Intrinsics.e(userPassWidget.getProgress_bar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, userPassWidget.getProgress_bar_color());
        }
        if (!Intrinsics.e(userPassWidget.getTheme(), UserPassWidget.Theme.THEME_INVALID.INSTANCE)) {
            iE += UserPassWidget.Theme.ADAPTER.encodedSizeWithTag(8, userPassWidget.getTheme());
        }
        if (!Intrinsics.e(userPassWidget.getProgress_bar_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, userPassWidget.getProgress_bar_text());
        }
        if (userPassWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(10, userPassWidget.getCta());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(11, userPassWidget.getDynamic_info()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UserPassWidget userPassWidget = (UserPassWidget) obj;
        BackgroundDetails background = userPassWidget.getBackground();
        BackgroundDetails backgroundDetailsRedact = background != null ? BackgroundDetails.ADAPTER.redact(background) : null;
        UserPassWidget.UserPassInfo pass_details = userPassWidget.getPass_details();
        UserPassWidget.UserPassInfo userPassInfoRedact = pass_details != null ? UserPassWidget.UserPassInfo.ADAPTER.redact(pass_details) : null;
        Item item = userPassWidget.getItem();
        Item itemRedact = item != null ? Item.ADAPTER.redact(item) : null;
        Analytics analytics = userPassWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = userPassWidget.getCta();
        return UserPassWidget.a(userPassWidget, backgroundDetailsRedact, userPassInfoRedact, itemRedact, analyticsRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, Internal.m256redactElements(userPassWidget.getDynamic_info(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserPassWidget userPassWidget = (UserPassWidget) obj;
        reverseProtoWriter.writeBytes(userPassWidget.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 11, userPassWidget.getDynamic_info());
        if (userPassWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, userPassWidget.getCta());
        }
        if (!Intrinsics.e(userPassWidget.getProgress_bar_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, userPassWidget.getProgress_bar_text());
        }
        if (!Intrinsics.e(userPassWidget.getTheme(), UserPassWidget.Theme.THEME_INVALID.INSTANCE)) {
            UserPassWidget.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 8, userPassWidget.getTheme());
        }
        if (!Intrinsics.e(userPassWidget.getProgress_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, userPassWidget.getProgress_bar_color());
        }
        if (!Intrinsics.e(userPassWidget.getLogo_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, userPassWidget.getLogo_url());
        }
        if (userPassWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, userPassWidget.getAnalytics());
        }
        if (userPassWidget.getItem() != null) {
            Item.ADAPTER.encodeWithTag(reverseProtoWriter, 4, userPassWidget.getItem());
        }
        if (userPassWidget.getPass_details() != null) {
            UserPassWidget.UserPassInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, userPassWidget.getPass_details());
        }
        if (userPassWidget.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, userPassWidget.getBackground());
        }
        if (Intrinsics.e(userPassWidget.getView_type(), UserPassWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return;
        }
        UserPassWidget.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, userPassWidget.getView_type());
    }
}
