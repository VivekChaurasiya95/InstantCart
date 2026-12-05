package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        FacetWidget.FtueBehaviour ftueBehaviourDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FacetWidget.FilterToolTip(zBooleanValue, strDecode, strDecode2, strDecode3, ftueBehaviourDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ftueBehaviourDecode = FacetWidget.FtueBehaviour.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FacetWidget.FilterToolTip filterToolTip = (FacetWidget.FilterToolTip) obj;
        if (filterToolTip.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(filterToolTip.getEnabled()));
        }
        if (!Intrinsics.e(filterToolTip.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, filterToolTip.getDisplay_text());
        }
        if (!Intrinsics.e(filterToolTip.getTooltip_frequency(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, filterToolTip.getTooltip_frequency());
        }
        if (!Intrinsics.e(filterToolTip.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, filterToolTip.getImage_id());
        }
        if (filterToolTip.getFtue_behaviour() != null) {
            FacetWidget.FtueBehaviour.ADAPTER.encodeWithTag(protoWriter, 5, filterToolTip.getFtue_behaviour());
        }
        protoWriter.writeBytes(filterToolTip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FacetWidget.FilterToolTip filterToolTip = (FacetWidget.FilterToolTip) obj;
        int iE = filterToolTip.unknownFields().e();
        if (filterToolTip.getEnabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(filterToolTip.getEnabled()));
        }
        if (!Intrinsics.e(filterToolTip.getDisplay_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, filterToolTip.getDisplay_text());
        }
        if (!Intrinsics.e(filterToolTip.getTooltip_frequency(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, filterToolTip.getTooltip_frequency());
        }
        if (!Intrinsics.e(filterToolTip.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, filterToolTip.getImage_id());
        }
        return filterToolTip.getFtue_behaviour() != null ? FacetWidget.FtueBehaviour.ADAPTER.encodedSizeWithTag(5, filterToolTip.getFtue_behaviour()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FacetWidget.FilterToolTip filterToolTip = (FacetWidget.FilterToolTip) obj;
        FacetWidget.FtueBehaviour ftue_behaviour = filterToolTip.getFtue_behaviour();
        return FacetWidget.FilterToolTip.a(filterToolTip, ftue_behaviour != null ? FacetWidget.FtueBehaviour.ADAPTER.redact(ftue_behaviour) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FacetWidget.FilterToolTip filterToolTip = (FacetWidget.FilterToolTip) obj;
        reverseProtoWriter.writeBytes(filterToolTip.unknownFields());
        if (filterToolTip.getFtue_behaviour() != null) {
            FacetWidget.FtueBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 5, filterToolTip.getFtue_behaviour());
        }
        if (!Intrinsics.e(filterToolTip.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, filterToolTip.getImage_id());
        }
        if (!Intrinsics.e(filterToolTip.getTooltip_frequency(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, filterToolTip.getTooltip_frequency());
        }
        if (!Intrinsics.e(filterToolTip.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, filterToolTip.getDisplay_text());
        }
        if (filterToolTip.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(filterToolTip.getEnabled()));
        }
    }
}
