package in.swiggy.android.tejas.commons.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.CategoryCollectionCard;
import com.swiggy.im.v1.CategoryCollectionInfo;
import com.swiggy.im.v1.TextStyleInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.TextWithStyling;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/grid/transformer/v2/CategoryCollectionCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/CategoryCollectionCard;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridCategoryCollectionSection;", "Lcom/swiggy/im/v1/TextStyleInfo;", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextWithStyling;", "textStyleTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/CategoryCollectionCard;)Lin/swiggy/android/tejas/commons/listing/grid/model/GridCategoryCollectionSection;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryCollectionCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c textStyleTransformer;

    public CategoryCollectionCardTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.textStyleTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridCategoryCollectionSection transform(@NotNull CategoryCollectionCard t) {
        String name;
        String name2;
        String name3;
        String name4;
        Dimension height;
        Dimension.RelativeDimensionReference reference;
        Dimension height2;
        Dimension height3;
        Dimension.Type type;
        Dimension width;
        Dimension.RelativeDimensionReference reference2;
        Dimension width2;
        Dimension width3;
        Dimension.Type type2;
        t.getClass();
        List<CategoryCollectionInfo> info = t.getInfo();
        ArrayList arrayList = new ArrayList();
        for (CategoryCollectionInfo categoryCollectionInfo : info) {
            String collection_id = categoryCollectionInfo.getCollection_id();
            List<String> images = categoryCollectionInfo.getImages();
            c cVar = this.ctaTransformer;
            Cta action = categoryCollectionInfo.getAction();
            if (action == null) {
                action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta = (CTA) cVar.transform(action);
            c cVar2 = this.textStyleTransformer;
            TextStyleInfo count_text_info = categoryCollectionInfo.getCount_text_info();
            if (count_text_info == null) {
                count_text_info = new TextStyleInfo(null, null, null, null, null, 31, null);
            }
            TextWithStyling textWithStyling = (TextWithStyling) cVar2.transform(count_text_info);
            c cVar3 = this.textStyleTransformer;
            TextStyleInfo title_text_info = categoryCollectionInfo.getTitle_text_info();
            if (title_text_info == null) {
                title_text_info = new TextStyleInfo(null, null, null, null, null, 31, null);
            }
            TextWithStyling textWithStyling2 = (TextWithStyling) cVar3.transform(title_text_info);
            c cVar4 = this.analyticsTransformer;
            Analytics analytics = categoryCollectionInfo.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            arrayList.add(new GridCategoryCollectionItem(collection_id, images, cta, textWithStyling, textWithStyling2, (AnalyticsData) cVar4.transform(analytics)));
        }
        ImageInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        if (item_style == null || (width3 = item_style.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE);
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        ImageInfoLayoutCard.ItemStyle item_style2 = t.getItem_style();
        float value_ = b.DEFAULT_ASPECT_RATIO;
        float value_2 = (item_style2 == null || (width2 = item_style2.getWidth()) == null) ? 0.0f : width2.getValue_();
        ImageInfoLayoutCard.ItemStyle item_style3 = t.getItem_style();
        if (item_style3 == null || (width = item_style3.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        ImageInfoLayoutCard.ItemStyle item_style4 = t.getItem_style();
        if (item_style4 == null || (height3 = item_style4.getHeight()) == null || (type = height3.getType()) == null || (name3 = DimensionTypeKt.getName(type)) == null) {
            name3 = DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE);
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(name3);
        ImageInfoLayoutCard.ItemStyle item_style5 = t.getItem_style();
        if (item_style5 != null && (height2 = item_style5.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        ImageInfoLayoutCard.ItemStyle item_style6 = t.getItem_style();
        if (item_style6 == null || (height = item_style6.getHeight()) == null || (reference = height.getReference()) == null || (name4 = DimensionTypeKt.getName(reference)) == null) {
            name4 = DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
        }
        return new GridCategoryCollectionSection(arrayList, new ItemStyle(dimension, new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(name4)), null, null, null, null, 60, null), t.getView_type());
    }
}
