package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CREATIVE_TEMPLATE_LOAD_TYPE_INVALID", "CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN", "CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$CREATIVE_TEMPLATE_LOAD_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CreativeTemplateLoadType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CreativeTemplateLoadType> ADAPTER = new y4(kotlin.jvm.internal.q.a(CreativeTemplateLoadType.class), Syntax.PROTO_3, CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26705a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND extends CreativeTemplateLoadType {

        @NotNull
        public static final CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND INSTANCE = new CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND();

        private CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND);
        }

        public final int hashCode() {
            return -21392830;
        }

        public final String toString() {
            return "CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN extends CreativeTemplateLoadType {

        @NotNull
        public static final CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN INSTANCE = new CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN();

        private CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN);
        }

        public final int hashCode() {
            return -381347109;
        }

        public final String toString() {
            return "CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$CREATIVE_TEMPLATE_LOAD_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TEMPLATE_LOAD_TYPE_INVALID extends CreativeTemplateLoadType {

        @NotNull
        public static final CREATIVE_TEMPLATE_LOAD_TYPE_INVALID INSTANCE = new CREATIVE_TEMPLATE_LOAD_TYPE_INVALID();

        private CREATIVE_TEMPLATE_LOAD_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TEMPLATE_LOAD_TYPE_INVALID);
        }

        public final int hashCode() {
            return -506259308;
        }

        public final String toString() {
            return "CREATIVE_TEMPLATE_LOAD_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CreativeTemplateLoadType {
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

        @Override // com.swiggy.gandalf.widgets.v2.CreativeTemplateLoadType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26705a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CreativeTemplateLoadType(int i2) {
        this.f26705a = i2;
    }

    @NotNull
    public static final CreativeTemplateLoadType fromValue(int i2) {
        if (i2 == 0) {
            return CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND.INSTANCE;
        }
        return CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getB() {
        return this.f26705a;
    }

    public /* synthetic */ CreativeTemplateLoadType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
