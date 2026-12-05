package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBE\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0006\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/FilterAttributes;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "", "is_selected", "", "filter_id", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "filter_type", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/FilterAttributes;ZLjava/lang/String;Lcom/swiggy/presentation/food/v2/Filter$FilterType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/FilterAttributes;", "getAttributes", "()Lcom/swiggy/presentation/food/v2/FilterAttributes;", "Z", "()Z", "Ljava/lang/String;", "getFilter_id", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "getFilter_type", "()Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "getDescription", "FilterType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Filter extends Message {

    @NotNull
    public static final ProtoAdapter<Filter> ADAPTER = new k4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Filter.class), "type.googleapis.com/swiggy.presentation.food.v2.Filter", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FilterAttributes#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FilterAttributes attributes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String filter_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter$FilterType#ADAPTER", jsonName = "filterType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final FilterType filter_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_selected;

    public /* synthetic */ Filter(FilterAttributes filterAttributes, boolean z, String str, FilterType filterType, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : filterAttributes, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? FilterType.FILTER_TYPE_INVALID.INSTANCE : filterType, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static Filter a(Filter filter, FilterAttributes filterAttributes, ByteString byteString) {
        boolean z = filter.is_selected;
        String str = filter.filter_id;
        FilterType filterType = filter.filter_type;
        String str2 = filter.description;
        filter.getClass();
        return new Filter(filterAttributes, z, str, filterType, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Filter)) {
            return false;
        }
        Filter filter = (Filter) obj;
        return Intrinsics.e(unknownFields(), filter.unknownFields()) && Intrinsics.e(this.attributes, filter.attributes) && this.is_selected == filter.is_selected && Intrinsics.e(this.filter_id, filter.filter_id) && Intrinsics.e(this.filter_type, filter.filter_type) && Intrinsics.e(this.description, filter.description);
    }

    public final FilterAttributes getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getFilter_id() {
        return this.filter_id;
    }

    @NotNull
    public final FilterType getFilter_type() {
        return this.filter_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        FilterAttributes filterAttributes = this.attributes;
        int iHashCode2 = this.description.hashCode() + ((this.filter_type.hashCode() + defpackage.w.b(defpackage.w.c((iHashCode + (filterAttributes != null ? filterAttributes.hashCode() : 0)) * 37, 37, this.is_selected), 37, this.filter_id)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final boolean getIs_selected() {
        return this.is_selected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        FilterAttributes filterAttributes = this.attributes;
        if (filterAttributes != null) {
            arrayList.add(Constants.SessionReplay.URL_ATTRIBUTES_PARAM + filterAttributes);
        }
        com.appsflyer.internal.k.y("is_selected=", arrayList, this.is_selected);
        com.google.android.gms.internal.ads.a.v("filter_id=", Internal.sanitize(this.filter_id), arrayList);
        arrayList.add("filter_type=" + this.filter_type);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Filter{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FILTER_TYPE_INVALID", "FILTER_TYPE_NORMAL", "FILTER_TYPE_VEG_TOGGLE", "FILTER_TYPE_PURE_VEG_DISPLAY", "FILTER_TYPE_NON_VEG_TOGGLE", "FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_NON_VEG_TOGGLE;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_NORMAL;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_PURE_VEG_DISPLAY;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_VEG_TOGGLE;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FilterType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FilterType> ADAPTER = new l4(kotlin.jvm.internal.q.a(FilterType.class), Syntax.PROTO_3, FILTER_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27095a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static FilterType a(int i2) {
                if (i2 == 0) {
                    return FILTER_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return FILTER_TYPE_NORMAL.INSTANCE;
                }
                if (i2 == 2) {
                    return FILTER_TYPE_VEG_TOGGLE.INSTANCE;
                }
                if (i2 == 3) {
                    return FILTER_TYPE_PURE_VEG_DISPLAY.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED.INSTANCE;
                }
                return FILTER_TYPE_NON_VEG_TOGGLE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED extends FilterType {

            @NotNull
            public static final FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED INSTANCE = new FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED();

            private FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED);
            }

            public final int hashCode() {
                return 735523252;
            }

            public final String toString() {
                return "FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FILTER_TYPE_INVALID extends FilterType {

            @NotNull
            public static final FILTER_TYPE_INVALID INSTANCE = new FILTER_TYPE_INVALID();

            private FILTER_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FILTER_TYPE_INVALID);
            }

            public final int hashCode() {
                return 887693098;
            }

            public final String toString() {
                return "FILTER_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_NON_VEG_TOGGLE;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FILTER_TYPE_NON_VEG_TOGGLE extends FilterType {

            @NotNull
            public static final FILTER_TYPE_NON_VEG_TOGGLE INSTANCE = new FILTER_TYPE_NON_VEG_TOGGLE();

            private FILTER_TYPE_NON_VEG_TOGGLE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FILTER_TYPE_NON_VEG_TOGGLE);
            }

            public final int hashCode() {
                return -1507787238;
            }

            public final String toString() {
                return "FILTER_TYPE_NON_VEG_TOGGLE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_NORMAL;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FILTER_TYPE_NORMAL extends FilterType {

            @NotNull
            public static final FILTER_TYPE_NORMAL INSTANCE = new FILTER_TYPE_NORMAL();

            private FILTER_TYPE_NORMAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FILTER_TYPE_NORMAL);
            }

            public final int hashCode() {
                return -935782092;
            }

            public final String toString() {
                return "FILTER_TYPE_NORMAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_PURE_VEG_DISPLAY;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FILTER_TYPE_PURE_VEG_DISPLAY extends FilterType {

            @NotNull
            public static final FILTER_TYPE_PURE_VEG_DISPLAY INSTANCE = new FILTER_TYPE_PURE_VEG_DISPLAY();

            private FILTER_TYPE_PURE_VEG_DISPLAY() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FILTER_TYPE_PURE_VEG_DISPLAY);
            }

            public final int hashCode() {
                return 1553538081;
            }

            public final String toString() {
                return "FILTER_TYPE_PURE_VEG_DISPLAY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$FILTER_TYPE_VEG_TOGGLE;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FILTER_TYPE_VEG_TOGGLE extends FilterType {

            @NotNull
            public static final FILTER_TYPE_VEG_TOGGLE INSTANCE = new FILTER_TYPE_VEG_TOGGLE();

            private FILTER_TYPE_VEG_TOGGLE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FILTER_TYPE_VEG_TOGGLE);
            }

            public final int hashCode() {
                return -1598323768;
            }

            public final String toString() {
                return "FILTER_TYPE_VEG_TOGGLE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Filter$FilterType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/Filter$FilterType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FilterType {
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

            @Override // com.swiggy.presentation.food.v2.Filter.FilterType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27159a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FilterType(int i2) {
            this.f27095a = i2;
        }

        @NotNull
        public static final FilterType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27159a() {
            return this.f27095a;
        }

        public /* synthetic */ FilterType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Filter() {
        this(null, false, null, null, null, null, 63, null);
    }

    public Filter(FilterAttributes filterAttributes, boolean z, @NotNull String str, @NotNull FilterType filterType, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.attributes = filterAttributes;
        this.is_selected = z;
        this.filter_id = str;
        this.filter_type = filterType;
        this.description = str2;
    }
}
