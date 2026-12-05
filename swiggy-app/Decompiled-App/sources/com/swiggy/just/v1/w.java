package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        float fFloatValue = 0.0f;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCategoryCard.CategoryInfo(strDecode, strDecode4, strDecode5, strDecode2, strDecode3, itemStyleDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCategoryCard.CategoryInfo categoryInfo = (MultiCategoryCard.CategoryInfo) obj;
        if (!Intrinsics.e(categoryInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categoryInfo.getName());
        }
        if (!Intrinsics.e(categoryInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, categoryInfo.getTitle());
        }
        if (!Intrinsics.e(categoryInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, categoryInfo.getSubtitle());
        }
        if (!Intrinsics.e(categoryInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, categoryInfo.getImage_id());
        }
        if (!Intrinsics.e(categoryInfo.getSecondary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, categoryInfo.getSecondary_image_id());
        }
        if (categoryInfo.getImage_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 6, categoryInfo.getImage_style());
        }
        if (!Float.valueOf(categoryInfo.getImage_overlap_percentage()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 7, Float.valueOf(categoryInfo.getImage_overlap_percentage()));
        }
        protoWriter.writeBytes(categoryInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCategoryCard.CategoryInfo categoryInfo = (MultiCategoryCard.CategoryInfo) obj;
        int iE = categoryInfo.unknownFields().e();
        if (!Intrinsics.e(categoryInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categoryInfo.getName());
        }
        if (!Intrinsics.e(categoryInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, categoryInfo.getTitle());
        }
        if (!Intrinsics.e(categoryInfo.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, categoryInfo.getSubtitle());
        }
        if (!Intrinsics.e(categoryInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, categoryInfo.getImage_id());
        }
        if (!Intrinsics.e(categoryInfo.getSecondary_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, categoryInfo.getSecondary_image_id());
        }
        if (categoryInfo.getImage_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(6, categoryInfo.getImage_style());
        }
        return !Float.valueOf(categoryInfo.getImage_overlap_percentage()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(7, Float.valueOf(categoryInfo.getImage_overlap_percentage())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCategoryCard.CategoryInfo categoryInfo = (MultiCategoryCard.CategoryInfo) obj;
        ImageInfoLayoutCard.ItemStyle image_style = categoryInfo.getImage_style();
        return MultiCategoryCard.CategoryInfo.a(categoryInfo, image_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCategoryCard.CategoryInfo categoryInfo = (MultiCategoryCard.CategoryInfo) obj;
        reverseProtoWriter.writeBytes(categoryInfo.unknownFields());
        if (!Float.valueOf(categoryInfo.getImage_overlap_percentage()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 7, Float.valueOf(categoryInfo.getImage_overlap_percentage()));
        }
        if (categoryInfo.getImage_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, categoryInfo.getImage_style());
        }
        if (!Intrinsics.e(categoryInfo.getSecondary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, categoryInfo.getSecondary_image_id());
        }
        if (!Intrinsics.e(categoryInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, categoryInfo.getImage_id());
        }
        if (!Intrinsics.e(categoryInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, categoryInfo.getSubtitle());
        }
        if (!Intrinsics.e(categoryInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, categoryInfo.getTitle());
        }
        if (Intrinsics.e(categoryInfo.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, categoryInfo.getName());
    }
}
