package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaAction;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, "Lcom/swiggy/presentation/dinersone/v1/CtaAction$Meta;", "meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/CtaAction$Meta;Lokio/ByteString;)V", "Ljava/lang/String;", "getAction_type", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/CtaAction$Meta;", "getMeta", "()Lcom/swiggy/presentation/dinersone/v1/CtaAction$Meta;", "Meta", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CtaAction extends Message {

    @NotNull
    public static final ProtoAdapter<CtaAction> ADAPTER = new m(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CtaAction.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.CtaAction", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dineout_utils.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "actionType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String action_type;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.CtaAction$Meta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Meta meta;

    public /* synthetic */ CtaAction(String str, Meta meta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : meta, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static CtaAction a(CtaAction ctaAction, Meta meta, ByteString byteString) {
        String str = ctaAction.action_type;
        ctaAction.getClass();
        return new CtaAction(str, meta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CtaAction)) {
            return false;
        }
        CtaAction ctaAction = (CtaAction) obj;
        return Intrinsics.e(unknownFields(), ctaAction.unknownFields()) && Intrinsics.e(this.action_type, ctaAction.action_type) && Intrinsics.e(this.meta, ctaAction.meta);
    }

    @NotNull
    public final String getAction_type() {
        return this.action_type;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.action_type);
        Meta meta = this.meta;
        int iHashCode = iB + (meta != null ? meta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("action_type=", Internal.sanitize(this.action_type), arrayList);
        Meta meta = this.meta;
        if (meta != null) {
            arrayList.add("meta=" + meta);
        }
        return CollectionsKt.b0(arrayList, ", ", "CtaAction{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaAction$Meta;", "Lcom/squareup/wire/Message;", "", "", "deeplink", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getDeeplink", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Meta extends Message {

        @NotNull
        public static final ProtoAdapter<Meta> ADAPTER = new n(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Meta.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.CtaAction.Meta", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dineout_utils.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String deeplink;

        public /* synthetic */ Meta(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static Meta a(Meta meta, ByteString byteString) {
            String str = meta.deeplink;
            meta.getClass();
            return new Meta(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Meta)) {
                return false;
            }
            Meta meta = (Meta) obj;
            return Intrinsics.e(unknownFields(), meta.unknownFields()) && Intrinsics.e(this.deeplink, meta.deeplink);
        }

        @NotNull
        public final String getDeeplink() {
            return this.deeplink;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.deeplink.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("deeplink=", Internal.sanitize(this.deeplink), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Meta{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Meta() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Meta(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.deeplink = str;
        }
    }

    public CtaAction() {
        this(null, null, null, 7, null);
    }

    public CtaAction(@NotNull String str, Meta meta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.action_type = str;
        this.meta = meta;
    }
}
