package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageTooltipInfo;", "Lcom/squareup/wire/Message;", "", "", "anchor", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "colour", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILokio/ByteString;)V", "Ljava/lang/String;", "getAnchor", "()Ljava/lang/String;", "getImage", "getColour", "I", "getWidth", "()I", "getHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageTooltipInfo extends Message {

    @NotNull
    public static final ProtoAdapter<ImageTooltipInfo> ADAPTER = new ib(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageTooltipInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageTooltipInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tooltipinfo.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int width;

    public /* synthetic */ ImageTooltipInfo(String str, String str2, String str3, int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static ImageTooltipInfo a(ImageTooltipInfo imageTooltipInfo, ByteString byteString) {
        String str = imageTooltipInfo.anchor;
        String str2 = imageTooltipInfo.image;
        String str3 = imageTooltipInfo.colour;
        int i2 = imageTooltipInfo.width;
        int i3 = imageTooltipInfo.height;
        imageTooltipInfo.getClass();
        return new ImageTooltipInfo(str, str2, str3, i2, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageTooltipInfo)) {
            return false;
        }
        ImageTooltipInfo imageTooltipInfo = (ImageTooltipInfo) obj;
        return Intrinsics.e(unknownFields(), imageTooltipInfo.unknownFields()) && Intrinsics.e(this.anchor, imageTooltipInfo.anchor) && Intrinsics.e(this.image, imageTooltipInfo.image) && Intrinsics.e(this.colour, imageTooltipInfo.colour) && this.width == imageTooltipInfo.width && this.height == imageTooltipInfo.height;
    }

    @NotNull
    public final String getAnchor() {
        return this.anchor;
    }

    @NotNull
    public final String getColour() {
        return this.colour;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.height) + androidx.camera.camera2.internal.l.b(this.width, defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.anchor), 37, this.image), 37, this.colour), 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("anchor=", Internal.sanitize(this.anchor), arrayList);
        com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
        com.google.android.gms.internal.ads.a.v("colour=", Internal.sanitize(this.colour), arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ImageTooltipInfo{", "}", null, 56);
    }

    public ImageTooltipInfo() {
        this(null, null, null, 0, 0, null, 63, null);
    }

    public ImageTooltipInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.anchor = str;
        this.image = str2;
        this.colour = str3;
        this.width = i2;
        this.height = i3;
    }
}
