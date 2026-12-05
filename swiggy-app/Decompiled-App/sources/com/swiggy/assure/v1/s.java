package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0027. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MultiCategoryCard.Entity.AnimationType animationType;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        MultiCategoryCard.Entity.ViewType viewTypeDecode = MultiCategoryCard.Entity.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_INVALID animation_type_invalid = MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Cta ctaDecode = null;
        ActionMenu actionMenuDecode = null;
        MultiCategoryCard.Background backgroundDecode = null;
        LinearGradient linearGradientDecode = null;
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        MultiCategoryCard.WalletBanner walletBannerDecode = null;
        MultiCategoryCard.Entity.AnimationType animationTypeDecode = animation_type_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            MultiCategoryCard.Entity.ViewType viewType = viewTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCategoryCard.Entity(strDecode3, strDecode, arrayList, ctaDecode, actionMenuDecode, backgroundDecode, linearGradientDecode, analyticsDecode, strDecode2, viewType, itemStyleDecode, animationTypeDecode, walletBannerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 3:
                    animationType = animationTypeDecode;
                    str = strDecode3;
                    str2 = strDecode;
                    arrayList.add(MultiCategoryCard.CategoryInfo.ADAPTER.decode(protoReader));
                    viewTypeDecode = viewType;
                    animationTypeDecode = animationType;
                    strDecode3 = str;
                    strDecode = str2;
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 5:
                    actionMenuDecode = ActionMenu.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 6:
                    backgroundDecode = MultiCategoryCard.Background.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 7:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 10:
                    animationType = animationTypeDecode;
                    str = strDecode3;
                    str2 = strDecode;
                    try {
                        viewTypeDecode = MultiCategoryCard.Entity.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        viewTypeDecode = viewType;
                    }
                    animationTypeDecode = animationType;
                    strDecode3 = str;
                    strDecode = str2;
                    break;
                case 11:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 12:
                    try {
                        animationTypeDecode = MultiCategoryCard.Entity.AnimationType.ADAPTER.decode(protoReader);
                        viewTypeDecode = viewType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        animationType = animationTypeDecode;
                        str = strDecode3;
                        str2 = strDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        viewTypeDecode = viewType;
                        animationTypeDecode = animationType;
                        strDecode3 = str;
                        strDecode = str2;
                    }
                    break;
                case 13:
                    walletBannerDecode = MultiCategoryCard.WalletBanner.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    animationType = animationTypeDecode;
                    str = strDecode3;
                    str2 = strDecode;
                    viewTypeDecode = viewType;
                    animationTypeDecode = animationType;
                    strDecode3 = str;
                    strDecode = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCategoryCard.Entity entity = (MultiCategoryCard.Entity) obj;
        if (!Intrinsics.e(entity.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entity.getTitle());
        }
        if (!Intrinsics.e(entity.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, entity.getSubtitle());
        }
        MultiCategoryCard.CategoryInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, entity.getCategories());
        if (entity.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, entity.getCta());
        }
        if (entity.getAction_menu() != null) {
            ActionMenu.ADAPTER.encodeWithTag(protoWriter, 5, entity.getAction_menu());
        }
        if (entity.getBackground() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(protoWriter, 6, entity.getBackground());
        }
        if (entity.getBorder_style() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 7, entity.getBorder_style());
        }
        if (entity.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, entity.getAnalytics());
        }
        if (!Intrinsics.e(entity.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, entity.getImage_id());
        }
        if (!Intrinsics.e(entity.getView_type(), MultiCategoryCard.Entity.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            MultiCategoryCard.Entity.ViewType.ADAPTER.encodeWithTag(protoWriter, 10, entity.getView_type());
        }
        if (entity.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 11, entity.getStyle());
        }
        if (!Intrinsics.e(entity.getAnimation_type(), MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            MultiCategoryCard.Entity.AnimationType.ADAPTER.encodeWithTag(protoWriter, 12, entity.getAnimation_type());
        }
        if (entity.getWallet_banner() != null) {
            MultiCategoryCard.WalletBanner.ADAPTER.encodeWithTag(protoWriter, 13, entity.getWallet_banner());
        }
        protoWriter.writeBytes(entity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCategoryCard.Entity entity = (MultiCategoryCard.Entity) obj;
        int iE = entity.unknownFields().e();
        if (!Intrinsics.e(entity.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entity.getTitle());
        }
        if (!Intrinsics.e(entity.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, entity.getSubtitle());
        }
        int iEncodedSizeWithTag = MultiCategoryCard.CategoryInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, entity.getCategories()) + iE;
        if (entity.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, entity.getCta());
        }
        if (entity.getAction_menu() != null) {
            iEncodedSizeWithTag += ActionMenu.ADAPTER.encodedSizeWithTag(5, entity.getAction_menu());
        }
        if (entity.getBackground() != null) {
            iEncodedSizeWithTag += MultiCategoryCard.Background.ADAPTER.encodedSizeWithTag(6, entity.getBackground());
        }
        if (entity.getBorder_style() != null) {
            iEncodedSizeWithTag += LinearGradient.ADAPTER.encodedSizeWithTag(7, entity.getBorder_style());
        }
        if (entity.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(8, entity.getAnalytics());
        }
        if (!Intrinsics.e(entity.getImage_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, entity.getImage_id());
        }
        if (!Intrinsics.e(entity.getView_type(), MultiCategoryCard.Entity.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += MultiCategoryCard.Entity.ViewType.ADAPTER.encodedSizeWithTag(10, entity.getView_type());
        }
        if (entity.getStyle() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(11, entity.getStyle());
        }
        if (!Intrinsics.e(entity.getAnimation_type(), MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += MultiCategoryCard.Entity.AnimationType.ADAPTER.encodedSizeWithTag(12, entity.getAnimation_type());
        }
        return entity.getWallet_banner() != null ? MultiCategoryCard.WalletBanner.ADAPTER.encodedSizeWithTag(13, entity.getWallet_banner()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCategoryCard.Entity entity = (MultiCategoryCard.Entity) obj;
        List listM256redactElements = Internal.m256redactElements(entity.getCategories(), MultiCategoryCard.CategoryInfo.ADAPTER);
        Cta cta = entity.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        ActionMenu action_menu = entity.getAction_menu();
        ActionMenu actionMenuRedact = action_menu != null ? ActionMenu.ADAPTER.redact(action_menu) : null;
        MultiCategoryCard.Background background = entity.getBackground();
        MultiCategoryCard.Background backgroundRedact = background != null ? MultiCategoryCard.Background.ADAPTER.redact(background) : null;
        LinearGradient border_style = entity.getBorder_style();
        LinearGradient linearGradientRedact = border_style != null ? LinearGradient.ADAPTER.redact(border_style) : null;
        Analytics analytics = entity.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.ItemStyle style = entity.getStyle();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null;
        MultiCategoryCard.WalletBanner wallet_banner = entity.getWallet_banner();
        return MultiCategoryCard.Entity.a(entity, listM256redactElements, ctaRedact, actionMenuRedact, backgroundRedact, linearGradientRedact, analyticsRedact, itemStyleRedact, wallet_banner != null ? MultiCategoryCard.WalletBanner.ADAPTER.redact(wallet_banner) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCategoryCard.Entity entity = (MultiCategoryCard.Entity) obj;
        reverseProtoWriter.writeBytes(entity.unknownFields());
        if (entity.getWallet_banner() != null) {
            MultiCategoryCard.WalletBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 13, entity.getWallet_banner());
        }
        if (!Intrinsics.e(entity.getAnimation_type(), MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            MultiCategoryCard.Entity.AnimationType.ADAPTER.encodeWithTag(reverseProtoWriter, 12, entity.getAnimation_type());
        }
        if (entity.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 11, entity.getStyle());
        }
        if (!Intrinsics.e(entity.getView_type(), MultiCategoryCard.Entity.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            MultiCategoryCard.Entity.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 10, entity.getView_type());
        }
        if (!Intrinsics.e(entity.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, entity.getImage_id());
        }
        if (entity.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, entity.getAnalytics());
        }
        if (entity.getBorder_style() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 7, entity.getBorder_style());
        }
        if (entity.getBackground() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 6, entity.getBackground());
        }
        if (entity.getAction_menu() != null) {
            ActionMenu.ADAPTER.encodeWithTag(reverseProtoWriter, 5, entity.getAction_menu());
        }
        if (entity.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, entity.getCta());
        }
        MultiCategoryCard.CategoryInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, entity.getCategories());
        if (!Intrinsics.e(entity.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, entity.getSubtitle());
        }
        if (Intrinsics.e(entity.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entity.getTitle());
    }
}
