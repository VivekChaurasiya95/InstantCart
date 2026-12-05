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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SavingsBreakup;", "Lcom/squareup/wire/Message;", "", "", "bg_color", "", "Lcom/swiggy/gandalf/widgets/v2/SavingsBreakupItem;", "savings_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getBg_color", "()Ljava/lang/String;", "Ljava/util/List;", "getSavings_list", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SavingsBreakup extends Message {

    @NotNull
    public static final ProtoAdapter<SavingsBreakup> ADAPTER = new uk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SavingsBreakup.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SavingsBreakup", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SavingsBreakupItem#ADAPTER", jsonName = "savingsList", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<SavingsBreakupItem> savings_list;

    public SavingsBreakup(String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static SavingsBreakup a(SavingsBreakup savingsBreakup, List list, ByteString byteString) {
        String str = savingsBreakup.bg_color;
        savingsBreakup.getClass();
        return new SavingsBreakup(str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SavingsBreakup)) {
            return false;
        }
        SavingsBreakup savingsBreakup = (SavingsBreakup) obj;
        return Intrinsics.e(unknownFields(), savingsBreakup.unknownFields()) && Intrinsics.e(this.bg_color, savingsBreakup.bg_color) && Intrinsics.e(this.savings_list, savingsBreakup.savings_list);
    }

    @NotNull
    public final String getBg_color() {
        return this.bg_color;
    }

    @NotNull
    public final List<SavingsBreakupItem> getSavings_list() {
        return this.savings_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.savings_list.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.bg_color);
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
        com.google.android.gms.internal.ads.a.v("bg_color=", Internal.sanitize(this.bg_color), arrayList);
        if (!this.savings_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("savings_list=", arrayList, this.savings_list);
        }
        return CollectionsKt.b0(arrayList, ", ", "SavingsBreakup{", "}", null, 56);
    }

    public SavingsBreakup() {
        this(null, null, null, 7, null);
    }

    public SavingsBreakup(@NotNull String str, @NotNull List<SavingsBreakupItem> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.bg_color = str;
        this.savings_list = Internal.immutableCopyOf("savings_list", list);
    }
}
