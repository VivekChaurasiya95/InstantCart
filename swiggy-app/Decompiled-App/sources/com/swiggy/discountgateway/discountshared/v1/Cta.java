package com.swiggy.discountgateway.discountshared.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "cta_type", "", "link", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "getCta_type", "()Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "Ljava/lang/String;", "getLink", "()Ljava/lang/String;", "getText", "Type", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Cta extends Message {

    @NotNull
    public static final ProtoAdapter<Cta> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, q.a(Cta.class), "type.googleapis.com/com.swiggy.discountgateway.discountshared.v1.Cta", Syntax.PROTO_3, null, "com/swiggy/discountgateway/discountshared/v1/presentation.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Cta$Type#ADAPTER", jsonName = "ctaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Type cta_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    public /* synthetic */ Cta(Type type, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Cta a(Cta cta, ByteString byteString) {
        Type type = cta.cta_type;
        String str = cta.link;
        String str2 = cta.text;
        cta.getClass();
        type.getClass();
        str.getClass();
        str2.getClass();
        byteString.getClass();
        return new Cta(type, str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Cta)) {
            return false;
        }
        Cta cta = (Cta) obj;
        return Intrinsics.e(unknownFields(), cta.unknownFields()) && Intrinsics.e(this.cta_type, cta.cta_type) && Intrinsics.e(this.link, cta.link) && Intrinsics.e(this.text, cta.text);
    }

    @NotNull
    public final Type getCta_type() {
        return this.cta_type;
    }

    @NotNull
    public final String getLink() {
        return this.link;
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
        int iHashCode = this.text.hashCode() + w.b((this.cta_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.link);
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
        arrayList.add("cta_type=" + this.cta_type);
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Cta{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_EXTERNAL_LINK", "TYPE_INTERNAL_LINK", "TYPE_DEEP_LINK", "Unrecognized", "Companion", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_DEEP_LINK;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_EXTERNAL_LINK;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_INTERNAL_LINK;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$Unrecognized;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new d(q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26667a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Type a(int i2) {
                if (i2 == 0) {
                    return TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return TYPE_EXTERNAL_LINK.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : TYPE_DEEP_LINK.INSTANCE;
                }
                return TYPE_INTERNAL_LINK.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_DEEP_LINK;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_DEEP_LINK extends Type {

            @NotNull
            public static final TYPE_DEEP_LINK INSTANCE = new TYPE_DEEP_LINK();

            private TYPE_DEEP_LINK() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_DEEP_LINK);
            }

            public final int hashCode() {
                return -705991077;
            }

            public final String toString() {
                return "TYPE_DEEP_LINK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_EXTERNAL_LINK;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_EXTERNAL_LINK extends Type {

            @NotNull
            public static final TYPE_EXTERNAL_LINK INSTANCE = new TYPE_EXTERNAL_LINK();

            private TYPE_EXTERNAL_LINK() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_EXTERNAL_LINK);
            }

            public final int hashCode() {
                return 1432509404;
            }

            public final String toString() {
                return "TYPE_EXTERNAL_LINK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_INTERNAL_LINK;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INTERNAL_LINK extends Type {

            @NotNull
            public static final TYPE_INTERNAL_LINK INSTANCE = new TYPE_INTERNAL_LINK();

            private TYPE_INTERNAL_LINK() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INTERNAL_LINK);
            }

            public final int hashCode() {
                return -1031929814;
            }

            public final String toString() {
                return "TYPE_INTERNAL_LINK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INVALID extends Type {

            @NotNull
            public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

            private TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INVALID);
            }

            public final int hashCode() {
                return -1797574587;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type$Unrecognized;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta$Type;", "", "value", "<init>", "(I)V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Type {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.discountgateway.discountshared.v1.Cta.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26667a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Type(int i2) {
            this.f26667a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26667a() {
            return this.f26667a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Cta() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cta(@NotNull Type type, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        type.getClass();
        str.getClass();
        str2.getClass();
        byteString.getClass();
        this.cta_type = type;
        this.link = str;
        this.text = str2;
    }
}
