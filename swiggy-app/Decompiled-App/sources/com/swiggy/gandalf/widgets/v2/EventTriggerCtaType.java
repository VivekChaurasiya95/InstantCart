package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "EVENT_TRIGGER_CTA_TYPE_INVALID", "EVENT_TRIGGER_CTA_TYPE_SWIPE", "EVENT_TRIGGER_CTA_TYPE_STATIC", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$EVENT_TRIGGER_CTA_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$EVENT_TRIGGER_CTA_TYPE_STATIC;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$EVENT_TRIGGER_CTA_TYPE_SWIPE;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EventTriggerCtaType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<EventTriggerCtaType> ADAPTER = new k6(kotlin.jvm.internal.q.a(EventTriggerCtaType.class), Syntax.PROTO_3, EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26717a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$EVENT_TRIGGER_CTA_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EVENT_TRIGGER_CTA_TYPE_INVALID extends EventTriggerCtaType {

        @NotNull
        public static final EVENT_TRIGGER_CTA_TYPE_INVALID INSTANCE = new EVENT_TRIGGER_CTA_TYPE_INVALID();

        private EVENT_TRIGGER_CTA_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof EVENT_TRIGGER_CTA_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1168390546;
        }

        public final String toString() {
            return "EVENT_TRIGGER_CTA_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$EVENT_TRIGGER_CTA_TYPE_STATIC;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EVENT_TRIGGER_CTA_TYPE_STATIC extends EventTriggerCtaType {

        @NotNull
        public static final EVENT_TRIGGER_CTA_TYPE_STATIC INSTANCE = new EVENT_TRIGGER_CTA_TYPE_STATIC();

        private EVENT_TRIGGER_CTA_TYPE_STATIC() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof EVENT_TRIGGER_CTA_TYPE_STATIC);
        }

        public final int hashCode() {
            return -1195105453;
        }

        public final String toString() {
            return "EVENT_TRIGGER_CTA_TYPE_STATIC";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$EVENT_TRIGGER_CTA_TYPE_SWIPE;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EVENT_TRIGGER_CTA_TYPE_SWIPE extends EventTriggerCtaType {

        @NotNull
        public static final EVENT_TRIGGER_CTA_TYPE_SWIPE INSTANCE = new EVENT_TRIGGER_CTA_TYPE_SWIPE();

        private EVENT_TRIGGER_CTA_TYPE_SWIPE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof EVENT_TRIGGER_CTA_TYPE_SWIPE);
        }

        public final int hashCode() {
            return -1146833515;
        }

        public final String toString() {
            return "EVENT_TRIGGER_CTA_TYPE_SWIPE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/EventTriggerCtaType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends EventTriggerCtaType {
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

        @Override // com.swiggy.gandalf.widgets.v2.EventTriggerCtaType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26752a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private EventTriggerCtaType(int i2) {
        this.f26717a = i2;
    }

    @NotNull
    public static final EventTriggerCtaType fromValue(int i2) {
        if (i2 == 0) {
            return EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : EVENT_TRIGGER_CTA_TYPE_STATIC.INSTANCE;
        }
        return EVENT_TRIGGER_CTA_TYPE_SWIPE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26752a() {
        return this.f26717a;
    }

    public /* synthetic */ EventTriggerCtaType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
