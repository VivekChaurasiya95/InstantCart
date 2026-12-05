package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategoryCreative;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "creative_type", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Style;Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "getCreative_type", "()Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "Ljava/util/List;", "getDynamic_info_v2", "()Ljava/util/List;", "CreativeType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCategoryCreative extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCategoryCreative> ADAPTER = new w5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCategoryCreative.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemCategoryCreative", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategoryCreative$CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info_v2;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final com.swiggy.gandalf.widgets.v2.Style style;

    public ItemCategoryCreative(String str, com.swiggy.gandalf.widgets.v2.Style style, CreativeType creativeType, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemCategoryCreative a(ItemCategoryCreative itemCategoryCreative, com.swiggy.gandalf.widgets.v2.Style style, List list, ByteString byteString) {
        String str = itemCategoryCreative.creative_id;
        CreativeType creativeType = itemCategoryCreative.creative_type;
        itemCategoryCreative.getClass();
        return new ItemCategoryCreative(str, style, creativeType, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCategoryCreative)) {
            return false;
        }
        ItemCategoryCreative itemCategoryCreative = (ItemCategoryCreative) obj;
        return Intrinsics.e(unknownFields(), itemCategoryCreative.unknownFields()) && Intrinsics.e(this.creative_id, itemCategoryCreative.creative_id) && Intrinsics.e(this.style, itemCategoryCreative.style) && Intrinsics.e(this.creative_type, itemCategoryCreative.creative_type) && Intrinsics.e(this.dynamic_info_v2, itemCategoryCreative.dynamic_info_v2);
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info_v2() {
        return this.dynamic_info_v2;
    }

    public final com.swiggy.gandalf.widgets.v2.Style getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id);
        com.swiggy.gandalf.widgets.v2.Style style = this.style;
        int iHashCode = this.dynamic_info_v2.hashCode() + ((this.creative_type.hashCode() + ((iB + (style != null ? style.hashCode() : 0)) * 37)) * 37);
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
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        com.swiggy.gandalf.widgets.v2.Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        arrayList.add("creative_type=" + this.creative_type);
        if (!this.dynamic_info_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemCategoryCreative{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CREATIVE_TYPE_INVALID", "CREATIVE_TYPE_IMAGE", "CREATIVE_TYPE_LOTTIE", "Unrecognized", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$CREATIVE_TYPE_IMAGE;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$CREATIVE_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$CREATIVE_TYPE_LOTTIE;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CreativeType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CreativeType> ADAPTER = new x5(kotlin.jvm.internal.q.a(CreativeType.class), Syntax.PROTO_3, CREATIVE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27103a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$CREATIVE_TYPE_IMAGE;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CREATIVE_TYPE_IMAGE extends CreativeType {

            @NotNull
            public static final CREATIVE_TYPE_IMAGE INSTANCE = new CREATIVE_TYPE_IMAGE();

            private CREATIVE_TYPE_IMAGE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CREATIVE_TYPE_IMAGE);
            }

            public final int hashCode() {
                return -1196024154;
            }

            public final String toString() {
                return "CREATIVE_TYPE_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$CREATIVE_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CREATIVE_TYPE_INVALID extends CreativeType {

            @NotNull
            public static final CREATIVE_TYPE_INVALID INSTANCE = new CREATIVE_TYPE_INVALID();

            private CREATIVE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CREATIVE_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1719876738;
            }

            public final String toString() {
                return "CREATIVE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$CREATIVE_TYPE_LOTTIE;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CREATIVE_TYPE_LOTTIE extends CreativeType {

            @NotNull
            public static final CREATIVE_TYPE_LOTTIE INSTANCE = new CREATIVE_TYPE_LOTTIE();

            private CREATIVE_TYPE_LOTTIE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CREATIVE_TYPE_LOTTIE);
            }

            public final int hashCode() {
                return 1666270100;
            }

            public final String toString() {
                return "CREATIVE_TYPE_LOTTIE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative$CreativeType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CreativeType {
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

            @Override // com.swiggy.presentation.food.v2.ItemCategoryCreative.CreativeType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27103a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CreativeType(int i2) {
            this.f27103a = i2;
        }

        @NotNull
        public static final CreativeType fromValue(int i2) {
            if (i2 == 0) {
                return CREATIVE_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : CREATIVE_TYPE_LOTTIE.INSTANCE;
            }
            return CREATIVE_TYPE_IMAGE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27103a() {
            return this.f27103a;
        }

        public /* synthetic */ CreativeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public ItemCategoryCreative() {
        this(null, null, null, null, null, 31, null);
    }

    public ItemCategoryCreative(@NotNull String str, com.swiggy.gandalf.widgets.v2.Style style, @NotNull CreativeType creativeType, @NotNull List<DynamicInfoV2> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.creative_id = str;
        this.style = style;
        this.creative_type = creativeType;
        this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list);
    }
}
