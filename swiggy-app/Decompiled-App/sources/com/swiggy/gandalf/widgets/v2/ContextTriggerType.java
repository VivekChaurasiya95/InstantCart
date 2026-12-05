package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CONTEXT_TRIGGER_TYPE_INVALID", "CONTEXT_TRIGGER_TYPE_TIME_BASED", "CONTEXT_TRIGGER_TYPE_MENU_VISITS", "CONTEXT_TRIGGER_TYPE_SEARCHES", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_MENU_VISITS;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_TIME_BASED;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ContextTriggerType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ContextTriggerType> ADAPTER = new g4(kotlin.jvm.internal.q.a(ContextTriggerType.class), Syntax.PROTO_3, CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26702a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CONTEXT_TRIGGER_TYPE_INVALID extends ContextTriggerType {

        @NotNull
        public static final CONTEXT_TRIGGER_TYPE_INVALID INSTANCE = new CONTEXT_TRIGGER_TYPE_INVALID();

        private CONTEXT_TRIGGER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CONTEXT_TRIGGER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 131041105;
        }

        public final String toString() {
            return "CONTEXT_TRIGGER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_MENU_VISITS;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CONTEXT_TRIGGER_TYPE_MENU_VISITS extends ContextTriggerType {

        @NotNull
        public static final CONTEXT_TRIGGER_TYPE_MENU_VISITS INSTANCE = new CONTEXT_TRIGGER_TYPE_MENU_VISITS();

        private CONTEXT_TRIGGER_TYPE_MENU_VISITS() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CONTEXT_TRIGGER_TYPE_MENU_VISITS);
        }

        public final int hashCode() {
            return 927859682;
        }

        public final String toString() {
            return "CONTEXT_TRIGGER_TYPE_MENU_VISITS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CONTEXT_TRIGGER_TYPE_SEARCHES extends ContextTriggerType {

        @NotNull
        public static final CONTEXT_TRIGGER_TYPE_SEARCHES INSTANCE = new CONTEXT_TRIGGER_TYPE_SEARCHES();

        private CONTEXT_TRIGGER_TYPE_SEARCHES() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CONTEXT_TRIGGER_TYPE_SEARCHES);
        }

        public final int hashCode() {
            return 32161308;
        }

        public final String toString() {
            return "CONTEXT_TRIGGER_TYPE_SEARCHES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$CONTEXT_TRIGGER_TYPE_TIME_BASED;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CONTEXT_TRIGGER_TYPE_TIME_BASED extends ContextTriggerType {

        @NotNull
        public static final CONTEXT_TRIGGER_TYPE_TIME_BASED INSTANCE = new CONTEXT_TRIGGER_TYPE_TIME_BASED();

        private CONTEXT_TRIGGER_TYPE_TIME_BASED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CONTEXT_TRIGGER_TYPE_TIME_BASED);
        }

        public final int hashCode() {
            return -706918425;
        }

        public final String toString() {
            return "CONTEXT_TRIGGER_TYPE_TIME_BASED";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ContextTriggerType a(int i2) {
            if (i2 == 0) {
                return CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return CONTEXT_TRIGGER_TYPE_TIME_BASED.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : CONTEXT_TRIGGER_TYPE_SEARCHES.INSTANCE;
            }
            return CONTEXT_TRIGGER_TYPE_MENU_VISITS.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ContextTriggerType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ContextTriggerType {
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

        @Override // com.swiggy.gandalf.widgets.v2.ContextTriggerType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26708a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ContextTriggerType(int i2) {
        this.f26702a = i2;
    }

    @NotNull
    public static final ContextTriggerType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26708a() {
        return this.f26702a;
    }

    public /* synthetic */ ContextTriggerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
