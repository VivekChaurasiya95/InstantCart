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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "Lcom/squareup/wire/Message;", "", "", "disable_scroll", "", "scroll_identifier", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "getDisable_scroll", "()Z", "Ljava/lang/String;", "getScroll_identifier", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuScrollConfig extends Message {

    @NotNull
    public static final ProtoAdapter<MenuScrollConfig> ADAPTER = new g7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuScrollConfig.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuScrollConfig", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableScroll", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean disable_scroll;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String scroll_identifier;

    public /* synthetic */ MenuScrollConfig(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuScrollConfig a(MenuScrollConfig menuScrollConfig, ByteString byteString) {
        boolean z = menuScrollConfig.disable_scroll;
        String str = menuScrollConfig.scroll_identifier;
        menuScrollConfig.getClass();
        return new MenuScrollConfig(z, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuScrollConfig)) {
            return false;
        }
        MenuScrollConfig menuScrollConfig = (MenuScrollConfig) obj;
        return Intrinsics.e(unknownFields(), menuScrollConfig.unknownFields()) && this.disable_scroll == menuScrollConfig.disable_scroll && Intrinsics.e(this.scroll_identifier, menuScrollConfig.scroll_identifier);
    }

    public final boolean getDisable_scroll() {
        return this.disable_scroll;
    }

    @NotNull
    public final String getScroll_identifier() {
        return this.scroll_identifier;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.scroll_identifier.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.disable_scroll);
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
        com.appsflyer.internal.k.y("disable_scroll=", arrayList, this.disable_scroll);
        com.google.android.gms.internal.ads.a.v("scroll_identifier=", Internal.sanitize(this.scroll_identifier), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MenuScrollConfig{", "}", null, 56);
    }

    public MenuScrollConfig() {
        this(false, null, null, 7, null);
    }

    public MenuScrollConfig(boolean z, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.disable_scroll = z;
        this.scroll_identifier = str;
    }
}
