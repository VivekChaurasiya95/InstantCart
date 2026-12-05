package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jb extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002a. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        TextInfo textInfoDecode = null;
        VendorInfo vendorInfoDecode = null;
        Category categoryDecode = null;
        Rating ratingDecode = null;
        TextInfo textInfoDecode2 = null;
        TextInfo textInfoDecode3 = null;
        com.swiggy.gandalf.widgets.v2.Style styleDecode = null;
        boolean zBooleanValue = false;
        String strDecode2 = str;
        TextInfo textInfoDecode4 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode2;
            if (iNextTag == -1) {
                return new SkuInfo(str, textInfoDecode4, textInfoDecode, arrayList, arrayList2, vendorInfoDecode, categoryDecode, zBooleanValue, ratingDecode, textInfoDecode2, textInfoDecode3, str2, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode2 = str2;
                    break;
                case 2:
                    textInfoDecode4 = TextInfo.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 3:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 4:
                case 6:
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 5:
                    arrayList.add(Media.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 7:
                    arrayList2.add(Deal.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 8:
                    vendorInfoDecode = VendorInfo.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 9:
                    categoryDecode = Category.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 11:
                    ratingDecode = Rating.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 12:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 13:
                    textInfoDecode3 = TextInfo.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 15:
                    styleDecode = com.swiggy.gandalf.widgets.v2.Style.ADAPTER.decode(protoReader);
                    strDecode2 = str2;
                    strDecode = str;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SkuInfo skuInfo = (SkuInfo) obj;
        if (!Intrinsics.e(skuInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, skuInfo.getId());
        }
        if (skuInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, skuInfo.getName());
        }
        if (skuInfo.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, skuInfo.getDescription());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, skuInfo.getMedia_files());
        Deal.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, skuInfo.getDeals());
        if (skuInfo.getVendor_info() != null) {
            VendorInfo.ADAPTER.encodeWithTag(protoWriter, 8, skuInfo.getVendor_info());
        }
        if (skuInfo.getCategory() != null) {
            Category.ADAPTER.encodeWithTag(protoWriter, 9, skuInfo.getCategory());
        }
        if (skuInfo.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(skuInfo.getShow_separator()));
        }
        if (skuInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 11, skuInfo.getRating());
        }
        if (skuInfo.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 12, skuInfo.getTitle());
        }
        if (skuInfo.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 13, skuInfo.getSubtitle());
        }
        if (!Intrinsics.e(skuInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, skuInfo.getIcon());
        }
        if (skuInfo.getStyle() != null) {
            com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodeWithTag(protoWriter, 15, skuInfo.getStyle());
        }
        protoWriter.writeBytes(skuInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SkuInfo skuInfo = (SkuInfo) obj;
        int iE = skuInfo.unknownFields().e();
        if (!Intrinsics.e(skuInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, skuInfo.getId());
        }
        if (skuInfo.getName() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, skuInfo.getName());
        }
        if (skuInfo.getDescription() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, skuInfo.getDescription());
        }
        int iEncodedSizeWithTag = Deal.ADAPTER.asRepeated().encodedSizeWithTag(7, skuInfo.getDeals()) + Media.ADAPTER.asRepeated().encodedSizeWithTag(5, skuInfo.getMedia_files()) + iE;
        if (skuInfo.getVendor_info() != null) {
            iEncodedSizeWithTag += VendorInfo.ADAPTER.encodedSizeWithTag(8, skuInfo.getVendor_info());
        }
        if (skuInfo.getCategory() != null) {
            iEncodedSizeWithTag += Category.ADAPTER.encodedSizeWithTag(9, skuInfo.getCategory());
        }
        if (skuInfo.getShow_separator()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(skuInfo.getShow_separator()));
        }
        if (skuInfo.getRating() != null) {
            iEncodedSizeWithTag += Rating.ADAPTER.encodedSizeWithTag(11, skuInfo.getRating());
        }
        if (skuInfo.getTitle() != null) {
            iEncodedSizeWithTag += TextInfo.ADAPTER.encodedSizeWithTag(12, skuInfo.getTitle());
        }
        if (skuInfo.getSubtitle() != null) {
            iEncodedSizeWithTag += TextInfo.ADAPTER.encodedSizeWithTag(13, skuInfo.getSubtitle());
        }
        if (!Intrinsics.e(skuInfo.getIcon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, skuInfo.getIcon());
        }
        return skuInfo.getStyle() != null ? com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodedSizeWithTag(15, skuInfo.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SkuInfo skuInfo = (SkuInfo) obj;
        TextInfo name = skuInfo.getName();
        TextInfo textInfoRedact = name != null ? TextInfo.ADAPTER.redact(name) : null;
        TextInfo description = skuInfo.getDescription();
        TextInfo textInfoRedact2 = description != null ? TextInfo.ADAPTER.redact(description) : null;
        List listM256redactElements = Internal.m256redactElements(skuInfo.getMedia_files(), Media.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(skuInfo.getDeals(), Deal.ADAPTER);
        VendorInfo vendor_info = skuInfo.getVendor_info();
        VendorInfo vendorInfoRedact = vendor_info != null ? VendorInfo.ADAPTER.redact(vendor_info) : null;
        Category category = skuInfo.getCategory();
        Category categoryRedact = category != null ? Category.ADAPTER.redact(category) : null;
        Rating rating = skuInfo.getRating();
        Rating ratingRedact = rating != null ? Rating.ADAPTER.redact(rating) : null;
        TextInfo title = skuInfo.getTitle();
        TextInfo textInfoRedact3 = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = skuInfo.getSubtitle();
        TextInfo textInfoRedact4 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        com.swiggy.gandalf.widgets.v2.Style style = skuInfo.getStyle();
        return SkuInfo.a(skuInfo, textInfoRedact, textInfoRedact2, listM256redactElements, listM256redactElements2, vendorInfoRedact, categoryRedact, ratingRedact, textInfoRedact3, textInfoRedact4, style != null ? com.swiggy.gandalf.widgets.v2.Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SkuInfo skuInfo = (SkuInfo) obj;
        reverseProtoWriter.writeBytes(skuInfo.unknownFields());
        if (skuInfo.getStyle() != null) {
            com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodeWithTag(reverseProtoWriter, 15, skuInfo.getStyle());
        }
        if (!Intrinsics.e(skuInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, skuInfo.getIcon());
        }
        if (skuInfo.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, skuInfo.getSubtitle());
        }
        if (skuInfo.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, skuInfo.getTitle());
        }
        if (skuInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 11, skuInfo.getRating());
        }
        if (skuInfo.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(skuInfo.getShow_separator()));
        }
        if (skuInfo.getCategory() != null) {
            Category.ADAPTER.encodeWithTag(reverseProtoWriter, 9, skuInfo.getCategory());
        }
        if (skuInfo.getVendor_info() != null) {
            VendorInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, skuInfo.getVendor_info());
        }
        Deal.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, skuInfo.getDeals());
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, skuInfo.getMedia_files());
        if (skuInfo.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, skuInfo.getDescription());
        }
        if (skuInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, skuInfo.getName());
        }
        if (Intrinsics.e(skuInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, skuInfo.getId());
    }
}
