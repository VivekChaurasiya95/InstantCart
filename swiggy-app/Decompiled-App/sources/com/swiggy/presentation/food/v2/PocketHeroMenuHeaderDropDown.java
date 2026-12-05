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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderDropDown;", "Lcom/squareup/wire/Message;", "", "", "image_id", "header_text", "", "Lcom/swiggy/presentation/food/v2/PocketHeroMenuText;", "first_text", "second_text", "bottom_text", "", "expanded", "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getHeader_text", "getBottom_text", "Z", "getExpanded", "()Z", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "Ljava/util/List;", "getFirst_text", "()Ljava/util/List;", "getSecond_text", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PocketHeroMenuHeaderDropDown extends Message {

    @NotNull
    public static final ProtoAdapter<PocketHeroMenuHeaderDropDown> ADAPTER = new k8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PocketHeroMenuHeaderDropDown.class), "type.googleapis.com/swiggy.presentation.food.v2.PocketHeroMenuHeaderDropDown", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/pocket_hero.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bottomText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String bottom_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean expanded;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PocketHeroMenuText#ADAPTER", jsonName = "firstText", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<PocketHeroMenuText> first_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String header_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PocketHeroMenuText#ADAPTER", jsonName = "secondText", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<PocketHeroMenuText> second_text;

    public PocketHeroMenuHeaderDropDown(String str, String str2, List list, List list2, String str3, boolean z, String str4, String str5, FrequencyCapping frequencyCapping, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? EmptyList.f87280a : list2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? null : frequencyCapping, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static PocketHeroMenuHeaderDropDown a(PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown, List list, List list2, FrequencyCapping frequencyCapping, ByteString byteString) {
        String str = pocketHeroMenuHeaderDropDown.image_id;
        String str2 = pocketHeroMenuHeaderDropDown.header_text;
        String str3 = pocketHeroMenuHeaderDropDown.bottom_text;
        boolean z = pocketHeroMenuHeaderDropDown.expanded;
        String str4 = pocketHeroMenuHeaderDropDown.entity_id;
        String str5 = pocketHeroMenuHeaderDropDown.entity_type;
        pocketHeroMenuHeaderDropDown.getClass();
        return new PocketHeroMenuHeaderDropDown(str, str2, list, list2, str3, z, str4, str5, frequencyCapping, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PocketHeroMenuHeaderDropDown)) {
            return false;
        }
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = (PocketHeroMenuHeaderDropDown) obj;
        return Intrinsics.e(unknownFields(), pocketHeroMenuHeaderDropDown.unknownFields()) && Intrinsics.e(this.image_id, pocketHeroMenuHeaderDropDown.image_id) && Intrinsics.e(this.header_text, pocketHeroMenuHeaderDropDown.header_text) && Intrinsics.e(this.first_text, pocketHeroMenuHeaderDropDown.first_text) && Intrinsics.e(this.second_text, pocketHeroMenuHeaderDropDown.second_text) && Intrinsics.e(this.bottom_text, pocketHeroMenuHeaderDropDown.bottom_text) && this.expanded == pocketHeroMenuHeaderDropDown.expanded && Intrinsics.e(this.entity_id, pocketHeroMenuHeaderDropDown.entity_id) && Intrinsics.e(this.entity_type, pocketHeroMenuHeaderDropDown.entity_type) && Intrinsics.e(this.frequency_capping, pocketHeroMenuHeaderDropDown.frequency_capping);
    }

    @NotNull
    public final String getBottom_text() {
        return this.bottom_text;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    @NotNull
    public final List<PocketHeroMenuText> getFirst_text() {
        return this.first_text;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getHeader_text() {
        return this.header_text;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final List<PocketHeroMenuText> getSecond_text() {
        return this.second_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id), 37, this.header_text), 37, this.first_text), 37, this.second_text), 37, this.bottom_text), 37, this.expanded), 37, this.entity_id), 37, this.entity_type);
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
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("header_text=", Internal.sanitize(this.header_text), arrayList);
        if (!this.first_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("first_text=", arrayList, this.first_text);
        }
        if (!this.second_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("second_text=", arrayList, this.second_text);
        }
        com.google.android.gms.internal.ads.a.v("bottom_text=", Internal.sanitize(this.bottom_text), arrayList);
        com.appsflyer.internal.k.y("expanded=", arrayList, this.expanded);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "PocketHeroMenuHeaderDropDown{", "}", null, 56);
    }

    public PocketHeroMenuHeaderDropDown() {
        this(null, null, null, null, null, false, null, null, null, null, 1023, null);
    }

    public PocketHeroMenuHeaderDropDown(@NotNull String str, @NotNull String str2, @NotNull List<PocketHeroMenuText> list, @NotNull List<PocketHeroMenuText> list2, @NotNull String str3, boolean z, @NotNull String str4, @NotNull String str5, FrequencyCapping frequencyCapping, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_id = str;
        this.header_text = str2;
        this.bottom_text = str3;
        this.expanded = z;
        this.entity_id = str4;
        this.entity_type = str5;
        this.frequency_capping = frequencyCapping;
        this.first_text = Internal.immutableCopyOf("first_text", list);
        this.second_text = Internal.immutableCopyOf("second_text", list2);
    }
}
