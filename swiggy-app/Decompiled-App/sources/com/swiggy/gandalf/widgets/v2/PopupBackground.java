package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u0012\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopupBackground;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "", "delay", "image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getUrl$annotations", "()V", "I", "getDelay", "()I", "getDelay$annotations", "getImage_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PopupBackground extends Message {

    @NotNull
    public static final ProtoAdapter<PopupBackground> ADAPTER = new hi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopupBackground.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PopupBackground", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int delay;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String url;

    public /* synthetic */ PopupBackground(String str, int i2, String str2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static PopupBackground a(PopupBackground popupBackground, ByteString byteString) {
        String str = popupBackground.url;
        int i2 = popupBackground.delay;
        String str2 = popupBackground.image_id;
        popupBackground.getClass();
        return new PopupBackground(str, i2, str2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getDelay$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getUrl$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PopupBackground)) {
            return false;
        }
        PopupBackground popupBackground = (PopupBackground) obj;
        return Intrinsics.e(unknownFields(), popupBackground.unknownFields()) && Intrinsics.e(this.url, popupBackground.url) && this.delay == popupBackground.delay && Intrinsics.e(this.image_id, popupBackground.image_id);
    }

    public final int getDelay() {
        return this.delay;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.image_id.hashCode() + androidx.camera.camera2.internal.l.b(this.delay, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.url), 37);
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
        com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
        com.appsflyer.internal.k.q(this.delay, "delay=", arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PopupBackground{", "}", null, 56);
    }

    public PopupBackground() {
        this(null, 0, null, null, 15, null);
    }

    public PopupBackground(@NotNull String str, int i2, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.url = str;
        this.delay = i2;
        this.image_id = str2;
    }
}
