package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b \u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderPopUp;", "Lcom/squareup/wire/Message;", "", "", "banner_image_id", "", "Lcom/swiggy/presentation/food/v2/PocketHeroMenuTextV2;", "offers", "", "auto_show", "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "bottom_text", "cta_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBanner_image_id", "()Ljava/lang/String;", "Z", "getAuto_show", "()Z", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getBottom_text", "getCta_text", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PocketHeroMenuHeaderPopUp extends Message {

    @NotNull
    public static final ProtoAdapter<PocketHeroMenuHeaderPopUp> ADAPTER = new l8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PocketHeroMenuHeaderPopUp.class), "type.googleapis.com/swiggy.presentation.food.v2.PocketHeroMenuHeaderPopUp", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/pocket_hero.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoShow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean auto_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String banner_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bottomText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String bottom_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String cta_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PocketHeroMenuTextV2#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<PocketHeroMenuTextV2> offers;

    public PocketHeroMenuHeaderPopUp(String str, List list, boolean z, String str2, String str3, FrequencyCapping frequencyCapping, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : frequencyCapping, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static PocketHeroMenuHeaderPopUp a(PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp, List list, FrequencyCapping frequencyCapping, ByteString byteString) {
        String str = pocketHeroMenuHeaderPopUp.banner_image_id;
        boolean z = pocketHeroMenuHeaderPopUp.auto_show;
        String str2 = pocketHeroMenuHeaderPopUp.entity_id;
        String str3 = pocketHeroMenuHeaderPopUp.entity_type;
        String str4 = pocketHeroMenuHeaderPopUp.bottom_text;
        String str5 = pocketHeroMenuHeaderPopUp.cta_text;
        pocketHeroMenuHeaderPopUp.getClass();
        return new PocketHeroMenuHeaderPopUp(str, list, z, str2, str3, frequencyCapping, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PocketHeroMenuHeaderPopUp)) {
            return false;
        }
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        return Intrinsics.e(unknownFields(), pocketHeroMenuHeaderPopUp.unknownFields()) && Intrinsics.e(this.banner_image_id, pocketHeroMenuHeaderPopUp.banner_image_id) && Intrinsics.e(this.offers, pocketHeroMenuHeaderPopUp.offers) && this.auto_show == pocketHeroMenuHeaderPopUp.auto_show && Intrinsics.e(this.entity_id, pocketHeroMenuHeaderPopUp.entity_id) && Intrinsics.e(this.entity_type, pocketHeroMenuHeaderPopUp.entity_type) && Intrinsics.e(this.frequency_capping, pocketHeroMenuHeaderPopUp.frequency_capping) && Intrinsics.e(this.bottom_text, pocketHeroMenuHeaderPopUp.bottom_text) && Intrinsics.e(this.cta_text, pocketHeroMenuHeaderPopUp.cta_text);
    }

    public final boolean getAuto_show() {
        return this.auto_show;
    }

    @NotNull
    public final String getBanner_image_id() {
        return this.banner_image_id;
    }

    @NotNull
    public final String getBottom_text() {
        return this.bottom_text;
    }

    @NotNull
    public final String getCta_text() {
        return this.cta_text;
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

    @NotNull
    public final List<PocketHeroMenuTextV2> getOffers() {
        return this.offers;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.banner_image_id), 37, this.offers), 37, this.auto_show), 37, this.entity_id), 37, this.entity_type);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iHashCode = this.cta_text.hashCode() + defpackage.w.b((iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.bottom_text);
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
        com.google.android.gms.internal.ads.a.v("banner_image_id=", Internal.sanitize(this.banner_image_id), arrayList);
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        com.appsflyer.internal.k.y("auto_show=", arrayList, this.auto_show);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("bottom_text=", Internal.sanitize(this.bottom_text), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_text=", Internal.sanitize(this.cta_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PocketHeroMenuHeaderPopUp{", "}", null, 56);
    }

    public PocketHeroMenuHeaderPopUp() {
        this(null, null, false, null, null, null, null, null, null, 511, null);
    }

    public PocketHeroMenuHeaderPopUp(@NotNull String str, @NotNull List<PocketHeroMenuTextV2> list, boolean z, @NotNull String str2, @NotNull String str3, FrequencyCapping frequencyCapping, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.banner_image_id = str;
        this.auto_show = z;
        this.entity_id = str2;
        this.entity_type = str3;
        this.frequency_capping = frequencyCapping;
        this.bottom_text = str4;
        this.cta_text = str5;
        this.offers = Internal.immutableCopyOf("offers", list);
    }
}
