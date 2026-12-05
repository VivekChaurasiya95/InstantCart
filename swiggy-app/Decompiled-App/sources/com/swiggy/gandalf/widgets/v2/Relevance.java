package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "type", "", "section_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "Ljava/lang/String;", "getSection_id", "()Ljava/lang/String;", "RelevanceType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Relevance extends Message {

    @NotNull
    public static final ProtoAdapter<Relevance> ADAPTER = new vj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Relevance.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Relevance", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String section_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Relevance$RelevanceType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final RelevanceType type;

    public /* synthetic */ Relevance(RelevanceType relevanceType, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? RelevanceType.RELEVANCE_TYPE_INVALID.INSTANCE : relevanceType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Relevance a(Relevance relevance, ByteString byteString) {
        RelevanceType relevanceType = relevance.type;
        String str = relevance.section_id;
        relevance.getClass();
        return new Relevance(relevanceType, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Relevance)) {
            return false;
        }
        Relevance relevance = (Relevance) obj;
        return Intrinsics.e(unknownFields(), relevance.unknownFields()) && Intrinsics.e(this.type, relevance.type) && Intrinsics.e(this.section_id, relevance.section_id);
    }

    @NotNull
    public final String getSection_id() {
        return this.section_id;
    }

    @NotNull
    public final RelevanceType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.section_id.hashCode() + ((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("section_id=", Internal.sanitize(this.section_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Relevance{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RELEVANCE_TYPE_INVALID", "RELEVANCE_TYPE_ON_MENU_RETURN", "RELEVANCE_TYPE_ON_ITEM_ADD", "RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD", "RELEVANCE_TYPE_ON_POP_UP_SELECT", "RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE", "RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE", "RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED", "RELEVANCE_TYPE_ON_DISH_ITEM_ADD", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_DISH_ITEM_ADD;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_ITEM_ADD;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_MENU_RETURN;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_POP_UP_SELECT;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RelevanceType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RelevanceType> ADAPTER = new wj(kotlin.jvm.internal.q.a(RelevanceType.class), Syntax.PROTO_3, RELEVANCE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26787a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static RelevanceType a(int i2) {
                switch (i2) {
                    case 0:
                        return RELEVANCE_TYPE_INVALID.INSTANCE;
                    case 1:
                        return RELEVANCE_TYPE_ON_MENU_RETURN.INSTANCE;
                    case 2:
                        return RELEVANCE_TYPE_ON_ITEM_ADD.INSTANCE;
                    case 3:
                        return RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD.INSTANCE;
                    case 4:
                        return RELEVANCE_TYPE_ON_POP_UP_SELECT.INSTANCE;
                    case 5:
                        return RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE.INSTANCE;
                    case 6:
                        return RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE.INSTANCE;
                    case 7:
                        return RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED.INSTANCE;
                    case 8:
                        return RELEVANCE_TYPE_ON_DISH_ITEM_ADD.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE INSTANCE = new RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE();

            private RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE);
            }

            public final int hashCode() {
                return -1888454094;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_CHECK_ORDERABILITY_AND_SHOW_MENU_OFFER_NUDGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD INSTANCE = new RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD();

            private RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD);
            }

            public final int hashCode() {
                return -1499190507;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_CHECK_ORDERABILITY_ON_ITEM_ADD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_INVALID extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_INVALID INSTANCE = new RELEVANCE_TYPE_INVALID();

            private RELEVANCE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1505509835;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_DISH_ITEM_ADD;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_ON_DISH_ITEM_ADD extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_ON_DISH_ITEM_ADD INSTANCE = new RELEVANCE_TYPE_ON_DISH_ITEM_ADD();

            private RELEVANCE_TYPE_ON_DISH_ITEM_ADD() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_ON_DISH_ITEM_ADD);
            }

            public final int hashCode() {
                return 1086836358;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_ON_DISH_ITEM_ADD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_ITEM_ADD;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_ON_ITEM_ADD extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_ON_ITEM_ADD INSTANCE = new RELEVANCE_TYPE_ON_ITEM_ADD();

            private RELEVANCE_TYPE_ON_ITEM_ADD() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_ON_ITEM_ADD);
            }

            public final int hashCode() {
                return 1320638889;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_ON_ITEM_ADD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED INSTANCE = new RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED();

            private RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED);
            }

            public final int hashCode() {
                return -2022111307;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_ON_MENU_FILTER_TOGGLED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE INSTANCE = new RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE();

            private RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE);
            }

            public final int hashCode() {
                return -1234515288;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_ON_MENU_ITEM_CART_UPDATE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_MENU_RETURN;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_ON_MENU_RETURN extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_ON_MENU_RETURN INSTANCE = new RELEVANCE_TYPE_ON_MENU_RETURN();

            private RELEVANCE_TYPE_ON_MENU_RETURN() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_ON_MENU_RETURN);
            }

            public final int hashCode() {
                return -528852164;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_ON_MENU_RETURN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$RELEVANCE_TYPE_ON_POP_UP_SELECT;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELEVANCE_TYPE_ON_POP_UP_SELECT extends RelevanceType {

            @NotNull
            public static final RELEVANCE_TYPE_ON_POP_UP_SELECT INSTANCE = new RELEVANCE_TYPE_ON_POP_UP_SELECT();

            private RELEVANCE_TYPE_ON_POP_UP_SELECT() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELEVANCE_TYPE_ON_POP_UP_SELECT);
            }

            public final int hashCode() {
                return 986449598;
            }

            public final String toString() {
                return "RELEVANCE_TYPE_ON_POP_UP_SELECT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Relevance$RelevanceType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RelevanceType {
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

            @Override // com.swiggy.gandalf.widgets.v2.Relevance.RelevanceType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26787a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RelevanceType(int i2) {
            this.f26787a = i2;
        }

        @NotNull
        public static final RelevanceType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26787a() {
            return this.f26787a;
        }

        public /* synthetic */ RelevanceType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Relevance() {
        this(null, null, null, 7, null);
    }

    public Relevance(@NotNull RelevanceType relevanceType, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = relevanceType;
        this.section_id = str;
    }
}
