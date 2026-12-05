package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/NudgeCta;", "Lcom/squareup/wire/Message;", "", "", "cta_text", "", "Lcom/swiggy/sf/foundation/gateway/v1/NudgeAction;", "nudge_actions", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getCta_text", "()Ljava/lang/String;", "Ljava/util/List;", "getNudge_actions", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeCta extends Message {

    @NotNull
    public static final ProtoAdapter<NudgeCta> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeCta.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.NudgeCta", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String cta_text;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.NudgeAction#ADAPTER", jsonName = "nudgeActions", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<NudgeAction> nudge_actions;

    public NudgeCta(String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static NudgeCta a(NudgeCta nudgeCta, List list, ByteString byteString) {
        String str = nudgeCta.cta_text;
        nudgeCta.getClass();
        return new NudgeCta(str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NudgeCta)) {
            return false;
        }
        NudgeCta nudgeCta = (NudgeCta) obj;
        return Intrinsics.e(unknownFields(), nudgeCta.unknownFields()) && Intrinsics.e(this.cta_text, nudgeCta.cta_text) && Intrinsics.e(this.nudge_actions, nudgeCta.nudge_actions);
    }

    @NotNull
    public final String getCta_text() {
        return this.cta_text;
    }

    @NotNull
    public final List<NudgeAction> getNudge_actions() {
        return this.nudge_actions;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.nudge_actions.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.cta_text);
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
        com.google.android.gms.internal.ads.a.v("cta_text=", Internal.sanitize(this.cta_text), arrayList);
        if (!this.nudge_actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("nudge_actions=", arrayList, this.nudge_actions);
        }
        return CollectionsKt.b0(arrayList, ", ", "NudgeCta{", "}", null, 56);
    }

    public NudgeCta() {
        this(null, null, null, 7, null);
    }

    public NudgeCta(@NotNull String str, @NotNull List<NudgeAction> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta_text = str;
        this.nudge_actions = Internal.immutableCopyOf("nudge_actions", list);
    }
}
