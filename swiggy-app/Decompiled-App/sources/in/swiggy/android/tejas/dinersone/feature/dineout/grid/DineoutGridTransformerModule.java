package in.swiggy.android.tejas.dinersone.feature.dineout.grid;

import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.ReminderNudgeWidgetListWithStyleEntityTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.DinersoneRestaurantsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.FeaturedDinersoneRestaurantsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.NearByDinersoneRestaurantsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.SimilarDinersoneRestaurantsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.StackedWidgetDinersoneRestaurantsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.GridSkuCollectionsSectionTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0014\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u00042\u0006\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u00042\u0006\u0010#\u001a\u00020\"H'¢\u0006\u0004\b&\u0010'¨\u0006(À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/DineoutGridTransformerModule;", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/FeaturedDinersoneRestaurantsEntityTransformer;", "featuredDinersoneRestaurantsEntityTransformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/FeaturedDineoutRestaurants;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "providesFeaturedDinersoneRestaurantsEntityTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/FeaturedDinersoneRestaurantsEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/NearByDinersoneRestaurantsEntityTransformer;", "nearByDinersoneRestaurantsEntityTransformer", "Lcom/swiggy/presentation/dinersone/v1/NearByDinersoneRestaurants;", "providesNearByDinersoneRestaurantsEntityTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/NearByDinersoneRestaurantsEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/SimilarDinersoneRestaurantsEntityTransformer;", "similarDinersoneRestaurantsEntityTransformer", "Lcom/swiggy/presentation/dinersone/v1/SimilarDinersoneRestaurants;", "providesSimilarDinersoneRestaurantsEntityTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/SimilarDinersoneRestaurantsEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/StackedWidgetDinersoneRestaurantsTransformer;", "transformer", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurants;", "providesStackedWidgetDinersoneRestaurantsTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/StackedWidgetDinersoneRestaurantsTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/DinersoneRestaurantsTransformer;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurants;", "providesDinersoneRestaurantsTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/DinersoneRestaurantsTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/GridSkuCollectionsSectionTransformer;", "voucherCardsDataTransformer", "Lcom/swiggy/presentation/food/v2/SkuCollections;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GridSkuCollectionsSection;", "providesSkuCollectionsTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/GridSkuCollectionsSectionTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/ReminderNudgeWidgetListWithStyleEntityTransformer;", "reminderNudgeWidgetListWithStyleEntityTransformer", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidgetListWithStyle;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/e;", "provideReminderNudgeWidgetListWithStyleEntityTransformer", "(Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/ReminderNudgeWidgetListWithStyleEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DineoutGridTransformerModule {
    @NotNull
    c provideReminderNudgeWidgetListWithStyleEntityTransformer(@NotNull ReminderNudgeWidgetListWithStyleEntityTransformer reminderNudgeWidgetListWithStyleEntityTransformer);

    @NotNull
    c providesDinersoneRestaurantsTransformer(@NotNull DinersoneRestaurantsTransformer transformer);

    @NotNull
    c providesFeaturedDinersoneRestaurantsEntityTransformer(@NotNull FeaturedDinersoneRestaurantsEntityTransformer featuredDinersoneRestaurantsEntityTransformer);

    @NotNull
    c providesNearByDinersoneRestaurantsEntityTransformer(@NotNull NearByDinersoneRestaurantsEntityTransformer nearByDinersoneRestaurantsEntityTransformer);

    @NotNull
    c providesSimilarDinersoneRestaurantsEntityTransformer(@NotNull SimilarDinersoneRestaurantsEntityTransformer similarDinersoneRestaurantsEntityTransformer);

    @NotNull
    c providesSkuCollectionsTransformer(@NotNull GridSkuCollectionsSectionTransformer voucherCardsDataTransformer);

    @NotNull
    c providesStackedWidgetDinersoneRestaurantsTransformer(@NotNull StackedWidgetDinersoneRestaurantsTransformer transformer);
}
