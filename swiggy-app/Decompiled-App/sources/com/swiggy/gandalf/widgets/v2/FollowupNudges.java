package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FollowupNudges;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "auto_scroll_type", "", "rows", "", "Lcom/swiggy/gandalf/widgets/v2/Nudge;", "nudges", "", "id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;ILjava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "getAuto_scroll_type", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "I", "getRows", "()I", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/List;", "getNudges", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FollowupNudges extends Message {

    @NotNull
    public static final ProtoAdapter<FollowupNudges> ADAPTER = new e8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FollowupNudges.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FollowupNudges", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/followup_nudges.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig$AutoScrollType#ADAPTER", jsonName = "autoScrollType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Layout.AutoScrollConfig.AutoScrollType auto_scroll_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Nudge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Nudge> nudges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int rows;

    public FollowupNudges(Layout.AutoScrollConfig.AutoScrollType autoScrollType, int i2, List list, String str, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE : autoScrollType, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? "" : str, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static FollowupNudges a(FollowupNudges followupNudges, List list, ByteString byteString) {
        Layout.AutoScrollConfig.AutoScrollType autoScrollType = followupNudges.auto_scroll_type;
        int i2 = followupNudges.rows;
        String str = followupNudges.id;
        followupNudges.getClass();
        return new FollowupNudges(autoScrollType, i2, list, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FollowupNudges)) {
            return false;
        }
        FollowupNudges followupNudges = (FollowupNudges) obj;
        return Intrinsics.e(unknownFields(), followupNudges.unknownFields()) && Intrinsics.e(this.auto_scroll_type, followupNudges.auto_scroll_type) && this.rows == followupNudges.rows && Intrinsics.e(this.nudges, followupNudges.nudges) && Intrinsics.e(this.id, followupNudges.id);
    }

    @NotNull
    public final Layout.AutoScrollConfig.AutoScrollType getAuto_scroll_type() {
        return this.auto_scroll_type;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Nudge> getNudges() {
        return this.nudges;
    }

    public final int getRows() {
        return this.rows;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.id.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.rows, (this.auto_scroll_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37), 37, this.nudges);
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
        arrayList.add("auto_scroll_type=" + this.auto_scroll_type);
        com.appsflyer.internal.k.q(this.rows, "rows=", arrayList);
        if (!this.nudges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("nudges=", arrayList, this.nudges);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FollowupNudges{", "}", null, 56);
    }

    public FollowupNudges() {
        this(null, 0, null, null, null, 31, null);
    }

    public FollowupNudges(@NotNull Layout.AutoScrollConfig.AutoScrollType autoScrollType, int i2, @NotNull List<Nudge> list, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.auto_scroll_type = autoScrollType;
        this.rows = i2;
        this.id = str;
        this.nudges = Internal.immutableCopyOf("nudges", list);
    }
}
