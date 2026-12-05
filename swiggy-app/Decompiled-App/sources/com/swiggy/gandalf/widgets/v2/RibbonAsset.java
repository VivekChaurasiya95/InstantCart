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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RibbonAsset;", "Lcom/squareup/wire/Message;", "", "", "icon", "", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IILokio/ByteString;)V", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "I", "getHeight", "()I", "getWidth", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RibbonAsset extends Message {

    @NotNull
    public static final ProtoAdapter<RibbonAsset> ADAPTER = new qk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RibbonAsset.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RibbonAsset", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/coupons.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int width;

    public /* synthetic */ RibbonAsset(String str, int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static RibbonAsset a(RibbonAsset ribbonAsset, ByteString byteString) {
        String str = ribbonAsset.icon;
        int i2 = ribbonAsset.height;
        int i3 = ribbonAsset.width;
        ribbonAsset.getClass();
        return new RibbonAsset(str, i2, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RibbonAsset)) {
            return false;
        }
        RibbonAsset ribbonAsset = (RibbonAsset) obj;
        return Intrinsics.e(unknownFields(), ribbonAsset.unknownFields()) && Intrinsics.e(this.icon, ribbonAsset.icon) && this.height == ribbonAsset.height && this.width == ribbonAsset.width;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.width) + androidx.camera.camera2.internal.l.b(this.height, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon), 37);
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
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RibbonAsset{", "}", null, 56);
    }

    public RibbonAsset() {
        this(null, 0, 0, null, 15, null);
    }

    public RibbonAsset(@NotNull String str, int i2, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.height = i2;
        this.width = i3;
    }
}
