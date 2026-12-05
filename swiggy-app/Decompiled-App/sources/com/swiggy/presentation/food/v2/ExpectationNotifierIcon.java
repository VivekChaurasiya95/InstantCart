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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/ExpectationNotifierIcon;", "Lcom/squareup/wire/Message;", "", "", "image_id", "", "animation", "", "animation_count", "clickable", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZIZLokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Z", "getAnimation", "()Z", "I", "getAnimation_count", "()I", "getClickable", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExpectationNotifierIcon extends Message {

    @NotNull
    public static final ProtoAdapter<ExpectationNotifierIcon> ADAPTER = new a4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExpectationNotifierIcon.class), "type.googleapis.com/swiggy.presentation.food.v2.ExpectationNotifierIcon", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean animation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "animationCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int animation_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean clickable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String image_id;

    public /* synthetic */ ExpectationNotifierIcon(String str, boolean z, int i2, boolean z2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ExpectationNotifierIcon a(ExpectationNotifierIcon expectationNotifierIcon, ByteString byteString) {
        String str = expectationNotifierIcon.image_id;
        boolean z = expectationNotifierIcon.animation;
        int i2 = expectationNotifierIcon.animation_count;
        boolean z2 = expectationNotifierIcon.clickable;
        expectationNotifierIcon.getClass();
        return new ExpectationNotifierIcon(str, z, i2, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExpectationNotifierIcon)) {
            return false;
        }
        ExpectationNotifierIcon expectationNotifierIcon = (ExpectationNotifierIcon) obj;
        return Intrinsics.e(unknownFields(), expectationNotifierIcon.unknownFields()) && Intrinsics.e(this.image_id, expectationNotifierIcon.image_id) && this.animation == expectationNotifierIcon.animation && this.animation_count == expectationNotifierIcon.animation_count && this.clickable == expectationNotifierIcon.clickable;
    }

    public final boolean getAnimation() {
        return this.animation;
    }

    public final int getAnimation_count() {
        return this.animation_count;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.clickable) + androidx.camera.camera2.internal.l.b(this.animation_count, defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id), 37, this.animation), 37);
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
        com.appsflyer.internal.k.y("animation=", arrayList, this.animation);
        com.appsflyer.internal.k.q(this.animation_count, "animation_count=", arrayList);
        com.appsflyer.internal.k.y("clickable=", arrayList, this.clickable);
        return CollectionsKt.b0(arrayList, ", ", "ExpectationNotifierIcon{", "}", null, 56);
    }

    public ExpectationNotifierIcon() {
        this(null, false, 0, false, null, 31, null);
    }

    public ExpectationNotifierIcon(@NotNull String str, boolean z, int i2, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_id = str;
        this.animation = z;
        this.animation_count = i2;
        this.clickable = z2;
    }
}
