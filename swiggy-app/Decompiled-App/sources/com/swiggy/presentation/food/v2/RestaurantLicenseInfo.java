package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0011\u0010\u000fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantLicenseInfo;", "Lcom/squareup/wire/Message;", "", "", "type", "image_id", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "disclaimer", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getImage_id", "getDisclaimer", "Ljava/util/List;", "getText", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantLicenseInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantLicenseInfo> ADAPTER = new ka(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantLicenseInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantLicenseInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant_license.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String disclaimer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public RestaurantLicenseInfo(String str, String str2, List list, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantLicenseInfo a(RestaurantLicenseInfo restaurantLicenseInfo, ByteString byteString) {
        String str = restaurantLicenseInfo.type;
        String str2 = restaurantLicenseInfo.image_id;
        List<String> list = restaurantLicenseInfo.text;
        String str3 = restaurantLicenseInfo.disclaimer;
        restaurantLicenseInfo.getClass();
        return new RestaurantLicenseInfo(str, str2, list, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantLicenseInfo)) {
            return false;
        }
        RestaurantLicenseInfo restaurantLicenseInfo = (RestaurantLicenseInfo) obj;
        return Intrinsics.e(unknownFields(), restaurantLicenseInfo.unknownFields()) && Intrinsics.e(this.type, restaurantLicenseInfo.type) && Intrinsics.e(this.image_id, restaurantLicenseInfo.image_id) && Intrinsics.e(this.text, restaurantLicenseInfo.text) && Intrinsics.e(this.disclaimer, restaurantLicenseInfo.disclaimer);
    }

    @NotNull
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final List<String> getText() {
        return this.text;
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
        int iHashCode = this.disclaimer.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.image_id), 37, this.text);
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
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        if (!this.text.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("disclaimer=", Internal.sanitize(this.disclaimer), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantLicenseInfo{", "}", null, 56);
    }

    public RestaurantLicenseInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public RestaurantLicenseInfo(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.image_id = str2;
        this.disclaimer = str3;
        this.text = Internal.immutableCopyOf(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, list);
    }
}
