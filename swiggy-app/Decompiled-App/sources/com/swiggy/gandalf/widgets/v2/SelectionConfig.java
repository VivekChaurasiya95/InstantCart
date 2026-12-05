package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SelectionConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "select_type", "", "minimum_selection", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;ILokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "getSelect_type", "()Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "I", "getMinimum_selection", "()I", "SelectType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SelectionConfig extends Message {

    @NotNull
    public static final ProtoAdapter<SelectionConfig> ADAPTER = new kl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SelectionConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SelectionConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/selection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "minimumSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int minimum_selection;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SelectionConfig$SelectType#ADAPTER", jsonName = "selectType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final SelectType select_type;

    public /* synthetic */ SelectionConfig(SelectType selectType, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? SelectType.SELECT_TYPE_INVALID.INSTANCE : selectType, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static SelectionConfig a(SelectionConfig selectionConfig, ByteString byteString) {
        SelectType selectType = selectionConfig.select_type;
        int i2 = selectionConfig.minimum_selection;
        selectionConfig.getClass();
        return new SelectionConfig(selectType, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectionConfig)) {
            return false;
        }
        SelectionConfig selectionConfig = (SelectionConfig) obj;
        return Intrinsics.e(unknownFields(), selectionConfig.unknownFields()) && Intrinsics.e(this.select_type, selectionConfig.select_type) && this.minimum_selection == selectionConfig.minimum_selection;
    }

    public final int getMinimum_selection() {
        return this.minimum_selection;
    }

    @NotNull
    public final SelectType getSelect_type() {
        return this.select_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.minimum_selection) + ((this.select_type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("select_type=" + this.select_type);
        com.appsflyer.internal.k.q(this.minimum_selection, "minimum_selection=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SelectionConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SELECT_TYPE_INVALID", "SELECT_TYPE_SINGLESELECT", "SELECT_TYPE_MULTISELECT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$SELECT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$SELECT_TYPE_MULTISELECT;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$SELECT_TYPE_SINGLESELECT;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class SelectType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<SelectType> ADAPTER = new ll(kotlin.jvm.internal.q.a(SelectType.class), Syntax.PROTO_3, SELECT_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26795a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$SELECT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_INVALID extends SelectType {

            @NotNull
            public static final SELECT_TYPE_INVALID INSTANCE = new SELECT_TYPE_INVALID();

            private SELECT_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1718719552;
            }

            public final String toString() {
                return "SELECT_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$SELECT_TYPE_MULTISELECT;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_MULTISELECT extends SelectType {

            @NotNull
            public static final SELECT_TYPE_MULTISELECT INSTANCE = new SELECT_TYPE_MULTISELECT();

            private SELECT_TYPE_MULTISELECT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_MULTISELECT);
            }

            public final int hashCode() {
                return 1881202878;
            }

            public final String toString() {
                return "SELECT_TYPE_MULTISELECT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$SELECT_TYPE_SINGLESELECT;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_SINGLESELECT extends SelectType {

            @NotNull
            public static final SELECT_TYPE_SINGLESELECT INSTANCE = new SELECT_TYPE_SINGLESELECT();

            private SELECT_TYPE_SINGLESELECT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_SINGLESELECT);
            }

            public final int hashCode() {
                return -1827232005;
            }

            public final String toString() {
                return "SELECT_TYPE_SINGLESELECT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig$SelectType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends SelectType {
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

            @Override // com.swiggy.gandalf.widgets.v2.SelectionConfig.SelectType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26668a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private SelectType(int i2) {
            this.f26795a = i2;
        }

        @NotNull
        public static final SelectType fromValue(int i2) {
            if (i2 == 0) {
                return SELECT_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : SELECT_TYPE_MULTISELECT.INSTANCE;
            }
            return SELECT_TYPE_SINGLESELECT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26668a() {
            return this.f26795a;
        }

        public /* synthetic */ SelectType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public SelectionConfig() {
        this(null, 0, null, 7, null);
    }

    public SelectionConfig(@NotNull SelectType selectType, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.select_type = selectType;
        this.minimum_selection = i2;
    }
}
