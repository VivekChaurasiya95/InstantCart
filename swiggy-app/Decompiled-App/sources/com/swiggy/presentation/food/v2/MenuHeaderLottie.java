package com.swiggy.presentation.food.v2;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuHeaderLottie;", "Lcom/squareup/wire/Message;", "", "", "menu_header_lottie", "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lokio/ByteString;)V", "Ljava/lang/String;", "getMenu_header_lottie", "()Ljava/lang/String;", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuHeaderLottie extends Message {

    @NotNull
    public static final ProtoAdapter<MenuHeaderLottie> ADAPTER = new b7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuHeaderLottie.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuHeaderLottie", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/pocket_hero.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "menuHeaderLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String menu_header_lottie;

    public /* synthetic */ MenuHeaderLottie(String str, String str2, String str3, FrequencyCapping frequencyCapping, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : frequencyCapping, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuHeaderLottie a(MenuHeaderLottie menuHeaderLottie, FrequencyCapping frequencyCapping, ByteString byteString) {
        String str = menuHeaderLottie.menu_header_lottie;
        String str2 = menuHeaderLottie.entity_id;
        String str3 = menuHeaderLottie.entity_type;
        menuHeaderLottie.getClass();
        return new MenuHeaderLottie(str, str2, str3, frequencyCapping, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuHeaderLottie)) {
            return false;
        }
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        return Intrinsics.e(unknownFields(), menuHeaderLottie.unknownFields()) && Intrinsics.e(this.menu_header_lottie, menuHeaderLottie.menu_header_lottie) && Intrinsics.e(this.entity_id, menuHeaderLottie.entity_id) && Intrinsics.e(this.entity_type, menuHeaderLottie.entity_type) && Intrinsics.e(this.frequency_capping, menuHeaderLottie.frequency_capping);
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
    public final String getMenu_header_lottie() {
        return this.menu_header_lottie;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.menu_header_lottie), 37, this.entity_id), 37, this.entity_type);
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
        com.google.android.gms.internal.ads.a.v("menu_header_lottie=", Internal.sanitize(this.menu_header_lottie), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "MenuHeaderLottie{", "}", null, 56);
    }

    public MenuHeaderLottie() {
        this(null, null, null, null, null, 31, null);
    }

    public MenuHeaderLottie(@NotNull String str, @NotNull String str2, @NotNull String str3, FrequencyCapping frequencyCapping, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.menu_header_lottie = str;
        this.entity_id = str2;
        this.entity_type = str3;
        this.frequency_capping = frequencyCapping;
    }
}
