package in.swiggy.android.instamart_base.product.transformers;

import android.graphics.drawable.GradientDrawable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.type.Money;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.gandalf.widgets.v2.MediaType;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.im.v1.AnchorTag;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ListingVariantOption;
import com.swiggy.im.v1.ProductType;
import com.swiggy.im.v1.ProgressBarStyle;
import com.swiggy.im.v1.Sla;
import com.swiggy.im.v1.StealDealComm;
import com.swiggy.im.v1.Variation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.BaseVariationTag;
import in.swiggy.android.instamart_base.product.CalloutInfo;
import in.swiggy.android.instamart_base.product.CalloutMedia;
import in.swiggy.android.instamart_base.product.CalloutMediaType;
import in.swiggy.android.instamart_base.product.CalloutType;
import in.swiggy.android.instamart_base.product.CartConstraintsInfo;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.CtaCornerRadius;
import in.swiggy.android.instamart_base.product.CtaMetaInfo;
import in.swiggy.android.instamart_base.product.CustomizationItemType;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.EmiInfo;
import in.swiggy.android.instamart_base.product.EmiTag;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.HealthTag;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.instamart_base.product.InstaUpAnchorTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.ItemCustomization;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.LpgCallout;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.OBDCalloutInfo;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCalloutType;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.PrebookPriceDetails;
import in.swiggy.android.instamart_base.product.PreselectStatus;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.PrintAttributes;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SalePriceType;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.StealDealStatus;
import in.swiggy.android.instamart_base.product.SwitchCallout;
import in.swiggy.android.instamart_base.product.SwitchStyleAttributes;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.VariationStyleAttributes;
import in.swiggy.android.instamart_base.product.ViewStyling;
import in.swiggy.android.instamart_base.product.Weight;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000â\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bJ\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0014\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u0014\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0014\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000106H\u0002J\u0014\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002J\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020D0CH\u0002J\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HJ\u000e\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LJ\u0012\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010K\u001a\u00020LH\u0002J\u000e\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RJ\u0012\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010K\u001a\u00020UH\u0002J\u0012\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010K\u001a\u00020LH\u0002J\u000e\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[J\u0010\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010_J\u000e\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020cJ\u0010\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0002J\u0010\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020kH\u0002J\u0010\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020oH\u0002J\u0014\u0010p\u001a\u0004\u0018\u0001042\b\u0010q\u001a\u0004\u0018\u00010rH\u0002J\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020t0@2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020v0@H\u0002J\u0010\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020zH\u0002J&\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bH\u0002J\u001d\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010@2\u000e\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010@J\u0015\u0010\u0083\u0001\u001a\u00030\u0084\u00012\t\u0010j\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J \u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010@2\u000e\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010@H\u0002J\u0018\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0002J.\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050@2\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050@2\u000e\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010@H\u0002J\u0016\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001J\u0018\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0002J\u0018\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009d\u0001H\u0002J\u0012\u0010\u009e\u0001\u001a\u00030\u009f\u00012\b\u0010 \u0001\u001a\u00030¡\u0001J\u0012\u0010\u009e\u0001\u001a\u00030\u009f\u00012\b\u0010 \u0001\u001a\u00030¢\u0001J\u0017\u0010£\u0001\u001a\u0004\u0018\u00010\u00052\n\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0002J\u0017\u0010£\u0001\u001a\u0004\u0018\u00010\u00052\n\u0010¤\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0002J\u0018\u0010§\u0001\u001a\u0005\u0018\u00010¨\u00012\n\u0010©\u0001\u001a\u0005\u0018\u00010ª\u0001H\u0002J\u0016\u0010«\u0001\u001a\u0005\u0018\u00010¬\u00012\b\u0010\u00ad\u0001\u001a\u00030®\u0001H\u0002J\u0014\u0010¯\u0001\u001a\u00030°\u00012\b\u0010±\u0001\u001a\u00030²\u0001H\u0002J\u0014\u0010³\u0001\u001a\u0005\u0018\u00010´\u00012\b\u0010µ\u0001\u001a\u00030¶\u0001J\u0014\u0010·\u0001\u001a\u0005\u0018\u00010¸\u00012\b\u0010¹\u0001\u001a\u00030º\u0001J\u0014\u0010»\u0001\u001a\u0005\u0018\u00010¼\u00012\b\u0010½\u0001\u001a\u00030¾\u0001J\u0018\u0010¿\u0001\u001a\u0005\u0018\u00010À\u00012\n\u0010Á\u0001\u001a\u0005\u0018\u00010Â\u0001H\u0002J\u0014\u0010Ã\u0001\u001a\u00030Ä\u00012\b\u0010Å\u0001\u001a\u00030Æ\u0001H\u0002J\u0016\u0010Ç\u0001\u001a\u0005\u0018\u00010È\u00012\n\u0010É\u0001\u001a\u0005\u0018\u00010Ê\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006Ë\u0001"}, d2 = {"Lin/swiggy/android/instamart_base/product/transformers/ImItemTransformer;", "", "<init>", "()V", "CBCC_CASHBACK", "", "transform", "Lin/swiggy/android/instamart_base/product/InstamartProduct;", "item", "Lcom/swiggy/im/v1/Item;", "fontNameToString", "Lkotlin/Function1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "transformItemCustomization", "Lin/swiggy/android/instamart_base/product/ItemCustomization;", "transformListingVariantInfo", "Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "listingVariantInfo", "Lcom/swiggy/im/v1/ListingVariantInfo;", "transformListingVariantDisplayStyle", "Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;", "displayStyle", "Lcom/swiggy/im/v1/ListingVariantDisplayStyle;", "transformListingVariantOption", "Lin/swiggy/android/instamart_base/product/ListingVariantOption;", "option", "Lcom/swiggy/im/v1/ListingVariantOption;", "transformVariation", "Lin/swiggy/android/instamart_base/product/Variation;", "variation", "Lcom/swiggy/im/v1/Variation;", "transformCalloutInfo", "Lin/swiggy/android/instamart_base/product/CalloutInfo;", "calloutInfo", "Lcom/swiggy/im/v1/Item$CalloutInfo;", "transformLpgCallout", "Lin/swiggy/android/instamart_base/product/LpgCallout;", "lpgCallout", "Lcom/swiggy/im/v1/Item$CalloutInfo$LpgCallout;", "transformSwitchCallout", "Lin/swiggy/android/instamart_base/product/SwitchCallout;", "switchCallout", "Lcom/swiggy/im/v1/Item$CalloutInfo$SwitchCallout;", "transformCalloutMedia", "Lin/swiggy/android/instamart_base/product/CalloutMedia;", "mediaConfig", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "transformCalloutMediaType", "Lin/swiggy/android/instamart_base/product/CalloutMediaType;", "mediaType", "Lcom/swiggy/gandalf/widgets/v2/MediaType;", "transformImageSize", "Lin/swiggy/android/instamart_base/product/ViewStyling;", "imageSize", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "transformStyleAttributes", "Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;", "styleAttributes", "Lcom/swiggy/im/v1/Variation$StyleAttributes;", "transformVegClassifier", "Lin/swiggy/android/instamart_base/utils/VegClassifier;", "vegClassifier", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "transformMediaList", "", "Lin/swiggy/android/instamart_base/product/MediaItem;", "media", "", "Lcom/swiggy/im/v1/Variation$Media;", "transformDimension", "Lin/swiggy/android/instamart_base/product/Dimension;", "dimensions", "Lcom/swiggy/im/v1/Variation$Dimensions;", "transformPrice", "Lin/swiggy/android/instamart_base/product/Price;", "price", "Lcom/swiggy/im/v1/Variation$Price;", "transformSalePrice", "Lin/swiggy/android/instamart_base/product/SalePrice;", "transformPriceType", "Lin/swiggy/android/instamart_base/product/SalePriceType;", "priceType", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "transformMaxSaverPrice", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;", "transformFlashSalePrice", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "transformOffer", "Lin/swiggy/android/instamart_base/product/Offer;", "offerApplied", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "transformMoney", "", "money", "Lcom/google/type/Money;", "tranformCartConstraints", "Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "cartAllowedQuantity", "Lcom/swiggy/im/v1/Variation$CartAllowedQuantity;", "transformBadge", "Lin/swiggy/android/instamart_base/product/Badge;", "badge", "Lcom/swiggy/im/v1/Badge;", "transformBadgeType", "Lin/swiggy/android/instamart_base/product/BadgeType;", "type", "Lcom/swiggy/im/v1/Badge$BadgeType;", "transformIcon", "Lin/swiggy/android/instamart_base/product/Icon;", "icon", "Lcom/swiggy/im/v1/Badge$Icon;", "transformViewStyling", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/im/v1/Badge$ViewStyling;", "transformVariationTags", "Lin/swiggy/android/instamart_base/product/BaseVariationTag;", "variationTags", "Lcom/swiggy/im/v1/Variation$VariationTag;", "transformVariantSla", "Lin/swiggy/android/instamart_base/product/VariantSla;", "sla", "Lcom/swiggy/im/v1/Sla;", "transformInstamartProductRating", "Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "productRating", "Lcom/swiggy/im/v1/Variation$Rating;", "transformOfferCallout", "Lin/swiggy/android/instamart_base/product/OfferCallout;", "offerCalloutsList", "Lcom/swiggy/im/v1/Variation$OfferCallout;", "transformOfferCalloutType", "Lin/swiggy/android/instamart_base/product/OfferCalloutType;", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "transformOfferHighlights", "Lin/swiggy/android/instamart_base/product/OfferHighlights;", "offerHighlights", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied$OfferHighlight;", "getLinearGradient", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "bgGradient", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "applyOpacityToHexColors", "hexColors", "opacities", "", "transformEmiInfo", "Lin/swiggy/android/instamart_base/product/EmiInfo;", "emiInfo", "Lcom/swiggy/im/v1/Variation$EMIInfo;", "transformCta", "Lin/swiggy/android/instamart_base/product/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "transformEmiTag", "Lin/swiggy/android/instamart_base/product/EmiTag;", "tag", "Lcom/swiggy/im/v1/Variation$EMIInfo$Tag;", "transformOfferPanel", "Lin/swiggy/android/instamart_base/product/OfferPanel;", "offerPanel", "Lcom/swiggy/im/v1/OfferPanel;", "Lcom/swiggy/im/v1/Variation$OfferPanel;", "transformOfferType", "offerType", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "transformAdditionalInfo", "Lin/swiggy/android/instamart_base/product/AdditionalInfo;", "additionalInfo", "Lcom/swiggy/im/v1/Variation$OfferPanel$AdditionalInfo;", "transformStealDeal", "Lin/swiggy/android/instamart_base/product/StealDealInfo;", "stealDeal", "Lcom/swiggy/im/v1/StealDealInfo;", "transformRsXStorePreselectStatus", "Lin/swiggy/android/instamart_base/product/PreselectStatus;", "preselectStatus", "Lcom/swiggy/im/v1/PreselectStatus;", "transformOBDCalloutInfo", "Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "loudCallout", "Lcom/swiggy/im/v1/Variation$LoudCallout;", "transformStylizedText", "Lin/swiggy/android/instamart_base/product/StylizedText;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "transformAnalytics", "Lin/swiggy/android/instamart_base/product/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "transformPrebookInfo", "Lin/swiggy/android/instamart_base/product/PrebookInfo;", "info", "Lcom/swiggy/im/v1/Variation$PreBookInfo;", "transformPrebookPriceDetails", "Lin/swiggy/android/instamart_base/product/PrebookPriceDetails;", "details", "Lcom/swiggy/im/v1/Variation$PreBookInfo$PriceDetails;", "instaUpAnchorTag", "Lin/swiggy/android/instamart_base/product/InstaUpAnchorTag;", "anchorTag", "Lcom/swiggy/im/v1/AnchorTag;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImItemTransformer {

    @NotNull
    public static final String CBCC_CASHBACK = "cashback";

    @NotNull
    public static final ImItemTransformer INSTANCE = new ImItemTransformer();

    private ImItemTransformer() {
    }

    private final List<String> applyOpacityToHexColors(List<String> hexColors, List<Float> opacities) {
        ArrayList<Pair> arrayListM0 = CollectionsKt.M0(hexColors, opacities);
        ArrayList arrayList = new ArrayList(b0.q(arrayListM0, 10));
        for (Pair pair : arrayListM0) {
            String str = (String) pair.f87263a;
            float fFloatValue = ((Number) pair.b).floatValue();
            String strX = StringsKt.X(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
            arrayList.add(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(r.d((int) (fFloatValue * 255.0f), 0, 255))}, 1)) + strX);
        }
        return arrayList;
    }

    private final BackgroundGradient getLinearGradient(LinearGradient bgGradient) {
        GradientDrawable.Orientation orientation;
        if (bgGradient == null) {
            return null;
        }
        GradientDirection gradient_direction = bgGradient.getGradient_direction();
        if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_LEFT_TO_RIGHT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_TO_TOP.INSTANCE)) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_RIGHT_TO_LEFT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT.INSTANCE)) {
            orientation = GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = (!Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE) && Intrinsics.e(gradient_direction, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE)) ? GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.TOP_BOTTOM;
        }
        List<String> listE0 = CollectionsKt.E0(bgGradient.getColours());
        if (bgGradient.getOpacities().size() == listE0.size()) {
            listE0 = applyOpacityToHexColors(listE0, bgGradient.getOpacities());
        }
        return new BackgroundGradient(listE0, orientation);
    }

    private final AdditionalInfo transformAdditionalInfo(Variation.OfferPanel.AdditionalInfo additionalInfo) {
        if (additionalInfo == null) {
            return null;
        }
        return new AdditionalInfo(additionalInfo.getBackground_color(), additionalInfo.getText(), additionalInfo.getText_color(), additionalInfo.getOffer_value());
    }

    private final Badge transformBadge(com.swiggy.im.v1.Badge badge) {
        String text = badge.getText();
        String text_color = badge.getText_color();
        String background_color = badge.getBackground_color();
        BadgeType badgeTypeTransformBadgeType = transformBadgeType(badge.getType());
        com.swiggy.im.v1.Badge.Icon icon = badge.getIcon();
        if (icon == null) {
            icon = new com.swiggy.im.v1.Badge.Icon(null, null, null, 7, null);
        }
        return new Badge(text, text_color, background_color, badgeTypeTransformBadgeType, transformIcon(icon));
    }

    private final BadgeType transformBadgeType(com.swiggy.im.v1.Badge.BadgeType type) {
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            return BadgeType.BADGE_TYPE_INVALID;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_AD.INSTANCE)) {
            return BadgeType.BADGE_TYPE_AD;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT.INSTANCE)) {
            return BadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_SOURCE.INSTANCE)) {
            return BadgeType.BADGE_TYPE_SOURCE;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_HANDPICKED.INSTANCE)) {
            return BadgeType.BADGE_TYPE_HANDPICKED;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_GOURMET.INSTANCE)) {
            return BadgeType.BADGE_TYPE_GOURMET;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_GIFTING.INSTANCE)) {
            return BadgeType.BADGE_TYPE_GIFTING;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_BEST_SELLER.INSTANCE)) {
            return BadgeType.BADGE_TYPE_BEST_SELLER;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_TRENDING.INSTANCE)) {
            return BadgeType.BADGE_TYPE_TRENDING;
        }
        if (Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_INSTA_UPGRADE.INSTANCE)) {
            return BadgeType.BADGE_TYPE_INSTA_UPGRADE;
        }
        return Intrinsics.e(type, com.swiggy.im.v1.Badge.BadgeType.BADGE_TYPE_DEFAULT.INSTANCE) ? BadgeType.BADGE_TYPE_DEFAULT : BadgeType.BADGE_TYPE_INVALID;
    }

    private final CalloutInfo transformCalloutInfo(Item.CalloutInfo calloutInfo) {
        CalloutType calloutType;
        if (Intrinsics.e(calloutInfo, new Item.CalloutInfo(null, null, null, null, 15, null))) {
            return null;
        }
        Item.CalloutInfo.Type type = calloutInfo.getType();
        if (Intrinsics.e(type, Item.CalloutInfo.Type.TYPE_SWITCH.INSTANCE)) {
            calloutType = CalloutType.CALLOUT_TYPE_SWITCH;
        } else {
            calloutType = Intrinsics.e(type, Item.CalloutInfo.Type.TYPE_LPG.INSTANCE) ? CalloutType.CALLOUT_TYPE_LPG : CalloutType.CALLOUT_TYPE_INVALID;
        }
        return new CalloutInfo(calloutType, transformSwitchCallout(calloutInfo.getSwitch_callout()), transformLpgCallout(calloutInfo.getLpg_callout()));
    }

    private final CalloutMedia transformCalloutMedia(MediaConfig mediaConfig) {
        if (mediaConfig == null) {
            return null;
        }
        if (mediaConfig.equals(new MediaConfig(null, null, null, null, null, 31, null))) {
            return null;
        }
        return new CalloutMedia(mediaConfig.getCreative_id(), mediaConfig.getThumbnail_id(), transformCalloutMediaType(mediaConfig.getMedia_type()), mediaConfig.getDeeplink());
    }

    private final CalloutMediaType transformCalloutMediaType(MediaType mediaType) {
        if (Intrinsics.e(mediaType, MediaType.MEDIA_TYPE_IMAGE.INSTANCE)) {
            return CalloutMediaType.MEDIA_TYPE_IMAGE;
        }
        if (Intrinsics.e(mediaType, MediaType.MEDIA_TYPE_VIDEO.INSTANCE)) {
            return CalloutMediaType.MEDIA_TYPE_VIDEO;
        }
        return Intrinsics.e(mediaType, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE) ? CalloutMediaType.MEDIA_TYPE_LOTTIE : CalloutMediaType.MEDIA_TYPE_INVALID;
    }

    private final Cta transformCta(com.swiggy.gandalf.widgets.v2.Cta cta) {
        CtaMetaInfo ctaMetaInfo;
        if (cta != null) {
            if (!cta.equals(new com.swiggy.gandalf.widgets.v2.Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null))) {
                if (cta.getMeta_info() == null || Intrinsics.e(cta.getMeta_info(), new com.swiggy.gandalf.widgets.v2.Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null))) {
                    ctaMetaInfo = null;
                } else {
                    com.swiggy.gandalf.widgets.v2.Cta.CtaMeta meta_info = cta.getMeta_info();
                    if (meta_info == null) {
                        meta_info = new com.swiggy.gandalf.widgets.v2.Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null);
                    }
                    String cta_bg_color = meta_info.getCta_bg_color();
                    String cta_text_color = meta_info.getCta_text_color();
                    String cta_image = meta_info.getCta_image();
                    String border_color = meta_info.getBorder_color();
                    CornerRadius corner_radius = meta_info.getCorner_radius();
                    ctaMetaInfo = new CtaMetaInfo(cta_bg_color, cta_text_color, cta_image, border_color, corner_radius != null ? new CtaCornerRadius(Float.valueOf(corner_radius.getTop_left()), Float.valueOf(corner_radius.getTop_right()), Float.valueOf(corner_radius.getBottom_left()), Float.valueOf(corner_radius.getBottom_right())) : null);
                }
                String link = cta.getLink();
                String creative_id = cta.getCreative_id();
                String text = cta.getText();
                String type = cta.getType();
                String subtext = cta.getSubtext();
                String disabled_text = cta.getDisabled_text();
                String strikethrough_text = cta.getStrikethrough_text();
                String dls_type = cta.getDls_type();
                Analytics analytics = cta.getAnalytics();
                return new Cta(link, creative_id, analytics != null ? transformAnalytics(analytics) : null, text, type, ctaMetaInfo, subtext, disabled_text, strikethrough_text, dls_type);
            }
        }
        return null;
    }

    private final EmiTag transformEmiTag(Variation.EMIInfo.Tag tag) {
        if (tag == null) {
            return null;
        }
        if (tag.equals(new Variation.EMIInfo.Tag(null, null, null, null, null, 31, null))) {
            return null;
        }
        return new EmiTag(tag.getSub_text(), tag.getSub_text_color(), tag.getText(), tag.getText_color());
    }

    private final FlashSalePrice transformFlashSalePrice(Variation.Price price) {
        Variation.Price.FlashSalePriceDetails flash_sale_price_details;
        Variation.Price.FlashSalePriceDetails flash_sale_price_details2 = price.getFlash_sale_price_details();
        if (((int) transformMoney(flash_sale_price_details2 != null ? flash_sale_price_details2.getNon_flash_sale_price() : null)) == 0 || (flash_sale_price_details = price.getFlash_sale_price_details()) == null) {
            return null;
        }
        ImItemTransformer imItemTransformer = INSTANCE;
        return new FlashSalePrice(imItemTransformer.transformMoney(price.getOffer_price()), imItemTransformer.transformMoney(flash_sale_price_details.getNon_flash_sale_price()), flash_sale_price_details.getNon_flash_sale_listing_description(), flash_sale_price_details.getRedemption_limit_exceeded_message(), flash_sale_price_details.getNon_flash_sale_unit_level_price(), flash_sale_price_details.getRedemption_units(), (String) null, flash_sale_price_details.getFlash_sale_end_time(), flash_sale_price_details.getRedemption_limit_exceeded_title(), 64, (DefaultConstructorMarker) null);
    }

    private final Icon transformIcon(com.swiggy.im.v1.Badge.Icon icon) {
        return new Icon(icon.getCreative_id(), transformViewStyling(icon.getStyle()));
    }

    private final ViewStyling transformImageSize(ImageInfoLayoutCard.ItemStyle imageSize) {
        if (imageSize == null) {
            return null;
        }
        if (imageSize.equals(new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null))) {
            return null;
        }
        Dimension width = imageSize.getWidth();
        float value_ = b.DEFAULT_ASPECT_RATIO;
        float value_2 = width != null ? width.getValue_() : 0.0f;
        Dimension height = imageSize.getHeight();
        if (height != null) {
            value_ = height.getValue_();
        }
        return new ViewStyling(value_2, value_);
    }

    private final InstamartProductRating transformInstamartProductRating(Variation.Rating productRating, Function1<? super FontName, String> fontNameToString) {
        String value_ = productRating.getValue_();
        String count = productRating.getCount();
        String value_color = productRating.getValue_color();
        String background_color = productRating.getBackground_color();
        String rating_icon_color = productRating.getRating_icon_color();
        String rating_count_text_color = productRating.getRating_count_text_color();
        LinearGradient bg_gradient = productRating.getBg_gradient();
        if (bg_gradient == null) {
            bg_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return new InstamartProductRating(value_, count, background_color, value_color, rating_icon_color, rating_count_text_color, getLinearGradient(bg_gradient), (String) fontNameToString.invoke(productRating.getRating_font_name()), (String) fontNameToString.invoke(productRating.getRating_count_font_name()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.swiggy.gandalf.widgets.v2.Cta, kotlin.jvm.internal.DefaultConstructorMarker, okio.ByteString] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    private final ItemCustomization transformItemCustomization(Item item) {
        String text;
        String link;
        String str = 0;
        str = 0;
        str = 0;
        com.swiggy.im.v1.ItemCustomization item_customization = item != null ? item.getItem_customization() : null;
        if (item_customization == null || item_customization.equals(new com.swiggy.im.v1.ItemCustomization(str, str, 3, str))) {
            return null;
        }
        CustomizationItemType customizationItemType = Intrinsics.e(item.getType(), ProductType.PRODUCT_TYPE_DIGITAL_GIFT_CARD.INSTANCE) ? CustomizationItemType.DIGITAL_GIFT_CARD : CustomizationItemType.INVALID;
        com.swiggy.gandalf.widgets.v2.Cta cta = item_customization.getCta();
        if (cta == null || (text = cta.getText()) == null || StringsKt.T(text)) {
            text = null;
        }
        com.swiggy.gandalf.widgets.v2.Cta cta2 = item_customization.getCta();
        if (cta2 != null && (link = cta2.getLink()) != null && !StringsKt.T(link)) {
            str = link;
        }
        return new ItemCustomization(customizationItemType, true, text, str);
    }

    private final ListingVariantDisplayStyle transformListingVariantDisplayStyle(com.swiggy.im.v1.ListingVariantDisplayStyle displayStyle) {
        if (Intrinsics.e(displayStyle, com.swiggy.im.v1.ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE)) {
            return ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID;
        }
        if (Intrinsics.e(displayStyle, com.swiggy.im.v1.ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT.INSTANCE)) {
            return ListingVariantDisplayStyle.DISPLAY_STYLE_WITH_TEXT;
        }
        return Intrinsics.e(displayStyle, com.swiggy.im.v1.ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_SWATCH.INSTANCE) ? ListingVariantDisplayStyle.DISPLAY_STYLE_SWATCH : ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID;
    }

    private final ListingVariantInfo transformListingVariantInfo(com.swiggy.im.v1.ListingVariantInfo listingVariantInfo) {
        if (listingVariantInfo == null || listingVariantInfo.equals(new com.swiggy.im.v1.ListingVariantInfo(null, null, null, 7, null))) {
            return null;
        }
        ListingVariantDisplayStyle listingVariantDisplayStyleTransformListingVariantDisplayStyle = transformListingVariantDisplayStyle(listingVariantInfo.getDisplay_style());
        List<ListingVariantOption> options = listingVariantInfo.getOptions();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = options.iterator();
        while (it.hasNext()) {
            in.swiggy.android.instamart_base.product.ListingVariantOption listingVariantOptionTransformListingVariantOption = INSTANCE.transformListingVariantOption((ListingVariantOption) it.next());
            if (listingVariantOptionTransformListingVariantOption != null) {
                arrayList.add(listingVariantOptionTransformListingVariantOption);
            }
        }
        return new ListingVariantInfo(listingVariantDisplayStyleTransformListingVariantDisplayStyle, arrayList);
    }

    private final in.swiggy.android.instamart_base.product.ListingVariantOption transformListingVariantOption(ListingVariantOption option) {
        if (Intrinsics.e(option, new ListingVariantOption(null, null, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.instamart_base.product.ListingVariantOption(option.getId(), option.getValue_());
    }

    private final LpgCallout transformLpgCallout(Item.CalloutInfo.LpgCallout lpgCallout) {
        LpgCallout.LpgType lpgType;
        if (lpgCallout != null) {
            if (!lpgCallout.equals(new Item.CalloutInfo.LpgCallout(null, null, null, null, null, null, 63, null))) {
                CalloutMedia calloutMediaTransformCalloutMedia = transformCalloutMedia(lpgCallout.getLogo());
                ViewStyling viewStylingTransformImageSize = transformImageSize(lpgCallout.getImage_size());
                String title = lpgCallout.getTitle();
                String str = !StringsKt.T(title) ? title : null;
                String sub_title = lpgCallout.getSub_title();
                String str2 = !StringsKt.T(sub_title) ? sub_title : null;
                Item.CalloutInfo.LpgCallout.LpgType lpg_type = lpgCallout.getLpg_type();
                if (Intrinsics.e(lpg_type, Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_NEW.INSTANCE)) {
                    lpgType = LpgCallout.LpgType.LPG_TYPE_NEW;
                } else {
                    lpgType = Intrinsics.e(lpg_type, Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_REFILL.INSTANCE) ? LpgCallout.LpgType.LPG_TYPE_REFILL : LpgCallout.LpgType.LPG_TYPE_INVALID;
                }
                return new LpgCallout(calloutMediaTransformCalloutMedia, viewStylingTransformImageSize, str, str2, lpgType);
            }
        }
        return null;
    }

    private final MaxSaverPrice transformMaxSaverPrice(Variation.Price.MaxSaverPrice price) {
        List<Variation.Price.OfferApplied.OfferHighlight> offer_highlights;
        Variation.Price.OfferApplied offer_details = price.getOffer_details();
        int mov_threshold = offer_details != null ? offer_details.getMov_threshold() : 0;
        Variation.Price.OfferApplied offer_details2 = price.getOffer_details();
        if (offer_details2 == null || (offer_highlights = offer_details2.getOffer_highlights()) == null) {
            offer_highlights = EmptyList.f87280a;
        }
        List<OfferHighlights> listTransformOfferHighlights = transformOfferHighlights(offer_highlights);
        if (mov_threshold == 0) {
            return null;
        }
        Money offer_price = price.getOffer_price();
        int units = offer_price != null ? (int) offer_price.getUnits() : 0;
        Variation.Price.OfferApplied offer_details3 = price.getOffer_details();
        String listing_description = offer_details3 != null ? offer_details3.getListing_description() : null;
        if (listing_description == null) {
            listing_description = "";
        }
        return new MaxSaverPrice(units, mov_threshold, listing_description, price.getUnit_level_price(), listTransformOfferHighlights);
    }

    private final List<MediaItem> transformMediaList(List<Variation.Media> media) {
        List<Variation.Media> list = media;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (Variation.Media media2 : list) {
            arrayList.add(new MediaItem(media2.getType().getF26884a(), media2.getId(), media2.getThumbnail_id()));
        }
        return arrayList;
    }

    private final OfferCalloutType transformOfferCalloutType(Variation.OfferCallout.OfferCalloutType type) {
        return Intrinsics.e(type, Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY.INSTANCE) ? OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY : OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID;
    }

    private final List<OfferHighlights> transformOfferHighlights(List<Variation.Price.OfferApplied.OfferHighlight> offerHighlights) {
        List<Variation.Price.OfferApplied.OfferHighlight> list = offerHighlights;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (Variation.Price.OfferApplied.OfferHighlight offerHighlight : list) {
            arrayList.add(new OfferHighlights(offerHighlight.getText(), offerHighlight.getText_color()));
        }
        return arrayList;
    }

    private final String transformOfferType(Variation.OfferPanel.OfferType offerType) {
        if (Intrinsics.e(offerType, Variation.OfferPanel.OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            return "invalid";
        }
        if (Intrinsics.e(offerType, Variation.OfferPanel.OfferType.OFFER_TYPE_EMI.INSTANCE)) {
            return "ncEMI";
        }
        if (Intrinsics.e(offerType, Variation.OfferPanel.OfferType.OFFER_TYPE_COUPON.INSTANCE)) {
            return FirebaseAnalytics.Param.COUPON;
        }
        if (Intrinsics.e(offerType, Variation.OfferPanel.OfferType.OFFER_TYPE_PAYMENT_OFFER.INSTANCE)) {
            return PaymentConstants.BANK;
        }
        if (Intrinsics.e(offerType, Variation.OfferPanel.OfferType.OFFER_TYPE_CARD_CASHBACK.INSTANCE)) {
            return CBCC_CASHBACK;
        }
        return null;
    }

    private final PrebookInfo transformPrebookInfo(Variation.PreBookInfo info) {
        if (info == null || info.equals(new Variation.PreBookInfo(null, null, null, false, null, 31, null))) {
            return null;
        }
        boolean show_half_card = info.getShow_half_card();
        List<Variation.PreBookInfo.PriceDetails> price_details = info.getPrice_details();
        ArrayList arrayList = new ArrayList(b0.q(price_details, 10));
        Iterator<T> it = price_details.iterator();
        while (it.hasNext()) {
            arrayList.add(transformPrebookPriceDetails((Variation.PreBookInfo.PriceDetails) it.next()));
        }
        List<Variation.PreBookInfo.PriceDetails> booking_price_details = info.getBooking_price_details();
        ArrayList arrayList2 = new ArrayList(b0.q(booking_price_details, 10));
        Iterator<T> it2 = booking_price_details.iterator();
        while (it2.hasNext()) {
            arrayList2.add(transformPrebookPriceDetails((Variation.PreBookInfo.PriceDetails) it2.next()));
        }
        List<Variation.PreBookInfo.PriceDetails> pending_price_details = info.getPending_price_details();
        ArrayList arrayList3 = new ArrayList(b0.q(pending_price_details, 10));
        Iterator<T> it3 = pending_price_details.iterator();
        while (it3.hasNext()) {
            arrayList3.add(transformPrebookPriceDetails((Variation.PreBookInfo.PriceDetails) it3.next()));
        }
        return new PrebookInfo(show_half_card, arrayList, arrayList2, arrayList3);
    }

    private final PrebookPriceDetails transformPrebookPriceDetails(Variation.PreBookInfo.PriceDetails details) {
        return new PrebookPriceDetails(details.getDescription(), details.getPrice(), details.getFont_color(), details.getFont(), details.getStrikethrough());
    }

    private final PreselectStatus transformRsXStorePreselectStatus(com.swiggy.im.v1.PreselectStatus preselectStatus) {
        if (Intrinsics.e(preselectStatus, com.swiggy.im.v1.PreselectStatus.PRESELECT_STATUS_PRESELECTED.INSTANCE)) {
            return PreselectStatus.PRESELECT_STATUS_PRESELECTED;
        }
        if (Intrinsics.e(preselectStatus, com.swiggy.im.v1.PreselectStatus.PRESELECT_STATUS_NOT_PRESELECTED.INSTANCE)) {
            return PreselectStatus.PRESELECT_STATUS_NOT_PRESELECTED;
        }
        return Intrinsics.e(preselectStatus, com.swiggy.im.v1.PreselectStatus.PRESELECT_STATUS_DISABLED.INSTANCE) ? PreselectStatus.PRESELECT_STATUS_DISABLED : PreselectStatus.PRESELECT_STATUS_INVALID;
    }

    private final SalePrice transformSalePrice(Variation.Price price) {
        List<Variation.Price.OfferApplied.OfferHighlight> offer_highlights;
        Variation.Price.SalePrice sale_price = price.getSale_price();
        if (sale_price == null) {
            return null;
        }
        double dTransformMoney = transformMoney(sale_price.getOffer_price());
        if (dTransformMoney <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return null;
        }
        Variation.Price.OfferApplied offer_details = sale_price.getOffer_details();
        if (offer_details == null || (offer_highlights = offer_details.getOffer_highlights()) == null) {
            offer_highlights = EmptyList.f87280a;
        }
        List<OfferHighlights> listTransformOfferHighlights = transformOfferHighlights(offer_highlights);
        SalePriceType salePriceTypeTransformPriceType = transformPriceType(sale_price.getPrice_type());
        String unit_level_price = sale_price.getUnit_level_price();
        Variation.Price.PassPriceDetails pass_price_details = sale_price.getPass_price_details();
        int max_allowed_quantity = pass_price_details != null ? pass_price_details.getMax_allowed_quantity() : Integer.MAX_VALUE;
        Variation.Price.PassPriceDetails pass_price_details2 = sale_price.getPass_price_details();
        String quantity_limit_breached_message = pass_price_details2 != null ? pass_price_details2.getQuantity_limit_breached_message() : null;
        if (quantity_limit_breached_message == null) {
            quantity_limit_breached_message = "";
        }
        return new SalePrice(salePriceTypeTransformPriceType, dTransformMoney, unit_level_price, max_allowed_quantity, quantity_limit_breached_message, listTransformOfferHighlights);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final StealDealInfo transformStealDeal(com.swiggy.im.v1.StealDealInfo stealDeal) {
        StealDealStatus stealDealStatus;
        if (Intrinsics.e(stealDeal, new com.swiggy.im.v1.StealDealInfo(null, 0 == true ? 1 : 0, null, null, null, null, null, null, 0L, 0L, false, null, 4095, null))) {
            return null;
        }
        String offer_id = stealDeal.getOffer_id();
        com.swiggy.im.v1.StealDealStatus status = stealDeal.getStatus();
        if (Intrinsics.e(status, com.swiggy.im.v1.StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE.INSTANCE)) {
            stealDealStatus = StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE;
        } else {
            stealDealStatus = Intrinsics.e(status, com.swiggy.im.v1.StealDealStatus.STEAL_DEAL_STATUS_UNCLAIMABLE.INSTANCE) ? StealDealStatus.STEAL_DEAL_STATUS_UNCLAIMABLE : StealDealStatus.STEAL_DEAL_STATUS_INVALID;
        }
        StealDealStatus stealDealStatus2 = stealDealStatus;
        StealDealComm status_comm = stealDeal.getStatus_comm();
        String icon_id = status_comm != null ? status_comm.getIcon_id() : null;
        String str = icon_id == null ? "" : icon_id;
        StealDealComm status_comm2 = stealDeal.getStatus_comm();
        String text = status_comm2 != null ? status_comm2.getText() : null;
        String str2 = text == null ? "" : text;
        StealDealComm status_comm3 = stealDeal.getStatus_comm();
        int progress_bar_value = status_comm3 != null ? status_comm3.getProgress_bar_value() : 0;
        StealDealComm status_comm4 = stealDeal.getStatus_comm();
        String text_color = status_comm4 != null ? status_comm4.getText_color() : null;
        in.swiggy.android.instamart_base.product.StealDealComm stealDealComm = new in.swiggy.android.instamart_base.product.StealDealComm(str, str2, progress_bar_value, text_color == null ? "" : text_color, (String) null, 16, (DefaultConstructorMarker) null);
        StealDealComm disabled_toast_msg = stealDeal.getDisabled_toast_msg();
        String icon_id2 = disabled_toast_msg != null ? disabled_toast_msg.getIcon_id() : null;
        String str3 = icon_id2 == null ? "" : icon_id2;
        StealDealComm disabled_toast_msg2 = stealDeal.getDisabled_toast_msg();
        String text2 = disabled_toast_msg2 != null ? disabled_toast_msg2.getText() : null;
        String str4 = text2 == null ? "" : text2;
        StealDealComm disabled_toast_msg3 = stealDeal.getDisabled_toast_msg();
        in.swiggy.android.instamart_base.product.StealDealComm stealDealComm2 = new in.swiggy.android.instamart_base.product.StealDealComm(str3, str4, disabled_toast_msg3 != null ? disabled_toast_msg3.getProgress_bar_value() : 0, (String) null, (String) null, 24, (DefaultConstructorMarker) null);
        StealDealComm limit_breach_toast_msg = stealDeal.getLimit_breach_toast_msg();
        if (limit_breach_toast_msg == null) {
            limit_breach_toast_msg = new StealDealComm(null, null, 0, null, null, null, 63, null);
        }
        in.swiggy.android.instamart_base.product.StealDealComm stealDealComm3 = new in.swiggy.android.instamart_base.product.StealDealComm(limit_breach_toast_msg.getIcon_id(), limit_breach_toast_msg.getText(), 0, (String) null, (String) null, 28, (DefaultConstructorMarker) null);
        ProgressBarStyle progress_bar_style = stealDeal.getProgress_bar_style();
        if (progress_bar_style == null) {
            progress_bar_style = new ProgressBarStyle(null, null, null, 7, null);
        }
        in.swiggy.android.instamart_base.product.ProgressBarStyle progressBarStyle = new in.swiggy.android.instamart_base.product.ProgressBarStyle(progress_bar_style.getBar_color(), progress_bar_style.getTrack_color());
        StealDealComm ready_to_order_toast_msg = stealDeal.getReady_to_order_toast_msg();
        if (ready_to_order_toast_msg == null) {
            ready_to_order_toast_msg = new StealDealComm(null, null, 0, null, null, null, 63, null);
        }
        return new StealDealInfo(offer_id, stealDealStatus2, stealDealComm, stealDealComm2, stealDealComm3, progressBarStyle, new in.swiggy.android.instamart_base.product.StealDealComm(ready_to_order_toast_msg.getIcon_id(), ready_to_order_toast_msg.getText(), 0, (String) null, ready_to_order_toast_msg.getPreselect_text(), 12, (DefaultConstructorMarker) null), transformRsXStorePreselectStatus(stealDeal.getPreselect_status()), (int) stealDeal.getMax_allowed_campaign_quantity(), stealDeal.getCampaign_mov(), stealDeal.getRating_threshold_crossed());
    }

    private final VariationStyleAttributes transformStyleAttributes(Variation.StyleAttributes styleAttributes) {
        if (styleAttributes == null) {
            return null;
        }
        if (styleAttributes.equals(new Variation.StyleAttributes(null, null, null, 7, null))) {
            return null;
        }
        return new VariationStyleAttributes(styleAttributes.getBorder_color(), styleAttributes.getOffer_price_color());
    }

    private final SwitchCallout transformSwitchCallout(Item.CalloutInfo.SwitchCallout switchCallout) {
        if (switchCallout == null) {
            return null;
        }
        if (switchCallout.equals(new Item.CalloutInfo.SwitchCallout(null, null, null, null, null, 31, null))) {
            return null;
        }
        return new SwitchCallout(switchCallout.getText(), transformCalloutMedia(switchCallout.getLogo()), transformImageSize(switchCallout.getImage_size()), getLinearGradient(switchCallout.getBackground()));
    }

    private final VariantSla transformVariantSla(Sla sla) {
        return new VariantSla(sla.getUnit(), sla.getValue_(), sla.getIcon(), sla.getBackground_color(), sla.getText_color());
    }

    private final in.swiggy.android.instamart_base.product.Variation transformVariation(Variation variation, Function1<? super FontName, String> fontNameToString) {
        ArrayList arrayList;
        List<BaseVariationTag> listTransformVariationTags = transformVariationTags(variation.getVariation_tags());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listTransformVariationTags) {
            if (obj instanceof RxTag) {
                arrayList2.add(obj);
            }
        }
        RxTag rxTag = (RxTag) CollectionsKt.firstOrNull(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listTransformVariationTags) {
            if (obj2 instanceof HealthTag) {
                arrayList3.add(obj2);
            }
        }
        HealthTag healthTag = (HealthTag) CollectionsKt.firstOrNull(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listTransformVariationTags) {
            if (obj3 instanceof DefaultTag) {
                arrayList4.add(obj3);
            }
        }
        String sku_id = variation.getSku_id();
        String spin_id = variation.getSpin_id();
        String pod_id = variation.getPod_id();
        String display_name = variation.getDisplay_name();
        String quantity_description = variation.getQuantity_description();
        String secondary_quantity_description = variation.getSecondary_quantity_description();
        String sub_category_type = variation.getSub_category_type();
        String brand_name = variation.getBrand_name();
        List<String> image_ids = variation.getImage_ids();
        List<MediaItem> listTransformMediaList = transformMediaList(CollectionsKt.G0(variation.getMedias()));
        boolean listing_variant = variation.getListing_variant();
        boolean super_saver = variation.getSuper_saver();
        Variation.Price price = variation.getPrice();
        if (price == null) {
            price = new Variation.Price(null, null, null, null, null, null, null, null, null, 511, null);
        }
        Price priceTransformPrice = transformPrice(price);
        String category = variation.getCategory();
        Variation.Dimensions dimensions = variation.getDimensions();
        if (dimensions == null) {
            dimensions = new Variation.Dimensions(0, 0, 0, 0, null, 31, null);
        }
        in.swiggy.android.instamart_base.product.Dimension dimensionTransformDimension = transformDimension(dimensions);
        Variation.SlotInfo slot_info = variation.getSlot_info();
        boolean zIs_avail = slot_info != null ? slot_info.getIs_avail() : false;
        Variation.SlotInfo slot_info2 = variation.getSlot_info();
        SwitchStyleAttributes switchStyleAttributes = null;
        String message = slot_info2 != null ? slot_info2.getMessage() : null;
        if (message == null) {
            message = "";
        }
        SlotInfo slotInfo = new SlotInfo(zIs_avail, message);
        Variation.CartAllowedQuantity cart_allowed_quantity = variation.getCart_allowed_quantity();
        if (cart_allowed_quantity == null) {
            cart_allowed_quantity = new Variation.CartAllowedQuantity(0, null, null, 7, null);
        }
        CartConstraintsInfo cartConstraintsInfoTranformCartConstraints = tranformCartConstraints(cart_allowed_quantity);
        Weight weight = new Weight(variation.getWeight_in_grams(), variation.getVolumetric_weight());
        Variation.Inventory inventory = variation.getInventory();
        boolean in_stock = inventory != null ? inventory.getIn_stock() : false;
        Variation.Inventory inventory2 = variation.getInventory();
        String low_stock_text = inventory2 != null ? inventory2.getLow_stock_text() : null;
        List<String> coupon_less_offers = variation.getCoupon_less_offers();
        String short_description = variation.getShort_description();
        boolean rx_required = variation.getRx_required();
        boolean kyc_required = variation.getKyc_required();
        boolean external_pharmacy_item = variation.getExternal_pharmacy_item();
        VegClassifier vegClassifierTransformVegClassifier = transformVegClassifier(variation.getVeg_classifier());
        List listE0 = CollectionsKt.E0(variation.getAttribute_tags());
        List listE1 = CollectionsKt.E0(variation.getAi_attribute_tags());
        Sla sla = variation.getSla();
        if (sla == null) {
            sla = new Sla(null, null, null, null, null, false, null, 127, null);
        }
        VariantSla variantSlaTransformVariantSla = transformVariantSla(sla);
        Variation.Rating rating = variation.getRating();
        if (rating == null) {
            rating = new Variation.Rating(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }
        InstamartProductRating instamartProductRatingTransformInstamartProductRating = transformInstamartProductRating(rating, fontNameToString);
        boolean zIs_wishlisted = variation.getIs_wishlisted();
        EmiInfo emiInfoTransformEmiInfo = transformEmiInfo(variation.getEmi_info());
        List<Variation.OfferPanel> offer_panels = variation.getOffer_panels();
        ArrayList arrayList5 = new ArrayList(b0.q(offer_panels, 10));
        Iterator<T> it = offer_panels.iterator();
        while (it.hasNext()) {
            arrayList5.add(transformOfferPanel((Variation.OfferPanel) it.next()));
        }
        List<OfferCallout> listTransformOfferCallout = transformOfferCallout(variation.getOffer_callouts());
        com.swiggy.im.v1.StealDealInfo steal_deal_info = variation.getSteal_deal_info();
        if (steal_deal_info == null) {
            steal_deal_info = new com.swiggy.im.v1.StealDealInfo(null, null, null, null, null, null, null, null, 0L, 0L, false, null, 4095, null);
        }
        StealDealInfo stealDealInfoTransformStealDeal = transformStealDeal(steal_deal_info);
        String super_category = variation.getSuper_category();
        Variation.LoudCallout loud_callout = variation.getLoud_callout();
        if (loud_callout == null) {
            loud_callout = new Variation.LoudCallout(null, null, null, null, null, 31, null);
        }
        OBDCalloutInfo oBDCalloutInfoTransformOBDCalloutInfo = transformOBDCalloutInfo(loud_callout);
        PrebookInfo prebookInfoTransformPrebookInfo = transformPrebookInfo(variation.getPrebook_info());
        boolean zIs_switch_item = variation.getIs_switch_item();
        Variation.StyleAttributes style_attributes = variation.getStyle_attributes();
        if (style_attributes != null) {
            String string = StringsKt.u0(style_attributes.getBorder_color()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            String string2 = StringsKt.u0(style_attributes.getOffer_price_color()).toString();
            if (string2.length() <= 0) {
                string2 = null;
            }
            arrayList = arrayList5;
            SwitchStyleAttributes switchStyleAttributes2 = new SwitchStyleAttributes(string, string2);
            if (switchStyleAttributes2.getBorderColor() != null || switchStyleAttributes2.getOfferPriceColor() != null) {
                switchStyleAttributes = switchStyleAttributes2;
            }
        } else {
            arrayList = arrayList5;
        }
        return new in.swiggy.android.instamart_base.product.Variation(sku_id, spin_id, pod_id, display_name, quantity_description, secondary_quantity_description, sub_category_type, brand_name, (List) image_ids, (List) listTransformMediaList, listing_variant, super_saver, priceTransformPrice, category, dimensionTransformDimension, slotInfo, cartConstraintsInfoTranformCartConstraints, weight, in_stock, (List) coupon_less_offers, false, (String) null, short_description, (String) null, external_pharmacy_item, rx_required, kyc_required, rxTag, healthTag, (List) arrayList4, vegClassifierTransformVegClassifier, listE0, false, (PrintAttributes) null, variantSlaTransformVariantSla, instamartProductRatingTransformInstamartProductRating, zIs_wishlisted, listE1, emiInfoTransformEmiInfo, (List) arrayList, (List) listTransformOfferCallout, stealDealInfoTransformStealDeal, super_category, oBDCalloutInfoTransformOBDCalloutInfo, prebookInfoTransformPrebookInfo, low_stock_text, zIs_switch_item, switchStyleAttributes, transformStyleAttributes(variation.getStyle_attributes()), 10485760, 3, (DefaultConstructorMarker) null);
    }

    private final List<BaseVariationTag> transformVariationTags(List<Variation.VariationTag> variationTags) {
        String creative_id;
        ArrayList arrayList = new ArrayList();
        for (Variation.VariationTag variationTag : variationTags) {
            Variation.VariationTag.TagType type = variationTag.getType();
            String str = "";
            if (Intrinsics.e(type, Variation.VariationTag.TagType.TAG_TYPE_RX.INSTANCE)) {
                String description = variationTag.getDescription();
                Variation.VariationTag.Icon icon = variationTag.getIcon();
                if (icon != null && (creative_id = icon.getCreative_id()) != null) {
                    str = creative_id;
                }
                arrayList.add(new RxTag(description, str));
            } else if (Intrinsics.e(type, Variation.VariationTag.TagType.TAG_TYPE_HEALTH.INSTANCE)) {
                if (!variationTag.getLabels().isEmpty()) {
                    Variation.VariationTag.Icon icon2 = variationTag.getIcon();
                    String creative_id2 = icon2 != null ? icon2.getCreative_id() : null;
                    str = creative_id2 != null ? creative_id2 : "";
                    List<Variation.VariationTag.Label> labels = variationTag.getLabels();
                    ArrayList arrayList2 = new ArrayList(b0.q(labels, 10));
                    Iterator<T> it = labels.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((Variation.VariationTag.Label) it.next()).getText());
                    }
                    arrayList.add(new HealthTag(arrayList2, variationTag.getText_color(), str, variationTag.getBackground_color()));
                }
            } else if (Intrinsics.e(type, Variation.VariationTag.TagType.TAG_TYPE_DEFAULT.INSTANCE)) {
                String description2 = variationTag.getDescription();
                Variation.VariationTag.Icon icon3 = variationTag.getIcon();
                String creative_id3 = icon3 != null ? icon3.getCreative_id() : null;
                String text_color = variationTag.getText_color();
                String text_style = variationTag.getText_style();
                String background_color = variationTag.getBackground_color();
                List<Variation.VariationTag.Label> labels2 = variationTag.getLabels();
                ArrayList arrayList3 = new ArrayList(b0.q(labels2, 10));
                Iterator<T> it2 = labels2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((Variation.VariationTag.Label) it2.next()).getText());
                }
                arrayList.add(new DefaultTag(description2, creative_id3, text_color, text_style, background_color, arrayList3));
            }
        }
        return arrayList;
    }

    private final VegClassifier transformVegClassifier(com.swiggy.gandalf.widgets.v2.VegClassifier vegClassifier) {
        if (Intrinsics.e(vegClassifier, com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_VEG.INSTANCE)) {
            return VegClassifier.VEG;
        }
        if (Intrinsics.e(vegClassifier, com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_NONVEG.INSTANCE)) {
            return VegClassifier.NON_VEG;
        }
        return Intrinsics.e(vegClassifier, com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_EGG.INSTANCE) ? VegClassifier.EGG : VegClassifier.INVALID;
    }

    private final ViewStyling transformViewStyling(com.swiggy.im.v1.Badge.ViewStyling style) {
        if (style == null) {
            return null;
        }
        if (style.equals(new com.swiggy.im.v1.Badge.ViewStyling(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 7, null))) {
            return null;
        }
        return new ViewStyling(style.getWidth(), style.getHeight());
    }

    public final InstaUpAnchorTag instaUpAnchorTag(AnchorTag anchorTag) {
        if (anchorTag == null || anchorTag.equals(new AnchorTag(null, null, null, null, null, 0, null, null, 255, null))) {
            return null;
        }
        List<String> image_ids = anchorTag.getImage_ids();
        ArrayList arrayList = new ArrayList(b0.q(image_ids, 10));
        Iterator<T> it = image_ids.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return new InstaUpAnchorTag(anchorTag.getTitle(), anchorTag.getTitle_color(), anchorTag.getSub_title(), anchorTag.getSub_title_color(), anchorTag.getBackground_color(), anchorTag.getJump_to_index(), arrayList);
    }

    @NotNull
    public final CartConstraintsInfo tranformCartConstraints(@NotNull Variation.CartAllowedQuantity cartAllowedQuantity) {
        cartAllowedQuantity.getClass();
        return new CartConstraintsInfo(cartAllowedQuantity.getAllowed_quantity(), cartAllowedQuantity.getQuantity_limit_breached_message());
    }

    @NotNull
    public final InstamartProduct transform(@NotNull Item item, @NotNull Function1<? super FontName, String> fontNameToString) {
        item.getClass();
        fontNameToString.getClass();
        String product_id = item.getProduct_id();
        String display_name = item.getDisplay_name();
        String brand = item.getBrand();
        ListingVariantInfo listingVariantInfoTransformListingVariantInfo = transformListingVariantInfo(item.getListing_variant_info());
        List<Variation> variations = item.getVariations();
        ArrayList arrayList = new ArrayList(b0.q(variations, 10));
        Iterator<T> it = variations.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.transformVariation((Variation) it.next(), fontNameToString));
        }
        String source = item.getSource();
        List<com.swiggy.im.v1.Badge> badges = item.getBadges();
        ArrayList arrayList2 = new ArrayList(b0.q(badges, 10));
        Iterator<T> it2 = badges.iterator();
        while (it2.hasNext()) {
            arrayList2.add(INSTANCE.transformBadge((com.swiggy.im.v1.Badge) it2.next()));
        }
        boolean in_stock = item.getIn_stock();
        boolean zIs_avail = item.getIs_avail();
        boolean show_quantity = item.getShow_quantity();
        String parent_product_id = item.getParent_product_id();
        BackgroundGradient linearGradient = getLinearGradient(item.getImage_background());
        Cta ctaTransformCta = transformCta(item.getView_similar_cta());
        List<Item.CalloutInfo> callouts = item.getCallouts();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = callouts.iterator();
        while (it3.hasNext()) {
            String str = product_id;
            CalloutInfo calloutInfoTransformCalloutInfo = INSTANCE.transformCalloutInfo((Item.CalloutInfo) it3.next());
            if (calloutInfoTransformCalloutInfo != null) {
                arrayList3.add(calloutInfoTransformCalloutInfo);
            }
            product_id = str;
        }
        return new InstamartProduct(product_id, display_name, brand, listingVariantInfoTransformListingVariantInfo, arrayList, source, arrayList2, in_stock, zIs_avail, show_quantity, parent_product_id, (String) null, linearGradient, ctaTransformCta, arrayList3, item.getOverlay_image_text(), transformItemCustomization(item), Barcode.FORMAT_PDF417, (DefaultConstructorMarker) null);
    }

    public final in.swiggy.android.instamart_base.product.Analytics transformAnalytics(@NotNull Analytics analytics) {
        analytics.getClass();
        if (Intrinsics.e(analytics, new Analytics(null, null, null, null, null, null, null, 0, null, 511, null))) {
            return null;
        }
        return new in.swiggy.android.instamart_base.product.Analytics(analytics.getScreen_name(), analytics.getObject_value(), analytics.getContext(), analytics.getImpression_object_name(), analytics.getClick_object_name(), Integer.valueOf(analytics.getPosition()), analytics.getAttribution_context(), analytics.getExtra_fields());
    }

    @NotNull
    public final in.swiggy.android.instamart_base.product.Dimension transformDimension(@NotNull Variation.Dimensions dimensions) {
        dimensions.getClass();
        return new in.swiggy.android.instamart_base.product.Dimension(dimensions.getLength_in_cm(), dimensions.getWidth_in_cm(), dimensions.getHeight_in_cm(), dimensions.getVolume_in_cc());
    }

    public final EmiInfo transformEmiInfo(Variation.EMIInfo emiInfo) {
        if (emiInfo == null) {
            return null;
        }
        if (emiInfo.equals(new Variation.EMIInfo(null, null, null, null, 15, null))) {
            return null;
        }
        return new EmiInfo(transformCta(emiInfo.getCta()), transformEmiTag(emiInfo.getTag()));
    }

    public final double transformMoney(Money money) {
        if (money == null) {
            money = new Money(null, 0L, 0, null, 15, null);
        }
        return ((((double) money.getNanos()) / Math.pow(10.0d, 9.0d)) + Math.abs(money.getUnits())) * ((double) Long.signum(money.getUnits()));
    }

    public final OBDCalloutInfo transformOBDCalloutInfo(@NotNull Variation.LoudCallout loudCallout) {
        loudCallout.getClass();
        if (Intrinsics.e(loudCallout, new Variation.LoudCallout(null, null, null, null, null, 31, null))) {
            return null;
        }
        String end_image_id = loudCallout.getEnd_image_id();
        String background_color = loudCallout.getBackground_color();
        StylizedText text = loudCallout.getText();
        if (text == null) {
            text = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        in.swiggy.android.instamart_base.product.StylizedText stylizedTextTransformStylizedText = transformStylizedText(text);
        Analytics analytics = loudCallout.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new OBDCalloutInfo(end_image_id, background_color, stylizedTextTransformStylizedText, transformAnalytics(analytics));
    }

    @NotNull
    public final Offer transformOffer(@NotNull Variation.Price.OfferApplied offerApplied) {
        offerApplied.getClass();
        return new Offer(offerApplied.getSuper_offer(), offerApplied.getListing_description(), transformOfferHighlights(offerApplied.getOffer_highlights()));
    }

    @NotNull
    public final List<OfferCallout> transformOfferCallout(@NotNull List<Variation.OfferCallout> offerCalloutsList) {
        offerCalloutsList.getClass();
        List<Variation.OfferCallout> list = offerCalloutsList;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (Variation.OfferCallout offerCallout : list) {
            String text = offerCallout.getText();
            String sub_text = offerCallout.getSub_text();
            String text_color = offerCallout.getText_color();
            String sub_text_color = offerCallout.getSub_text_color();
            ImItemTransformer imItemTransformer = INSTANCE;
            arrayList.add(new OfferCallout(text, sub_text, text_color, sub_text_color, imItemTransformer.transformCta(offerCallout.getCta()), offerCallout.getBackground_image_id(), imItemTransformer.transformOfferCalloutType(offerCallout.getType()), offerCallout.getOffer_id()));
        }
        return arrayList;
    }

    @NotNull
    public final OfferPanel transformOfferPanel(@NotNull com.swiggy.im.v1.OfferPanel offerPanel) {
        offerPanel.getClass();
        com.swiggy.im.v1.OfferPanel.AdditionalInfo additional_info = offerPanel.getAdditional_info();
        return new OfferPanel(additional_info != null ? new AdditionalInfo(additional_info.getBackground_color(), additional_info.getText(), additional_info.getText_color(), additional_info.getOffer_value()) : null, transformCta(offerPanel.getCta()), offerPanel.getIcons(), offerPanel.getSub_text(), offerPanel.getSub_text_color(), offerPanel.getText(), offerPanel.getText_color(), offerPanel.getOffer_value(), transformOfferType(offerPanel.getType()));
    }

    @NotNull
    public final Price transformPrice(@NotNull Variation.Price price) {
        price.getClass();
        double dTransformMoney = transformMoney(price.getMrp());
        double dTransformMoney2 = transformMoney(price.getOffer_price());
        String unit_level_price = price.getUnit_level_price();
        double dTransformMoney3 = transformMoney(price.getDiscount_value());
        Variation.Price.OfferApplied offer_applied = price.getOffer_applied();
        if (offer_applied == null) {
            offer_applied = new Variation.Price.OfferApplied(null, false, 0, null, null, 31, null);
        }
        Offer offerTransformOffer = transformOffer(offer_applied);
        Variation.Price.MaxSaverPrice max_saver_price = price.getMax_saver_price();
        if (max_saver_price == null) {
            max_saver_price = new Variation.Price.MaxSaverPrice(null, null, null, null, 15, null);
        }
        return new Price(dTransformMoney, dTransformMoney2, unit_level_price, dTransformMoney3, offerTransformOffer, transformMaxSaverPrice(max_saver_price), transformFlashSalePrice(price), transformSalePrice(price), false, 256, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final SalePriceType transformPriceType(@NotNull Variation.Price.SalePriceType priceType) {
        priceType.getClass();
        return priceType instanceof Variation.Price.SalePriceType.SALE_PRICE_TYPE_ITEM_PASS ? SalePriceType.SALE_PRICE_TYPE_ITEM_PASS : SalePriceType.SALE_PRICE_TYPE_INVALID;
    }

    public final in.swiggy.android.instamart_base.product.StylizedText transformStylizedText(@NotNull StylizedText text) {
        text.getClass();
        if (Intrinsics.e(text, new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null))) {
            return null;
        }
        String body = text.getBody();
        String highlight_pre_string = text.getHighlight_pre_string();
        String highlight_post_string = text.getHighlight_post_string();
        String highlighted_text_colour = text.getHighlighted_text_colour();
        String normal_text_colour = text.getNormal_text_colour();
        String start_image_id = text.getStart_image_id();
        String end_image_id = text.getEnd_image_id();
        Cta ctaTransformCta = transformCta(text.getCta());
        Analytics analytics = text.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.instamart_base.product.StylizedText(body, highlight_pre_string, highlight_post_string, highlighted_text_colour, normal_text_colour, start_image_id, end_image_id, ctaTransformCta, transformAnalytics(analytics));
    }

    private final String transformOfferType(com.swiggy.im.v1.OfferPanel.OfferType offerType) {
        if (Intrinsics.e(offerType, com.swiggy.im.v1.OfferPanel.OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            return "invalid";
        }
        if (Intrinsics.e(offerType, com.swiggy.im.v1.OfferPanel.OfferType.OFFER_TYPE_EMI.INSTANCE)) {
            return "ncEMI";
        }
        if (Intrinsics.e(offerType, com.swiggy.im.v1.OfferPanel.OfferType.OFFER_TYPE_COUPON.INSTANCE)) {
            return FirebaseAnalytics.Param.COUPON;
        }
        if (Intrinsics.e(offerType, com.swiggy.im.v1.OfferPanel.OfferType.OFFER_TYPE_PAYMENT_OFFER.INSTANCE)) {
            return PaymentConstants.BANK;
        }
        if (Intrinsics.e(offerType, com.swiggy.im.v1.OfferPanel.OfferType.OFFER_TYPE_CARD_CASHBACK.INSTANCE)) {
            return CBCC_CASHBACK;
        }
        return null;
    }

    @NotNull
    public final OfferPanel transformOfferPanel(@NotNull Variation.OfferPanel offerPanel) {
        offerPanel.getClass();
        Variation.OfferPanel.AdditionalInfo additional_info = offerPanel.getAdditional_info();
        if (additional_info == null) {
            additional_info = new Variation.OfferPanel.AdditionalInfo(null, null, null, null, null, 31, null);
        }
        return new OfferPanel(transformAdditionalInfo(additional_info), transformCta(offerPanel.getCta()), offerPanel.getIcons(), offerPanel.getSub_text(), offerPanel.getSub_text_color(), offerPanel.getText(), offerPanel.getText_color(), offerPanel.getOffer_value(), transformOfferType(offerPanel.getType()));
    }
}
