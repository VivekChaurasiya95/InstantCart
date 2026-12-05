package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Media;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DigitalMenu;", "Lcom/squareup/wire/Message;", "", "", "is_digital_menu_enabled", "", "restaurant_type", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/Media;", "icon", "", "media_files", "background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Media;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getRestaurant_type", "()Ljava/lang/String;", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/Media;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/Media;", "getBackground_color", "Ljava/util/List;", "getMedia_files", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenu extends Message {

    @NotNull
    public static final ProtoAdapter<DigitalMenu> ADAPTER = new c0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DigitalMenu.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DigitalMenu", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Media icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDigitalMenuEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_digital_menu_enabled;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", jsonName = "mediaFiles", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<Media> media_files;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String restaurant_type;

    public DigitalMenu(boolean z, String str, String str2, Media media, List list, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : media, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static DigitalMenu a(DigitalMenu digitalMenu, Media media, List list, ByteString byteString) {
        boolean z = digitalMenu.is_digital_menu_enabled;
        String str = digitalMenu.restaurant_type;
        String str2 = digitalMenu.description;
        String str3 = digitalMenu.background_color;
        digitalMenu.getClass();
        return new DigitalMenu(z, str, str2, media, list, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DigitalMenu)) {
            return false;
        }
        DigitalMenu digitalMenu = (DigitalMenu) obj;
        return Intrinsics.e(unknownFields(), digitalMenu.unknownFields()) && this.is_digital_menu_enabled == digitalMenu.is_digital_menu_enabled && Intrinsics.e(this.restaurant_type, digitalMenu.restaurant_type) && Intrinsics.e(this.description, digitalMenu.description) && Intrinsics.e(this.icon, digitalMenu.icon) && Intrinsics.e(this.media_files, digitalMenu.media_files) && Intrinsics.e(this.background_color, digitalMenu.background_color);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final Media getIcon() {
        return this.icon;
    }

    @NotNull
    public final List<Media> getMedia_files() {
        return this.media_files;
    }

    @NotNull
    public final String getRestaurant_type() {
        return this.restaurant_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_digital_menu_enabled), 37, this.restaurant_type), 37, this.description);
        Media media = this.icon;
        int iHashCode = this.background_color.hashCode() + androidx.camera.camera2.internal.l.d((iB + (media != null ? media.hashCode() : 0)) * 37, 37, this.media_files);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_digital_menu_enabled, reason: from getter */
    public final boolean getIs_digital_menu_enabled() {
        return this.is_digital_menu_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_digital_menu_enabled=", arrayList, this.is_digital_menu_enabled);
        com.google.android.gms.internal.ads.a.v("restaurant_type=", Internal.sanitize(this.restaurant_type), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        Media media = this.icon;
        if (media != null) {
            arrayList.add("icon=" + media);
        }
        if (!this.media_files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_files=", arrayList, this.media_files);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DigitalMenu{", "}", null, 56);
    }

    public DigitalMenu() {
        this(false, null, null, null, null, null, null, 127, null);
    }

    public DigitalMenu(boolean z, @NotNull String str, @NotNull String str2, Media media, @NotNull List<Media> list, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_digital_menu_enabled = z;
        this.restaurant_type = str;
        this.description = str2;
        this.icon = media;
        this.background_color = str3;
        this.media_files = Internal.immutableCopyOf("media_files", list);
    }
}
