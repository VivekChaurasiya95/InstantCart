package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CARD_LIST_VIEW_TYPE_INVALID", "CARD_LIST_VIEW_TYPE_THEMED", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType$CARD_LIST_VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType$CARD_LIST_VIEW_TYPE_THEMED;", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CardListViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CardListViewType> ADAPTER = new d3(kotlin.jvm.internal.q.a(CardListViewType.class), Syntax.PROTO_3, CARD_LIST_VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26698a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListViewType$CARD_LIST_VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_LIST_VIEW_TYPE_INVALID extends CardListViewType {

        @NotNull
        public static final CARD_LIST_VIEW_TYPE_INVALID INSTANCE = new CARD_LIST_VIEW_TYPE_INVALID();

        private CARD_LIST_VIEW_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_LIST_VIEW_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1178424988;
        }

        public final String toString() {
            return "CARD_LIST_VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListViewType$CARD_LIST_VIEW_TYPE_THEMED;", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_LIST_VIEW_TYPE_THEMED extends CardListViewType {

        @NotNull
        public static final CARD_LIST_VIEW_TYPE_THEMED INSTANCE = new CARD_LIST_VIEW_TYPE_THEMED();

        private CARD_LIST_VIEW_TYPE_THEMED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_LIST_VIEW_TYPE_THEMED);
        }

        public final int hashCode() {
            return 1316729430;
        }

        public final String toString() {
            return "CARD_LIST_VIEW_TYPE_THEMED";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardListViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CardListViewType {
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

        @Override // com.swiggy.gandalf.widgets.v2.CardListViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26771a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CardListViewType(int i2) {
        this.f26698a = i2;
    }

    @NotNull
    public static final CardListViewType fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : CARD_LIST_VIEW_TYPE_THEMED.INSTANCE;
        }
        return CARD_LIST_VIEW_TYPE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26771a() {
        return this.f26698a;
    }

    public /* synthetic */ CardListViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
