package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b4 extends ProtoAdapter {
    /* JADX WARN: Code duplicated, block: B:25:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x001e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x001b. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:4:0x0014 for B:6:0x001b already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x009e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r19) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.gandalf.widgets.v2.b4.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContainerStyle containerStyle = (ContainerStyle) obj;
        if (containerStyle.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(containerStyle.getWidth()));
        }
        if (containerStyle.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(containerStyle.getHeight()));
        }
        if (containerStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 3, containerStyle.getPadding());
        }
        if (containerStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 4, containerStyle.getMargin());
        }
        if (containerStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 5, containerStyle.getCorner_radius());
        }
        if (containerStyle.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 6, containerStyle.getBackground());
        }
        if (containerStyle.getDimension() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 7, containerStyle.getDimension());
        }
        if (containerStyle.getChevron() != null) {
            Chevron.ADAPTER.encodeWithTag(protoWriter, 8, containerStyle.getChevron());
        }
        if (containerStyle.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 9, containerStyle.getBorder_style());
        }
        if (containerStyle.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 10, containerStyle.getGradient_style());
        }
        if (!Intrinsics.e(containerStyle.getJustify_content(), JustifyContent.JUSTIFY_CONTENT_INVALID.INSTANCE)) {
            JustifyContent.ADAPTER.encodeWithTag(protoWriter, 11, containerStyle.getJustify_content());
        }
        protoWriter.writeBytes(containerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContainerStyle containerStyle = (ContainerStyle) obj;
        int iE = containerStyle.unknownFields().e();
        if (containerStyle.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(containerStyle.getWidth()));
        }
        if (containerStyle.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(containerStyle.getHeight()));
        }
        if (containerStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(3, containerStyle.getPadding());
        }
        if (containerStyle.getMargin() != null) {
            iE += Margin.ADAPTER.encodedSizeWithTag(4, containerStyle.getMargin());
        }
        if (containerStyle.getCorner_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(5, containerStyle.getCorner_radius());
        }
        if (containerStyle.getBackground() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(6, containerStyle.getBackground());
        }
        if (containerStyle.getDimension() != null) {
            iE += Style.ADAPTER.encodedSizeWithTag(7, containerStyle.getDimension());
        }
        if (containerStyle.getChevron() != null) {
            iE += Chevron.ADAPTER.encodedSizeWithTag(8, containerStyle.getChevron());
        }
        if (containerStyle.getBorder_style() != null) {
            iE += BorderStyle.ADAPTER.encodedSizeWithTag(9, containerStyle.getBorder_style());
        }
        if (containerStyle.getGradient_style() != null) {
            iE += GradientStyle.ADAPTER.encodedSizeWithTag(10, containerStyle.getGradient_style());
        }
        return !Intrinsics.e(containerStyle.getJustify_content(), JustifyContent.JUSTIFY_CONTENT_INVALID.INSTANCE) ? JustifyContent.ADAPTER.encodedSizeWithTag(11, containerStyle.getJustify_content()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContainerStyle containerStyle = (ContainerStyle) obj;
        Padding padding = containerStyle.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        Margin margin = containerStyle.getMargin();
        Margin marginRedact = margin != null ? Margin.ADAPTER.redact(margin) : null;
        CornerRadius corner_radius = containerStyle.getCorner_radius();
        CornerRadius cornerRadiusRedact = corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null;
        BackgroundDetails background = containerStyle.getBackground();
        BackgroundDetails backgroundDetailsRedact = background != null ? BackgroundDetails.ADAPTER.redact(background) : null;
        Style dimension = containerStyle.getDimension();
        Style styleRedact = dimension != null ? Style.ADAPTER.redact(dimension) : null;
        Chevron chevron = containerStyle.getChevron();
        Chevron chevronRedact = chevron != null ? Chevron.ADAPTER.redact(chevron) : null;
        BorderStyle border_style = containerStyle.getBorder_style();
        BorderStyle borderStyleRedact = border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null;
        GradientStyle gradient_style = containerStyle.getGradient_style();
        return ContainerStyle.a(containerStyle, paddingRedact, marginRedact, cornerRadiusRedact, backgroundDetailsRedact, styleRedact, chevronRedact, borderStyleRedact, gradient_style != null ? GradientStyle.ADAPTER.redact(gradient_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContainerStyle containerStyle = (ContainerStyle) obj;
        reverseProtoWriter.writeBytes(containerStyle.unknownFields());
        if (!Intrinsics.e(containerStyle.getJustify_content(), JustifyContent.JUSTIFY_CONTENT_INVALID.INSTANCE)) {
            JustifyContent.ADAPTER.encodeWithTag(reverseProtoWriter, 11, containerStyle.getJustify_content());
        }
        if (containerStyle.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 10, containerStyle.getGradient_style());
        }
        if (containerStyle.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 9, containerStyle.getBorder_style());
        }
        if (containerStyle.getChevron() != null) {
            Chevron.ADAPTER.encodeWithTag(reverseProtoWriter, 8, containerStyle.getChevron());
        }
        if (containerStyle.getDimension() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 7, containerStyle.getDimension());
        }
        if (containerStyle.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 6, containerStyle.getBackground());
        }
        if (containerStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 5, containerStyle.getCorner_radius());
        }
        if (containerStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 4, containerStyle.getMargin());
        }
        if (containerStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 3, containerStyle.getPadding());
        }
        if (containerStyle.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(containerStyle.getHeight()));
        }
        if (containerStyle.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(containerStyle.getWidth()));
        }
    }
}
