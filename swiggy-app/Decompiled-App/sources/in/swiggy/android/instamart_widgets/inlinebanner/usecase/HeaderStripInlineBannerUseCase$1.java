package in.swiggy.android.instamart_widgets.inlinebanner.usecase;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HeaderStripInlineBannerUseCase$1 extends FunctionReferenceImpl implements Function1<IMProductWithAnalytics, in.swiggy.android.instamart_widgets.inlinebanner.b> {
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Variation variation;
        ListingVariantOption listingVariantOption;
        String strI;
        String value;
        String itemId;
        List<DefaultTag> defaultTag;
        DefaultTag defaultTag2;
        List<String> labels;
        List<ListingVariantOption> options;
        Object next;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        iMProductWithAnalytics.getClass();
        ((in.swiggy.android.instamart_widgets.inlinebanner.a) this.receiver).getClass();
        InstamartProduct item = iMProductWithAnalytics.getItem();
        item.getClass();
        boolean z = false;
        if (!item.getVariations().isEmpty()) {
            Iterator<T> it = item.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    variation = item.getVariations().get(0);
                    break;
                }
                variation = (Variation) it.next();
            } while (!variation.isListingVariant());
        } else {
            variation = null;
        }
        Price price = variation != null ? variation.getPrice() : null;
        if (price != null && price.getActual() > price.getDiscounted()) {
            z = true;
        }
        ListingVariantInfo listingVariantInfo = iMProductWithAnalytics.getItem().getListingVariantInfo();
        if (listingVariantInfo == null || (options = listingVariantInfo.getOptions()) == null) {
            listingVariantOption = null;
        } else {
            Iterator<T> it2 = options.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.e(((ListingVariantOption) next).getId(), variation != null ? variation.getSpinId() : null));
            listingVariantOption = (ListingVariantOption) next;
        }
        String str = (variation == null || (defaultTag = variation.getDefaultTag()) == null || (defaultTag2 = (DefaultTag) CollectionsKt.firstOrNull(defaultTag)) == null || (labels = defaultTag2.getLabels()) == null) ? null : (String) CollectionsKt.firstOrNull(labels);
        String str2 = (variation == null || (itemId = variation.getItemId()) == null) ? "" : itemId;
        String strF = in.swiggy.android.instamart.utils.b.f(variation);
        String displayName = iMProductWithAnalytics.getItem().getDisplayName();
        String str3 = (listingVariantOption == null || (value = listingVariantOption.getValue()) == null) ? "" : value;
        String str4 = str == null ? "" : str;
        if (price != null) {
            double discounted = price.getDiscounted();
            Double dValueOf = discounted > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? Double.valueOf(discounted) : null;
            if (dValueOf != null) {
                strI = in.swiggy.android.instamart.utils.b.i(dValueOf.doubleValue());
            } else {
                strI = "";
            }
        } else {
            strI = "";
        }
        return new in.swiggy.android.instamart_widgets.inlinebanner.b(str2, strF, displayName, str3, str4, strI, z ? in.swiggy.android.instamart.utils.b.i(price.getActual()) : "");
    }
}
