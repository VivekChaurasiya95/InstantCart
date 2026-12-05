package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/squareup/wire/Message;", "", "", "id", "anchor_name", "", "scroll_to_anchor_position", "", "anchor_item_count", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "behaviour_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getAnchor_name", "Z", "getScroll_to_anchor_position", "()Z", "I", "getAnchor_item_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "getBehaviour_type", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScrollAnchor extends Message {

    @NotNull
    public static final ProtoAdapter<ScrollAnchor> ADAPTER = new xk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScrollAnchor.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ScrollAnchor", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/scroll_anchor.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "anchorItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int anchor_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "anchorName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String anchor_name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchorBehaviourType#ADAPTER", jsonName = "behaviourType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ScrollAnchorBehaviourType behaviour_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "scrollToAnchorPosition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean scroll_to_anchor_position;

    public /* synthetic */ ScrollAnchor(String str, String str2, boolean z, int i2, ScrollAnchorBehaviourType scrollAnchorBehaviourType, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE : scrollAnchorBehaviourType, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static ScrollAnchor a(ScrollAnchor scrollAnchor, ByteString byteString) {
        String str = scrollAnchor.id;
        String str2 = scrollAnchor.anchor_name;
        boolean z = scrollAnchor.scroll_to_anchor_position;
        int i2 = scrollAnchor.anchor_item_count;
        ScrollAnchorBehaviourType scrollAnchorBehaviourType = scrollAnchor.behaviour_type;
        scrollAnchor.getClass();
        return new ScrollAnchor(str, str2, z, i2, scrollAnchorBehaviourType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScrollAnchor)) {
            return false;
        }
        ScrollAnchor scrollAnchor = (ScrollAnchor) obj;
        return Intrinsics.e(unknownFields(), scrollAnchor.unknownFields()) && Intrinsics.e(this.id, scrollAnchor.id) && Intrinsics.e(this.anchor_name, scrollAnchor.anchor_name) && this.scroll_to_anchor_position == scrollAnchor.scroll_to_anchor_position && this.anchor_item_count == scrollAnchor.anchor_item_count && Intrinsics.e(this.behaviour_type, scrollAnchor.behaviour_type);
    }

    public final int getAnchor_item_count() {
        return this.anchor_item_count;
    }

    @NotNull
    public final String getAnchor_name() {
        return this.anchor_name;
    }

    @NotNull
    public final ScrollAnchorBehaviourType getBehaviour_type() {
        return this.behaviour_type;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getScroll_to_anchor_position() {
        return this.scroll_to_anchor_position;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.behaviour_type.hashCode() + androidx.camera.camera2.internal.l.b(this.anchor_item_count, defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.anchor_name), 37, this.scroll_to_anchor_position), 37);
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
        com.google.android.gms.internal.ads.a.v("anchor_name=", Internal.sanitize(this.anchor_name), arrayList);
        com.appsflyer.internal.k.y("scroll_to_anchor_position=", arrayList, this.scroll_to_anchor_position);
        com.appsflyer.internal.k.q(this.anchor_item_count, "anchor_item_count=", arrayList);
        arrayList.add("behaviour_type=" + this.behaviour_type);
        return CollectionsKt.b0(arrayList, ", ", "ScrollAnchor{", "}", null, 56);
    }

    public ScrollAnchor() {
        this(null, null, false, 0, null, null, 63, null);
    }

    public ScrollAnchor(@NotNull String str, @NotNull String str2, boolean z, int i2, @NotNull ScrollAnchorBehaviourType scrollAnchorBehaviourType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.anchor_name = str2;
        this.scroll_to_anchor_position = z;
        this.anchor_item_count = i2;
        this.behaviour_type = scrollAnchorBehaviourType;
    }
}
