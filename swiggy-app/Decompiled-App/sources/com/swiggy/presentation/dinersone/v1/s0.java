package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        EntityInfoWithMasthead.EntityInfoWithMastheadType entityInfoWithMastheadTypeDecode = EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        EntityShortInfo entityShortInfoDecode = null;
        MediaCard mediaCardDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        Layout.Theme themeDecode = null;
        String strDecode = "";
        while (true) {
            EntityInfoWithMasthead.EntityInfoWithMastheadType entityInfoWithMastheadType = entityInfoWithMastheadTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new EntityInfoWithMasthead(strDecode, entityShortInfoDecode, mediaCardDecode, analyticsDecode, ctaDecode, scrollAnchorDecode, entityInfoWithMastheadType, themeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        entityShortInfoDecode = EntityShortInfo.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        mediaCardDecode = MediaCard.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        ctaDecode = Cta.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        try {
                            entityInfoWithMastheadTypeDecode = EntityInfoWithMasthead.EntityInfoWithMastheadType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 8:
                        themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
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
        EntityInfoWithMasthead entityInfoWithMasthead = (EntityInfoWithMasthead) obj;
        if (!Intrinsics.e(entityInfoWithMasthead.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityInfoWithMasthead.getId());
        }
        if (entityInfoWithMasthead.getInfo() != null) {
            EntityShortInfo.ADAPTER.encodeWithTag(protoWriter, 2, entityInfoWithMasthead.getInfo());
        }
        if (entityInfoWithMasthead.getMasthead() != null) {
            MediaCard.ADAPTER.encodeWithTag(protoWriter, 3, entityInfoWithMasthead.getMasthead());
        }
        if (entityInfoWithMasthead.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, entityInfoWithMasthead.getAnalytics_info());
        }
        if (entityInfoWithMasthead.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, entityInfoWithMasthead.getCta());
        }
        if (entityInfoWithMasthead.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 6, entityInfoWithMasthead.getScroll_anchor());
        }
        if (!Intrinsics.e(entityInfoWithMasthead.getType(), EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE)) {
            EntityInfoWithMasthead.EntityInfoWithMastheadType.ADAPTER.encodeWithTag(protoWriter, 7, entityInfoWithMasthead.getType());
        }
        if (entityInfoWithMasthead.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 8, entityInfoWithMasthead.getTheme());
        }
        protoWriter.writeBytes(entityInfoWithMasthead.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityInfoWithMasthead entityInfoWithMasthead = (EntityInfoWithMasthead) obj;
        int iE = entityInfoWithMasthead.unknownFields().e();
        if (!Intrinsics.e(entityInfoWithMasthead.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityInfoWithMasthead.getId());
        }
        if (entityInfoWithMasthead.getInfo() != null) {
            iE += EntityShortInfo.ADAPTER.encodedSizeWithTag(2, entityInfoWithMasthead.getInfo());
        }
        if (entityInfoWithMasthead.getMasthead() != null) {
            iE += MediaCard.ADAPTER.encodedSizeWithTag(3, entityInfoWithMasthead.getMasthead());
        }
        if (entityInfoWithMasthead.getAnalytics_info() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(4, entityInfoWithMasthead.getAnalytics_info());
        }
        if (entityInfoWithMasthead.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, entityInfoWithMasthead.getCta());
        }
        if (entityInfoWithMasthead.getScroll_anchor() != null) {
            iE += ScrollAnchor.ADAPTER.encodedSizeWithTag(6, entityInfoWithMasthead.getScroll_anchor());
        }
        if (!Intrinsics.e(entityInfoWithMasthead.getType(), EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE)) {
            iE += EntityInfoWithMasthead.EntityInfoWithMastheadType.ADAPTER.encodedSizeWithTag(7, entityInfoWithMasthead.getType());
        }
        return entityInfoWithMasthead.getTheme() != null ? Layout.Theme.ADAPTER.encodedSizeWithTag(8, entityInfoWithMasthead.getTheme()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityInfoWithMasthead entityInfoWithMasthead = (EntityInfoWithMasthead) obj;
        EntityShortInfo info = entityInfoWithMasthead.getInfo();
        EntityShortInfo entityShortInfoRedact = info != null ? EntityShortInfo.ADAPTER.redact(info) : null;
        MediaCard masthead = entityInfoWithMasthead.getMasthead();
        MediaCard mediaCardRedact = masthead != null ? MediaCard.ADAPTER.redact(masthead) : null;
        Analytics analytics_info = entityInfoWithMasthead.getAnalytics_info();
        Analytics analyticsRedact = analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null;
        Cta cta = entityInfoWithMasthead.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        ScrollAnchor scroll_anchor = entityInfoWithMasthead.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        Layout.Theme theme = entityInfoWithMasthead.getTheme();
        return EntityInfoWithMasthead.a(entityInfoWithMasthead, entityShortInfoRedact, mediaCardRedact, analyticsRedact, ctaRedact, scrollAnchorRedact, theme != null ? Layout.Theme.ADAPTER.redact(theme) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityInfoWithMasthead entityInfoWithMasthead = (EntityInfoWithMasthead) obj;
        reverseProtoWriter.writeBytes(entityInfoWithMasthead.unknownFields());
        if (entityInfoWithMasthead.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 8, entityInfoWithMasthead.getTheme());
        }
        if (!Intrinsics.e(entityInfoWithMasthead.getType(), EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE)) {
            EntityInfoWithMasthead.EntityInfoWithMastheadType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, entityInfoWithMasthead.getType());
        }
        if (entityInfoWithMasthead.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 6, entityInfoWithMasthead.getScroll_anchor());
        }
        if (entityInfoWithMasthead.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, entityInfoWithMasthead.getCta());
        }
        if (entityInfoWithMasthead.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, entityInfoWithMasthead.getAnalytics_info());
        }
        if (entityInfoWithMasthead.getMasthead() != null) {
            MediaCard.ADAPTER.encodeWithTag(reverseProtoWriter, 3, entityInfoWithMasthead.getMasthead());
        }
        if (entityInfoWithMasthead.getInfo() != null) {
            EntityShortInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityInfoWithMasthead.getInfo());
        }
        if (Intrinsics.e(entityInfoWithMasthead.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityInfoWithMasthead.getId());
    }
}
