package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CategoryParentTypeMapper;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperData;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.NameInfo;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.ParentType;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.StrokeConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B9\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/transformer/CategoryParentTypeMapperDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperEntity;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper;)Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryParentTypeMapperDataTransformer implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c containerStyleV2Transformer;

    @NotNull
    private final c ctaTransformer;

    public CategoryParentTypeMapperDataTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull AnalyticsTransformer analyticsTransformer) {
        cVar.getClass();
        cVar2.getClass();
        analyticsTransformer.getClass();
        this.containerStyleV2Transformer = cVar;
        this.ctaTransformer = cVar2;
        this.analyticsTransformer = analyticsTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public CategoryParentTypeMapperEntity transform(@NotNull CategoryParentTypeMapper t) {
        String str;
        t.getClass();
        if (Intrinsics.e(t, new CategoryParentTypeMapper(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        List<CategoryParentTypeMapper.ParentType> parent_types = t.getParent_types();
        ArrayList arrayList = new ArrayList(b0.q(parent_types, 10));
        for (CategoryParentTypeMapper.ParentType parentType : parent_types) {
            List<CategoryParentTypeMapper.CategoryInfo> categories = parentType.getCategories();
            ArrayList arrayList2 = new ArrayList(b0.q(categories, 10));
            Iterator<T> it = categories.iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                CategoryParentTypeMapper.CategoryInfo categoryInfo = (CategoryParentTypeMapper.CategoryInfo) it.next();
                String id = categoryInfo.getId();
                String parent_id = categoryInfo.getParent_id();
                String str2 = !StringsKt.T(parent_id) ? parent_id : null;
                TextInfo name = categoryInfo.getName();
                String info = name != null ? name.getInfo() : null;
                NameInfo nameInfo = new NameInfo(info != null ? info : "");
                String image_url = categoryInfo.getImage_url();
                c cVar = this.ctaTransformer;
                Cta cta = categoryInfo.getCta();
                if (cta == null) {
                    cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                }
                CTA cta2 = (CTA) cVar.transform(cta);
                AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
                Analytics analytics = categoryInfo.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                arrayList2.add(new CategoryItem(id, str2, null, nameInfo, image_url, cta2, analyticsTransformer.transform(analytics), null, 132, null));
            }
            String id2 = parentType.getId();
            TextInfo name2 = parentType.getName();
            String info2 = name2 != null ? name2.getInfo() : null;
            if (info2 != null) {
                str = info2;
            }
            arrayList.add(new ParentType(id2, new NameInfo(str), CategoryParentTypeMapperTreeBuilder.INSTANCE.buildCategoryTree(arrayList2)));
        }
        FloatingProgressButton.StrokeConfig selected_stroke_config = t.getSelected_stroke_config();
        StrokeConfig strokeConfig = selected_stroke_config != null ? new StrokeConfig(selected_stroke_config.getStroke_default_color(), selected_stroke_config.getStroke_progress_color(), selected_stroke_config.getStroke_width()) : null;
        FloatingProgressButton.StrokeConfig unselected_stroke_config = t.getUnselected_stroke_config();
        StrokeConfig strokeConfig2 = unselected_stroke_config != null ? new StrokeConfig(unselected_stroke_config.getStroke_default_color(), unselected_stroke_config.getStroke_progress_color(), unselected_stroke_config.getStroke_width()) : null;
        c cVar2 = this.containerStyleV2Transformer;
        ContainerStyle container_style = t.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new CategoryParentTypeMapperEntity(new CategoryParentTypeMapperData(arrayList, strokeConfig, strokeConfig2, (ContainerStyleV2) cVar2.transform(container_style)));
    }
}
