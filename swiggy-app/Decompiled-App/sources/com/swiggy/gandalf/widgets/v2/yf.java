package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        WelcomeWidget.TextStyle textStyleDecode = null;
        WelcomeWidget.TextStyle textStyleDecode2 = null;
        Cta ctaDecode = null;
        NavCollectionWidget.SlaPill slaPillDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        ItemBanner itemBannerDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NavCollectionWidget(strDecode, textStyleDecode, textStyleDecode2, strDecode2, ctaDecode, slaPillDecode, accessibilityDecode, itemBannerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    textStyleDecode = WelcomeWidget.TextStyle.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    textStyleDecode2 = WelcomeWidget.TextStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    slaPillDecode = NavCollectionWidget.SlaPill.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    itemBannerDecode = ItemBanner.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NavCollectionWidget navCollectionWidget = (NavCollectionWidget) obj;
        if (!Intrinsics.e(navCollectionWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, navCollectionWidget.getWidget_id());
        }
        if (navCollectionWidget.getTitle() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(protoWriter, 2, navCollectionWidget.getTitle());
        }
        if (navCollectionWidget.getSub_title() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(protoWriter, 3, navCollectionWidget.getSub_title());
        }
        if (!Intrinsics.e(navCollectionWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, navCollectionWidget.getBackground_color());
        }
        if (navCollectionWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, navCollectionWidget.getAction());
        }
        if (navCollectionWidget.getSla_pill() != null) {
            NavCollectionWidget.SlaPill.ADAPTER.encodeWithTag(protoWriter, 6, navCollectionWidget.getSla_pill());
        }
        if (navCollectionWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 7, navCollectionWidget.getAccessibility());
        }
        if (navCollectionWidget.getCarousel() != null) {
            ItemBanner.ADAPTER.encodeWithTag(protoWriter, 8, navCollectionWidget.getCarousel());
        }
        protoWriter.writeBytes(navCollectionWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NavCollectionWidget navCollectionWidget = (NavCollectionWidget) obj;
        int iE = navCollectionWidget.unknownFields().e();
        if (!Intrinsics.e(navCollectionWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, navCollectionWidget.getWidget_id());
        }
        if (navCollectionWidget.getTitle() != null) {
            iE += WelcomeWidget.TextStyle.ADAPTER.encodedSizeWithTag(2, navCollectionWidget.getTitle());
        }
        if (navCollectionWidget.getSub_title() != null) {
            iE += WelcomeWidget.TextStyle.ADAPTER.encodedSizeWithTag(3, navCollectionWidget.getSub_title());
        }
        if (!Intrinsics.e(navCollectionWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, navCollectionWidget.getBackground_color());
        }
        if (navCollectionWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, navCollectionWidget.getAction());
        }
        if (navCollectionWidget.getSla_pill() != null) {
            iE += NavCollectionWidget.SlaPill.ADAPTER.encodedSizeWithTag(6, navCollectionWidget.getSla_pill());
        }
        if (navCollectionWidget.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(7, navCollectionWidget.getAccessibility());
        }
        return navCollectionWidget.getCarousel() != null ? ItemBanner.ADAPTER.encodedSizeWithTag(8, navCollectionWidget.getCarousel()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NavCollectionWidget navCollectionWidget = (NavCollectionWidget) obj;
        WelcomeWidget.TextStyle title = navCollectionWidget.getTitle();
        WelcomeWidget.TextStyle textStyleRedact = title != null ? WelcomeWidget.TextStyle.ADAPTER.redact(title) : null;
        WelcomeWidget.TextStyle sub_title = navCollectionWidget.getSub_title();
        WelcomeWidget.TextStyle textStyleRedact2 = sub_title != null ? WelcomeWidget.TextStyle.ADAPTER.redact(sub_title) : null;
        Cta action = navCollectionWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        NavCollectionWidget.SlaPill sla_pill = navCollectionWidget.getSla_pill();
        NavCollectionWidget.SlaPill slaPillRedact = sla_pill != null ? NavCollectionWidget.SlaPill.ADAPTER.redact(sla_pill) : null;
        ImageInfoLayoutCard.Accessibility accessibility = navCollectionWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        ItemBanner carousel = navCollectionWidget.getCarousel();
        return NavCollectionWidget.a(navCollectionWidget, textStyleRedact, textStyleRedact2, ctaRedact, slaPillRedact, accessibilityRedact, carousel != null ? ItemBanner.ADAPTER.redact(carousel) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NavCollectionWidget navCollectionWidget = (NavCollectionWidget) obj;
        reverseProtoWriter.writeBytes(navCollectionWidget.unknownFields());
        if (navCollectionWidget.getCarousel() != null) {
            ItemBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 8, navCollectionWidget.getCarousel());
        }
        if (navCollectionWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 7, navCollectionWidget.getAccessibility());
        }
        if (navCollectionWidget.getSla_pill() != null) {
            NavCollectionWidget.SlaPill.ADAPTER.encodeWithTag(reverseProtoWriter, 6, navCollectionWidget.getSla_pill());
        }
        if (navCollectionWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, navCollectionWidget.getAction());
        }
        if (!Intrinsics.e(navCollectionWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, navCollectionWidget.getBackground_color());
        }
        if (navCollectionWidget.getSub_title() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, navCollectionWidget.getSub_title());
        }
        if (navCollectionWidget.getTitle() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, navCollectionWidget.getTitle());
        }
        if (Intrinsics.e(navCollectionWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, navCollectionWidget.getWidget_id());
    }
}
