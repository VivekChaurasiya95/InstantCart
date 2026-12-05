package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TEXT_BANNER_DISPLAY_TYPE_INVALID", "TEXT_BANNER_DISPLAY_TYPE_DEFAULT", "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS", "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO", "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION", "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT", "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class TextBannerDisplayType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<TextBannerDisplayType> ADAPTER = new po(kotlin.jvm.internal.q.a(TextBannerDisplayType.class), Syntax.PROTO_3, TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26807a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_DEFAULT extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_DEFAULT INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_DEFAULT();

        private TEXT_BANNER_DISPLAY_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return -200633944;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION();

        private TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION);
        }

        public final int hashCode() {
            return 676562733;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT();

        private TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT);
        }

        public final int hashCode() {
            return 2085744203;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS();

        private TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS);
        }

        public final int hashCode() {
            return -422845473;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO();

        private TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO);
        }

        public final int hashCode() {
            return 1008740948;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS();

        private TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS);
        }

        public final int hashCode() {
            return -1268825453;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$TEXT_BANNER_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TEXT_BANNER_DISPLAY_TYPE_INVALID extends TextBannerDisplayType {

        @NotNull
        public static final TEXT_BANNER_DISPLAY_TYPE_INVALID INSTANCE = new TEXT_BANNER_DISPLAY_TYPE_INVALID();

        private TEXT_BANNER_DISPLAY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TEXT_BANNER_DISPLAY_TYPE_INVALID);
        }

        public final int hashCode() {
            return 214347102;
        }

        public final String toString() {
            return "TEXT_BANNER_DISPLAY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/TextBannerDisplayType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends TextBannerDisplayType {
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

        @Override // com.swiggy.gandalf.widgets.v2.TextBannerDisplayType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26742a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private TextBannerDisplayType(int i2) {
        this.f26807a = i2;
    }

    @NotNull
    public static final TextBannerDisplayType fromValue(int i2) {
        switch (i2) {
            case 0:
                return TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE;
            case 1:
                return TEXT_BANNER_DISPLAY_TYPE_DEFAULT.INSTANCE;
            case 2:
                return TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS.INSTANCE;
            case 3:
                return TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO.INSTANCE;
            case 4:
                return TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION.INSTANCE;
            case 5:
                return TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT.INSTANCE;
            case 6:
                return TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS.INSTANCE;
            default:
                return new Unrecognized(i2);
        }
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26742a() {
        return this.f26807a;
    }

    public /* synthetic */ TextBannerDisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
