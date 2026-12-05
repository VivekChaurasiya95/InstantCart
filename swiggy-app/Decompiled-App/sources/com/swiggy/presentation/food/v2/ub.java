package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ub extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StackedWidget.TabStyle.BarConfig barConfigDecode = null;
        StackedWidget.TabStyle.BarConfig barConfigDecode2 = null;
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidget.TabStyle.SelectionIndicator(barConfigDecode, barConfigDecode2, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                barConfigDecode = StackedWidget.TabStyle.BarConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                barConfigDecode2 = StackedWidget.TabStyle.BarConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle.SelectionIndicator selectionIndicator = (StackedWidget.TabStyle.SelectionIndicator) obj;
        if (selectionIndicator.getSelected_bar() != null) {
            StackedWidget.TabStyle.BarConfig.ADAPTER.encodeWithTag(protoWriter, 1, selectionIndicator.getSelected_bar());
        }
        if (selectionIndicator.getTrack_bar() != null) {
            StackedWidget.TabStyle.BarConfig.ADAPTER.encodeWithTag(protoWriter, 2, selectionIndicator.getTrack_bar());
        }
        if (selectionIndicator.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 3, selectionIndicator.getPadding());
        }
        protoWriter.writeBytes(selectionIndicator.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.TabStyle.SelectionIndicator selectionIndicator = (StackedWidget.TabStyle.SelectionIndicator) obj;
        int iE = selectionIndicator.unknownFields().e();
        if (selectionIndicator.getSelected_bar() != null) {
            iE += StackedWidget.TabStyle.BarConfig.ADAPTER.encodedSizeWithTag(1, selectionIndicator.getSelected_bar());
        }
        if (selectionIndicator.getTrack_bar() != null) {
            iE += StackedWidget.TabStyle.BarConfig.ADAPTER.encodedSizeWithTag(2, selectionIndicator.getTrack_bar());
        }
        return selectionIndicator.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(3, selectionIndicator.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.TabStyle.SelectionIndicator selectionIndicator = (StackedWidget.TabStyle.SelectionIndicator) obj;
        StackedWidget.TabStyle.BarConfig selected_bar = selectionIndicator.getSelected_bar();
        StackedWidget.TabStyle.BarConfig barConfigRedact = selected_bar != null ? StackedWidget.TabStyle.BarConfig.ADAPTER.redact(selected_bar) : null;
        StackedWidget.TabStyle.BarConfig track_bar = selectionIndicator.getTrack_bar();
        StackedWidget.TabStyle.BarConfig barConfigRedact2 = track_bar != null ? StackedWidget.TabStyle.BarConfig.ADAPTER.redact(track_bar) : null;
        Padding padding = selectionIndicator.getPadding();
        return new StackedWidget.TabStyle.SelectionIndicator(barConfigRedact, barConfigRedact2, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle.SelectionIndicator selectionIndicator = (StackedWidget.TabStyle.SelectionIndicator) obj;
        reverseProtoWriter.writeBytes(selectionIndicator.unknownFields());
        if (selectionIndicator.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 3, selectionIndicator.getPadding());
        }
        if (selectionIndicator.getTrack_bar() != null) {
            StackedWidget.TabStyle.BarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, selectionIndicator.getTrack_bar());
        }
        if (selectionIndicator.getSelected_bar() != null) {
            StackedWidget.TabStyle.BarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, selectionIndicator.getSelected_bar());
        }
    }
}
