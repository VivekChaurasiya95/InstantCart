package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AnimatedCarouselCard;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.food.v2.Bytes;
import com.swiggy.presentation.food.v2.Meal;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CarouselInfoItem;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.meal.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u009f\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0001\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/AnimatedCarouselCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/AnimatedCarouselCard;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardEntity;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "headerTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "layoutTransformer", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "containerAnimationTransformer", "Lcom/swiggy/gandalf/widgets/v2/DynamicCreativeInfoCard;", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "dynamicWidgetTransformer", "Lcom/swiggy/presentation/food/v2/Bytes;", "Lin/swiggy/android/tejas/commons/feature/reels/ReelListingEntity;", "foodReelsTransformer", "Lin/swiggy/android/tejas/feature/meal/b;", "mealTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/feature/meal/b;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/AnimatedCarouselCard;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/feature/meal/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnimatedCarouselCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c containerAnimationTransformer;

    @NotNull
    private final c containerStyleV2Transformer;

    @NotNull
    private final c dynamicWidgetTransformer;

    @NotNull
    private final c foodReelsTransformer;

    @NotNull
    private final c headerTransformer;

    @NotNull
    private final c layoutTransformer;

    @NotNull
    private final b mealTransformer;

    public AnimatedCarouselCardTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull c cVar6, @NotNull b bVar, @NotNull c cVar7) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        cVar6.getClass();
        bVar.getClass();
        cVar7.getClass();
        this.headerTransformer = cVar;
        this.layoutTransformer = cVar2;
        this.containerStyleV2Transformer = cVar3;
        this.containerAnimationTransformer = cVar4;
        this.dynamicWidgetTransformer = cVar5;
        this.foodReelsTransformer = cVar6;
        this.mealTransformer = bVar;
        this.analyticsTransformer = cVar7;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0122  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AnimatedCarouselCardEntity transform(@NotNull AnimatedCarouselCard t) {
        CarouselInfoItem meal;
        t.getClass();
        if (t.equals(new AnimatedCarouselCard(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        c cVar = this.headerTransformer;
        Header header_ = t.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        GridHeaderData gridHeaderData = (GridHeaderData) cVar.transform(header_);
        c cVar2 = this.layoutTransformer;
        Layout layout = t.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayout = (GridLayout) cVar2.transform(layout);
        List<AnyMessage> info = t.getInfo();
        ArrayList arrayList = new ArrayList(b0.q(info, 10));
        for (AnyMessage anyMessage : info) {
            ProtoAdapter<DynamicCreativeInfoCard> protoAdapter = DynamicCreativeInfoCard.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter) != null) {
                DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) this.dynamicWidgetTransformer.transform(anyMessage.unpack(protoAdapter));
                if (dynamicCreativeConfig != null) {
                    meal = new CarouselInfoItem.DynamicWidget(dynamicCreativeConfig);
                } else {
                    meal = null;
                }
            } else {
                ProtoAdapter<Bytes> protoAdapter2 = Bytes.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                    ReelListingEntity reelListingEntity = (ReelListingEntity) this.foodReelsTransformer.transform(anyMessage.unpack(protoAdapter2));
                    if (reelListingEntity != null) {
                        meal = new CarouselInfoItem.FoodBytes(reelListingEntity);
                    } else {
                        meal = null;
                    }
                } else {
                    ProtoAdapter<Meal> protoAdapter3 = Meal.ADAPTER;
                    if (anyMessage.unpackOrNull(protoAdapter3) != null) {
                        b bVar = this.mealTransformer;
                        Meal meal2 = (Meal) anyMessage.unpack(protoAdapter3);
                        bVar.getClass();
                        meal2.getClass();
                        MealEntity mealEntityB = bVar.b(meal2, null);
                        if (mealEntityB != null) {
                            meal = new CarouselInfoItem.Meal(mealEntityB);
                        } else {
                            meal = null;
                        }
                    } else {
                        meal = null;
                    }
                }
            }
            arrayList.add(meal);
        }
        c cVar3 = this.containerStyleV2Transformer;
        ContainerStyle style = t.getStyle();
        if (style == null) {
            style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        AnimatedCarouselCardEntity animatedCarouselCardEntity = new AnimatedCarouselCardEntity(new AnimatedCarouselCardData(gridHeaderData, gridLayout, (ContainerStyleV2) cVar3.transform(style), arrayList, (ContainerAnimation) this.containerAnimationTransformer.transform(t.getAnimation()), gridLayout != null ? gridLayout.getWidgetTheme() : null), t.getId());
        Analytics analytics = t.getAnalytics();
        animatedCarouselCardEntity.setAnalyticsData(analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null);
        return animatedCarouselCardEntity;
    }
}
