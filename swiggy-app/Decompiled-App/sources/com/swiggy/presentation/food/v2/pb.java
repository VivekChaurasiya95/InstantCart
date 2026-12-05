package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Relevance;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Layout layoutDecode = null;
        StackedWidget.StackedDetails stackedDetailsDecode = null;
        StackedWidget.CtaDetail ctaDetailDecode = null;
        Relevance relevanceDecode = null;
        Header headerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidget.InfoWithStyle(strDecode, layoutDecode, stackedDetailsDecode, ctaDetailDecode, relevanceDecode, headerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    stackedDetailsDecode = StackedWidget.StackedDetails.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDetailDecode = StackedWidget.CtaDetail.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    relevanceDecode = Relevance.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.InfoWithStyle infoWithStyle = (StackedWidget.InfoWithStyle) obj;
        if (!Intrinsics.e(infoWithStyle.getTab_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, infoWithStyle.getTab_id());
        }
        if (infoWithStyle.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, infoWithStyle.getLayout());
        }
        if (infoWithStyle.getStacked_details() != null) {
            StackedWidget.StackedDetails.ADAPTER.encodeWithTag(protoWriter, 3, infoWithStyle.getStacked_details());
        }
        if (infoWithStyle.getCta_detail() != null) {
            StackedWidget.CtaDetail.ADAPTER.encodeWithTag(protoWriter, 4, infoWithStyle.getCta_detail());
        }
        if (infoWithStyle.getRelevance() != null) {
            Relevance.ADAPTER.encodeWithTag(protoWriter, 5, infoWithStyle.getRelevance());
        }
        if (infoWithStyle.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 6, infoWithStyle.getHeader_());
        }
        protoWriter.writeBytes(infoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.InfoWithStyle infoWithStyle = (StackedWidget.InfoWithStyle) obj;
        int iE = infoWithStyle.unknownFields().e();
        if (!Intrinsics.e(infoWithStyle.getTab_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, infoWithStyle.getTab_id());
        }
        if (infoWithStyle.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(2, infoWithStyle.getLayout());
        }
        if (infoWithStyle.getStacked_details() != null) {
            iE += StackedWidget.StackedDetails.ADAPTER.encodedSizeWithTag(3, infoWithStyle.getStacked_details());
        }
        if (infoWithStyle.getCta_detail() != null) {
            iE += StackedWidget.CtaDetail.ADAPTER.encodedSizeWithTag(4, infoWithStyle.getCta_detail());
        }
        if (infoWithStyle.getRelevance() != null) {
            iE += Relevance.ADAPTER.encodedSizeWithTag(5, infoWithStyle.getRelevance());
        }
        return infoWithStyle.getHeader_() != null ? Header.ADAPTER.encodedSizeWithTag(6, infoWithStyle.getHeader_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.InfoWithStyle infoWithStyle = (StackedWidget.InfoWithStyle) obj;
        Layout layout = infoWithStyle.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        StackedWidget.StackedDetails stacked_details = infoWithStyle.getStacked_details();
        StackedWidget.StackedDetails stackedDetailsRedact = stacked_details != null ? StackedWidget.StackedDetails.ADAPTER.redact(stacked_details) : null;
        StackedWidget.CtaDetail cta_detail = infoWithStyle.getCta_detail();
        StackedWidget.CtaDetail ctaDetailRedact = cta_detail != null ? StackedWidget.CtaDetail.ADAPTER.redact(cta_detail) : null;
        Relevance relevance = infoWithStyle.getRelevance();
        Relevance relevanceRedact = relevance != null ? Relevance.ADAPTER.redact(relevance) : null;
        Header header_ = infoWithStyle.getHeader_();
        return StackedWidget.InfoWithStyle.a(infoWithStyle, layoutRedact, stackedDetailsRedact, ctaDetailRedact, relevanceRedact, header_ != null ? Header.ADAPTER.redact(header_) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.InfoWithStyle infoWithStyle = (StackedWidget.InfoWithStyle) obj;
        reverseProtoWriter.writeBytes(infoWithStyle.unknownFields());
        if (infoWithStyle.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 6, infoWithStyle.getHeader_());
        }
        if (infoWithStyle.getRelevance() != null) {
            Relevance.ADAPTER.encodeWithTag(reverseProtoWriter, 5, infoWithStyle.getRelevance());
        }
        if (infoWithStyle.getCta_detail() != null) {
            StackedWidget.CtaDetail.ADAPTER.encodeWithTag(reverseProtoWriter, 4, infoWithStyle.getCta_detail());
        }
        if (infoWithStyle.getStacked_details() != null) {
            StackedWidget.StackedDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, infoWithStyle.getStacked_details());
        }
        if (infoWithStyle.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, infoWithStyle.getLayout());
        }
        if (Intrinsics.e(infoWithStyle.getTab_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, infoWithStyle.getTab_id());
    }
}
