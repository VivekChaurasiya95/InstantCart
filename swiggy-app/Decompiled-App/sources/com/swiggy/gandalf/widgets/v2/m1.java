package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        BottomBar.BottomBarVariant bottomBarVariantDecode = BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_INVALID.INSTANCE;
        BottomBar.LayoutOrientation layoutOrientationDecode = BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ContainerStyle containerStyleDecode = null;
        String strDecode = "";
        while (true) {
            BottomBar.LayoutOrientation layoutOrientation = layoutOrientationDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new BottomBar(arrayList, bottomBarVariantDecode, layoutOrientation, strDecode, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    arrayList.add(BottomBar.Options.ADAPTER.decode(protoReader));
                } else if (iNextTag == 2) {
                    try {
                        bottomBarVariantDecode = BottomBar.BottomBarVariant.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    try {
                        layoutOrientationDecode = BottomBar.LayoutOrientation.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else if (iNextTag == 4) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag != 5) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BottomBar bottomBar = (BottomBar) obj;
        BottomBar.Options.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, bottomBar.getOptions());
        if (!Intrinsics.e(bottomBar.getVariant(), BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_INVALID.INSTANCE)) {
            BottomBar.BottomBarVariant.ADAPTER.encodeWithTag(protoWriter, 2, bottomBar.getVariant());
        }
        if (!Intrinsics.e(bottomBar.getOrientation(), BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_INVALID.INSTANCE)) {
            BottomBar.LayoutOrientation.ADAPTER.encodeWithTag(protoWriter, 3, bottomBar.getOrientation());
        }
        if (!Intrinsics.e(bottomBar.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, bottomBar.getWidget_id());
        }
        if (bottomBar.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, bottomBar.getContainer_style());
        }
        protoWriter.writeBytes(bottomBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BottomBar bottomBar = (BottomBar) obj;
        int iEncodedSizeWithTag = BottomBar.Options.ADAPTER.asRepeated().encodedSizeWithTag(1, bottomBar.getOptions()) + bottomBar.unknownFields().e();
        if (!Intrinsics.e(bottomBar.getVariant(), BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += BottomBar.BottomBarVariant.ADAPTER.encodedSizeWithTag(2, bottomBar.getVariant());
        }
        if (!Intrinsics.e(bottomBar.getOrientation(), BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += BottomBar.LayoutOrientation.ADAPTER.encodedSizeWithTag(3, bottomBar.getOrientation());
        }
        if (!Intrinsics.e(bottomBar.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, bottomBar.getWidget_id());
        }
        return bottomBar.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(5, bottomBar.getContainer_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BottomBar bottomBar = (BottomBar) obj;
        List listM256redactElements = Internal.m256redactElements(bottomBar.getOptions(), BottomBar.Options.ADAPTER);
        ContainerStyle container_style = bottomBar.getContainer_style();
        return BottomBar.a(bottomBar, listM256redactElements, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BottomBar bottomBar = (BottomBar) obj;
        reverseProtoWriter.writeBytes(bottomBar.unknownFields());
        if (bottomBar.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, bottomBar.getContainer_style());
        }
        if (!Intrinsics.e(bottomBar.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, bottomBar.getWidget_id());
        }
        if (!Intrinsics.e(bottomBar.getOrientation(), BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_INVALID.INSTANCE)) {
            BottomBar.LayoutOrientation.ADAPTER.encodeWithTag(reverseProtoWriter, 3, bottomBar.getOrientation());
        }
        if (!Intrinsics.e(bottomBar.getVariant(), BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_INVALID.INSTANCE)) {
            BottomBar.BottomBarVariant.ADAPTER.encodeWithTag(reverseProtoWriter, 2, bottomBar.getVariant());
        }
        BottomBar.Options.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, bottomBar.getOptions());
    }
}
