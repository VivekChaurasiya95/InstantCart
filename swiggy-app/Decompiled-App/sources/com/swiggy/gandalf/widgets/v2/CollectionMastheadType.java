package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "COLLECTION_MASTHEAD_TYPE_INVALID", "COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT", "COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE", "COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CollectionMastheadType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CollectionMastheadType> ADAPTER = new t3(kotlin.jvm.internal.q.a(CollectionMastheadType.class), Syntax.PROTO_3, COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26701a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT extends CollectionMastheadType {

        @NotNull
        public static final COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT INSTANCE = new COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT();

        private COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT);
        }

        public final int hashCode() {
            return 845746948;
        }

        public final String toString() {
            return "COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COLLECTION_MASTHEAD_TYPE_INVALID extends CollectionMastheadType {

        @NotNull
        public static final COLLECTION_MASTHEAD_TYPE_INVALID INSTANCE = new COLLECTION_MASTHEAD_TYPE_INVALID();

        private COLLECTION_MASTHEAD_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COLLECTION_MASTHEAD_TYPE_INVALID);
        }

        public final int hashCode() {
            return -584959015;
        }

        public final String toString() {
            return "COLLECTION_MASTHEAD_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE extends CollectionMastheadType {

        @NotNull
        public static final COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE INSTANCE = new COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE();

        private COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE);
        }

        public final int hashCode() {
            return 1405494694;
        }

        public final String toString() {
            return "COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT extends CollectionMastheadType {

        @NotNull
        public static final COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT INSTANCE = new COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT();

        private COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT);
        }

        public final int hashCode() {
            return -1289652804;
        }

        public final String toString() {
            return "COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CollectionMastheadType a(int i2) {
            if (i2 == 0) {
                return COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return COLLECTION_MASTHEAD_TYPE_IMAGE_WITH_TEXT.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : COLLECTION_MASTHEAD_TYPE_WITH_IMAGE_TEXT_COUNT.INSTANCE;
            }
            return COLLECTION_MASTHEAD_TYPE_ONLY_IMAGE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CollectionMastheadType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CollectionMastheadType {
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

        @Override // com.swiggy.gandalf.widgets.v2.CollectionMastheadType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26719a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CollectionMastheadType(int i2) {
        this.f26701a = i2;
    }

    @NotNull
    public static final CollectionMastheadType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26719a() {
        return this.f26701a;
    }

    public /* synthetic */ CollectionMastheadType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
