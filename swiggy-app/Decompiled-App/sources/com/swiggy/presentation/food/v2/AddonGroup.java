package com.swiggy.presentation.food.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddonGroup;", "Lcom/squareup/wire/Message;", "", "", FirebaseAnalytics.Param.GROUP_ID, "group_name", "", "Lcom/swiggy/presentation/food/v2/AddonChoice;", "choices", "", "max_addons", "max_free_addons", "min_addons", "availability_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getGroup_id", "()Ljava/lang/String;", "getGroup_name", "I", "getMax_addons", "()I", "getMax_free_addons", "getMin_addons", "getAvailability_message", "Ljava/util/List;", "getChoices", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddonGroup extends Message {

    @NotNull
    public static final ProtoAdapter<AddonGroup> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddonGroup.class), "type.googleapis.com/swiggy.presentation.food.v2.AddonGroup", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String availability_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddonChoice#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<AddonChoice> choices;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "groupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "groupName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String group_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int max_addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxFreeAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int max_free_addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int min_addons;

    public AddonGroup(String str, String str2, List list, int i2, int i3, int i4, String str3, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? EmptyList.f87280a : list, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4, (i5 & 64) != 0 ? "" : str3, (i5 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddonGroup a(AddonGroup addonGroup, List list, ByteString byteString) {
        String str = addonGroup.group_id;
        String str2 = addonGroup.group_name;
        int i2 = addonGroup.max_addons;
        int i3 = addonGroup.max_free_addons;
        int i4 = addonGroup.min_addons;
        String str3 = addonGroup.availability_message;
        addonGroup.getClass();
        return new AddonGroup(str, str2, list, i2, i3, i4, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddonGroup)) {
            return false;
        }
        AddonGroup addonGroup = (AddonGroup) obj;
        return Intrinsics.e(unknownFields(), addonGroup.unknownFields()) && Intrinsics.e(this.group_id, addonGroup.group_id) && Intrinsics.e(this.group_name, addonGroup.group_name) && Intrinsics.e(this.choices, addonGroup.choices) && this.max_addons == addonGroup.max_addons && this.max_free_addons == addonGroup.max_free_addons && this.min_addons == addonGroup.min_addons && Intrinsics.e(this.availability_message, addonGroup.availability_message);
    }

    @NotNull
    public final String getAvailability_message() {
        return this.availability_message;
    }

    @NotNull
    public final List<AddonChoice> getChoices() {
        return this.choices;
    }

    @NotNull
    public final String getGroup_id() {
        return this.group_id;
    }

    @NotNull
    public final String getGroup_name() {
        return this.group_name;
    }

    public final int getMax_addons() {
        return this.max_addons;
    }

    public final int getMax_free_addons() {
        return this.max_free_addons;
    }

    public final int getMin_addons() {
        return this.min_addons;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.availability_message.hashCode() + androidx.camera.camera2.internal.l.b(this.min_addons, androidx.camera.camera2.internal.l.b(this.max_free_addons, androidx.camera.camera2.internal.l.b(this.max_addons, androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.group_id), 37, this.group_name), 37, this.choices), 37), 37), 37);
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
        com.google.android.gms.internal.ads.a.v("group_id=", Internal.sanitize(this.group_id), arrayList);
        com.google.android.gms.internal.ads.a.v("group_name=", Internal.sanitize(this.group_name), arrayList);
        if (!this.choices.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("choices=", arrayList, this.choices);
        }
        com.appsflyer.internal.k.q(this.max_addons, "max_addons=", arrayList);
        com.appsflyer.internal.k.q(this.max_free_addons, "max_free_addons=", arrayList);
        com.appsflyer.internal.k.q(this.min_addons, "min_addons=", arrayList);
        com.google.android.gms.internal.ads.a.v("availability_message=", Internal.sanitize(this.availability_message), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AddonGroup{", "}", null, 56);
    }

    public AddonGroup() {
        this(null, null, null, 0, 0, 0, null, null, 255, null);
    }

    public AddonGroup(@NotNull String str, @NotNull String str2, @NotNull List<AddonChoice> list, int i2, int i3, int i4, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.group_id = str;
        this.group_name = str2;
        this.max_addons = i2;
        this.max_free_addons = i3;
        this.min_addons = i4;
        this.availability_message = str3;
        this.choices = Internal.immutableCopyOf("choices", list);
    }
}
