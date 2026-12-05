package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/assure/v1/InfoBanner;", "Lcom/squareup/wire/Message;", "", "", "image_id", "Lcom/swiggy/assure/v1/InfoBanner$InfoBannerFrequency;", "info_banner_frequency", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/assure/v1/InfoBanner$InfoBannerFrequency;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/assure/v1/InfoBanner$InfoBannerFrequency;", "getInfo_banner_frequency", "()Lcom/swiggy/assure/v1/InfoBanner$InfoBannerFrequency;", "InfoBannerFrequency", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoBanner extends Message {

    @NotNull
    public static final ProtoAdapter<InfoBanner> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoBanner.class), "type.googleapis.com/swiggy.assure.v1.InfoBanner", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.assure.v1.InfoBanner$InfoBannerFrequency#ADAPTER", jsonName = "infoBannerFrequency", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final InfoBannerFrequency info_banner_frequency;

    public /* synthetic */ InfoBanner(String str, InfoBannerFrequency infoBannerFrequency, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : infoBannerFrequency, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static InfoBanner a(InfoBanner infoBanner, InfoBannerFrequency infoBannerFrequency, ByteString byteString) {
        String str = infoBanner.image_id;
        infoBanner.getClass();
        return new InfoBanner(str, infoBannerFrequency, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InfoBanner)) {
            return false;
        }
        InfoBanner infoBanner = (InfoBanner) obj;
        return Intrinsics.e(unknownFields(), infoBanner.unknownFields()) && Intrinsics.e(this.image_id, infoBanner.image_id) && Intrinsics.e(this.info_banner_frequency, infoBanner.info_banner_frequency);
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final InfoBannerFrequency getInfo_banner_frequency() {
        return this.info_banner_frequency;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id);
        InfoBannerFrequency infoBannerFrequency = this.info_banner_frequency;
        int iHashCode = iB + (infoBannerFrequency != null ? infoBannerFrequency.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        InfoBannerFrequency infoBannerFrequency = this.info_banner_frequency;
        if (infoBannerFrequency != null) {
            arrayList.add("info_banner_frequency=" + infoBannerFrequency);
        }
        return CollectionsKt.b0(arrayList, ", ", "InfoBanner{", "}", null, 56);
    }

    public InfoBanner() {
        this(null, null, null, 7, null);
    }

    public InfoBanner(@NotNull String str, InfoBannerFrequency infoBannerFrequency, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_id = str;
        this.info_banner_frequency = infoBannerFrequency;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/assure/v1/InfoBanner$InfoBannerFrequency;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "entity_type", "", "count", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "getEntity_type", "I", "getCount", "()I", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class InfoBannerFrequency extends Message {

        @NotNull
        public static final ProtoAdapter<InfoBannerFrequency> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoBannerFrequency.class), "type.googleapis.com/swiggy.assure.v1.InfoBanner.InfoBannerFrequency", Syntax.PROTO_3, null, "swiggy/assure/v1/multi_category_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int count;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String entity_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String entity_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final FrequencyCapping frequency_capping;

        public /* synthetic */ InfoBannerFrequency(String str, String str2, int i2, FrequencyCapping frequencyCapping, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : frequencyCapping, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static InfoBannerFrequency a(InfoBannerFrequency infoBannerFrequency, FrequencyCapping frequencyCapping, ByteString byteString) {
            String str = infoBannerFrequency.entity_id;
            String str2 = infoBannerFrequency.entity_type;
            int i2 = infoBannerFrequency.count;
            infoBannerFrequency.getClass();
            return new InfoBannerFrequency(str, str2, i2, frequencyCapping, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InfoBannerFrequency)) {
                return false;
            }
            InfoBannerFrequency infoBannerFrequency = (InfoBannerFrequency) obj;
            return Intrinsics.e(unknownFields(), infoBannerFrequency.unknownFields()) && Intrinsics.e(this.entity_id, infoBannerFrequency.entity_id) && Intrinsics.e(this.entity_type, infoBannerFrequency.entity_type) && this.count == infoBannerFrequency.count && Intrinsics.e(this.frequency_capping, infoBannerFrequency.frequency_capping);
        }

        public final int getCount() {
            return this.count;
        }

        @NotNull
        public final String getEntity_id() {
            return this.entity_id;
        }

        @NotNull
        public final String getEntity_type() {
            return this.entity_type;
        }

        public final FrequencyCapping getFrequency_capping() {
            return this.frequency_capping;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.entity_id), 37, this.entity_type), 37);
            FrequencyCapping frequencyCapping = this.frequency_capping;
            int iHashCode = iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
            com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
            com.appsflyer.internal.k.q(this.count, "count=", arrayList);
            FrequencyCapping frequencyCapping = this.frequency_capping;
            if (frequencyCapping != null) {
                com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "InfoBannerFrequency{", "}", null, 56);
        }

        public InfoBannerFrequency() {
            this(null, null, 0, null, null, 31, null);
        }

        public InfoBannerFrequency(@NotNull String str, @NotNull String str2, int i2, FrequencyCapping frequencyCapping, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.entity_id = str;
            this.entity_type = str2;
            this.count = i2;
            this.frequency_capping = frequencyCapping;
        }
    }
}
