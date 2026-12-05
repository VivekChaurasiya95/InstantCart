package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.Category;
import com.swiggy.presentation.food.v2.Deal;
import com.swiggy.presentation.food.v2.SkuInfo;
import com.swiggy.presentation.food.v2.VendorInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B9\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/SkuInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "mediaTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DealInformationTransformer;", "dealInformationTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;", "vendorInfoTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/CategoryTransformer;", "categoryTypeTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;", "ratingTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DealInformationTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/CategoryTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/SkuInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DealInformationTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/CategoryTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SkuInfoTransformer implements c {

    @NotNull
    private final CategoryTransformer categoryTypeTransformer;

    @NotNull
    private final DealInformationTransformer dealInformationTransformer;

    @NotNull
    private final MediaTransformer mediaTransformer;

    @NotNull
    private final RatingTransformer ratingTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    @NotNull
    private final VendorInfoTransformer vendorInfoTransformer;

    public SkuInfoTransformer(@NotNull g gVar, @NotNull MediaTransformer mediaTransformer, @NotNull DealInformationTransformer dealInformationTransformer, @NotNull VendorInfoTransformer vendorInfoTransformer, @NotNull CategoryTransformer categoryTransformer, @NotNull RatingTransformer ratingTransformer) {
        gVar.getClass();
        mediaTransformer.getClass();
        dealInformationTransformer.getClass();
        vendorInfoTransformer.getClass();
        categoryTransformer.getClass();
        ratingTransformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.mediaTransformer = mediaTransformer;
        this.dealInformationTransformer = dealInformationTransformer;
        this.vendorInfoTransformer = vendorInfoTransformer;
        this.categoryTypeTransformer = categoryTransformer;
        this.ratingTransformer = ratingTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public SkuInfoData transform(@NotNull SkuInfo t) {
        Style.Background background;
        t.getClass();
        String color = null;
        if (Intrinsics.e(t, new SkuInfo(null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16383, null))) {
            return null;
        }
        Media media = (Media) CollectionsKt.firstOrNull(t.getMedia_files());
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform = media != null ? this.mediaTransformer.transform(media) : null;
        Deal deal = (Deal) CollectionsKt.firstOrNull(t.getDeals());
        DealInformation dealInformationTransform = deal != null ? this.dealInformationTransformer.transform(deal) : null;
        String id = t.getId();
        g gVar = this.textInfoV2Transformer;
        TextInfo name = t.getName();
        if (name == null) {
            name = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(name);
        g gVar2 = this.textInfoV2Transformer;
        TextInfo description = t.getDescription();
        if (description == null) {
            description = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(description);
        VendorInfoTransformer vendorInfoTransformer = this.vendorInfoTransformer;
        VendorInfo vendor_info = t.getVendor_info();
        if (vendor_info == null) {
            vendor_info = new VendorInfo(null, null, null, null, null, null, null, null, null, 511, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorInfo vendorInfoTransform = vendorInfoTransformer.transform(vendor_info);
        CategoryTransformer categoryTransformer = this.categoryTypeTransformer;
        Category category = t.getCategory();
        if (category == null) {
            category = new Category(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category categoryTransform = categoryTransformer.transform(category);
        boolean show_separator = t.getShow_separator();
        RatingTransformer ratingTransformer = this.ratingTransformer;
        Rating rating = t.getRating();
        if (rating == null) {
            rating = new Rating(null, null, 0, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating ratingTransform = ratingTransformer.transform(rating);
        g gVar3 = this.textInfoV2Transformer;
        TextInfo title = t.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform3 = gVar3.transform(title);
        g gVar4 = this.textInfoV2Transformer;
        TextInfo subtitle = t.getSubtitle();
        if (subtitle == null) {
            subtitle = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform4 = gVar4.transform(subtitle);
        String icon = t.getIcon();
        Style style = t.getStyle();
        if (style != null && (background = style.getBackground()) != null) {
            color = background.getColor();
        }
        return new SkuInfoData(id, textInfoV2Transform, textInfoV2Transform2, mediaTransform, dealInformationTransform, vendorInfoTransform, categoryTransform, show_separator, ratingTransform, textInfoV2Transform3, textInfoV2Transform4, icon, color);
    }
}
