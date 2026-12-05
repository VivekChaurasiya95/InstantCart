package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/FilterToolTip;", "Lcom/squareup/wire/Message;", "", "", "enabled", "", "display_text", "tooltip_frequency", "image_id", "Lcom/swiggy/presentation/food/v2/FtueBehaviour;", "ftue_behaviour", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/FtueBehaviour;Lokio/ByteString;)V", "Z", "getEnabled", "()Z", "Ljava/lang/String;", "getDisplay_text", "()Ljava/lang/String;", "getTooltip_frequency", "getImage_id", "Lcom/swiggy/presentation/food/v2/FtueBehaviour;", "getFtue_behaviour", "()Lcom/swiggy/presentation/food/v2/FtueBehaviour;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FilterToolTip extends Message {

    @NotNull
    public static final ProtoAdapter<FilterToolTip> ADAPTER = new n4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FilterToolTip.class), "type.googleapis.com/swiggy.presentation.food.v2.FilterToolTip", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String display_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean enabled;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FtueBehaviour#ADAPTER", jsonName = "ftueBehaviour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final FtueBehaviour ftue_behaviour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tooltipFrequency", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String tooltip_frequency;

    public /* synthetic */ FilterToolTip(boolean z, String str, String str2, String str3, FtueBehaviour ftueBehaviour, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : ftueBehaviour, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static FilterToolTip a(FilterToolTip filterToolTip, FtueBehaviour ftueBehaviour, ByteString byteString) {
        boolean z = filterToolTip.enabled;
        String str = filterToolTip.display_text;
        String str2 = filterToolTip.tooltip_frequency;
        String str3 = filterToolTip.image_id;
        filterToolTip.getClass();
        return new FilterToolTip(z, str, str2, str3, ftueBehaviour, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterToolTip)) {
            return false;
        }
        FilterToolTip filterToolTip = (FilterToolTip) obj;
        return Intrinsics.e(unknownFields(), filterToolTip.unknownFields()) && this.enabled == filterToolTip.enabled && Intrinsics.e(this.display_text, filterToolTip.display_text) && Intrinsics.e(this.tooltip_frequency, filterToolTip.tooltip_frequency) && Intrinsics.e(this.image_id, filterToolTip.image_id) && Intrinsics.e(this.ftue_behaviour, filterToolTip.ftue_behaviour);
    }

    @NotNull
    public final String getDisplay_text() {
        return this.display_text;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final FtueBehaviour getFtue_behaviour() {
        return this.ftue_behaviour;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getTooltip_frequency() {
        return this.tooltip_frequency;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.enabled), 37, this.display_text), 37, this.tooltip_frequency), 37, this.image_id);
        FtueBehaviour ftueBehaviour = this.ftue_behaviour;
        int iHashCode = iB + (ftueBehaviour != null ? ftueBehaviour.hashCode() : 0);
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
        com.appsflyer.internal.k.y("enabled=", arrayList, this.enabled);
        com.google.android.gms.internal.ads.a.v("display_text=", Internal.sanitize(this.display_text), arrayList);
        com.google.android.gms.internal.ads.a.v("tooltip_frequency=", Internal.sanitize(this.tooltip_frequency), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        FtueBehaviour ftueBehaviour = this.ftue_behaviour;
        if (ftueBehaviour != null) {
            arrayList.add("ftue_behaviour=" + ftueBehaviour);
        }
        return CollectionsKt.b0(arrayList, ", ", "FilterToolTip{", "}", null, 56);
    }

    public FilterToolTip() {
        this(false, null, null, null, null, null, 63, null);
    }

    public FilterToolTip(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, FtueBehaviour ftueBehaviour, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.enabled = z;
        this.display_text = str;
        this.tooltip_frequency = str2;
        this.image_id = str3;
        this.ftue_behaviour = ftueBehaviour;
    }
}
