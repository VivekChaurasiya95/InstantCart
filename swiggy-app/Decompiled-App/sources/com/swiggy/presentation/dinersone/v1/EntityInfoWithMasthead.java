package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "type", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", CollectionLinkProcessor.THEME, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;Lcom/swiggy/gandalf/widgets/v2/MediaCard;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;", "getInfo", "()Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "getMasthead", "()Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_info", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "getType", "()Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "EntityInfoWithMastheadType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityInfoWithMasthead extends Message {

    @NotNull
    public static final ProtoAdapter<EntityInfoWithMasthead> ADAPTER = new s0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityInfoWithMasthead.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.EntityInfoWithMasthead", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Analytics analytics_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityShortInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final EntityShortInfo info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final MediaCard masthead;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Layout.Theme theme;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.EntityInfoWithMasthead$EntityInfoWithMastheadType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final EntityInfoWithMastheadType type;

    public /* synthetic */ EntityInfoWithMasthead(String str, EntityShortInfo entityShortInfo, MediaCard mediaCard, Analytics analytics, Cta cta, ScrollAnchor scrollAnchor, EntityInfoWithMastheadType entityInfoWithMastheadType, Layout.Theme theme, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : entityShortInfo, (i2 & 4) != 0 ? null : mediaCard, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : scrollAnchor, (i2 & 64) != 0 ? EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE : entityInfoWithMastheadType, (i2 & 128) != 0 ? null : theme, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static EntityInfoWithMasthead a(EntityInfoWithMasthead entityInfoWithMasthead, EntityShortInfo entityShortInfo, MediaCard mediaCard, Analytics analytics, Cta cta, ScrollAnchor scrollAnchor, Layout.Theme theme, ByteString byteString) {
        String str = entityInfoWithMasthead.id;
        EntityInfoWithMastheadType entityInfoWithMastheadType = entityInfoWithMasthead.type;
        entityInfoWithMasthead.getClass();
        return new EntityInfoWithMasthead(str, entityShortInfo, mediaCard, analytics, cta, scrollAnchor, entityInfoWithMastheadType, theme, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityInfoWithMasthead)) {
            return false;
        }
        EntityInfoWithMasthead entityInfoWithMasthead = (EntityInfoWithMasthead) obj;
        return Intrinsics.e(unknownFields(), entityInfoWithMasthead.unknownFields()) && Intrinsics.e(this.id, entityInfoWithMasthead.id) && Intrinsics.e(this.info, entityInfoWithMasthead.info) && Intrinsics.e(this.masthead, entityInfoWithMasthead.masthead) && Intrinsics.e(this.analytics_info, entityInfoWithMasthead.analytics_info) && Intrinsics.e(this.cta, entityInfoWithMasthead.cta) && Intrinsics.e(this.scroll_anchor, entityInfoWithMasthead.scroll_anchor) && Intrinsics.e(this.type, entityInfoWithMasthead.type) && Intrinsics.e(this.theme, entityInfoWithMasthead.theme);
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final EntityShortInfo getInfo() {
        return this.info;
    }

    public final MediaCard getMasthead() {
        return this.masthead;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    public final Layout.Theme getTheme() {
        return this.theme;
    }

    @NotNull
    public final EntityInfoWithMastheadType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        EntityShortInfo entityShortInfo = this.info;
        int iHashCode = (iB + (entityShortInfo != null ? entityShortInfo.hashCode() : 0)) * 37;
        MediaCard mediaCard = this.masthead;
        int iHashCode2 = (iHashCode + (mediaCard != null ? mediaCard.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics_info;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = (this.type.hashCode() + ((iHashCode4 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37)) * 37;
        Layout.Theme theme = this.theme;
        int iHashCode6 = iHashCode5 + (theme != null ? theme.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        EntityShortInfo entityShortInfo = this.info;
        if (entityShortInfo != null) {
            arrayList.add("info=" + entityShortInfo);
        }
        MediaCard mediaCard = this.masthead;
        if (mediaCard != null) {
            arrayList.add("masthead=" + mediaCard);
        }
        Analytics analytics = this.analytics_info;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        arrayList.add("type=" + this.type);
        Layout.Theme theme = this.theme;
        if (theme != null) {
            arrayList.add("theme=" + theme);
        }
        return CollectionsKt.b0(arrayList, ", ", "EntityInfoWithMasthead{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID", "ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1", "ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class EntityInfoWithMastheadType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<EntityInfoWithMastheadType> ADAPTER = new t0(kotlin.jvm.internal.q.a(EntityInfoWithMastheadType.class), Syntax.PROTO_3, ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27052a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID extends EntityInfoWithMastheadType {

            @NotNull
            public static final ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID INSTANCE = new ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID();

            private ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID);
            }

            public final int hashCode() {
                return 134000293;
            }

            public final String toString() {
                return "ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1 extends EntityInfoWithMastheadType {

            @NotNull
            public static final ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1 INSTANCE = new ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1();

            private ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1);
            }

            public final int hashCode() {
                return 123367723;
            }

            public final String toString() {
                return "ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2 extends EntityInfoWithMastheadType {

            @NotNull
            public static final ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2 INSTANCE = new ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2();

            private ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2);
            }

            public final int hashCode() {
                return 123367724;
            }

            public final String toString() {
                return "ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead$EntityInfoWithMastheadType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends EntityInfoWithMastheadType {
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

            @Override // com.swiggy.presentation.dinersone.v1.EntityInfoWithMasthead.EntityInfoWithMastheadType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26734a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private EntityInfoWithMastheadType(int i2) {
            this.f27052a = i2;
        }

        @NotNull
        public static final EntityInfoWithMastheadType fromValue(int i2) {
            if (i2 == 0) {
                return ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2.INSTANCE;
            }
            return ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26734a() {
            return this.f27052a;
        }

        public /* synthetic */ EntityInfoWithMastheadType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public EntityInfoWithMasthead() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public EntityInfoWithMasthead(@NotNull String str, EntityShortInfo entityShortInfo, MediaCard mediaCard, Analytics analytics, Cta cta, ScrollAnchor scrollAnchor, @NotNull EntityInfoWithMastheadType entityInfoWithMastheadType, Layout.Theme theme, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.info = entityShortInfo;
        this.masthead = mediaCard;
        this.analytics_info = analytics;
        this.cta = cta;
        this.scroll_anchor = scrollAnchor;
        this.type = entityInfoWithMastheadType;
        this.theme = theme;
    }
}
