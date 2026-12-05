package com.swiggy.gandalf.widgets.v2;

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
public final class x3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Container.Header headerDecode = null;
        Container.Background backgroundDecode = null;
        Layout.ContainerStyle containerStyleDecode = null;
        AnimationConfig animationConfigDecode = null;
        Container.ContainerSize containerSizeDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Container(strDecode, headerDecode, backgroundDecode, containerStyleDecode, animationConfigDecode, arrayList, containerSizeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    headerDecode = Container.Header.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    backgroundDecode = Container.Background.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(Card.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Container container = (Container) obj;
        if (!Intrinsics.e(container.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, container.getId());
        }
        if (container.getHeader_() != null) {
            Container.Header.ADAPTER.encodeWithTag(protoWriter, 2, container.getHeader_());
        }
        if (container.getBackground() != null) {
            Container.Background.ADAPTER.encodeWithTag(protoWriter, 3, container.getBackground());
        }
        if (container.getStyle() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 4, container.getStyle());
        }
        if (container.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 5, container.getAnimation());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, container.getCards());
        if (container.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 7, container.getSize());
        }
        protoWriter.writeBytes(container.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Container container = (Container) obj;
        int iE = container.unknownFields().e();
        if (!Intrinsics.e(container.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, container.getId());
        }
        if (container.getHeader_() != null) {
            iE += Container.Header.ADAPTER.encodedSizeWithTag(2, container.getHeader_());
        }
        if (container.getBackground() != null) {
            iE += Container.Background.ADAPTER.encodedSizeWithTag(3, container.getBackground());
        }
        if (container.getStyle() != null) {
            iE += Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(4, container.getStyle());
        }
        if (container.getAnimation() != null) {
            iE += AnimationConfig.ADAPTER.encodedSizeWithTag(5, container.getAnimation());
        }
        int iEncodedSizeWithTag = Card.ADAPTER.asRepeated().encodedSizeWithTag(6, container.getCards()) + iE;
        return container.getSize() != null ? Container.ContainerSize.ADAPTER.encodedSizeWithTag(7, container.getSize()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Container container = (Container) obj;
        Container.Header header_ = container.getHeader_();
        Container.Header headerRedact = header_ != null ? Container.Header.ADAPTER.redact(header_) : null;
        Container.Background background = container.getBackground();
        Container.Background backgroundRedact = background != null ? Container.Background.ADAPTER.redact(background) : null;
        Layout.ContainerStyle style = container.getStyle();
        Layout.ContainerStyle containerStyleRedact = style != null ? Layout.ContainerStyle.ADAPTER.redact(style) : null;
        AnimationConfig animation = container.getAnimation();
        AnimationConfig animationConfigRedact = animation != null ? AnimationConfig.ADAPTER.redact(animation) : null;
        List listM256redactElements = Internal.m256redactElements(container.getCards(), Card.ADAPTER);
        Container.ContainerSize size = container.getSize();
        return Container.a(container, headerRedact, backgroundRedact, containerStyleRedact, animationConfigRedact, listM256redactElements, size != null ? Container.ContainerSize.ADAPTER.redact(size) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Container container = (Container) obj;
        reverseProtoWriter.writeBytes(container.unknownFields());
        if (container.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 7, container.getSize());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, container.getCards());
        if (container.getAnimation() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, container.getAnimation());
        }
        if (container.getStyle() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, container.getStyle());
        }
        if (container.getBackground() != null) {
            Container.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 3, container.getBackground());
        }
        if (container.getHeader_() != null) {
            Container.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 2, container.getHeader_());
        }
        if (Intrinsics.e(container.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, container.getId());
    }
}
