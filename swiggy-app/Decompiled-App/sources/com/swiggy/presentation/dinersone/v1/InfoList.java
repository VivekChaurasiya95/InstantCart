package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/InfoList;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "info_list", "", "type", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getInfo_list", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoList extends Message {

    @NotNull
    public static final ProtoAdapter<InfoList> ADAPTER = new r1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoList.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.InfoList", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "infoList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<RichText> info_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String type;

    public InfoList(List list, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static InfoList a(InfoList infoList, List list, ByteString byteString) {
        String str = infoList.type;
        String str2 = infoList.title;
        infoList.getClass();
        return new InfoList(list, str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InfoList)) {
            return false;
        }
        InfoList infoList = (InfoList) obj;
        return Intrinsics.e(unknownFields(), infoList.unknownFields()) && Intrinsics.e(this.info_list, infoList.info_list) && Intrinsics.e(this.type, infoList.type) && Intrinsics.e(this.title, infoList.title);
    }

    @NotNull
    public final List<RichText> getInfo_list() {
        return this.info_list;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.title.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info_list), 37, this.type);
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
        if (!this.info_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info_list=", arrayList, this.info_list);
        }
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InfoList{", "}", null, 56);
    }

    public InfoList(@NotNull List<RichText> list, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.title = str2;
        this.info_list = Internal.immutableCopyOf("info_list", list);
    }

    public InfoList() {
        this(null, null, null, null, 15, null);
    }
}
