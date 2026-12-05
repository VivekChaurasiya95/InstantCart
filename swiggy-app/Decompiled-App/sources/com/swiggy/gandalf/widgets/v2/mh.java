package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AssetAttributes assetAttributesDecode = null;
        BackgroundDetails backgroundDetailsDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        BackgroundDetails backgroundDetailsDecode2 = null;
        BackgroundElement backgroundElementDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Pathway(assetAttributesDecode, backgroundDetailsDecode, analyticsDecode, ctaDecode, backgroundDetailsDecode2, backgroundElementDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    assetAttributesDecode = AssetAttributes.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    backgroundDetailsDecode = BackgroundDetails.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    backgroundDetailsDecode2 = BackgroundDetails.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    backgroundElementDecode = BackgroundElement.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Pathway pathway = (Pathway) obj;
        if (pathway.getAsset_attributes() != null) {
            AssetAttributes.ADAPTER.encodeWithTag(protoWriter, 1, pathway.getAsset_attributes());
        }
        if (pathway.getSelected_asset_background() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 2, pathway.getSelected_asset_background());
        }
        if (pathway.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, pathway.getAnalytics());
        }
        if (pathway.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, pathway.getCta());
        }
        if (pathway.getScroll_masthead_background() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 5, pathway.getScroll_masthead_background());
        }
        if (pathway.getMasthead_background() != null) {
            BackgroundElement.ADAPTER.encodeWithTag(protoWriter, 6, pathway.getMasthead_background());
        }
        protoWriter.writeBytes(pathway.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Pathway pathway = (Pathway) obj;
        int iE = pathway.unknownFields().e();
        if (pathway.getAsset_attributes() != null) {
            iE += AssetAttributes.ADAPTER.encodedSizeWithTag(1, pathway.getAsset_attributes());
        }
        if (pathway.getSelected_asset_background() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(2, pathway.getSelected_asset_background());
        }
        if (pathway.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, pathway.getAnalytics());
        }
        if (pathway.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, pathway.getCta());
        }
        if (pathway.getScroll_masthead_background() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(5, pathway.getScroll_masthead_background());
        }
        return pathway.getMasthead_background() != null ? BackgroundElement.ADAPTER.encodedSizeWithTag(6, pathway.getMasthead_background()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Pathway pathway = (Pathway) obj;
        AssetAttributes asset_attributes = pathway.getAsset_attributes();
        AssetAttributes assetAttributesRedact = asset_attributes != null ? AssetAttributes.ADAPTER.redact(asset_attributes) : null;
        BackgroundDetails selected_asset_background = pathway.getSelected_asset_background();
        BackgroundDetails backgroundDetailsRedact = selected_asset_background != null ? BackgroundDetails.ADAPTER.redact(selected_asset_background) : null;
        Analytics analytics = pathway.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = pathway.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        BackgroundDetails scroll_masthead_background = pathway.getScroll_masthead_background();
        BackgroundDetails backgroundDetailsRedact2 = scroll_masthead_background != null ? BackgroundDetails.ADAPTER.redact(scroll_masthead_background) : null;
        BackgroundElement masthead_background = pathway.getMasthead_background();
        return new Pathway(assetAttributesRedact, backgroundDetailsRedact, analyticsRedact, ctaRedact, backgroundDetailsRedact2, masthead_background != null ? BackgroundElement.ADAPTER.redact(masthead_background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Pathway pathway = (Pathway) obj;
        reverseProtoWriter.writeBytes(pathway.unknownFields());
        if (pathway.getMasthead_background() != null) {
            BackgroundElement.ADAPTER.encodeWithTag(reverseProtoWriter, 6, pathway.getMasthead_background());
        }
        if (pathway.getScroll_masthead_background() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, pathway.getScroll_masthead_background());
        }
        if (pathway.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, pathway.getCta());
        }
        if (pathway.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pathway.getAnalytics());
        }
        if (pathway.getSelected_asset_background() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, pathway.getSelected_asset_background());
        }
        if (pathway.getAsset_attributes() != null) {
            AssetAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 1, pathway.getAsset_attributes());
        }
    }
}
