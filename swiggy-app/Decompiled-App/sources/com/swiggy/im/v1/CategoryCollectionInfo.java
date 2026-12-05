package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/im/v1/CategoryCollectionInfo;", "Lcom/squareup/wire/Message;", "", "", "collection_id", "", "images", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/im/v1/TextStyleInfo;", "count_text_info", "title_text_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/im/v1/TextStyleInfo;Lcom/swiggy/im/v1/TextStyleInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getCollection_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/im/v1/TextStyleInfo;", "getCount_text_info", "()Lcom/swiggy/im/v1/TextStyleInfo;", "getTitle_text_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getImages", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryCollectionInfo extends Message {

    @NotNull
    public static final ProtoAdapter<CategoryCollectionInfo> ADAPTER = new q(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryCollectionInfo.class), "type.googleapis.com/swiggy.im.v1.CategoryCollectionInfo", Syntax.PROTO_3, null, "swiggy/im/v1/category_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.im.v1.TextStyleInfo#ADAPTER", jsonName = "countTextInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextStyleInfo count_text_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> images;

    @WireField(adapter = "com.swiggy.im.v1.TextStyleInfo#ADAPTER", jsonName = "titleTextInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final TextStyleInfo title_text_info;

    public CategoryCollectionInfo(String str, List list, Cta cta, TextStyleInfo textStyleInfo, TextStyleInfo textStyleInfo2, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : textStyleInfo, (i2 & 16) != 0 ? null : textStyleInfo2, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static CategoryCollectionInfo a(CategoryCollectionInfo categoryCollectionInfo, Cta cta, TextStyleInfo textStyleInfo, TextStyleInfo textStyleInfo2, Analytics analytics, ByteString byteString) {
        String str = categoryCollectionInfo.collection_id;
        List<String> list = categoryCollectionInfo.images;
        categoryCollectionInfo.getClass();
        return new CategoryCollectionInfo(str, list, cta, textStyleInfo, textStyleInfo2, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryCollectionInfo)) {
            return false;
        }
        CategoryCollectionInfo categoryCollectionInfo = (CategoryCollectionInfo) obj;
        return Intrinsics.e(unknownFields(), categoryCollectionInfo.unknownFields()) && Intrinsics.e(this.collection_id, categoryCollectionInfo.collection_id) && Intrinsics.e(this.images, categoryCollectionInfo.images) && Intrinsics.e(this.action, categoryCollectionInfo.action) && Intrinsics.e(this.count_text_info, categoryCollectionInfo.count_text_info) && Intrinsics.e(this.title_text_info, categoryCollectionInfo.title_text_info) && Intrinsics.e(this.analytics, categoryCollectionInfo.analytics);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final TextStyleInfo getCount_text_info() {
        return this.count_text_info;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    public final TextStyleInfo getTitle_text_info() {
        return this.title_text_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.collection_id), 37, this.images);
        Cta cta = this.action;
        int iHashCode = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
        TextStyleInfo textStyleInfo = this.count_text_info;
        int iHashCode2 = (iHashCode + (textStyleInfo != null ? textStyleInfo.hashCode() : 0)) * 37;
        TextStyleInfo textStyleInfo2 = this.title_text_info;
        int iHashCode3 = (iHashCode2 + (textStyleInfo2 != null ? textStyleInfo2.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        if (!this.images.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("images=", Internal.sanitize(this.images), arrayList);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        TextStyleInfo textStyleInfo = this.count_text_info;
        if (textStyleInfo != null) {
            arrayList.add("count_text_info=" + textStyleInfo);
        }
        TextStyleInfo textStyleInfo2 = this.title_text_info;
        if (textStyleInfo2 != null) {
            arrayList.add("title_text_info=" + textStyleInfo2);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CategoryCollectionInfo{", "}", null, 56);
    }

    public CategoryCollectionInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public CategoryCollectionInfo(@NotNull String str, @NotNull List<String> list, Cta cta, TextStyleInfo textStyleInfo, TextStyleInfo textStyleInfo2, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.collection_id = str;
        this.action = cta;
        this.count_text_info = textStyleInfo;
        this.title_text_info = textStyleInfo2;
        this.analytics = analytics;
        this.images = Internal.immutableCopyOf("images", list);
    }
}
