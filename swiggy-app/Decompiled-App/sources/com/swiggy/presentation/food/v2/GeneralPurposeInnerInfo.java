package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/GeneralPurposeInnerInfo;", "Lcom/squareup/wire/Message;", "", "", "type", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/presentation/food/v2/Recordings;", "recordings", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Recordings;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "getSubtitle", "Lcom/swiggy/presentation/food/v2/Recordings;", "getRecordings", "()Lcom/swiggy/presentation/food/v2/Recordings;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GeneralPurposeInnerInfo extends Message {

    @NotNull
    public static final ProtoAdapter<GeneralPurposeInnerInfo> ADAPTER = new t4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GeneralPurposeInnerInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.GeneralPurposeInnerInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Recordings#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Recordings recordings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public /* synthetic */ GeneralPurposeInnerInfo(String str, String str2, String str3, Recordings recordings, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : recordings, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static GeneralPurposeInnerInfo a(GeneralPurposeInnerInfo generalPurposeInnerInfo, Recordings recordings, ByteString byteString) {
        String str = generalPurposeInnerInfo.type;
        String str2 = generalPurposeInnerInfo.title;
        String str3 = generalPurposeInnerInfo.subtitle;
        generalPurposeInnerInfo.getClass();
        return new GeneralPurposeInnerInfo(str, str2, str3, recordings, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeneralPurposeInnerInfo)) {
            return false;
        }
        GeneralPurposeInnerInfo generalPurposeInnerInfo = (GeneralPurposeInnerInfo) obj;
        return Intrinsics.e(unknownFields(), generalPurposeInnerInfo.unknownFields()) && Intrinsics.e(this.type, generalPurposeInnerInfo.type) && Intrinsics.e(this.title, generalPurposeInnerInfo.title) && Intrinsics.e(this.subtitle, generalPurposeInnerInfo.subtitle) && Intrinsics.e(this.recordings, generalPurposeInnerInfo.recordings);
    }

    public final Recordings getRecordings() {
        return this.recordings;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.title), 37, this.subtitle);
        Recordings recordings = this.recordings;
        int iHashCode = iB + (recordings != null ? recordings.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        Recordings recordings = this.recordings;
        if (recordings != null) {
            arrayList.add("recordings=" + recordings);
        }
        return CollectionsKt.b0(arrayList, ", ", "GeneralPurposeInnerInfo{", "}", null, 56);
    }

    public GeneralPurposeInnerInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public GeneralPurposeInnerInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, Recordings recordings, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.recordings = recordings;
    }
}
