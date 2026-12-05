package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.messaging.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dBK\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BotSummary;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Label;", Constants.ScionAnalytics.PARAM_LABEL, "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "type", "source_image_id", "", "source_images", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Label;Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Label;", "getLabel", "()Lcom/swiggy/gandalf/widgets/v2/Label;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "getSource_image_id", "Ljava/util/List;", "getSource_images", "()Ljava/util/List;", "Type", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BotSummary extends Message {

    @NotNull
    public static final ProtoAdapter<BotSummary> ADAPTER = new j1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BotSummary.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BotSummary", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bot_summary.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Label label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sourceImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String source_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sourceImages", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> source_images;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BotSummary$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final Type type;

    public BotSummary(String str, Label label, Type type, String str2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : label, (i2 & 4) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static BotSummary a(BotSummary botSummary, Label label, ByteString byteString) {
        String str = botSummary.id;
        Type type = botSummary.type;
        String str2 = botSummary.source_image_id;
        List<String> list = botSummary.source_images;
        botSummary.getClass();
        return new BotSummary(str, label, type, str2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BotSummary)) {
            return false;
        }
        BotSummary botSummary = (BotSummary) obj;
        return Intrinsics.e(unknownFields(), botSummary.unknownFields()) && Intrinsics.e(this.id, botSummary.id) && Intrinsics.e(this.label, botSummary.label) && Intrinsics.e(this.type, botSummary.type) && Intrinsics.e(this.source_image_id, botSummary.source_image_id) && Intrinsics.e(this.source_images, botSummary.source_images);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Label getLabel() {
        return this.label;
    }

    @NotNull
    public final String getSource_image_id() {
        return this.source_image_id;
    }

    @NotNull
    public final List<String> getSource_images() {
        return this.source_images;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Label label = this.label;
        int iHashCode = this.source_images.hashCode() + defpackage.w.b((this.type.hashCode() + ((iB + (label != null ? label.hashCode() : 0)) * 37)) * 37, 37, this.source_image_id);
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
        Label label = this.label;
        if (label != null) {
            arrayList.add("label=" + label);
        }
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("source_image_id=", Internal.sanitize(this.source_image_id), arrayList);
        if (!this.source_images.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("source_images=", Internal.sanitize(this.source_images), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BotSummary{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_SUMMARY", "TYPE_FOLLOWUP_QUESTION", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$TYPE_FOLLOWUP_QUESTION;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$TYPE_SUMMARY;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new k1(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26686a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$TYPE_FOLLOWUP_QUESTION;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_FOLLOWUP_QUESTION extends Type {

            @NotNull
            public static final TYPE_FOLLOWUP_QUESTION INSTANCE = new TYPE_FOLLOWUP_QUESTION();

            private TYPE_FOLLOWUP_QUESTION() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_FOLLOWUP_QUESTION);
            }

            public final int hashCode() {
                return -980571524;
            }

            public final String toString() {
                return "TYPE_FOLLOWUP_QUESTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -807594150;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$TYPE_SUMMARY;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_SUMMARY extends Type {

            @NotNull
            public static final TYPE_SUMMARY INSTANCE = new TYPE_SUMMARY();

            private TYPE_SUMMARY() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_SUMMARY);
            }

            public final int hashCode() {
                return -330052343;
            }

            public final String toString() {
                return "TYPE_SUMMARY";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BotSummary$Type;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.gandalf.widgets.v2.BotSummary.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26747a() {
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
            this.f26686a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 == 0) {
                return TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TYPE_FOLLOWUP_QUESTION.INSTANCE;
            }
            return TYPE_SUMMARY.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26747a() {
            return this.f26686a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public BotSummary() {
        this(null, null, null, null, null, null, 63, null);
    }

    public BotSummary(@NotNull String str, Label label, @NotNull Type type, @NotNull String str2, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.label = label;
        this.type = type;
        this.source_image_id = str2;
        this.source_images = Internal.immutableCopyOf("source_images", list);
    }
}
