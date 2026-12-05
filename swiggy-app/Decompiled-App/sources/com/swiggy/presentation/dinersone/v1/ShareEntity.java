package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/ShareEntity;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "entity_lotte", "", "share_url", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "getEntity_lotte", "()Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "Ljava/lang/String;", "getShare_url", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShareEntity extends Message {

    @NotNull
    public static final ProtoAdapter<ShareEntity> ADAPTER = new f3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ShareEntity.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.ShareEntity", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutEntityLottie#ADAPTER", jsonName = "entityLotte", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DineoutEntityLottie entity_lotte;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shareUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String share_url;

    public /* synthetic */ ShareEntity(DineoutEntityLottie dineoutEntityLottie, String str, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dineoutEntityLottie, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : accessibility, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ShareEntity a(ShareEntity shareEntity, DineoutEntityLottie dineoutEntityLottie, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString) {
        String str = shareEntity.share_url;
        shareEntity.getClass();
        return new ShareEntity(dineoutEntityLottie, str, accessibility, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShareEntity)) {
            return false;
        }
        ShareEntity shareEntity = (ShareEntity) obj;
        return Intrinsics.e(unknownFields(), shareEntity.unknownFields()) && Intrinsics.e(this.entity_lotte, shareEntity.entity_lotte) && Intrinsics.e(this.share_url, shareEntity.share_url) && Intrinsics.e(this.accessibility, shareEntity.accessibility);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final DineoutEntityLottie getEntity_lotte() {
        return this.entity_lotte;
    }

    @NotNull
    public final String getShare_url() {
        return this.share_url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DineoutEntityLottie dineoutEntityLottie = this.entity_lotte;
        int iB = defpackage.w.b((iHashCode + (dineoutEntityLottie != null ? dineoutEntityLottie.hashCode() : 0)) * 37, 37, this.share_url);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode2 = iB + (accessibility != null ? accessibility.hashCode() : 0);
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
        DineoutEntityLottie dineoutEntityLottie = this.entity_lotte;
        if (dineoutEntityLottie != null) {
            arrayList.add("entity_lotte=" + dineoutEntityLottie);
        }
        com.google.android.gms.internal.ads.a.v("share_url=", Internal.sanitize(this.share_url), arrayList);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            com.swiggy.gandalf.widgets.v2.h.y("accessibility=", accessibility, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ShareEntity{", "}", null, 56);
    }

    public ShareEntity() {
        this(null, null, null, null, 15, null);
    }

    public ShareEntity(DineoutEntityLottie dineoutEntityLottie, @NotNull String str, ImageInfoLayoutCard.Accessibility accessibility, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity_lotte = dineoutEntityLottie;
        this.share_url = str;
        this.accessibility = accessibility;
    }
}
