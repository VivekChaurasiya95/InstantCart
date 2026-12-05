package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ih extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        ImageInfoLayoutCard imageInfoLayoutCardDecode = null;
        AnimationConfig animationConfigDecode = null;
        Footer footerDecode = null;
        ContainerStyle containerStyleDecode = null;
        Analytics analyticsDecode = null;
        float fFloatValue = 0.0f;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ParentCategoryWithTransition(textInfoDecode, textInfoDecode2, imageInfoLayoutCardDecode, animationConfigDecode, footerDecode, containerStyleDecode, analyticsDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    imageInfoLayoutCardDecode = ImageInfoLayoutCard.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    footerDecode = Footer.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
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
        ParentCategoryWithTransition parentCategoryWithTransition = (ParentCategoryWithTransition) obj;
        if (parentCategoryWithTransition.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, parentCategoryWithTransition.getText());
        }
        if (parentCategoryWithTransition.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, parentCategoryWithTransition.getSubtext());
        }
        if (parentCategoryWithTransition.getInfo() != null) {
            ImageInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 3, parentCategoryWithTransition.getInfo());
        }
        if (parentCategoryWithTransition.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 4, parentCategoryWithTransition.getAnimation_config());
        }
        if (parentCategoryWithTransition.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 5, parentCategoryWithTransition.getFooter());
        }
        if (parentCategoryWithTransition.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 6, parentCategoryWithTransition.getContainer_style());
        }
        if (parentCategoryWithTransition.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, parentCategoryWithTransition.getAnalytics());
        }
        if (!Float.valueOf(parentCategoryWithTransition.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(parentCategoryWithTransition.getItem_spacing()));
        }
        protoWriter.writeBytes(parentCategoryWithTransition.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ParentCategoryWithTransition parentCategoryWithTransition = (ParentCategoryWithTransition) obj;
        int iE = parentCategoryWithTransition.unknownFields().e();
        if (parentCategoryWithTransition.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, parentCategoryWithTransition.getText());
        }
        if (parentCategoryWithTransition.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, parentCategoryWithTransition.getSubtext());
        }
        if (parentCategoryWithTransition.getInfo() != null) {
            iE += ImageInfoLayoutCard.ADAPTER.encodedSizeWithTag(3, parentCategoryWithTransition.getInfo());
        }
        if (parentCategoryWithTransition.getAnimation_config() != null) {
            iE += AnimationConfig.ADAPTER.encodedSizeWithTag(4, parentCategoryWithTransition.getAnimation_config());
        }
        if (parentCategoryWithTransition.getFooter() != null) {
            iE += Footer.ADAPTER.encodedSizeWithTag(5, parentCategoryWithTransition.getFooter());
        }
        if (parentCategoryWithTransition.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(6, parentCategoryWithTransition.getContainer_style());
        }
        if (parentCategoryWithTransition.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, parentCategoryWithTransition.getAnalytics());
        }
        return !Float.valueOf(parentCategoryWithTransition.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(parentCategoryWithTransition.getItem_spacing())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ParentCategoryWithTransition parentCategoryWithTransition = (ParentCategoryWithTransition) obj;
        TextInfo text = parentCategoryWithTransition.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = parentCategoryWithTransition.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        ImageInfoLayoutCard info = parentCategoryWithTransition.getInfo();
        ImageInfoLayoutCard imageInfoLayoutCardRedact = info != null ? ImageInfoLayoutCard.ADAPTER.redact(info) : null;
        AnimationConfig animation_config = parentCategoryWithTransition.getAnimation_config();
        AnimationConfig animationConfigRedact = animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null;
        Footer footer = parentCategoryWithTransition.getFooter();
        Footer footerRedact = footer != null ? Footer.ADAPTER.redact(footer) : null;
        ContainerStyle container_style = parentCategoryWithTransition.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        Analytics analytics = parentCategoryWithTransition.getAnalytics();
        return ParentCategoryWithTransition.a(parentCategoryWithTransition, textInfoRedact, textInfoRedact2, imageInfoLayoutCardRedact, animationConfigRedact, footerRedact, containerStyleRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ParentCategoryWithTransition parentCategoryWithTransition = (ParentCategoryWithTransition) obj;
        reverseProtoWriter.writeBytes(parentCategoryWithTransition.unknownFields());
        if (!Float.valueOf(parentCategoryWithTransition.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(parentCategoryWithTransition.getItem_spacing()));
        }
        if (parentCategoryWithTransition.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, parentCategoryWithTransition.getAnalytics());
        }
        if (parentCategoryWithTransition.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, parentCategoryWithTransition.getContainer_style());
        }
        if (parentCategoryWithTransition.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 5, parentCategoryWithTransition.getFooter());
        }
        if (parentCategoryWithTransition.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, parentCategoryWithTransition.getAnimation_config());
        }
        if (parentCategoryWithTransition.getInfo() != null) {
            ImageInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 3, parentCategoryWithTransition.getInfo());
        }
        if (parentCategoryWithTransition.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, parentCategoryWithTransition.getSubtext());
        }
        if (parentCategoryWithTransition.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, parentCategoryWithTransition.getText());
        }
    }
}
