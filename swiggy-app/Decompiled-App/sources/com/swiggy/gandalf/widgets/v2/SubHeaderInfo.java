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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SubHeaderInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/gandalf/widgets/v2/HalfCardSectionInfo;", "bullet_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", "Ljava/util/List;", "getBullet_info", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SubHeaderInfo extends Message {

    @NotNull
    public static final ProtoAdapter<SubHeaderInfo> ADAPTER = new fn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SubHeaderInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SubHeaderInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_page_half_card_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HalfCardSectionInfo#ADAPTER", jsonName = "bulletInfo", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<HalfCardSectionInfo> bullet_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$RenderableInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final CPPopupWidget.RenderableInfo title;

    public SubHeaderInfo(CPPopupWidget.RenderableInfo renderableInfo, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : renderableInfo, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubHeaderInfo)) {
            return false;
        }
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        return Intrinsics.e(unknownFields(), subHeaderInfo.unknownFields()) && Intrinsics.e(this.title, subHeaderInfo.title) && Intrinsics.e(this.bullet_info, subHeaderInfo.bullet_info);
    }

    @NotNull
    public final List<HalfCardSectionInfo> getBullet_info() {
        return this.bullet_info;
    }

    public final CPPopupWidget.RenderableInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        CPPopupWidget.RenderableInfo renderableInfo = this.title;
        int iHashCode2 = this.bullet_info.hashCode() + ((iHashCode + (renderableInfo != null ? renderableInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        CPPopupWidget.RenderableInfo renderableInfo = this.title;
        if (renderableInfo != null) {
            arrayList.add("title=" + renderableInfo);
        }
        if (!this.bullet_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("bullet_info=", arrayList, this.bullet_info);
        }
        return CollectionsKt.b0(arrayList, ", ", "SubHeaderInfo{", "}", null, 56);
    }

    public SubHeaderInfo(CPPopupWidget.RenderableInfo renderableInfo, @NotNull List<HalfCardSectionInfo> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = renderableInfo;
        this.bullet_info = Internal.immutableCopyOf("bullet_info", list);
    }

    public SubHeaderInfo() {
        this(null, null, null, 7, null);
    }
}
