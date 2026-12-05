package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/swiggy/presentation/food/v2/MealsCollection;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Meal;", "meals", "", CollectionLinkProcessor.THEME, "collection_id", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "type", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Style;Lcom/swiggy/presentation/food/v2/MealCollectionType;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "getCollection_id", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "Lcom/swiggy/presentation/food/v2/MealCollectionType;", "getType", "()Lcom/swiggy/presentation/food/v2/MealCollectionType;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getMeals", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MealsCollection extends Message {

    @NotNull
    public static final ProtoAdapter<MealsCollection> ADAPTER = new v6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MealsCollection.class), "type.googleapis.com/swiggy.presentation.food.v2.MealsCollection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/meals_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Meal#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Meal> meals;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 5)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MealCollectionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 6)
    @NotNull
    private final MealCollectionType type;

    public MealsCollection(List list, String str, String str2, Style style, MealCollectionType mealCollectionType, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? MealCollectionType.MEAL_COLLECTION_TYPE_INVALID.INSTANCE : mealCollectionType, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static MealsCollection a(MealsCollection mealsCollection, List list, Style style, Cta cta, ByteString byteString) {
        String str = mealsCollection.theme;
        String str2 = mealsCollection.collection_id;
        MealCollectionType mealCollectionType = mealsCollection.type;
        mealsCollection.getClass();
        return new MealsCollection(list, str, str2, style, mealCollectionType, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MealsCollection)) {
            return false;
        }
        MealsCollection mealsCollection = (MealsCollection) obj;
        return Intrinsics.e(unknownFields(), mealsCollection.unknownFields()) && Intrinsics.e(this.meals, mealsCollection.meals) && Intrinsics.e(this.theme, mealsCollection.theme) && Intrinsics.e(this.collection_id, mealsCollection.collection_id) && Intrinsics.e(this.style, mealsCollection.style) && Intrinsics.e(this.type, mealsCollection.type) && Intrinsics.e(this.cta, mealsCollection.cta);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<Meal> getMeals() {
        return this.meals;
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final MealCollectionType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.meals), 37, this.theme), 37, this.collection_id);
        Style style = this.style;
        int iHashCode = (this.type.hashCode() + ((iB + (style != null ? style.hashCode() : 0)) * 37)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = iHashCode + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.meals.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("meals=", arrayList, this.meals);
        }
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        arrayList.add("type=" + this.type);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "MealsCollection{", "}", null, 56);
    }

    public MealsCollection() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MealsCollection(@NotNull List<Meal> list, @NotNull String str, @NotNull String str2, Style style, @NotNull MealCollectionType mealCollectionType, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme = str;
        this.collection_id = str2;
        this.style = style;
        this.type = mealCollectionType;
        this.cta = cta;
        this.meals = Internal.immutableCopyOf("meals", list);
    }
}
