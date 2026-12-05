package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FreeDeliveryInfo;", "Lcom/squareup/wire/Message;", "", "", "color", "bgcolor", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "count", "image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "getBgcolor", "getText", "I", "getCount", "()I", "getImage_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FreeDeliveryInfo extends Message {

    @NotNull
    public static final ProtoAdapter<FreeDeliveryInfo> ADAPTER = new l8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FreeDeliveryInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FreeDeliveryInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/fyi_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String bgcolor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    public /* synthetic */ FreeDeliveryInfo(String str, String str2, String str3, int i2, String str4, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static FreeDeliveryInfo a(FreeDeliveryInfo freeDeliveryInfo, ByteString byteString) {
        String str = freeDeliveryInfo.color;
        String str2 = freeDeliveryInfo.bgcolor;
        String str3 = freeDeliveryInfo.text;
        int i2 = freeDeliveryInfo.count;
        String str4 = freeDeliveryInfo.image_id;
        freeDeliveryInfo.getClass();
        return new FreeDeliveryInfo(str, str2, str3, i2, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FreeDeliveryInfo)) {
            return false;
        }
        FreeDeliveryInfo freeDeliveryInfo = (FreeDeliveryInfo) obj;
        return Intrinsics.e(unknownFields(), freeDeliveryInfo.unknownFields()) && Intrinsics.e(this.color, freeDeliveryInfo.color) && Intrinsics.e(this.bgcolor, freeDeliveryInfo.bgcolor) && Intrinsics.e(this.text, freeDeliveryInfo.text) && this.count == freeDeliveryInfo.count && Intrinsics.e(this.image_id, freeDeliveryInfo.image_id);
    }

    @NotNull
    public final String getBgcolor() {
        return this.bgcolor;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.image_id.hashCode() + androidx.camera.camera2.internal.l.b(this.count, defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.color), 37, this.bgcolor), 37, this.text), 37);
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
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        com.google.android.gms.internal.ads.a.v("bgcolor=", Internal.sanitize(this.bgcolor), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.appsflyer.internal.k.q(this.count, "count=", arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FreeDeliveryInfo{", "}", null, 56);
    }

    public FreeDeliveryInfo() {
        this(null, null, null, 0, null, null, 63, null);
    }

    public FreeDeliveryInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.bgcolor = str2;
        this.text = str3;
        this.count = i2;
        this.image_id = str4;
    }
}
