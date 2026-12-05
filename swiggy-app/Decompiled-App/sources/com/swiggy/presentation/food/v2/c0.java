package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Container.ContainerSize containerSizeDecode = null;
        String strDecode = "";
        float fFloatValue = 0.0f;
        Padding paddingDecode = null;
        CornerRadius cornerRadiusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingSlots.SlotStyle(containerSizeDecode, strDecode, paddingDecode, cornerRadiusDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingSlots.SlotStyle slotStyle = (BookingSlots.SlotStyle) obj;
        if (slotStyle.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 1, slotStyle.getSize());
        }
        if (!Intrinsics.e(slotStyle.getBack_ground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slotStyle.getBack_ground_colour());
        }
        if (slotStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 3, slotStyle.getPadding());
        }
        if (slotStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 4, slotStyle.getCorner_radius());
        }
        if (!Float.valueOf(slotStyle.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(slotStyle.getItem_spacing()));
        }
        protoWriter.writeBytes(slotStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingSlots.SlotStyle slotStyle = (BookingSlots.SlotStyle) obj;
        int iE = slotStyle.unknownFields().e();
        if (slotStyle.getSize() != null) {
            iE += Container.ContainerSize.ADAPTER.encodedSizeWithTag(1, slotStyle.getSize());
        }
        if (!Intrinsics.e(slotStyle.getBack_ground_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, slotStyle.getBack_ground_colour());
        }
        if (slotStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(3, slotStyle.getPadding());
        }
        if (slotStyle.getCorner_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(4, slotStyle.getCorner_radius());
        }
        return !Float.valueOf(slotStyle.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(slotStyle.getItem_spacing())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BookingSlots.SlotStyle slotStyle = (BookingSlots.SlotStyle) obj;
        Container.ContainerSize size = slotStyle.getSize();
        Container.ContainerSize containerSizeRedact = size != null ? Container.ContainerSize.ADAPTER.redact(size) : null;
        Padding padding = slotStyle.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        CornerRadius corner_radius = slotStyle.getCorner_radius();
        return BookingSlots.SlotStyle.a(slotStyle, containerSizeRedact, paddingRedact, corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingSlots.SlotStyle slotStyle = (BookingSlots.SlotStyle) obj;
        reverseProtoWriter.writeBytes(slotStyle.unknownFields());
        if (!Float.valueOf(slotStyle.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(slotStyle.getItem_spacing()));
        }
        if (slotStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 4, slotStyle.getCorner_radius());
        }
        if (slotStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 3, slotStyle.getPadding());
        }
        if (!Intrinsics.e(slotStyle.getBack_ground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slotStyle.getBack_ground_colour());
        }
        if (slotStyle.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 1, slotStyle.getSize());
        }
    }
}
