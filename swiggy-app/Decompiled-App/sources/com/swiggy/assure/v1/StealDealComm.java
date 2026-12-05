package com.swiggy.assure.v1;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/assure/v1/StealDealComm;", "Lcom/squareup/wire/Message;", "", "", "icon_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "progress_bar_value", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getIcon_id", "()Ljava/lang/String;", "getText", "I", "getProgress_bar_value", "()I", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StealDealComm extends Message {

    @NotNull
    public static final ProtoAdapter<StealDealComm> ADAPTER = new x(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StealDealComm.class), "type.googleapis.com/swiggy.assure.v1.StealDealComm", Syntax.PROTO_3, null, "swiggy/assure/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "progressBarValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int progress_bar_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    public /* synthetic */ StealDealComm(String str, String str2, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StealDealComm a(StealDealComm stealDealComm, ByteString byteString) {
        String str = stealDealComm.icon_id;
        String str2 = stealDealComm.text;
        int i2 = stealDealComm.progress_bar_value;
        stealDealComm.getClass();
        return new StealDealComm(str, str2, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StealDealComm)) {
            return false;
        }
        StealDealComm stealDealComm = (StealDealComm) obj;
        return Intrinsics.e(unknownFields(), stealDealComm.unknownFields()) && Intrinsics.e(this.icon_id, stealDealComm.icon_id) && Intrinsics.e(this.text, stealDealComm.text) && this.progress_bar_value == stealDealComm.progress_bar_value;
    }

    @NotNull
    public final String getIcon_id() {
        return this.icon_id;
    }

    public final int getProgress_bar_value() {
        return this.progress_bar_value;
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
        int iHashCode = Integer.hashCode(this.progress_bar_value) + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_id), 37, this.text);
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
        com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.appsflyer.internal.k.q(this.progress_bar_value, "progress_bar_value=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StealDealComm{", "}", null, 56);
    }

    public StealDealComm() {
        this(null, null, 0, null, 15, null);
    }

    public StealDealComm(@NotNull String str, @NotNull String str2, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_id = str;
        this.text = str2;
        this.progress_bar_value = i2;
    }
}
