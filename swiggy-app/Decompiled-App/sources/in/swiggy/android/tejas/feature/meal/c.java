package in.swiggy.android.tejas.feature.meal;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Meal;
import com.swiggy.presentation.food.v2.MealsCollection;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.MealCollectionType;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final b mealTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c styleTransformer;

    public c(b bVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.mealTransformer = bVar;
        this.styleTransformer = aVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final GridMealsSection transform(MealsCollection mealsCollection) {
        MealCollectionType mealCollectionType;
        mealsCollection.getClass();
        if (Intrinsics.e(mealsCollection, new MealsCollection(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = mealsCollection.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        List<Meal> meals = mealsCollection.getMeals();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = meals.iterator();
        while (it.hasNext()) {
            MealEntity mealEntityB = this.mealTransformer.b((Meal) it.next(), cta2);
            if (mealEntityB != null) {
                arrayList.add(mealEntityB);
            }
        }
        ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
        if (arrayList2 == null) {
            return null;
        }
        String theme = mealsCollection.getTheme();
        String collection_id = mealsCollection.getCollection_id();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.styleTransformer;
        Style style = mealsCollection.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar2.transform(style);
        com.swiggy.presentation.food.v2.MealCollectionType type = mealsCollection.getType();
        if (Intrinsics.e(type, com.swiggy.presentation.food.v2.MealCollectionType.MEAL_COLLECTION_TYPE_MASTHEAD.INSTANCE)) {
            mealCollectionType = MealCollectionType.MASTHEAD;
        } else if (Intrinsics.e(type, com.swiggy.presentation.food.v2.MealCollectionType.MEAL_COLLECTION_TYPE_INLINE.INSTANCE)) {
            mealCollectionType = MealCollectionType.INLINE;
        } else if (Intrinsics.e(type, com.swiggy.presentation.food.v2.MealCollectionType.MEAL_COLLECTION_TYPE_IMMERSIVE_INLINE.INSTANCE)) {
            mealCollectionType = MealCollectionType.IMMERSIVE_INLINE;
        } else if (Intrinsics.e(type, com.swiggy.presentation.food.v2.MealCollectionType.MEAL_COLLECTION_TYPE_VERTICAL_LISTING.INSTANCE)) {
            mealCollectionType = MealCollectionType.VERTICAL_LISTING;
        } else {
            mealCollectionType = Intrinsics.e(type, com.swiggy.presentation.food.v2.MealCollectionType.MEAL_COLLECTION_TYPE_SORTD_INLINE.INSTANCE) ? MealCollectionType.SORTD_INLINE : MealCollectionType.INVALID;
        }
        return new GridMealsSection(arrayList2, theme, collection_id, favouriteItemStyle, mealCollectionType, cta2);
    }
}
