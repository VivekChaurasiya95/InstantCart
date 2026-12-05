package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\b\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/UpgradeComms;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "line_items", "", "is_upgrade_icon_required", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getLine_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpgradeComms extends Message {

    @NotNull
    public static final ProtoAdapter<UpgradeComms> ADAPTER = new iq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UpgradeComms.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.UpgradeComms", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v2_masthead.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isUpgradeIconRequired", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_upgrade_icon_required;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lineItems", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> line_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public UpgradeComms(String str, List list, boolean z, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpgradeComms a(UpgradeComms upgradeComms, Cta cta, ByteString byteString) {
        String str = upgradeComms.title;
        List<String> list = upgradeComms.line_items;
        boolean z = upgradeComms.is_upgrade_icon_required;
        upgradeComms.getClass();
        return new UpgradeComms(str, list, z, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpgradeComms)) {
            return false;
        }
        UpgradeComms upgradeComms = (UpgradeComms) obj;
        return Intrinsics.e(unknownFields(), upgradeComms.unknownFields()) && Intrinsics.e(this.title, upgradeComms.title) && Intrinsics.e(this.line_items, upgradeComms.line_items) && this.is_upgrade_icon_required == upgradeComms.is_upgrade_icon_required && Intrinsics.e(this.cta, upgradeComms.cta);
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getLine_items() {
        return this.line_items;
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
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.line_items), 37, this.is_upgrade_icon_required);
        Cta cta = this.cta;
        int iHashCode = iC + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_upgrade_icon_required, reason: from getter */
    public final boolean getIs_upgrade_icon_required() {
        return this.is_upgrade_icon_required;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.line_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("line_items=", Internal.sanitize(this.line_items), arrayList);
        }
        com.appsflyer.internal.k.y("is_upgrade_icon_required=", arrayList, this.is_upgrade_icon_required);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "UpgradeComms{", "}", null, 56);
    }

    public UpgradeComms() {
        this(null, null, false, null, null, 31, null);
    }

    public UpgradeComms(@NotNull String str, @NotNull List<String> list, boolean z, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.is_upgrade_icon_required = z;
        this.cta = cta;
        this.line_items = Internal.immutableCopyOf("line_items", list);
    }
}
