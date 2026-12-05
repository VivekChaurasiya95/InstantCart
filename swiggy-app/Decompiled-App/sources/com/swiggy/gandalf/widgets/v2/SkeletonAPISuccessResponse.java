package com.swiggy.gandalf.widgets.v2;

import com.payu.threeDS2.constants.LoggingConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B·\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b \u0010\u001fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b'\u0010&R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b(\u0010&R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b)\u0010&R&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b*\u0010&¨\u0006,"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse;", "Lcom/squareup/wire/Message;", "", "", "status_message", "", "Lcom/swiggy/gandalf/widgets/v2/CardInfo;", "cards", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", LoggingConstants.VERSION_KEY, "", "enable_food_prefetch", "", "dineout_rn_stack", "im_rn_stack", "show_search_bar_on_home_page", "im_rn_l2_stack", "dineout_scenes", "experiment_map", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;ZLjava/util/Map;Ljava/util/Map;ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "getVersion", "()Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "Z", "getEnable_food_prefetch", "()Z", "getShow_search_bar_on_home_page", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "Ljava/util/Map;", "getDineout_rn_stack", "()Ljava/util/Map;", "getIm_rn_stack", "getIm_rn_l2_stack", "getDineout_scenes", "getExperiment_map", "UXVersion", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SkeletonAPISuccessResponse extends Message {

    @NotNull
    public static final ProtoAdapter<SkeletonAPISuccessResponse> ADAPTER = new ql(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SkeletonAPISuccessResponse.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<CardInfo> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "dineoutRnStack", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 4, tag = 5)
    @NotNull
    private final Map<String, Boolean> dineout_rn_stack;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "dineoutScenes", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 8, tag = 9)
    @NotNull
    private final Map<String, Boolean> dineout_scenes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableFoodPrefetch", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean enable_food_prefetch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "experimentMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 9, tag = 10)
    @NotNull
    private final Map<String, Boolean> experiment_map;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "imRnL2Stack", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 7, tag = 8)
    @NotNull
    private final Map<String, Boolean> im_rn_l2_stack;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "imRnStack", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 5, tag = 6)
    @NotNull
    private final Map<String, Boolean> im_rn_stack;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSearchBarOnHomePage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean show_search_bar_on_home_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status_message;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse$UXVersion#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final UXVersion version;

    public SkeletonAPISuccessResponse(String str, List list, UXVersion uXVersion, boolean z, Map map, Map map2, boolean z2, Map map3, Map map4, Map map5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? UXVersion.UX_VERSION_INVALID.INSTANCE : uXVersion, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? kotlin.collections.p0.c() : map, (i2 & 32) != 0 ? kotlin.collections.p0.c() : map2, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? kotlin.collections.p0.c() : map3, (i2 & 256) != 0 ? kotlin.collections.p0.c() : map4, (i2 & 512) != 0 ? kotlin.collections.p0.c() : map5, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static SkeletonAPISuccessResponse a(SkeletonAPISuccessResponse skeletonAPISuccessResponse, List list, ByteString byteString) {
        String str = skeletonAPISuccessResponse.status_message;
        UXVersion uXVersion = skeletonAPISuccessResponse.version;
        boolean z = skeletonAPISuccessResponse.enable_food_prefetch;
        Map<String, Boolean> map = skeletonAPISuccessResponse.dineout_rn_stack;
        Map<String, Boolean> map2 = skeletonAPISuccessResponse.im_rn_stack;
        boolean z2 = skeletonAPISuccessResponse.show_search_bar_on_home_page;
        Map<String, Boolean> map3 = skeletonAPISuccessResponse.im_rn_l2_stack;
        Map<String, Boolean> map4 = skeletonAPISuccessResponse.dineout_scenes;
        Map<String, Boolean> map5 = skeletonAPISuccessResponse.experiment_map;
        skeletonAPISuccessResponse.getClass();
        return new SkeletonAPISuccessResponse(str, list, uXVersion, z, map, map2, z2, map3, map4, map5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SkeletonAPISuccessResponse)) {
            return false;
        }
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = (SkeletonAPISuccessResponse) obj;
        return Intrinsics.e(unknownFields(), skeletonAPISuccessResponse.unknownFields()) && Intrinsics.e(this.status_message, skeletonAPISuccessResponse.status_message) && Intrinsics.e(this.cards, skeletonAPISuccessResponse.cards) && Intrinsics.e(this.version, skeletonAPISuccessResponse.version) && this.enable_food_prefetch == skeletonAPISuccessResponse.enable_food_prefetch && Intrinsics.e(this.dineout_rn_stack, skeletonAPISuccessResponse.dineout_rn_stack) && Intrinsics.e(this.im_rn_stack, skeletonAPISuccessResponse.im_rn_stack) && this.show_search_bar_on_home_page == skeletonAPISuccessResponse.show_search_bar_on_home_page && Intrinsics.e(this.im_rn_l2_stack, skeletonAPISuccessResponse.im_rn_l2_stack) && Intrinsics.e(this.dineout_scenes, skeletonAPISuccessResponse.dineout_scenes) && Intrinsics.e(this.experiment_map, skeletonAPISuccessResponse.experiment_map);
    }

    @NotNull
    public final List<CardInfo> getCards() {
        return this.cards;
    }

    @NotNull
    public final Map<String, Boolean> getDineout_rn_stack() {
        return this.dineout_rn_stack;
    }

    @NotNull
    public final Map<String, Boolean> getDineout_scenes() {
        return this.dineout_scenes;
    }

    public final boolean getEnable_food_prefetch() {
        return this.enable_food_prefetch;
    }

    @NotNull
    public final Map<String, Boolean> getExperiment_map() {
        return this.experiment_map;
    }

    @NotNull
    public final Map<String, Boolean> getIm_rn_l2_stack() {
        return this.im_rn_l2_stack;
    }

    @NotNull
    public final Map<String, Boolean> getIm_rn_stack() {
        return this.im_rn_stack;
    }

    public final boolean getShow_search_bar_on_home_page() {
        return this.show_search_bar_on_home_page;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    @NotNull
    public final UXVersion getVersion() {
        return this.version;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.experiment_map.hashCode() + androidx.activity.a.d(this.dineout_scenes, androidx.activity.a.d(this.im_rn_l2_stack, defpackage.w.c(androidx.activity.a.d(this.im_rn_stack, androidx.activity.a.d(this.dineout_rn_stack, defpackage.w.c((this.version.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status_message), 37, this.cards)) * 37, 37, this.enable_food_prefetch), 37), 37), 37, this.show_search_bar_on_home_page), 37), 37);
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
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        arrayList.add("version=" + this.version);
        com.appsflyer.internal.k.y("enable_food_prefetch=", arrayList, this.enable_food_prefetch);
        if (!this.dineout_rn_stack.isEmpty()) {
            com.swiggy.assure.v1.x0.A("dineout_rn_stack=", this.dineout_rn_stack, arrayList);
        }
        if (!this.im_rn_stack.isEmpty()) {
            com.swiggy.assure.v1.x0.A("im_rn_stack=", this.im_rn_stack, arrayList);
        }
        com.appsflyer.internal.k.y("show_search_bar_on_home_page=", arrayList, this.show_search_bar_on_home_page);
        if (!this.im_rn_l2_stack.isEmpty()) {
            com.swiggy.assure.v1.x0.A("im_rn_l2_stack=", this.im_rn_l2_stack, arrayList);
        }
        if (!this.dineout_scenes.isEmpty()) {
            com.swiggy.assure.v1.x0.A("dineout_scenes=", this.dineout_scenes, arrayList);
        }
        if (!this.experiment_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("experiment_map=", this.experiment_map, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "SkeletonAPISuccessResponse{", "}", null, 56);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "UX_VERSION_INVALID", "UX_VERSION_UX3", "UX_VERSION_UX4", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$UX_VERSION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$UX_VERSION_UX3;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$UX_VERSION_UX4;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class UXVersion implements WireEnum {

        @NotNull
        public static final ProtoAdapter<UXVersion> ADAPTER = new rl(kotlin.jvm.internal.q.a(UXVersion.class), Syntax.PROTO_3, UX_VERSION_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26796a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$UX_VERSION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class UX_VERSION_INVALID extends UXVersion {

            @NotNull
            public static final UX_VERSION_INVALID INSTANCE = new UX_VERSION_INVALID();

            private UX_VERSION_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UX_VERSION_INVALID);
            }

            public final int hashCode() {
                return -2036264095;
            }

            public final String toString() {
                return "UX_VERSION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$UX_VERSION_UX3;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class UX_VERSION_UX3 extends UXVersion {

            @NotNull
            public static final UX_VERSION_UX3 INSTANCE = new UX_VERSION_UX3();

            private UX_VERSION_UX3() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UX_VERSION_UX3);
            }

            public final int hashCode() {
                return -1636617094;
            }

            public final String toString() {
                return "UX_VERSION_UX3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$UX_VERSION_UX4;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class UX_VERSION_UX4 extends UXVersion {

            @NotNull
            public static final UX_VERSION_UX4 INSTANCE = new UX_VERSION_UX4();

            private UX_VERSION_UX4() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UX_VERSION_UX4);
            }

            public final int hashCode() {
                return -1636617093;
            }

            public final String toString() {
                return "UX_VERSION_UX4";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends UXVersion {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse.UXVersion, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26683a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private UXVersion(int i2) {
            this.f26796a = i2;
        }

        @NotNull
        public static final UXVersion fromValue(int i2) {
            if (i2 == 0) {
                return UX_VERSION_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : UX_VERSION_UX4.INSTANCE;
            }
            return UX_VERSION_UX3.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26683a() {
            return this.f26796a;
        }

        public /* synthetic */ UXVersion(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public SkeletonAPISuccessResponse() {
        this(null, null, null, false, null, null, false, null, null, null, null, 2047, null);
    }

    public SkeletonAPISuccessResponse(@NotNull String str, @NotNull List<CardInfo> list, @NotNull UXVersion uXVersion, boolean z, @NotNull Map<String, Boolean> map, @NotNull Map<String, Boolean> map2, boolean z2, @NotNull Map<String, Boolean> map3, @NotNull Map<String, Boolean> map4, @NotNull Map<String, Boolean> map5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_message = str;
        this.version = uXVersion;
        this.enable_food_prefetch = z;
        this.show_search_bar_on_home_page = z2;
        this.cards = Internal.immutableCopyOf("cards", list);
        this.dineout_rn_stack = Internal.immutableCopyOf("dineout_rn_stack", map);
        this.im_rn_stack = Internal.immutableCopyOf("im_rn_stack", map2);
        this.im_rn_l2_stack = Internal.immutableCopyOf("im_rn_l2_stack", map3);
        this.dineout_scenes = Internal.immutableCopyOf("dineout_scenes", map4);
        this.experiment_map = Internal.immutableCopyOf("experiment_map", map5);
    }
}
