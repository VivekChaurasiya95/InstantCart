package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.graphics.Color;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SalePriceType;
import in.swiggy.android.instamart_base.product.SwitchStyleAttributes;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.ViewStyling;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4ActualPricePosition;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4BadgeType;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4Classifier;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4GradientDirection;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4MediaType;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f72561a;

    public s(in.swiggy.android.commonsui.utils.dls.j jVar) {
        jVar.getClass();
        this.f72561a = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, null, null, false, false, 894);
    }

    public static Integer d(String str) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(Color.parseColor(str));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (Integer) (failure instanceof Result.Failure ? null : failure);
    }

    public static TextStyleV2 e(Integer num) {
        if (num == null) {
            return TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        int iIntValue = num.intValue();
        if (iIntValue >= 0 && iIntValue < 1000) {
            return TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        int iIntValue2 = num.intValue();
        return (1000 > iIntValue2 || iIntValue2 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.factory.z
    public final /* bridge */ /* synthetic */ c2 a(IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str, int i2, boolean z, float f2) {
        return c(iMProductWithAnalytics, aVar, aVar2, str, i2, z);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.factory.z
    public final Variation b(IMProductWithAnalytics iMProductWithAnalytics) {
        Object obj;
        Object next;
        List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
        List<Variation> list = variations;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Variation) next).getSpinId(), iMProductWithAnalytics.getFrontSpinId()));
        Variation variation = (Variation) next;
        if (variation != null) {
            return variation;
        }
        for (Object obj2 : list) {
            if (((Variation) obj2).isListingVariant()) {
                obj = obj2;
                break;
            }
        }
        Variation variation2 = (Variation) obj;
        return variation2 == null ? (Variation) CollectionsKt.firstOrNull(variations) : variation2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:129:0x0200  */
    /* JADX WARN: Code duplicated, block: B:130:0x0203  */
    /* JADX WARN: Code duplicated, block: B:131:0x0206  */
    /* JADX WARN: Code duplicated, block: B:135:0x0224  */
    /* JADX WARN: Code duplicated, block: B:142:0x023f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0258  */
    /* JADX WARN: Code duplicated, block: B:156:0x0269  */
    /* JADX WARN: Code duplicated, block: B:162:0x029e  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:170:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:184:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:192:0x030c  */
    /* JADX WARN: Code duplicated, block: B:196:0x031f  */
    /* JADX WARN: Code duplicated, block: B:199:0x0342  */
    /* JADX WARN: Code duplicated, block: B:201:0x0345  */
    /* JADX WARN: Code duplicated, block: B:203:0x0348  */
    /* JADX WARN: Code duplicated, block: B:205:0x034b  */
    /* JADX WARN: Code duplicated, block: B:206:0x034e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0352  */
    /* JADX WARN: Code duplicated, block: B:209:0x0355  */
    /* JADX WARN: Code duplicated, block: B:210:0x0358  */
    /* JADX WARN: Code duplicated, block: B:222:0x037d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0381  */
    /* JADX WARN: Code duplicated, block: B:225:0x0388  */
    /* JADX WARN: Code duplicated, block: B:228:0x0390  */
    /* JADX WARN: Code duplicated, block: B:229:0x039f  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:238:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:241:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:255:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:259:0x0407  */
    /* JADX WARN: Code duplicated, block: B:261:0x040f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0414  */
    /* JADX WARN: Code duplicated, block: B:264:0x0418  */
    /* JADX WARN: Code duplicated, block: B:269:0x042f  */
    /* JADX WARN: Code duplicated, block: B:275:0x0447  */
    /* JADX WARN: Code duplicated, block: B:284:0x046c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0474  */
    /* JADX WARN: Code duplicated, block: B:293:0x0491 A[PHI: r0
  0x0491: PHI (r0v54 java.util.List) = (r0v251 java.util.List), (r0v252 java.util.List), (r0v253 java.util.List) binds: [B:273:0x0444, B:292:0x0484, B:283:0x045e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:295:0x0497  */
    /* JADX WARN: Code duplicated, block: B:298:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:299:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:302:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:306:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:308:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:309:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:311:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:312:0x04db  */
    /* JADX WARN: Code duplicated, block: B:314:0x04df  */
    /* JADX WARN: Code duplicated, block: B:335:0x051a  */
    /* JADX WARN: Code duplicated, block: B:337:0x051f  */
    /* JADX WARN: Code duplicated, block: B:341:0x052d  */
    /* JADX WARN: Code duplicated, block: B:343:0x0532  */
    /* JADX WARN: Code duplicated, block: B:344:0x0537  */
    /* JADX WARN: Code duplicated, block: B:349:0x054f  */
    /* JADX WARN: Code duplicated, block: B:351:0x0557  */
    /* JADX WARN: Code duplicated, block: B:353:0x055a  */
    /* JADX WARN: Code duplicated, block: B:354:0x055f  */
    /* JADX WARN: Code duplicated, block: B:356:0x0562  */
    /* JADX WARN: Code duplicated, block: B:360:0x0575  */
    /* JADX WARN: Code duplicated, block: B:363:0x058e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0591  */
    /* JADX WARN: Code duplicated, block: B:367:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:369:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:372:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:373:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:375:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:377:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:381:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:382:0x0603  */
    /* JADX WARN: Code duplicated, block: B:387:0x061d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:388:0x061f  */
    /* JADX WARN: Code duplicated, block: B:406:0x066a  */
    /* JADX WARN: Code duplicated, block: B:408:0x0670  */
    /* JADX WARN: Code duplicated, block: B:410:0x067e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0691  */
    /* JADX WARN: Code duplicated, block: B:417:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:419:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:420:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:426:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:427:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:430:0x0705  */
    /* JADX WARN: Code duplicated, block: B:432:0x0708  */
    /* JADX WARN: Code duplicated, block: B:433:0x0714  */
    /* JADX WARN: Code duplicated, block: B:435:0x0718  */
    /* JADX WARN: Code duplicated, block: B:437:0x071d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:438:0x071f  */
    /* JADX WARN: Code duplicated, block: B:439:0x0722 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:440:0x0724  */
    /* JADX WARN: Code duplicated, block: B:441:0x0727  */
    /* JADX WARN: Code duplicated, block: B:443:0x072c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:447:0x0734  */
    /* JADX WARN: Code duplicated, block: B:449:0x0738  */
    /* JADX WARN: Code duplicated, block: B:450:0x073f  */
    /* JADX WARN: Code duplicated, block: B:453:0x0746 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:454:0x0748  */
    /* JADX WARN: Code duplicated, block: B:455:0x074f  */
    /* JADX WARN: Code duplicated, block: B:458:0x0757  */
    /* JADX WARN: Code duplicated, block: B:460:0x075c  */
    /* JADX WARN: Code duplicated, block: B:462:0x0761  */
    /* JADX WARN: Code duplicated, block: B:464:0x0766  */
    /* JADX WARN: Code duplicated, block: B:465:0x076b  */
    /* JADX WARN: Code duplicated, block: B:467:0x076e  */
    /* JADX WARN: Code duplicated, block: B:472:0x077c  */
    /* JADX WARN: Code duplicated, block: B:473:0x077e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:474:0x0780  */
    /* JADX WARN: Code duplicated, block: B:476:0x0787 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:479:0x078f  */
    /* JADX WARN: Code duplicated, block: B:480:0x0791 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:490:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:492:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:494:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:496:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:499:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:501:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:503:0x07d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:507:0x07df  */
    /* JADX WARN: Code duplicated, block: B:509:0x07e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:513:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:515:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:516:0x0811  */
    /* JADX WARN: Code duplicated, block: B:518:0x0815  */
    /* JADX WARN: Code duplicated, block: B:519:0x0826  */
    /* JADX WARN: Code duplicated, block: B:522:0x0832  */
    /* JADX WARN: Code duplicated, block: B:525:0x083e  */
    /* JADX WARN: Code duplicated, block: B:528:0x0848  */
    /* JADX WARN: Code duplicated, block: B:537:0x0875  */
    /* JADX WARN: Code duplicated, block: B:540:0x0882  */
    /* JADX WARN: Code duplicated, block: B:543:0x088f  */
    /* JADX WARN: Code duplicated, block: B:544:0x0892  */
    /* JADX WARN: Code duplicated, block: B:547:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:561:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:564:0x0902  */
    /* JADX WARN: Code duplicated, block: B:571:0x0917  */
    /* JADX WARN: Code duplicated, block: B:574:0x091f  */
    /* JADX WARN: Code duplicated, block: B:581:0x0934  */
    /* JADX WARN: Code duplicated, block: B:600:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0429 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x05d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x083b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0842 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x06ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x068b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:? A[LOOP:8: B:185:0x02e9->B:629:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x011e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:82:0x0149  */
    /* JADX WARN: Code duplicated, block: B:83:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0156  */
    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:91:0x0169  */
    /* JADX WARN: Code duplicated, block: B:94:0x016f  */
    /* JADX WARN: Code duplicated, block: B:95:0x017a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x0183  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v112, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v170 */
    /* JADX WARN: Type inference failed for: r0v171, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v183, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v216 */
    /* JADX WARN: Type inference failed for: r0v219 */
    /* JADX WARN: Type inference failed for: r0v220, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v242 */
    /* JADX WARN: Type inference failed for: r0v243 */
    /* JADX WARN: Type inference failed for: r0v244 */
    /* JADX WARN: Type inference failed for: r0v245 */
    /* JADX WARN: Type inference failed for: r0v246 */
    /* JADX WARN: Type inference failed for: r0v247 */
    /* JADX WARN: Type inference failed for: r0v248 */
    /* JADX WARN: Type inference failed for: r0v249 */
    /* JADX WARN: Type inference failed for: r0v250 */
    /* JADX WARN: Type inference failed for: r0v254 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r15v7, types: [in.swiggy.android.commonsui.utils.dls.a] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4Classifier] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.s] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.n] */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0] */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r35v0 */
    /* JADX WARN: Type inference failed for: r35v1, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r35v4 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r36v5 */
    /* JADX WARN: Type inference failed for: r36v6, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.p] */
    /* JADX WARN: Type inference failed for: r36v7 */
    /* JADX WARN: Type inference failed for: r36v8 */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r37v8 */
    /* JADX WARN: Type inference failed for: r40v4 */
    /* JADX WARN: Type inference failed for: r40v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r40v6 */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r41v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r41v6 */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r47v0 */
    /* JADX WARN: Type inference failed for: r47v1, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.r] */
    /* JADX WARN: Type inference failed for: r47v3 */
    /* JADX WARN: Type inference failed for: r48v0 */
    /* JADX WARN: Type inference failed for: r48v1, types: [in.swiggy.android.widget.grid.open.item.v4.compose.kit.v] */
    /* JADX WARN: Type inference failed for: r48v2 */
    /* JADX WARN: Type inference failed for: r9v28, types: [in.swiggy.android.commonsui.view.fonts.DlsFontV2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final in.swiggy.android.widget.grid.open.item.v4.compose.kit.k c(IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str, int i2, boolean z) {
        Object next;
        q qVar;
        Badge badgePrevious;
        double d2;
        SalePrice salePrice;
        in.swiggy.dls.im.componentkit.items.a0 a0VarB;
        boolean z2;
        boolean z3;
        InstamartProductRating instamartProductRating;
        InstamartProductRating instamartProductRating2;
        String str2;
        String str3;
        ?? r15;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar;
        String strB;
        String str4;
        BackgroundGradient imageBackground;
        ArrayList arrayList;
        OpenItemV4GradientDirection openItemV4GradientDirection;
        ?? sVar;
        Object failure;
        Integer num;
        ?? r30;
        List<Badge> badges;
        Iterator it;
        boolean z4;
        boolean zIsWishListed;
        boolean zT;
        ?? r0;
        int i3;
        ?? r1;
        ?? r35;
        ?? itemRatingCount;
        VariantSla sla;
        ?? M;
        ?? r37;
        ?? backgroundColor;
        ?? itemRatingColor;
        List<DefaultTag> defaultTag;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean zIsEmpty;
        List listS0;
        List<DefaultTag> defaultTag2;
        DefaultTag defaultTag3;
        Object icon;
        boolean zT2;
        ?? r10;
        ?? B;
        ?? textStyle;
        TextStyleV2 textStyleV2;
        TextColor textColorC;
        String backgroundColor2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.l lVar;
        Object failure2;
        DlsFontV2 dlsFontV2B0;
        ListingVariantInfo listingVariantInfo;
        List<ListingVariantOption> options;
        ArrayList arrayList4;
        Iterator it2;
        InstamartProduct instamartProduct;
        Variation variation;
        FlashSalePrice flashSalePrice;
        MaxSaverPrice maxSaverPrice;
        List<OfferHighlights> offerHighlights;
        List<OfferHighlights> offerHighlights2;
        ArrayList arrayList5;
        String str5;
        ?? r2;
        String text;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.u uVar;
        List<OfferHighlights> list;
        ?? arrayList6;
        String strI;
        String str6;
        double actual;
        ?? ValueOf;
        String strI2;
        OpenItemV4ActualPricePosition openItemV4ActualPricePosition;
        boolean z5;
        ?? ValueOf2;
        TextStyleV2 textStyleV2E;
        TextColor textColor;
        String unitLevelPrice;
        String pricePerUnit;
        boolean z6;
        String str7;
        TextColor textColor2;
        float f2;
        ?? rVar;
        ?? vVar;
        List<Variation> variations;
        Iterator it3;
        SalePrice salePrice2;
        boolean z7;
        boolean z8;
        boolean z9;
        List<OfferCallout> offerCallout;
        ?? r36;
        SwitchStyleAttributes switchStyleAttributes;
        ?? r40;
        SwitchStyleAttributes switchStyleAttributes2;
        ?? r41;
        String offerPriceColor;
        Integer numE0;
        String borderColor;
        Integer numE1;
        OfferCallout offerCallout2;
        Object pVar;
        String string;
        ?? ValueOf3;
        ListingVariantOption listingVariantOption;
        String string2;
        InstamartProduct instamartProduct2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.b0 b0Var;
        ListingVariantInfo listingVariantInfo2;
        ListingVariantDisplayStyle displayStyle;
        Integer numD;
        List<String> aiAttributeTags;
        List<String> attributeTags;
        Object labels;
        String itemRating;
        Icon icon2;
        ?? r31;
        ?? r32;
        ?? r3;
        Object nVar;
        ?? B2;
        int i4;
        OpenItemV4BadgeType openItemV4BadgeType;
        String creativeId;
        ViewStyling style;
        ViewStyling style2;
        String itemRating2;
        float fFloatValue;
        Float fG;
        FlashSalePrice flashSalePrice2;
        MediaItem mediaItem;
        aVar2.getClass();
        InstamartProduct item = iMProductWithAnalytics.getItem();
        Variation variationB = b(iMProductWithAnalytics);
        if (variationB == null) {
            return null;
        }
        boolean z10 = item.isAvailable() && item.getInStock() && variationB.getInStock();
        Iterator it4 = variationB.getMediaItems().iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            mediaItem = (MediaItem) next;
            if (mediaItem.getType() == 1) {
                break;
            }
        } while (mediaItem.getType() != 2);
        MediaItem mediaItem2 = (MediaItem) next;
        if (mediaItem2 == null) {
            String str8 = (String) CollectionsKt.firstOrNull(variationB.getImages());
            if (str8 == null) {
                str8 = "";
            }
            qVar = new q(str8, OpenItemV4MediaType.IMAGE, !StringsKt.T(str8), null);
        } else if (mediaItem2.getType() == 2) {
            String thumbnailId = mediaItem2.getThumbnailId();
            OpenItemV4MediaType openItemV4MediaType = OpenItemV4MediaType.VIDEO_THUMBNAIL;
            String id = mediaItem2.getId();
            if (StringsKt.T(id)) {
                id = null;
            }
            qVar = new q(thumbnailId, openItemV4MediaType, true, id);
        } else {
            qVar = new q(mediaItem2.getId(), OpenItemV4MediaType.IMAGE, !StringsKt.T(mediaItem2.getId()), null);
        }
        List<Badge> badges2 = item.getBadges();
        ListIterator<Badge> listIterator = badges2.listIterator(badges2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                badgePrevious = null;
                break;
            }
            badgePrevious = listIterator.previous();
            Badge badge = badgePrevious;
            if (badge.getBadgeType() != BadgeType.BADGE_TYPE_INVALID && badge.getBadgeType() != BadgeType.BADGE_TYPE_AD) {
                break;
            }
        }
        Badge badge2 = badgePrevious;
        SalePrice salePrice3 = variationB.getPrice().getSalePrice();
        if (salePrice3 != null && salePrice3.getPriceType() == SalePriceType.SALE_PRICE_TYPE_ITEM_PASS && salePrice3.getOfferPrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = 0.0d;
            salePrice = ((int) salePrice3.getOfferPrice()) < ((int) variationB.getPrice().getDiscounted()) ? salePrice3 : null;
            a0VarB = in.swiggy.android.imCart.utils.a.b(variationB, z, true);
            if (a0VarB != null || !a0VarB.f83756h || (flashSalePrice2 = variationB.getPrice().getFlashSalePrice()) == null || i2 > flashSalePrice2.getRedemptionUnits()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (a0VarB != null || a0VarB.f83756h) {
                z3 = false;
            } else {
                z3 = true;
            }
            instamartProductRating = variationB.getInstamartProductRating();
            if (instamartProductRating == null) {
                instamartProductRating2 = null;
            } else {
                itemRating2 = instamartProductRating.getItemRating();
                if (itemRating2 != null || (fG = kotlin.text.w.g(itemRating2)) == null) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = fG.floatValue();
                }
                if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    instamartProductRating2 = instamartProductRating;
                } else {
                    instamartProductRating2 = null;
                }
            }
            String uniqueItemId = item.getUniqueItemId();
            double d3 = d2;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            String strO = androidx.camera.camera2.internal.l.o(uniqueItemId, str2);
            str3 = qVar.f72556a;
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            r15 = this.f72561a;
            if (str3 != null) {
                kVar = null;
                strB = r15.b(376, 320, str3);
            } else {
                kVar = null;
                strB = null;
            }
            if (strB == null) {
                str4 = "";
            } else {
                str4 = strB;
            }
            String displayName = item.getDisplayName();
            imageBackground = item.getImageBackground();
            if (imageBackground == null) {
                sVar = kVar;
            } else {
                List<String> colors = imageBackground.getColors();
                arrayList = new ArrayList();
                for (String str9 : colors) {
                    try {
                        kotlin.k kVar2 = Result.b;
                        failure = Integer.valueOf(Color.parseColor(str9));
                    } catch (Throwable th) {
                        kotlin.k kVar3 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = kVar;
                    }
                    num = (Integer) failure;
                    if (num != null) {
                        arrayList.add(num);
                    }
                }
                if (arrayList.isEmpty()) {
                    sVar = kVar;
                } else {
                    kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0(arrayList);
                    switch (r.f72560c[imageBackground.getGradientDirection().ordinal()]) {
                        case 1:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.TOP_BOTTOM;
                            break;
                        case 2:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.BOTTOM_TOP;
                            break;
                        case 3:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.LEFT_RIGHT;
                            break;
                        case 4:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.RIGHT_LEFT;
                            break;
                        case 5:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.TOP_LEFT_BOTTOM_RIGHT;
                            break;
                        case 6:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.BOTTOM_RIGHT_TOP_LEFT;
                            break;
                        case 7:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.BOTTOM_LEFT_TOP_RIGHT;
                            break;
                        case 8:
                            openItemV4GradientDirection = OpenItemV4GradientDirection.TOP_RIGHT_BOTTOM_LEFT;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return kVar;
                    }
                    sVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.s(bVarJ0, openItemV4GradientDirection);
                }
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.t(str4, displayName, qVar.f72557c, qVar.b, (in.swiggy.android.widget.grid.open.item.v4.compose.kit.s) sVar, (String) null, qVar.f72558d, 160);
            if (badge2 != null) {
                icon2 = badge2.getIcon();
                if (icon2 != null || (style2 = icon2.getStyle()) == null) {
                    r31 = kVar;
                } else {
                    float width = style2.getWidth();
                    Float fValueOf = Float.valueOf(width);
                    if (width > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        r31 = fValueOf;
                    } else {
                        r31 = kVar;
                    }
                }
                if (icon2 != null || (style = icon2.getStyle()) == null) {
                    r32 = kVar;
                } else {
                    float height = style.getHeight();
                    Float fValueOf2 = Float.valueOf(height);
                    if (height > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        r32 = fValueOf2;
                    } else {
                        r32 = kVar;
                    }
                }
                if (icon2 != null || (creativeId = icon2.getCreativeId()) == null) {
                    r3 = kVar;
                } else {
                    boolean zT3 = StringsKt.T(creativeId);
                    r3 = creativeId;
                    if (zT3) {
                        r3 = kVar;
                    }
                }
                String text2 = badge2.getText();
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(badge2.getTextColor(), "text_color_highest_emphasis_inverse");
                Integer numD2 = d(badge2.getBackgroundColor());
                if (r3 != 0 || r31 == 0 || r32 == 0) {
                    B2 = kVar;
                } else {
                    B2 = r15.b((int) (r32.floatValue() * 2.0f), (int) (r31.floatValue() * 2.0f), r3);
                }
                i4 = r.f72559a[badge2.getBadgeType().ordinal()];
                if (i4 != 1) {
                    openItemV4BadgeType = OpenItemV4BadgeType.HANDPICKED;
                } else if (i4 != 2) {
                    openItemV4BadgeType = OpenItemV4BadgeType.OTHER;
                } else {
                    openItemV4BadgeType = OpenItemV4BadgeType.GOURMET;
                }
                nVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.n(text2, textColorC2, numD2, B2, r31, r32, openItemV4BadgeType);
                if (B2 == 0 && StringsKt.T(text2)) {
                    nVar = kVar;
                }
                r30 = nVar;
            } else {
                r30 = kVar;
            }
            badges = item.getBadges();
            if ((badges instanceof Collection) || !badges.isEmpty()) {
                it = badges.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z4 = false;
                    } else if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                        z4 = true;
                    }
                }
            } else {
                z4 = false;
            }
            zIsWishListed = variationB.isWishListed();
            if ((1 & 2) != 0) {
                zIsWishListed = false;
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.q(true, zIsWishListed);
            String availabilityMessage = variationB.getSlotInfo().getAvailabilityMessage();
            zT = StringsKt.T(availabilityMessage);
            r0 = availabilityMessage;
            if (zT) {
                r0 = kVar;
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.m(z10, r0);
            String displayName2 = item.getDisplayName();
            boolean zIsRxRequired = variationB.isRxRequired();
            boolean zIsKycRequired = variationB.isKycRequired();
            i3 = r.b[variationB.getVegClassifier().ordinal()];
            if (i3 != 1) {
                r1 = OpenItemV4Classifier.VEG;
            } else if (i3 != 2) {
                r1 = OpenItemV4Classifier.NON_VEG;
            } else if (i3 != 3) {
                r1 = OpenItemV4Classifier.EGG;
            } else {
                if (i3 == 4) {
                    androidx.work.impl.model.p.j();
                    return kVar;
                }
                r1 = kVar;
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.z(displayName2, zIsRxRequired, zIsKycRequired, r1);
            if (instamartProductRating2 != null || (itemRating = instamartProductRating2.getItemRating()) == null) {
                r35 = kVar;
            } else {
                Float fG2 = kotlin.text.w.g(itemRating);
                if (fG2 != null) {
                    NumberFormat numberInstance = NumberFormat.getNumberInstance();
                    numberInstance.getClass();
                    String str10 = numberInstance.format(fG2);
                    if (str10 != null) {
                        itemRating = str10;
                    }
                }
                r35 = itemRating;
            }
            if (instamartProductRating2 != null) {
                itemRatingCount = instamartProductRating2.getItemRatingCount();
            } else {
                itemRatingCount = kVar;
            }
            sla = variationB.getSla();
            if (sla != null) {
                M = defpackage.w.m(sla.getValue(), " ", sla.getUnit());
            } else {
                M = kVar;
            }
            if (M != 0 || StringsKt.T(M)) {
                r37 = kVar;
            } else {
                r37 = M;
            }
            if (instamartProductRating2 != null) {
                backgroundColor = instamartProductRating2.getBackgroundColor();
            } else {
                backgroundColor = kVar;
            }
            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(backgroundColor, "color_positive");
            if (instamartProductRating2 != null) {
                itemRatingColor = instamartProductRating2.getItemRatingColor();
            } else {
                itemRatingColor = kVar;
            }
            TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(itemRatingColor, "text_color_high_emphasis");
            TextColor textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            ?? a0Var = ((r35 != 0 || StringsKt.T(r35)) && (r37 == 0 || StringsKt.T(r37))) ? kVar : new in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0(r35, itemRatingCount, r37, textColorC3, textColorC4, textColor3, textColor3, true);
            defaultTag = variationB.getDefaultTag();
            if (defaultTag == null) {
                defaultTag = EmptyList.f87280a;
            }
            arrayList2 = new ArrayList();
            for (DefaultTag defaultTag4 : defaultTag) {
                if (defaultTag4 != null) {
                    labels = defaultTag4.getLabels();
                } else {
                    labels = kVar;
                }
                if (labels == null) {
                    labels = EmptyList.f87280a;
                }
                kotlin.collections.f0.u((Iterable) labels, arrayList2);
            }
            arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (!StringsKt.T((String) obj)) {
                    arrayList3.add(obj);
                }
            }
            zIsEmpty = arrayList3.isEmpty();
            listS0 = arrayList3;
            if (zIsEmpty) {
                aiAttributeTags = variationB.getAiAttributeTags();
                if (aiAttributeTags != null || aiAttributeTags.isEmpty()) {
                    attributeTags = variationB.getAttributeTags();
                    if (attributeTags != null || attributeTags.isEmpty()) {
                        lVar = null;
                    } else {
                        List<String> attributeTags2 = variationB.getAttributeTags();
                        if (attributeTags2 == null) {
                            attributeTags2 = EmptyList.f87280a;
                        }
                        listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(21), attributeTags2);
                    }
                } else {
                    List<String> aiAttributeTags2 = variationB.getAiAttributeTags();
                    if (aiAttributeTags2 == null) {
                        aiAttributeTags2 = EmptyList.f87280a;
                    }
                    listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(20), aiAttributeTags2);
                }
                defaultTag2 = variationB.getDefaultTag();
                if (defaultTag2 == null) {
                    defaultTag2 = EmptyList.f87280a;
                }
                defaultTag3 = (DefaultTag) CollectionsKt.firstOrNull(defaultTag2);
                if (defaultTag3 != null) {
                    icon = defaultTag3.getIcon();
                } else {
                    icon = kVar;
                }
                ?? r11 = icon != null ? icon : "";
                String strB0 = CollectionsKt.b0(listS0, " • ", null, null, null, 62);
                zT2 = StringsKt.T(r11);
                r10 = r11;
                if (zT2) {
                    r10 = kVar;
                }
                if (r10 != 0) {
                    B = r15.b(32, 32, r10);
                } else {
                    B = kVar;
                }
                if (defaultTag3 != null) {
                    textStyle = defaultTag3.getTextStyle();
                } else {
                    textStyle = kVar;
                }
                if (textStyle != 0 || StringsKt.T(textStyle)) {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                } else {
                    try {
                        kotlin.k kVar4 = Result.b;
                        LabelFont.INSTANCE.getClass();
                        LabelFont labelFontA = LabelFont.Companion.a(textStyle);
                        failure2 = (labelFontA == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, kVar)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                    } catch (Throwable th2) {
                        kotlin.k kVar5 = Result.b;
                        failure2 = new Result.Failure(th2);
                    }
                    if (failure2 instanceof Result.Failure) {
                        failure2 = null;
                    }
                    textStyleV2 = (TextStyleV2) failure2;
                    if (textStyleV2 == null) {
                        textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                    }
                }
                TextStyleV2 textStyleV3 = textStyleV2;
                if (defaultTag3 != null || (textColorC = in.swiggy.android.dlsutils.e.c(defaultTag3.getTextColor(), "text_color_high_emphasis")) == null) {
                    textColorC = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor4 = textColorC;
                if (defaultTag3 != null) {
                    backgroundColor2 = defaultTag3.getBackgroundColor();
                } else {
                    backgroundColor2 = null;
                }
                lVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.l(strB0, B, textStyleV3, textColor4, d(backgroundColor2), variationB.isSwitchItem());
            } else {
                defaultTag2 = variationB.getDefaultTag();
                if (defaultTag2 == null) {
                    defaultTag2 = EmptyList.f87280a;
                }
                defaultTag3 = (DefaultTag) CollectionsKt.firstOrNull(defaultTag2);
                if (defaultTag3 != null) {
                    icon = defaultTag3.getIcon();
                } else {
                    icon = kVar;
                }
                if (icon != null) {
                }
                String strB1 = CollectionsKt.b0(listS0, " • ", null, null, null, 62);
                zT2 = StringsKt.T(r11);
                r10 = r11;
                if (zT2) {
                    r10 = kVar;
                }
                if (r10 != 0) {
                    B = r15.b(32, 32, r10);
                } else {
                    B = kVar;
                }
                if (defaultTag3 != null) {
                    textStyle = defaultTag3.getTextStyle();
                } else {
                    textStyle = kVar;
                }
                if (textStyle != 0) {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV4 = textStyleV2;
                if (defaultTag3 != null) {
                    textColorC = TextColor.TEXT_COLOR_MED_EMPHASIS;
                } else {
                    textColorC = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor5 = textColorC;
                if (defaultTag3 != null) {
                    backgroundColor2 = defaultTag3.getBackgroundColor();
                } else {
                    backgroundColor2 = null;
                }
                lVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.l(strB1, B, textStyleV4, textColor5, d(backgroundColor2), variationB.isSwitchItem());
            }
            listingVariantInfo = item.getListingVariantInfo();
            if (listingVariantInfo == null) {
                options = null;
            } else {
                if (listingVariantInfo.getDisplayStyle() == ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID) {
                    listingVariantInfo = null;
                }
                if (listingVariantInfo != null) {
                    options = listingVariantInfo.getOptions();
                } else {
                    options = null;
                }
            }
            if (options == null) {
                options = EmptyList.f87280a;
            }
            arrayList4 = new ArrayList();
            it2 = options.iterator();
            while (it2.hasNext()) {
                listingVariantOption = (ListingVariantOption) it2.next();
                string2 = StringsKt.u0(listingVariantOption.getValue()).toString();
                if (string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 != null) {
                    String id2 = listingVariantOption.getId();
                    instamartProduct2 = item;
                    boolean zE = Intrinsics.e(listingVariantOption.getId(), variationB.getSpinId());
                    listingVariantInfo2 = instamartProduct2.getListingVariantInfo();
                    if (listingVariantInfo2 != null) {
                        displayStyle = listingVariantInfo2.getDisplayStyle();
                    } else {
                        displayStyle = null;
                    }
                    if (displayStyle == ListingVariantDisplayStyle.DISPLAY_STYLE_SWATCH) {
                        numD = d(string2);
                    } else {
                        numD = null;
                    }
                    b0Var = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.b0(id2, string2, zE, numD);
                } else {
                    instamartProduct2 = item;
                    b0Var = null;
                }
                if (b0Var != null) {
                    arrayList4.add(b0Var);
                }
                it2 = it2;
                item = instamartProduct2;
                variationB = variationB;
            }
            instamartProduct = item;
            variation = variationB;
            kotlinx.collections.immutable.b bVarJ1 = org.slf4j.helpers.g.j0(CollectionsKt.s0(new in.swiggy.android.feature.address.a(19), arrayList4));
            flashSalePrice = variation.getPrice().getFlashSalePrice();
            maxSaverPrice = variation.getPrice().getMaxSaverPrice();
            if (maxSaverPrice != null) {
                offerHighlights = maxSaverPrice.getOfferHighlights();
            } else {
                offerHighlights = null;
            }
            if (flashSalePrice != null || z2) {
                if (z || (list = offerHighlights) == null || list.isEmpty()) {
                    if (salePrice != null || (offerHighlights2 = salePrice.getOfferHighlights()) == null) {
                        offerHighlights2 = variation.getPrice().getOffer().getOfferHighlights();
                    }
                    if (offerHighlights2 == null) {
                        offerHighlights2 = EmptyList.f87280a;
                    }
                    arrayList5 = new ArrayList();
                    for (OfferHighlights offerHighlights3 : offerHighlights2) {
                        text = offerHighlights3.getText();
                        if (StringsKt.T(text)) {
                            text = null;
                        }
                        if (text != null) {
                            uVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.u(in.swiggy.android.dlsutils.e.c(offerHighlights3.getTextColor(), "text_color_high_emphasis"), TextStyleV2.OVERLINE_NEUTRAL_BOLD, text, null);
                        } else {
                            uVar = null;
                        }
                        if (uVar != null) {
                            arrayList5.add(uVar);
                        }
                    }
                    str5 = null;
                    r2 = arrayList5;
                } else {
                    arrayList6 = new ArrayList();
                    for (OfferHighlights offerHighlights4 : offerHighlights) {
                        String text3 = offerHighlights4.getText();
                        if (StringsKt.T(text3)) {
                            text3 = null;
                        }
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.u uVar2 = text3 != null ? new in.swiggy.android.widget.grid.open.item.v4.compose.kit.u(in.swiggy.android.dlsutils.e.c(offerHighlights4.getTextColor(), "text_color_high_emphasis"), TextStyleV2.OVERLINE_NEUTRAL_BOLD, text3, null) : null;
                        if (uVar2 != null) {
                            arrayList6.add(uVar2);
                        }
                    }
                }
                kotlinx.collections.immutable.b bVarJ2 = org.slf4j.helpers.g.j0(CollectionsKt.w0(CollectionsKt.O((Iterable) r2), 2));
                strI = androidx.camera.camera2.internal.l.i((int) variation.getPrice().getDiscounted(), "₹");
                if (z2) {
                    str6 = str5;
                } else {
                    str6 = strI;
                }
                actual = variation.getPrice().getActual();
                ValueOf = Double.valueOf(actual);
                if (((int) actual) == ((int) variation.getPrice().getDiscounted())) {
                    ValueOf = str5;
                }
                if (ValueOf != 0) {
                    strI2 = androidx.camera.camera2.internal.l.i((int) ValueOf.doubleValue(), "₹");
                } else {
                    strI2 = str5;
                }
                if (salePrice != null) {
                    openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.BELOW;
                } else if (z2) {
                    openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.LEADING;
                } else if (a0VarB != null) {
                    openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.BELOW;
                } else {
                    openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.INLINE;
                }
                OpenItemV4ActualPricePosition openItemV4ActualPricePosition2 = openItemV4ActualPricePosition;
                if (salePrice == null || (z3 && z)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (a0VarB != null) {
                    ValueOf2 = Integer.valueOf(a0VarB.f83750a);
                } else {
                    ValueOf2 = str5;
                }
                TextStyleV2 textStyleV2E2 = e(ValueOf2);
                if (z2) {
                    if (a0VarB != null) {
                        ValueOf3 = Integer.valueOf(a0VarB.f83750a);
                    } else {
                        ValueOf3 = str5;
                    }
                    textStyleV2E = e(ValueOf3);
                } else {
                    textStyleV2E = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV5 = textStyleV2E;
                if (z2) {
                    textColor = TextColor.TEXT_COLOR_DISABLED;
                } else {
                    textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                TextColor textColor6 = textColor;
                if (salePrice != null) {
                    unitLevelPrice = salePrice.getUnitLevelPrice();
                } else {
                    unitLevelPrice = str5;
                }
                if (unitLevelPrice != null || StringsKt.T(unitLevelPrice)) {
                    if (a0VarB != null) {
                        pricePerUnit = a0VarB.f83759k;
                        if (a0VarB.f83756h || pricePerUnit == null || StringsKt.T(pricePerUnit)) {
                            if (z3 || !z) {
                                pricePerUnit = variation.getPrice().getPricePerUnit();
                            } else {
                                String str11 = a0VarB != null ? a0VarB.f83759k : str5;
                                if (str11 == null || StringsKt.T(str11)) {
                                    pricePerUnit = variation.getPrice().getPricePerUnit();
                                } else if (a0VarB != null) {
                                    pricePerUnit = a0VarB.f83759k;
                                } else {
                                    pricePerUnit = str5;
                                }
                            }
                        }
                    } else if (z3) {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    } else {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    }
                } else if (salePrice != null) {
                    pricePerUnit = salePrice.getUnitLevelPrice();
                } else {
                    pricePerUnit = str5;
                }
                if (pricePerUnit != null || StringsKt.T(pricePerUnit)) {
                    pricePerUnit = str5;
                }
                if (pricePerUnit != null) {
                    string = StringsKt.u0(pricePerUnit).toString();
                    z6 = false;
                    if (!kotlin.text.x.x(string, "₹", false)) {
                        string = "₹".concat(string);
                    }
                    str7 = string;
                } else {
                    z6 = false;
                    str7 = str5;
                }
                if (!z3 && z && salePrice == null) {
                    textColor2 = TextColor.MAX_SAVER_PRIMARY;
                } else {
                    textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                TextColor textColor7 = textColor2;
                if (!z3 && z && salePrice == null) {
                    f2 = 0.6f;
                } else {
                    f2 = 1.0f;
                }
                float f3 = f2;
                if (a0VarB != null) {
                    rVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.r(a0VarB.f83750a, a0VarB.b, a0VarB.f83752d, a0VarB.f83753e, a0VarB.f83756h, a0VarB.f83757i);
                } else {
                    rVar = str5;
                }
                if (salePrice != null) {
                    vVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.v((int) salePrice.getOfferPrice(), variation.getInStock());
                } else {
                    vVar = str5;
                }
                variations = instamartProduct.getVariations();
                if ((variations instanceof Collection) || !variations.isEmpty()) {
                    it3 = variations.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            salePrice2 = ((Variation) it3.next()).getPrice().getSalePrice();
                            if (salePrice2 == null && salePrice2.getPriceType() == SalePriceType.SALE_PRICE_TYPE_ITEM_PASS && salePrice2.getOfferPrice() > d3) {
                                z7 = true;
                            }
                        } else {
                            z7 = z6;
                        }
                    }
                } else {
                    z7 = z6;
                }
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.y(str6, strI2, str7, openItemV4ActualPricePosition2, z5, textStyleV2E2, textStyleV5, textColor6, textColor7, f3, rVar, vVar, z7);
                if (z10 || !variation.getSlotInfo().isAvailable()) {
                    z8 = z6;
                } else {
                    z8 = true;
                }
                if (instamartProduct.getVariations().size() > 1) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.o(0, z8, z9, 0L, "", false);
                offerCallout = variation.getOfferCallout();
                if (offerCallout != null || (offerCallout2 = (OfferCallout) CollectionsKt.firstOrNull(offerCallout)) == null) {
                    r36 = str5;
                } else {
                    String text4 = offerCallout2.getText();
                    String str12 = !StringsKt.T(text4) ? text4 : str5;
                    if (str12 == null) {
                        pVar = str5;
                    } else {
                        String subText = offerCallout2.getSubText();
                        Cta cta = offerCallout2.getCta();
                        pVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.p(str12, subText, cta != null ? cta.getLink() : str5, in.swiggy.android.dlsutils.e.c(offerCallout2.getTextColor(), "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(offerCallout2.getSubTextColor(), "text_color_high_emphasis"));
                    }
                    r36 = pVar;
                }
                String quantityLeftText = variation.getQuantityLeftText();
                String itemId = variation.getItemId();
                boolean zIsSwitchItem = variation.isSwitchItem();
                switchStyleAttributes = variation.getSwitchStyleAttributes();
                if (switchStyleAttributes != null || (borderColor = switchStyleAttributes.getBorderColor()) == null || (numE1 = coil3.network.g.e0(borderColor)) == null || !variation.isSwitchItem()) {
                    r40 = str5;
                } else {
                    r40 = numE1;
                }
                switchStyleAttributes2 = variation.getSwitchStyleAttributes();
                if (switchStyleAttributes2 != null || (offerPriceColor = switchStyleAttributes2.getOfferPriceColor()) == null || (numE0 = coil3.network.g.e0(offerPriceColor)) == null || !variation.isSwitchItem()) {
                    r41 = str5;
                } else {
                    r41 = numE0;
                }
                return new in.swiggy.android.widget.grid.open.item.v4.compose.kit.k(strO, tVar, zVar, mVar, yVar, oVar, qVar2, r30, z4, a0Var, lVar, bVarJ1, bVarJ2, r36, quantityLeftText, itemId, zIsSwitchItem, r40, r41, aVar, aVar2);
            }
            arrayList6 = kotlin.collections.z.c(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.u(TextColor.SPECIAL_PRIMARY, TextStyleV2.OVERLINE_NEUTRAL_BOLD, flashSalePrice.getListingDescription(), null));
            str5 = null;
            r2 = arrayList6;
            kotlinx.collections.immutable.b bVarJ3 = org.slf4j.helpers.g.j0(CollectionsKt.w0(CollectionsKt.O((Iterable) r2), 2));
            strI = androidx.camera.camera2.internal.l.i((int) variation.getPrice().getDiscounted(), "₹");
            if (z2) {
                str6 = strI;
            } else {
                str6 = str5;
            }
            actual = variation.getPrice().getActual();
            ValueOf = Double.valueOf(actual);
            if (((int) actual) == ((int) variation.getPrice().getDiscounted())) {
                ValueOf = str5;
            }
            if (ValueOf != 0) {
                strI2 = androidx.camera.camera2.internal.l.i((int) ValueOf.doubleValue(), "₹");
            } else {
                strI2 = str5;
            }
            if (salePrice != null) {
                openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.BELOW;
            } else if (z2) {
                openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.LEADING;
            } else if (a0VarB != null) {
                openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.BELOW;
            } else {
                openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.INLINE;
            }
            OpenItemV4ActualPricePosition openItemV4ActualPricePosition3 = openItemV4ActualPricePosition;
            if (salePrice == null) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (a0VarB != null) {
                ValueOf2 = Integer.valueOf(a0VarB.f83750a);
            } else {
                ValueOf2 = str5;
            }
            TextStyleV2 textStyleV2E3 = e(ValueOf2);
            if (z2) {
                if (a0VarB != null) {
                    ValueOf3 = Integer.valueOf(a0VarB.f83750a);
                } else {
                    ValueOf3 = str5;
                }
                textStyleV2E = e(ValueOf3);
            } else {
                textStyleV2E = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            }
            TextStyleV2 textStyleV6 = textStyleV2E;
            if (z2) {
                textColor = TextColor.TEXT_COLOR_DISABLED;
            } else {
                textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            }
            TextColor textColor8 = textColor;
            if (salePrice != null) {
                unitLevelPrice = salePrice.getUnitLevelPrice();
            } else {
                unitLevelPrice = str5;
            }
            if (unitLevelPrice != null) {
                if (a0VarB != null) {
                    pricePerUnit = a0VarB.f83759k;
                    if (a0VarB.f83756h) {
                        if (z3) {
                            pricePerUnit = variation.getPrice().getPricePerUnit();
                        } else {
                            pricePerUnit = variation.getPrice().getPricePerUnit();
                        }
                    } else if (z3) {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    } else {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    }
                } else if (z3) {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                } else {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                }
            } else if (a0VarB != null) {
                pricePerUnit = a0VarB.f83759k;
                if (a0VarB.f83756h) {
                    if (z3) {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    } else {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    }
                } else if (z3) {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                } else {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                }
            } else if (z3) {
                pricePerUnit = variation.getPrice().getPricePerUnit();
            } else {
                pricePerUnit = variation.getPrice().getPricePerUnit();
            }
            if (pricePerUnit != null) {
                pricePerUnit = str5;
            } else {
                pricePerUnit = str5;
            }
            if (pricePerUnit != null) {
                string = StringsKt.u0(pricePerUnit).toString();
                z6 = false;
                if (!kotlin.text.x.x(string, "₹", false)) {
                    string = "₹".concat(string);
                }
                str7 = string;
            } else {
                z6 = false;
                str7 = str5;
            }
            if (!z3) {
                textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            } else {
                textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            }
            TextColor textColor9 = textColor2;
            if (!z3) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
            }
            float f4 = f2;
            if (a0VarB != null) {
                rVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.r(a0VarB.f83750a, a0VarB.b, a0VarB.f83752d, a0VarB.f83753e, a0VarB.f83756h, a0VarB.f83757i);
            } else {
                rVar = str5;
            }
            if (salePrice != null) {
                vVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.v((int) salePrice.getOfferPrice(), variation.getInStock());
            } else {
                vVar = str5;
            }
            variations = instamartProduct.getVariations();
            if (variations instanceof Collection) {
                it3 = variations.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        salePrice2 = ((Variation) it3.next()).getPrice().getSalePrice();
                        if (salePrice2 == null) {
                        }
                    } else {
                        z7 = z6;
                    }
                }
            } else {
                it3 = variations.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        salePrice2 = ((Variation) it3.next()).getPrice().getSalePrice();
                        if (salePrice2 == null) {
                        }
                    } else {
                        z7 = z6;
                    }
                }
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.y(str6, strI2, str7, openItemV4ActualPricePosition3, z5, textStyleV2E3, textStyleV6, textColor8, textColor9, f4, rVar, vVar, z7);
            if (z10) {
                z8 = z6;
            } else {
                z8 = z6;
            }
            if (instamartProduct.getVariations().size() > 1) {
                z9 = true;
            } else {
                z9 = z6;
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.o(0, z8, z9, 0L, "", false);
            offerCallout = variation.getOfferCallout();
            if (offerCallout != null) {
                r36 = str5;
            } else {
                r36 = str5;
            }
            String quantityLeftText2 = variation.getQuantityLeftText();
            String itemId2 = variation.getItemId();
            boolean zIsSwitchItem2 = variation.isSwitchItem();
            switchStyleAttributes = variation.getSwitchStyleAttributes();
            if (switchStyleAttributes != null) {
                r40 = str5;
            } else {
                r40 = str5;
            }
            switchStyleAttributes2 = variation.getSwitchStyleAttributes();
            if (switchStyleAttributes2 != null) {
                r41 = str5;
            } else {
                r41 = str5;
            }
            return new in.swiggy.android.widget.grid.open.item.v4.compose.kit.k(strO, tVar, zVar, mVar, yVar2, oVar2, qVar2, r30, z4, a0Var, lVar, bVarJ1, bVarJ3, r36, quantityLeftText2, itemId2, zIsSwitchItem2, r40, r41, aVar, aVar2);
        }
        d2 = 0.0d;
        a0VarB = in.swiggy.android.imCart.utils.a.b(variationB, z, true);
        if (a0VarB != null) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (a0VarB != null) {
            z3 = false;
        } else {
            z3 = false;
        }
        instamartProductRating = variationB.getInstamartProductRating();
        if (instamartProductRating == null) {
            instamartProductRating2 = null;
        } else {
            itemRating2 = instamartProductRating.getItemRating();
            if (itemRating2 != null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                instamartProductRating2 = instamartProductRating;
            } else {
                instamartProductRating2 = null;
            }
        }
        String uniqueItemId2 = item.getUniqueItemId();
        double d4 = d2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        String strO2 = androidx.camera.camera2.internal.l.o(uniqueItemId2, str2);
        str3 = qVar.f72556a;
        if (StringsKt.T(str3)) {
            str3 = null;
        }
        r15 = this.f72561a;
        if (str3 != null) {
            kVar = null;
            strB = r15.b(376, 320, str3);
        } else {
            kVar = null;
            strB = null;
        }
        if (strB == null) {
            str4 = "";
        } else {
            str4 = strB;
        }
        String displayName3 = item.getDisplayName();
        imageBackground = item.getImageBackground();
        if (imageBackground == null) {
            sVar = kVar;
        } else {
            List<String> colors2 = imageBackground.getColors();
            arrayList = new ArrayList();
            while (r22.hasNext()) {
                kotlin.k kVar6 = Result.b;
                failure = Integer.valueOf(Color.parseColor(str9));
                if (failure instanceof Result.Failure) {
                    failure = kVar;
                }
                num = (Integer) failure;
                if (num != null) {
                    arrayList.add(num);
                }
            }
            if (arrayList.isEmpty()) {
                sVar = kVar;
            } else {
                kotlinx.collections.immutable.b bVarJ4 = org.slf4j.helpers.g.j0(arrayList);
                switch (r.f72560c[imageBackground.getGradientDirection().ordinal()]) {
                    case 1:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.TOP_BOTTOM;
                        break;
                    case 2:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.BOTTOM_TOP;
                        break;
                    case 3:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.LEFT_RIGHT;
                        break;
                    case 4:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.RIGHT_LEFT;
                        break;
                    case 5:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.TOP_LEFT_BOTTOM_RIGHT;
                        break;
                    case 6:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.BOTTOM_RIGHT_TOP_LEFT;
                        break;
                    case 7:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.BOTTOM_LEFT_TOP_RIGHT;
                        break;
                    case 8:
                        openItemV4GradientDirection = OpenItemV4GradientDirection.TOP_RIGHT_BOTTOM_LEFT;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return kVar;
                }
                sVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.s(bVarJ4, openItemV4GradientDirection);
            }
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.t(str4, displayName3, qVar.f72557c, qVar.b, (in.swiggy.android.widget.grid.open.item.v4.compose.kit.s) sVar, (String) null, qVar.f72558d, 160);
        if (badge2 != null) {
            icon2 = badge2.getIcon();
            if (icon2 != null) {
                r31 = kVar;
            } else {
                r31 = kVar;
            }
            if (icon2 != null) {
                r32 = kVar;
            } else {
                r32 = kVar;
            }
            if (icon2 != null) {
                r3 = kVar;
            } else {
                r3 = kVar;
            }
            String text5 = badge2.getText();
            TextColor textColorC5 = in.swiggy.android.dlsutils.e.c(badge2.getTextColor(), "text_color_highest_emphasis_inverse");
            Integer numD3 = d(badge2.getBackgroundColor());
            if (r3 != 0) {
                B2 = kVar;
            } else {
                B2 = kVar;
            }
            i4 = r.f72559a[badge2.getBadgeType().ordinal()];
            if (i4 != 1) {
                openItemV4BadgeType = OpenItemV4BadgeType.HANDPICKED;
            } else if (i4 != 2) {
                openItemV4BadgeType = OpenItemV4BadgeType.OTHER;
            } else {
                openItemV4BadgeType = OpenItemV4BadgeType.GOURMET;
            }
            nVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.n(text5, textColorC5, numD3, B2, r31, r32, openItemV4BadgeType);
            if (B2 == 0) {
                nVar = kVar;
            }
            r30 = nVar;
        } else {
            r30 = kVar;
        }
        badges = item.getBadges();
        if (badges instanceof Collection) {
            it = badges.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                } else if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                    z4 = true;
                }
            }
        } else {
            it = badges.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                } else if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                    z4 = true;
                }
            }
        }
        zIsWishListed = variationB.isWishListed();
        if ((1 & 2) != 0) {
            zIsWishListed = false;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.q(true, zIsWishListed);
        String availabilityMessage2 = variationB.getSlotInfo().getAvailabilityMessage();
        zT = StringsKt.T(availabilityMessage2);
        r0 = availabilityMessage2;
        if (zT) {
            r0 = kVar;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.m(z10, r0);
        String displayName4 = item.getDisplayName();
        boolean zIsRxRequired2 = variationB.isRxRequired();
        boolean zIsKycRequired2 = variationB.isKycRequired();
        i3 = r.b[variationB.getVegClassifier().ordinal()];
        if (i3 != 1) {
            r1 = OpenItemV4Classifier.VEG;
        } else if (i3 != 2) {
            r1 = OpenItemV4Classifier.NON_VEG;
        } else if (i3 != 3) {
            r1 = OpenItemV4Classifier.EGG;
        } else {
            if (i3 == 4) {
                androidx.work.impl.model.p.j();
                return kVar;
            }
            r1 = kVar;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.z(displayName4, zIsRxRequired2, zIsKycRequired2, r1);
        if (instamartProductRating2 != null) {
            r35 = kVar;
        } else {
            r35 = kVar;
        }
        if (instamartProductRating2 != null) {
            itemRatingCount = instamartProductRating2.getItemRatingCount();
        } else {
            itemRatingCount = kVar;
        }
        sla = variationB.getSla();
        if (sla != null) {
            M = defpackage.w.m(sla.getValue(), " ", sla.getUnit());
        } else {
            M = kVar;
        }
        if (M != 0) {
            r37 = kVar;
        } else {
            r37 = kVar;
        }
        if (instamartProductRating2 != null) {
            backgroundColor = instamartProductRating2.getBackgroundColor();
        } else {
            backgroundColor = kVar;
        }
        TextColor textColorC6 = in.swiggy.android.dlsutils.e.c(backgroundColor, "color_positive");
        if (instamartProductRating2 != null) {
            itemRatingColor = instamartProductRating2.getItemRatingColor();
        } else {
            itemRatingColor = kVar;
        }
        TextColor textColorC7 = in.swiggy.android.dlsutils.e.c(itemRatingColor, "text_color_high_emphasis");
        TextColor textColor10 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        if (r35 != 0) {
        }
        defaultTag = variationB.getDefaultTag();
        if (defaultTag == null) {
            defaultTag = EmptyList.f87280a;
        }
        arrayList2 = new ArrayList();
        while (r0.hasNext()) {
            if (defaultTag4 != null) {
                labels = defaultTag4.getLabels();
            } else {
                labels = kVar;
            }
            if (labels == null) {
                labels = EmptyList.f87280a;
            }
            kotlin.collections.f0.u((Iterable) labels, arrayList2);
        }
        arrayList3 = new ArrayList();
        while (r6.hasNext()) {
            if (!StringsKt.T((String) obj)) {
                arrayList3.add(obj);
            }
        }
        zIsEmpty = arrayList3.isEmpty();
        listS0 = arrayList3;
        if (zIsEmpty) {
            aiAttributeTags = variationB.getAiAttributeTags();
            if (aiAttributeTags != null) {
                attributeTags = variationB.getAttributeTags();
                if (attributeTags != null) {
                }
                lVar = null;
            } else {
                attributeTags = variationB.getAttributeTags();
                if (attributeTags != null) {
                }
                lVar = null;
            }
        } else {
            defaultTag2 = variationB.getDefaultTag();
            if (defaultTag2 == null) {
                defaultTag2 = EmptyList.f87280a;
            }
            defaultTag3 = (DefaultTag) CollectionsKt.firstOrNull(defaultTag2);
            if (defaultTag3 != null) {
                icon = defaultTag3.getIcon();
            } else {
                icon = kVar;
            }
            if (icon != null) {
            }
            String strB2 = CollectionsKt.b0(listS0, " • ", null, null, null, 62);
            zT2 = StringsKt.T(r11);
            r10 = r11;
            if (zT2) {
                r10 = kVar;
            }
            if (r10 != 0) {
                B = r15.b(32, 32, r10);
            } else {
                B = kVar;
            }
            if (defaultTag3 != null) {
                textStyle = defaultTag3.getTextStyle();
            } else {
                textStyle = kVar;
            }
            if (textStyle != 0) {
                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            } else {
                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            }
            TextStyleV2 textStyleV7 = textStyleV2;
            if (defaultTag3 != null) {
                textColorC = TextColor.TEXT_COLOR_MED_EMPHASIS;
            } else {
                textColorC = TextColor.TEXT_COLOR_MED_EMPHASIS;
            }
            TextColor textColor11 = textColorC;
            if (defaultTag3 != null) {
                backgroundColor2 = defaultTag3.getBackgroundColor();
            } else {
                backgroundColor2 = null;
            }
            lVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.l(strB2, B, textStyleV7, textColor11, d(backgroundColor2), variationB.isSwitchItem());
        }
        listingVariantInfo = item.getListingVariantInfo();
        if (listingVariantInfo == null) {
            options = null;
        } else {
            if (listingVariantInfo.getDisplayStyle() == ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID) {
                listingVariantInfo = null;
            }
            if (listingVariantInfo != null) {
                options = listingVariantInfo.getOptions();
            } else {
                options = null;
            }
        }
        if (options == null) {
            options = EmptyList.f87280a;
        }
        arrayList4 = new ArrayList();
        it2 = options.iterator();
        while (it2.hasNext()) {
            listingVariantOption = (ListingVariantOption) it2.next();
            string2 = StringsKt.u0(listingVariantOption.getValue()).toString();
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                String id3 = listingVariantOption.getId();
                instamartProduct2 = item;
                boolean zE2 = Intrinsics.e(listingVariantOption.getId(), variationB.getSpinId());
                listingVariantInfo2 = instamartProduct2.getListingVariantInfo();
                if (listingVariantInfo2 != null) {
                    displayStyle = listingVariantInfo2.getDisplayStyle();
                } else {
                    displayStyle = null;
                }
                if (displayStyle == ListingVariantDisplayStyle.DISPLAY_STYLE_SWATCH) {
                    numD = d(string2);
                } else {
                    numD = null;
                }
                b0Var = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.b0(id3, string2, zE2, numD);
            } else {
                instamartProduct2 = item;
                b0Var = null;
            }
            if (b0Var != null) {
                arrayList4.add(b0Var);
            }
            it2 = it2;
            item = instamartProduct2;
            variationB = variationB;
        }
        instamartProduct = item;
        variation = variationB;
        kotlinx.collections.immutable.b bVarJ5 = org.slf4j.helpers.g.j0(CollectionsKt.s0(new in.swiggy.android.feature.address.a(19), arrayList4));
        flashSalePrice = variation.getPrice().getFlashSalePrice();
        maxSaverPrice = variation.getPrice().getMaxSaverPrice();
        if (maxSaverPrice != null) {
            offerHighlights = maxSaverPrice.getOfferHighlights();
        } else {
            offerHighlights = null;
        }
        if (flashSalePrice != null) {
            if (z) {
            }
            if (salePrice != null) {
                offerHighlights2 = variation.getPrice().getOffer().getOfferHighlights();
            } else {
                offerHighlights2 = variation.getPrice().getOffer().getOfferHighlights();
            }
            if (offerHighlights2 == null) {
                offerHighlights2 = EmptyList.f87280a;
            }
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                text = offerHighlights3.getText();
                if (StringsKt.T(text)) {
                    text = null;
                }
                if (text != null) {
                    uVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.u(in.swiggy.android.dlsutils.e.c(offerHighlights3.getTextColor(), "text_color_high_emphasis"), TextStyleV2.OVERLINE_NEUTRAL_BOLD, text, null);
                } else {
                    uVar = null;
                }
                if (uVar != null) {
                    arrayList5.add(uVar);
                }
            }
            str5 = null;
            r2 = arrayList5;
        } else {
            if (z) {
            }
            if (salePrice != null) {
                offerHighlights2 = variation.getPrice().getOffer().getOfferHighlights();
            } else {
                offerHighlights2 = variation.getPrice().getOffer().getOfferHighlights();
            }
            if (offerHighlights2 == null) {
                offerHighlights2 = EmptyList.f87280a;
            }
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                text = offerHighlights3.getText();
                if (StringsKt.T(text)) {
                    text = null;
                }
                if (text != null) {
                    uVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.u(in.swiggy.android.dlsutils.e.c(offerHighlights3.getTextColor(), "text_color_high_emphasis"), TextStyleV2.OVERLINE_NEUTRAL_BOLD, text, null);
                } else {
                    uVar = null;
                }
                if (uVar != null) {
                    arrayList5.add(uVar);
                }
            }
            str5 = null;
            r2 = arrayList5;
        }
        kotlinx.collections.immutable.b bVarJ6 = org.slf4j.helpers.g.j0(CollectionsKt.w0(CollectionsKt.O((Iterable) r2), 2));
        strI = androidx.camera.camera2.internal.l.i((int) variation.getPrice().getDiscounted(), "₹");
        if (z2) {
            str6 = strI;
        } else {
            str6 = str5;
        }
        actual = variation.getPrice().getActual();
        ValueOf = Double.valueOf(actual);
        if (((int) actual) == ((int) variation.getPrice().getDiscounted())) {
            ValueOf = str5;
        }
        if (ValueOf != 0) {
            strI2 = androidx.camera.camera2.internal.l.i((int) ValueOf.doubleValue(), "₹");
        } else {
            strI2 = str5;
        }
        if (salePrice != null) {
            openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.BELOW;
        } else if (z2) {
            openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.LEADING;
        } else if (a0VarB != null) {
            openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.BELOW;
        } else {
            openItemV4ActualPricePosition = OpenItemV4ActualPricePosition.INLINE;
        }
        OpenItemV4ActualPricePosition openItemV4ActualPricePosition4 = openItemV4ActualPricePosition;
        if (salePrice == null) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (a0VarB != null) {
            ValueOf2 = Integer.valueOf(a0VarB.f83750a);
        } else {
            ValueOf2 = str5;
        }
        TextStyleV2 textStyleV2E4 = e(ValueOf2);
        if (z2) {
            if (a0VarB != null) {
                ValueOf3 = Integer.valueOf(a0VarB.f83750a);
            } else {
                ValueOf3 = str5;
            }
            textStyleV2E = e(ValueOf3);
        } else {
            textStyleV2E = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        }
        TextStyleV2 textStyleV8 = textStyleV2E;
        if (z2) {
            textColor = TextColor.TEXT_COLOR_DISABLED;
        } else {
            textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        }
        TextColor textColor12 = textColor;
        if (salePrice != null) {
            unitLevelPrice = salePrice.getUnitLevelPrice();
        } else {
            unitLevelPrice = str5;
        }
        if (unitLevelPrice != null) {
            if (a0VarB != null) {
                pricePerUnit = a0VarB.f83759k;
                if (a0VarB.f83756h) {
                    if (z3) {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    } else {
                        pricePerUnit = variation.getPrice().getPricePerUnit();
                    }
                } else if (z3) {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                } else {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                }
            } else if (z3) {
                pricePerUnit = variation.getPrice().getPricePerUnit();
            } else {
                pricePerUnit = variation.getPrice().getPricePerUnit();
            }
        } else if (a0VarB != null) {
            pricePerUnit = a0VarB.f83759k;
            if (a0VarB.f83756h) {
                if (z3) {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                } else {
                    pricePerUnit = variation.getPrice().getPricePerUnit();
                }
            } else if (z3) {
                pricePerUnit = variation.getPrice().getPricePerUnit();
            } else {
                pricePerUnit = variation.getPrice().getPricePerUnit();
            }
        } else if (z3) {
            pricePerUnit = variation.getPrice().getPricePerUnit();
        } else {
            pricePerUnit = variation.getPrice().getPricePerUnit();
        }
        if (pricePerUnit != null) {
            pricePerUnit = str5;
        } else {
            pricePerUnit = str5;
        }
        if (pricePerUnit != null) {
            string = StringsKt.u0(pricePerUnit).toString();
            z6 = false;
            if (!kotlin.text.x.x(string, "₹", false)) {
                string = "₹".concat(string);
            }
            str7 = string;
        } else {
            z6 = false;
            str7 = str5;
        }
        if (!z3) {
            textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        } else {
            textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        }
        TextColor textColor13 = textColor2;
        if (!z3) {
            f2 = 1.0f;
        } else {
            f2 = 1.0f;
        }
        float f5 = f2;
        if (a0VarB != null) {
            rVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.r(a0VarB.f83750a, a0VarB.b, a0VarB.f83752d, a0VarB.f83753e, a0VarB.f83756h, a0VarB.f83757i);
        } else {
            rVar = str5;
        }
        if (salePrice != null) {
            vVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.v((int) salePrice.getOfferPrice(), variation.getInStock());
        } else {
            vVar = str5;
        }
        variations = instamartProduct.getVariations();
        if (variations instanceof Collection) {
            it3 = variations.iterator();
            while (true) {
                if (it3.hasNext()) {
                    salePrice2 = ((Variation) it3.next()).getPrice().getSalePrice();
                    if (salePrice2 == null) {
                    }
                } else {
                    z7 = z6;
                }
            }
        } else {
            it3 = variations.iterator();
            while (true) {
                if (it3.hasNext()) {
                    salePrice2 = ((Variation) it3.next()).getPrice().getSalePrice();
                    if (salePrice2 == null) {
                    }
                } else {
                    z7 = z6;
                }
            }
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.y(str6, strI2, str7, openItemV4ActualPricePosition4, z5, textStyleV2E4, textStyleV8, textColor12, textColor13, f5, rVar, vVar, z7);
        if (z10) {
            z8 = z6;
        } else {
            z8 = z6;
        }
        if (instamartProduct.getVariations().size() > 1) {
            z9 = true;
        } else {
            z9 = z6;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.o(0, z8, z9, 0L, "", false);
        offerCallout = variation.getOfferCallout();
        if (offerCallout != null) {
            r36 = str5;
        } else {
            r36 = str5;
        }
        String quantityLeftText3 = variation.getQuantityLeftText();
        String itemId3 = variation.getItemId();
        boolean zIsSwitchItem3 = variation.isSwitchItem();
        switchStyleAttributes = variation.getSwitchStyleAttributes();
        if (switchStyleAttributes != null) {
            r40 = str5;
        } else {
            r40 = str5;
        }
        switchStyleAttributes2 = variation.getSwitchStyleAttributes();
        if (switchStyleAttributes2 != null) {
            r41 = str5;
        } else {
            r41 = str5;
        }
        return new in.swiggy.android.widget.grid.open.item.v4.compose.kit.k(strO2, tVar2, zVar2, mVar2, yVar3, oVar3, qVar3, r30, z4, a0Var, lVar, bVarJ5, bVarJ6, r36, quantityLeftText3, itemId3, zIsSwitchItem3, r40, r41, aVar, aVar2);
    }
}
