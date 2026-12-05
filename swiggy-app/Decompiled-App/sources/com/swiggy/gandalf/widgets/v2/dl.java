package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        float fFloatValue = 0.0f;
        String strDecode2 = "";
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchBar(strDecode, strDecode3, ctaDecode, zBooleanValue, fFloatValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SearchBar searchBar = (SearchBar) obj;
        if (!Intrinsics.e(searchBar.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, searchBar.getPlaceholder());
        }
        if (!Intrinsics.e(searchBar.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, searchBar.getCategory());
        }
        if (searchBar.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, searchBar.getCta());
        }
        if (searchBar.getHas_custom_style()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(searchBar.getHas_custom_style()));
        }
        if (!Float.valueOf(searchBar.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(searchBar.getHeight()));
        }
        if (!Intrinsics.e(searchBar.getRender_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, searchBar.getRender_type());
        }
        protoWriter.writeBytes(searchBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchBar searchBar = (SearchBar) obj;
        int iE = searchBar.unknownFields().e();
        if (!Intrinsics.e(searchBar.getPlaceholder(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, searchBar.getPlaceholder());
        }
        if (!Intrinsics.e(searchBar.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, searchBar.getCategory());
        }
        if (searchBar.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, searchBar.getCta());
        }
        if (searchBar.getHas_custom_style()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(searchBar.getHas_custom_style()));
        }
        if (!Float.valueOf(searchBar.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(searchBar.getHeight()));
        }
        return !Intrinsics.e(searchBar.getRender_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, searchBar.getRender_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchBar searchBar = (SearchBar) obj;
        Cta cta = searchBar.getCta();
        return SearchBar.a(searchBar, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchBar searchBar = (SearchBar) obj;
        reverseProtoWriter.writeBytes(searchBar.unknownFields());
        if (!Intrinsics.e(searchBar.getRender_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, searchBar.getRender_type());
        }
        if (!Float.valueOf(searchBar.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(searchBar.getHeight()));
        }
        if (searchBar.getHas_custom_style()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(searchBar.getHas_custom_style()));
        }
        if (searchBar.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, searchBar.getCta());
        }
        if (!Intrinsics.e(searchBar.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, searchBar.getCategory());
        }
        if (Intrinsics.e(searchBar.getPlaceholder(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, searchBar.getPlaceholder());
    }
}
