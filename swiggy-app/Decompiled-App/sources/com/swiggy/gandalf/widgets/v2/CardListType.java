package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CARD_LIST_TYPE_INVALID", "CARD_LIST_TYPE_MASTHEAD", "CARD_LIST_TYPE_STORIES", "CARD_LIST_TYPE_CLUSTER_WIDGET", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_CLUSTER_WIDGET;", "Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_MASTHEAD;", "Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_STORIES;", "Lcom/swiggy/gandalf/widgets/v2/CardListType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CardListType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CardListType> ADAPTER = new c3(kotlin.jvm.internal.q.a(CardListType.class), Syntax.PROTO_3, CARD_LIST_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26697a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_CLUSTER_WIDGET;", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_LIST_TYPE_CLUSTER_WIDGET extends CardListType {

        @NotNull
        public static final CARD_LIST_TYPE_CLUSTER_WIDGET INSTANCE = new CARD_LIST_TYPE_CLUSTER_WIDGET();

        private CARD_LIST_TYPE_CLUSTER_WIDGET() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_LIST_TYPE_CLUSTER_WIDGET);
        }

        public final int hashCode() {
            return 1535582297;
        }

        public final String toString() {
            return "CARD_LIST_TYPE_CLUSTER_WIDGET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_LIST_TYPE_INVALID extends CardListType {

        @NotNull
        public static final CARD_LIST_TYPE_INVALID INSTANCE = new CARD_LIST_TYPE_INVALID();

        private CARD_LIST_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_LIST_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1070994375;
        }

        public final String toString() {
            return "CARD_LIST_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_MASTHEAD;", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_LIST_TYPE_MASTHEAD extends CardListType {

        @NotNull
        public static final CARD_LIST_TYPE_MASTHEAD INSTANCE = new CARD_LIST_TYPE_MASTHEAD();

        private CARD_LIST_TYPE_MASTHEAD() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_LIST_TYPE_MASTHEAD);
        }

        public final int hashCode() {
            return -1498715547;
        }

        public final String toString() {
            return "CARD_LIST_TYPE_MASTHEAD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType$CARD_LIST_TYPE_STORIES;", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_LIST_TYPE_STORIES extends CardListType {

        @NotNull
        public static final CARD_LIST_TYPE_STORIES INSTANCE = new CARD_LIST_TYPE_STORIES();

        private CARD_LIST_TYPE_STORIES() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_LIST_TYPE_STORIES);
        }

        public final int hashCode() {
            return 1521910307;
        }

        public final String toString() {
            return "CARD_LIST_TYPE_STORIES";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CardListType a(int i2) {
            if (i2 == 0) {
                return CARD_LIST_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return CARD_LIST_TYPE_MASTHEAD.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : CARD_LIST_TYPE_CLUSTER_WIDGET.INSTANCE;
            }
            return CARD_LIST_TYPE_STORIES.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CardListType {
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

        @Override // com.swiggy.gandalf.widgets.v2.CardListType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26692a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CardListType(int i2) {
        this.f26697a = i2;
    }

    @NotNull
    public static final CardListType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26692a() {
        return this.f26697a;
    }

    public /* synthetic */ CardListType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
