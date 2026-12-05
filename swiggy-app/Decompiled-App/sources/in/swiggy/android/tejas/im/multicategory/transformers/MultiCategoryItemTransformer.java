package in.swiggy.android.tejas.im.multicategory.transformers;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.im.v1.MultiCategoryCard;
import in.swiggy.android.tejas.commons.gradient.b;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.multicategory.models.AnimationType;
import in.swiggy.android.tejas.im.multicategory.models.ViewType;
import in.swiggy.android.tejas.im.multicategory.models.a;
import in.swiggy.android.tejas.im.multicategory.models.d;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010\u00032\u0006\u0010+\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010-R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/im/multicategory/transformers/MultiCategoryItemTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/MultiCategoryCard$Entity;", "Lin/swiggy/android/tejas/im/analytics/b;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lin/swiggy/android/tejas/commons/gradient/b;", "gradientTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "item", "Lin/swiggy/android/tejas/im/multicategory/models/d;", "transformEntity", "(Lcom/swiggy/im/v1/MultiCategoryCard$Entity;)Lin/swiggy/android/tejas/im/multicategory/models/d;", "", "Lcom/swiggy/im/v1/MultiCategoryCard$CategoryInfo;", "entities", "Lin/swiggy/android/tejas/im/multicategory/models/a;", "transformCategoryInfo", "(Ljava/util/List;)Ljava/util/List;", "Lcom/swiggy/im/v1/MultiCategoryCard$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lin/swiggy/android/tejas/im/multicategory/models/c;", "transformMultiCategoryBackground", "(Lcom/swiggy/im/v1/MultiCategoryCard$Background;)Lin/swiggy/android/tejas/im/multicategory/models/c;", "Lcom/swiggy/im/v1/MultiCategoryCard$Entity$ViewType;", "viewType", "Lin/swiggy/android/tejas/im/multicategory/models/ViewType;", "transFormItemType", "(Lcom/swiggy/im/v1/MultiCategoryCard$Entity$ViewType;)Lin/swiggy/android/tejas/im/multicategory/models/ViewType;", "Lcom/swiggy/im/v1/MultiCategoryCard$Entity$AnimationType;", "animationType", "Lin/swiggy/android/tejas/im/multicategory/models/AnimationType;", "transformAnimationType", "(Lcom/swiggy/im/v1/MultiCategoryCard$Entity$AnimationType;)Lin/swiggy/android/tejas/im/multicategory/models/AnimationType;", "t", "transform", "(Lcom/swiggy/im/v1/MultiCategoryCard$Entity;)Lin/swiggy/android/tejas/im/analytics/b;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryItemTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c gradientTransformer;

    @NotNull
    private final c itemStyleTransformer;

    public MultiCategoryItemTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.analyticsTransformer = cVar;
        this.gradientTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.itemStyleTransformer = cVar4;
    }

    private final ViewType transFormItemType(MultiCategoryCard.Entity.ViewType viewType) {
        if (Intrinsics.e(viewType, MultiCategoryCard.Entity.ViewType.VIEW_TYPE_SHOPPING_LIST.INSTANCE)) {
            return ViewType.VIEW_TYPE_SHOPPING_LIST;
        }
        if (Intrinsics.e(viewType, MultiCategoryCard.Entity.ViewType.VIEW_TYPE_YMAL.INSTANCE)) {
            return ViewType.VIEW_TYPE_YMAL;
        }
        if (Intrinsics.e(viewType, MultiCategoryCard.Entity.ViewType.VIEW_TYPE_RECENTLY_BROWSED.INSTANCE)) {
            return ViewType.VIEW_TYPE_RECENTLY_BROWSED;
        }
        return Intrinsics.e(viewType, MultiCategoryCard.Entity.ViewType.VIEW_TYPE_YGTI.INSTANCE) ? ViewType.VIEW_TYPE_YGTI : ViewType.INVALID;
    }

    private final AnimationType transformAnimationType(MultiCategoryCard.Entity.AnimationType animationType) {
        return Intrinsics.e(animationType, MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_CONTEXTUAL_BASKET.INSTANCE) ? AnimationType.ANIMATION_TYPE_CONTEXTUAL_BASKET : AnimationType.INVALID;
    }

    private final List<a> transformCategoryInfo(List<MultiCategoryCard.CategoryInfo> entities) {
        List<MultiCategoryCard.CategoryInfo> list = entities;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MultiCategoryCard.CategoryInfo categoryInfo : entities) {
            String name = categoryInfo.getName();
            String title = categoryInfo.getTitle();
            String subtitle = categoryInfo.getSubtitle();
            String image_id = categoryInfo.getImage_id();
            String secondary_image_id = categoryInfo.getSecondary_image_id();
            c cVar = this.itemStyleTransformer;
            ImageInfoLayoutCard.ItemStyle image_style = categoryInfo.getImage_style();
            if (image_style == null) {
                image_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
            }
            arrayList.add(new a(name, title, subtitle, image_id, secondary_image_id, (ItemStyle) cVar.transform(image_style), Float.valueOf(categoryInfo.getImage_overlap_percentage())));
        }
        return arrayList;
    }

    private final d transformEntity(MultiCategoryCard.Entity item) {
        String title = item.getTitle();
        String subtitle = item.getSubtitle();
        List<a> listTransformCategoryInfo = transformCategoryInfo(item.getCategories());
        MultiCategoryCard.Background background = item.getBackground();
        if (background == null) {
            background = new MultiCategoryCard.Background(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.im.multicategory.models.c cVarTransformMultiCategoryBackground = transformMultiCategoryBackground(background);
        c cVar = this.gradientTransformer;
        LinearGradient border_style = item.getBorder_style();
        if (border_style == null) {
            border_style = new LinearGradient(null, null, null, null, 15, null);
        }
        b bVar = (b) cVar.transform(border_style);
        String image_id = item.getImage_id();
        ViewType viewTypeTransFormItemType = transFormItemType(item.getView_type());
        c cVar2 = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle style = item.getStyle();
        if (style == null) {
            style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        return new d(title, subtitle, listTransformCategoryInfo, cVarTransformMultiCategoryBackground, bVar, image_id, viewTypeTransFormItemType, (ItemStyle) cVar2.transform(style), transformAnimationType(item.getAnimation_type()), 512);
    }

    private final in.swiggy.android.tejas.im.multicategory.models.c transformMultiCategoryBackground(MultiCategoryCard.Background background) {
        if (background.getImage_id().length() == 0 && Intrinsics.e(background.getGradient(), new LinearGradient(null, null, null, null, 15, null))) {
            return null;
        }
        String image_id = background.getImage_id();
        c cVar = this.gradientTransformer;
        LinearGradient gradient = background.getGradient();
        if (gradient == null) {
            gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.im.multicategory.models.c((b) cVar.transform(gradient), image_id);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.im.analytics.b transform(@NotNull MultiCategoryCard.Entity t) {
        List<MultiCategoryCard.CategoryInfo> categories;
        t.getClass();
        if (t.equals(new MultiCategoryCard.Entity(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null)) || (categories = t.getCategories()) == null || categories.isEmpty()) {
            return null;
        }
        d dVarTransformEntity = transformEntity(t);
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        c cVar2 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.im.analytics.b(dVarTransformEntity, analyticsData, (CTA) cVar2.transform(cta));
    }
}
