package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PollingWidget;", "Lcom/squareup/wire/Message;", "", "", "id", "", "update_interval_seconds", "Lcom/squareup/wire/AnyMessage;", "info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILcom/squareup/wire/AnyMessage;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getUpdate_interval_seconds", "()I", "Lcom/squareup/wire/AnyMessage;", "getInfo", "()Lcom/squareup/wire/AnyMessage;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PollingWidget extends Message {

    @NotNull
    public static final ProtoAdapter<PollingWidget> ADAPTER = new yh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PollingWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PollingWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/polling_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final AnyMessage info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "updateIntervalSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int update_interval_seconds;

    public /* synthetic */ PollingWidget(String str, int i2, AnyMessage anyMessage, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : anyMessage, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static PollingWidget a(PollingWidget pollingWidget, AnyMessage anyMessage, ByteString byteString) {
        String str = pollingWidget.id;
        int i2 = pollingWidget.update_interval_seconds;
        pollingWidget.getClass();
        return new PollingWidget(str, i2, anyMessage, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PollingWidget)) {
            return false;
        }
        PollingWidget pollingWidget = (PollingWidget) obj;
        return Intrinsics.e(unknownFields(), pollingWidget.unknownFields()) && Intrinsics.e(this.id, pollingWidget.id) && this.update_interval_seconds == pollingWidget.update_interval_seconds && Intrinsics.e(this.info, pollingWidget.info);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final AnyMessage getInfo() {
        return this.info;
    }

    public final int getUpdate_interval_seconds() {
        return this.update_interval_seconds;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.update_interval_seconds, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37);
        AnyMessage anyMessage = this.info;
        int iHashCode = iB + (anyMessage != null ? anyMessage.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.q(this.update_interval_seconds, "update_interval_seconds=", arrayList);
        AnyMessage anyMessage = this.info;
        if (anyMessage != null) {
            arrayList.add("info=" + anyMessage);
        }
        return CollectionsKt.b0(arrayList, ", ", "PollingWidget{", "}", null, 56);
    }

    public PollingWidget() {
        this(null, 0, null, null, 15, null);
    }

    public PollingWidget(@NotNull String str, int i2, AnyMessage anyMessage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.update_interval_seconds = i2;
        this.info = anyMessage;
    }
}
