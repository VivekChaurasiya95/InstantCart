package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/NudgeInfo;", "Lcom/squareup/wire/Message;", "", "", Constants.SessionReplay.OFFLINE_KEY_BODY, "img", EntityTileTextContainer.TITLE, "Lcom/swiggy/sf/foundation/gateway/v1/NudgeCta;", "cta_primary", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/NudgeCta;Lokio/ByteString;)V", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "getImg", "getTitle", "Lcom/swiggy/sf/foundation/gateway/v1/NudgeCta;", "getCta_primary", "()Lcom/swiggy/sf/foundation/gateway/v1/NudgeCta;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeInfo extends Message {

    @NotNull
    public static final ProtoAdapter<NudgeInfo> ADAPTER = new z(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeInfo.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.NudgeInfo", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String body;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.NudgeCta#ADAPTER", jsonName = "ctaPrimary", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final NudgeCta cta_primary;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    public /* synthetic */ NudgeInfo(String str, String str2, String str3, NudgeCta nudgeCta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : nudgeCta, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static NudgeInfo a(NudgeInfo nudgeInfo, NudgeCta nudgeCta, ByteString byteString) {
        String str = nudgeInfo.body;
        String str2 = nudgeInfo.img;
        String str3 = nudgeInfo.title;
        nudgeInfo.getClass();
        return new NudgeInfo(str, str2, str3, nudgeCta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NudgeInfo)) {
            return false;
        }
        NudgeInfo nudgeInfo = (NudgeInfo) obj;
        return Intrinsics.e(unknownFields(), nudgeInfo.unknownFields()) && Intrinsics.e(this.body, nudgeInfo.body) && Intrinsics.e(this.img, nudgeInfo.img) && Intrinsics.e(this.title, nudgeInfo.title) && Intrinsics.e(this.cta_primary, nudgeInfo.cta_primary);
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final NudgeCta getCta_primary() {
        return this.cta_primary;
    }

    @NotNull
    public final String getImg() {
        return this.img;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.body), 37, this.img), 37, this.title);
        NudgeCta nudgeCta = this.cta_primary;
        int iHashCode = iB + (nudgeCta != null ? nudgeCta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("body=", Internal.sanitize(this.body), arrayList);
        com.google.android.gms.internal.ads.a.v("img=", Internal.sanitize(this.img), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        NudgeCta nudgeCta = this.cta_primary;
        if (nudgeCta != null) {
            arrayList.add("cta_primary=" + nudgeCta);
        }
        return CollectionsKt.b0(arrayList, ", ", "NudgeInfo{", "}", null, 56);
    }

    public NudgeInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public NudgeInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, NudgeCta nudgeCta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.body = str;
        this.img = str2;
        this.title = str3;
        this.cta_primary = nudgeCta;
    }
}
