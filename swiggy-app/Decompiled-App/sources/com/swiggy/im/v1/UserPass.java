package com.swiggy.im.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/swiggy/im/v1/UserPass;", "Lcom/squareup/wire/Message;", "", "", "spin_id", "", "max_usage", "redeemed_count", "Lcom/swiggy/im/v1/UserPass$Comms;", "comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IILcom/swiggy/im/v1/UserPass$Comms;Lokio/ByteString;)V", "Ljava/lang/String;", "getSpin_id", "()Ljava/lang/String;", "I", "getMax_usage", "()I", "getRedeemed_count", "Lcom/swiggy/im/v1/UserPass$Comms;", "getComms", "()Lcom/swiggy/im/v1/UserPass$Comms;", "Comms", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserPass extends Message {

    @NotNull
    public static final ProtoAdapter<UserPass> ADAPTER = new z5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UserPass.class), "type.googleapis.com/swiggy.im.v1.UserPass", Syntax.PROTO_3, null, "swiggy/im/v1/item_pass.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.UserPass$Comms#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Comms comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "maxUsage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int max_usage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "redeemedCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int redeemed_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spinId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String spin_id;

    public /* synthetic */ UserPass(String str, int i2, int i3, Comms comms, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : comms, (i4 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static UserPass a(UserPass userPass, Comms comms, ByteString byteString) {
        String str = userPass.spin_id;
        int i2 = userPass.max_usage;
        int i3 = userPass.redeemed_count;
        userPass.getClass();
        return new UserPass(str, i2, i3, comms, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserPass)) {
            return false;
        }
        UserPass userPass = (UserPass) obj;
        return Intrinsics.e(unknownFields(), userPass.unknownFields()) && Intrinsics.e(this.spin_id, userPass.spin_id) && this.max_usage == userPass.max_usage && this.redeemed_count == userPass.redeemed_count && Intrinsics.e(this.comms, userPass.comms);
    }

    public final Comms getComms() {
        return this.comms;
    }

    public final int getMax_usage() {
        return this.max_usage;
    }

    public final int getRedeemed_count() {
        return this.redeemed_count;
    }

    @NotNull
    public final String getSpin_id() {
        return this.spin_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.redeemed_count, androidx.camera.camera2.internal.l.b(this.max_usage, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.spin_id), 37), 37);
        Comms comms = this.comms;
        int iHashCode = iB + (comms != null ? comms.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("spin_id=", Internal.sanitize(this.spin_id), arrayList);
        com.appsflyer.internal.k.q(this.max_usage, "max_usage=", arrayList);
        com.appsflyer.internal.k.q(this.redeemed_count, "redeemed_count=", arrayList);
        Comms comms = this.comms;
        if (comms != null) {
            arrayList.add("comms=" + comms);
        }
        return CollectionsKt.b0(arrayList, ", ", "UserPass{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/UserPass$Comms;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Comms extends Message {

        @NotNull
        public static final ProtoAdapter<Comms> ADAPTER = new y5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Comms.class), "type.googleapis.com/swiggy.im.v1.UserPass.Comms", Syntax.PROTO_3, null, "swiggy/im/v1/item_pass.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String description;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public /* synthetic */ Comms(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Comms a(Comms comms, ByteString byteString) {
            String str = comms.title;
            String str2 = comms.description;
            comms.getClass();
            return new Comms(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Comms)) {
                return false;
            }
            Comms comms = (Comms) obj;
            return Intrinsics.e(unknownFields(), comms.unknownFields()) && Intrinsics.e(this.title, comms.title) && Intrinsics.e(this.description, comms.description);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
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
            int iHashCode = this.description.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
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
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Comms{", "}", null, 56);
        }

        public Comms() {
            this(null, null, null, 7, null);
        }

        public Comms(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.description = str2;
        }
    }

    public UserPass() {
        this(null, 0, 0, null, null, 31, null);
    }

    public UserPass(@NotNull String str, int i2, int i3, Comms comms, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.spin_id = str;
        this.max_usage = i2;
        this.redeemed_count = i3;
        this.comms = comms;
    }
}
