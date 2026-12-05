package com.swiggy.pos.service.grpc.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00010Bs\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJy\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00072\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b#\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b$\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b\r\u0010'R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/NextBasedAction;", "Lcom/squareup/wire/Message;", "", "", "type", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "ask_confirmation", "icon", "", "Lcom/swiggy/pos/service/grpc/v1/Button;", "buttons", "is_blocking", "", "meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;ZLjava/util/Map;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;ZLjava/util/Map;Lokio/ByteString;)Lcom/swiggy/pos/service/grpc/v1/NextBasedAction;", "Ljava/lang/String;", "getType", "getTitle", "getDescription", "Z", "getAsk_confirmation", "()Z", "getIcon", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "Ljava/util/Map;", "getMeta", "()Ljava/util/Map;", "Companion", "com/swiggy/pos/service/grpc/v1/z", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NextBasedAction extends Message {
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "askConfirmation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean ask_confirmation;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Button#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Button> buttons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isBlocking", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean is_blocking;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 7, tag = 8)
    @NotNull
    private final Map<String, String> meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    @NotNull
    public static final z Companion = new z();

    @NotNull
    public static final ProtoAdapter<NextBasedAction> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NextBasedAction.class), Syntax.PROTO_3);

    public NextBasedAction(String str, String str2, String str3, boolean z, String str4, List list, boolean z2, Map map, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? kotlin.collections.p0.c() : map, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NextBasedAction copy$default(NextBasedAction nextBasedAction, String str, String str2, String str3, boolean z, String str4, List list, boolean z2, Map map, ByteString byteString, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nextBasedAction.type;
        }
        if ((i2 & 2) != 0) {
            str2 = nextBasedAction.title;
        }
        if ((i2 & 4) != 0) {
            str3 = nextBasedAction.description;
        }
        if ((i2 & 8) != 0) {
            z = nextBasedAction.ask_confirmation;
        }
        if ((i2 & 16) != 0) {
            str4 = nextBasedAction.icon;
        }
        if ((i2 & 32) != 0) {
            list = nextBasedAction.buttons;
        }
        if ((i2 & 64) != 0) {
            z2 = nextBasedAction.is_blocking;
        }
        if ((i2 & 128) != 0) {
            map = nextBasedAction.meta;
        }
        if ((i2 & 256) != 0) {
            byteString = nextBasedAction.unknownFields();
        }
        Map map2 = map;
        ByteString byteString2 = byteString;
        List list2 = list;
        boolean z3 = z2;
        String str5 = str4;
        String str6 = str3;
        return nextBasedAction.copy(str, str2, str6, z, str5, list2, z3, map2, byteString2);
    }

    @NotNull
    public final NextBasedAction copy(@NotNull String type, @NotNull String title, @NotNull String description, boolean ask_confirmation, @NotNull String icon, @NotNull List<Button> buttons, boolean is_blocking, @NotNull Map<String, String> meta, @NotNull ByteString unknownFields) {
        return new NextBasedAction(type, title, description, ask_confirmation, icon, buttons, is_blocking, meta, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof NextBasedAction)) {
            return false;
        }
        NextBasedAction nextBasedAction = (NextBasedAction) other;
        return Intrinsics.e(unknownFields(), nextBasedAction.unknownFields()) && Intrinsics.e(this.type, nextBasedAction.type) && Intrinsics.e(this.title, nextBasedAction.title) && Intrinsics.e(this.description, nextBasedAction.description) && this.ask_confirmation == nextBasedAction.ask_confirmation && Intrinsics.e(this.icon, nextBasedAction.icon) && Intrinsics.e(this.buttons, nextBasedAction.buttons) && this.is_blocking == nextBasedAction.is_blocking && Intrinsics.e(this.meta, nextBasedAction.meta);
    }

    public final boolean getAsk_confirmation() {
        return this.ask_confirmation;
    }

    @NotNull
    public final List<Button> getButtons() {
        return this.buttons;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final Map<String, String> getMeta() {
        return this.meta;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.meta.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.title), 37, this.description), 37, this.ask_confirmation), 37, this.icon), 37, this.buttons), 37, this.is_blocking);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_blocking, reason: from getter */
    public final boolean getIs_blocking() {
        return this.is_blocking;
    }

    @kotlin.d
    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m262newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.appsflyer.internal.k.y("ask_confirmation=", arrayList, this.ask_confirmation);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        if (!this.buttons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("buttons=", arrayList, this.buttons);
        }
        com.appsflyer.internal.k.y("is_blocking=", arrayList, this.is_blocking);
        if (!this.meta.isEmpty()) {
            x0.A("meta=", this.meta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "NextBasedAction{", "}", null, 56);
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return (Message.Builder) m262newBuilder();
    }

    public NextBasedAction() {
        this(null, null, null, false, null, null, false, null, null, 511, null);
    }

    public NextBasedAction(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @NotNull List<Button> list, boolean z2, @NotNull Map<String, String> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.title = str2;
        this.description = str3;
        this.ask_confirmation = z;
        this.icon = str4;
        this.is_blocking = z2;
        this.buttons = Internal.immutableCopyOf("buttons", list);
        this.meta = Internal.immutableCopyOf("meta", map);
    }
}
