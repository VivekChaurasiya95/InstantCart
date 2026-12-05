package in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.transformer;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.ParentCategoryWithTransition;
import com.swiggy.gandalf.widgets.v2.Style;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.CategoryInfo;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionData;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bo\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00032\u0006\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010)\u001a\u0004\u0018\u00010,2\u0006\u0010(\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b)\u0010-R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/transformer/ParentCategoryWithTransitionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/ParentCategoryWithTransition;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryWithTransitionEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleTransformer", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "containerAnimationTransformer", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "footerTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;", "textStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "transformBorderStyle", "(Lcom/swiggy/gandalf/widgets/v2/BorderStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "info", "Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/CategoryInfo;", "transformCategoryInfo", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;)Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/CategoryInfo;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "transformItemStyle", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "dimension", "transformDimension", "(Lcom/swiggy/gandalf/widgets/v2/Style;)Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/ParentCategoryWithTransition;)Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryWithTransitionEntity;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryItem;", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;)Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryItem;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ParentCategoryWithTransitionTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c containerAnimationTransformer;

    @NotNull
    private final c containerStyleTransformer;

    @NotNull
    private final c footerTransformer;

    @NotNull
    private final c textStyleTransformer;

    public ParentCategoryWithTransitionTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        this.analyticsTransformer = cVar;
        this.containerStyleTransformer = cVar2;
        this.containerAnimationTransformer = cVar3;
        this.footerTransformer = cVar4;
        this.textStyleTransformer = cVar5;
    }

    private final CategoryItemBorderStyle transformBorderStyle(BorderStyle borderStyle) {
        try {
            if (Intrinsics.e(borderStyle, new BorderStyle(null, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, null, 255, null))) {
                return null;
            }
            return new CategoryItemBorderStyle(borderStyle.getColor(), borderStyle.getHeight(), borderStyle.getOpacity(), borderStyle.getBlur_value(), borderStyle.getRadius(), borderStyle.getGap());
        } catch (Exception unused) {
            return null;
        }
    }

    private final CategoryInfo transformCategoryInfo(ImageInfoLayoutCard info) {
        List<ImageInfoLayoutCard.ImageCardInfo> info2 = info.getInfo();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = info2.iterator();
        while (it.hasNext()) {
            ParentCategoryItem parentCategoryItemTransform = transform((ImageInfoLayoutCard.ImageCardInfo) it.next(), info);
            if (parentCategoryItemTransform != null) {
                arrayList.add(parentCategoryItemTransform);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new CategoryInfo(arrayList);
    }

    private final ItemStyle transformDimension(Style dimension) {
        String name;
        String name2;
        String name3;
        String name4;
        Dimension.RelativeDimensionReference reference;
        Dimension.Type type;
        Dimension.RelativeDimensionReference reference2;
        Dimension.Type type2;
        if (Intrinsics.e(dimension, new Style(null, null, null, null, null, 31, null))) {
            return null;
        }
        Dimension width = dimension.getWidth();
        if (width == null || (type2 = width.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE);
        }
        Dimension width2 = dimension.getWidth();
        if (width2 == null || (reference2 = width2.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
        }
        Dimension height = dimension.getHeight();
        if (height == null || (type = height.getType()) == null || (name3 = DimensionTypeKt.getName(type)) == null) {
            name3 = DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE);
        }
        Dimension height2 = dimension.getHeight();
        if (height2 == null || (reference = height2.getReference()) == null || (name4 = DimensionTypeKt.getName(reference)) == null) {
            name4 = DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        DimensionReference dimensionReferenceValueOf = DimensionReference.valueOf(name2);
        Dimension width3 = dimension.getWidth();
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, width3 != null ? width3.getValue_() : 0.0f, dimensionReferenceValueOf);
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(name3);
        DimensionReference dimensionReferenceValueOf2 = DimensionReference.valueOf(name4);
        Dimension height3 = dimension.getHeight();
        return new ItemStyle(dimension2, new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, height3 != null ? height3.getValue_() : 0.0f, dimensionReferenceValueOf2), null, null, null, null, 60, null);
    }

    private final ItemStyle transformItemStyle(ImageInfoLayoutCard.ItemStyle style) {
        String name;
        String name2;
        Dimension.RelativeDimensionReference reference;
        String name3;
        Dimension.Type type;
        String name4;
        Dimension.RelativeDimensionReference reference2;
        Dimension.Type type2;
        Dimension width = style.getWidth();
        String str = "TYPE_INVALID";
        if (width == null || (type2 = width.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        Dimension width2 = style.getWidth();
        float value_ = b.DEFAULT_ASPECT_RATIO;
        float value_2 = width2 != null ? width2.getValue_() : 0.0f;
        Dimension width3 = style.getWidth();
        String str2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        if (width3 == null || (reference2 = width3.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        Dimension height = style.getHeight();
        if (height != null && (type = height.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str);
        Dimension height2 = style.getHeight();
        if (height2 != null) {
            value_ = height2.getValue_();
        }
        Dimension height3 = style.getHeight();
        if (height3 != null && (reference = height3.getReference()) != null && (name3 = DimensionTypeKt.getName(reference)) != null) {
            str2 = name3;
        }
        return new ItemStyle(dimension, new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(str2)), null, null, null, null, 60, null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ParentCategoryWithTransitionEntity transform(@NotNull ParentCategoryWithTransition t) {
        Style style;
        t.getClass();
        if (Intrinsics.e(t, new ParentCategoryWithTransition(null, null, null, null, null, null, null, b.DEFAULT_ASPECT_RATIO, null, 511, null))) {
            return null;
        }
        try {
            ImageInfoLayoutCard info = t.getInfo();
            CategoryInfo categoryInfoTransformCategoryInfo = info != null ? transformCategoryInfo(info) : null;
            ContainerAnimation containerAnimation = (ContainerAnimation) this.containerAnimationTransformer.transform(t.getAnimation_config());
            c cVar = this.footerTransformer;
            Footer footer = t.getFooter();
            if (footer == null) {
                footer = new Footer(null, null, null, null, null, null, 63, null);
            }
            FooterEntity footerEntity = (FooterEntity) cVar.transform(footer);
            c cVar2 = this.containerStyleTransformer;
            ContainerStyle container_style = t.getContainer_style();
            if (container_style == null) {
                container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
            }
            ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) cVar2.transform(container_style);
            c cVar3 = this.analyticsTransformer;
            Analytics analytics = t.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar3.transform(analytics);
            float item_spacing = t.getItem_spacing();
            ContainerStyle container_style2 = t.getContainer_style();
            if (container_style2 == null || (style = container_style2.getDimension()) == null) {
                style = new Style(null, null, null, null, null, 31, null);
            }
            return new ParentCategoryWithTransitionEntity(new ParentCategoryWithTransitionData(categoryInfoTransformCategoryInfo, containerAnimation, footerEntity, containerStyleV2, analyticsData, item_spacing, transformDimension(style)), "");
        } catch (Exception unused) {
            return null;
        }
    }

    public final ParentCategoryItem transform(@NotNull ImageInfoLayoutCard.ImageCardInfo t, @NotNull ImageInfoLayoutCard info) {
        t.getClass();
        info.getClass();
        try {
            Cta action = t.getAction();
            String link = action != null ? action.getLink() : null;
            if (link == null) {
                link = "";
            }
            Cta action2 = t.getAction();
            String text = action2 != null ? action2.getText() : null;
            if (text == null) {
                text = "";
            }
            Cta action3 = t.getAction();
            String type = action3 != null ? action3.getType() : null;
            if (type == null) {
                type = "";
            }
            CTA cta = new CTA(link, text, type, null, null, null, null, null, null, null, null, null, 4088, null);
            BorderStyle border_style = t.getBorder_style();
            CategoryItemBorderStyle categoryItemBorderStyleTransformBorderStyle = border_style != null ? transformBorderStyle(border_style) : null;
            ImageInfoLayoutCard.ItemStyle style = info.getStyle();
            ItemStyle itemStyleTransformItemStyle = style != null ? transformItemStyle(style) : null;
            String title = t.getTitle();
            String id = t.getId();
            String image_id = t.getImage_id();
            ImageInfoLayoutCard.Accessibility accessibility = t.getAccessibility();
            String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
            if (alt_text == null) {
                alt_text = "";
            }
            c cVar = this.analyticsTransformer;
            Analytics analytics = t.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
            c cVar2 = this.textStyleTransformer;
            ImageInfoLayoutCard.TextStyle description_style = t.getDescription_style();
            if (description_style == null) {
                description_style = new ImageInfoLayoutCard.TextStyle(null, null, null, null, null, 31, null);
            }
            return new ParentCategoryItem(title, id, image_id, cta, alt_text, analyticsData, categoryItemBorderStyleTransformBorderStyle, (TextStyle) cVar2.transform(description_style), itemStyleTransformItemStyle);
        } catch (Exception unused) {
            return null;
        }
    }
}
