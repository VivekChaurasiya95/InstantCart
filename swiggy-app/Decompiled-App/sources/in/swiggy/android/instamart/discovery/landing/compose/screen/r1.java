package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.feature.menuprogressbar.MenuProgressBarState;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53876a;

    public /* synthetic */ r1(int i2) {
        this.f53876a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        OfferNudgePresentationInfo offerNudgePresentationInfo;
        Integer progress;
        OfferNudgePresentationInfo offerNudgePresentationInfo2;
        Integer progress2;
        OfferNudgePresentationInfo offerNudgePresentationInfo3;
        Integer progress3;
        NudgeOfferDetails nudgeOfferDetails;
        List offerNudgePresentationInfo4;
        OfferNudgePresentationInfo offerNudgePresentationInfo5;
        Integer progress4;
        List offerNudgePresentationInfo6;
        switch (this.f53876a) {
            case 0:
                ((Long) obj).longValue();
                return Unit.f87273a;
            case 1:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                return g2.X3(listingCardEntity);
            case 2:
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = (in.swiggy.android.tejas.commons.instamart.grid.models.a) obj;
                aVar.getClass();
                return CollectionsKt.L(aVar.getItems());
            case 3:
                return Unit.f87273a;
            case 4:
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj;
                listingCardEntity2.getClass();
                return g2.X3(listingCardEntity2);
            case 5:
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = (in.swiggy.android.tejas.commons.instamart.grid.models.a) obj;
                aVar2.getClass();
                return CollectionsKt.L(aVar2.getItems());
            case 6:
                Pair pair = (Pair) obj;
                pair.getClass();
                return pair.f87263a + "=" + pair.b;
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + "=" + entry.getValue();
            case 8:
                DefaultTag defaultTag = (DefaultTag) obj;
                List<String> labels = defaultTag != null ? defaultTag.getLabels() : null;
                if (labels == null) {
                    labels = EmptyList.f87280a;
                }
                return CollectionsKt.L(labels);
            case 9:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(str.length() > 0);
            case 10:
                ((Integer) obj).intValue();
                in.swiggy.android.instamartcommons.imReels.fragment.f fVar = ImReelsFragment.b2;
                return Unit.f87273a;
            case 11:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.irctc.c);
            case 12:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 13:
                in.swiggy.android.commons.utils.w.l("QuicksDishItemViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 14:
                in.swiggy.android.commons.utils.w.l("MenuOfferNudgeViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 15:
                in.swiggy.android.commons.utils.w.l("MenuHeaderRestaurantInfoViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 16:
                in.swiggy.android.commons.utils.w.l("MenuHeaderRestaurantInfoViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 17:
                in.swiggy.android.commons.utils.w.l("MenuHeaderToolbarViewModelV4", (Throwable) obj);
                return Unit.f87273a;
            case 18:
                in.swiggy.android.commons.utils.w.l("MenuHeaderToolbarViewModelV4", (Throwable) obj);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.menupage.c cVar = (in.swiggy.android.menupage.c) obj;
                cVar.getClass();
                cVar.h();
                return Unit.f87273a;
            case 20:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 21:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                Object key = entry2.getKey();
                key.getClass();
                return defpackage.w.m((String) key, "=", in.swiggy.android.menupage.prefetch.c.b(entry2.getValue()));
            case 22:
                Map.Entry entry3 = (Map.Entry) obj;
                entry3.getClass();
                return defpackage.w.m((String) entry3.getKey(), "=", in.swiggy.android.menupage.prefetch.c.b((String) entry3.getValue()));
            case 23:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 24:
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                aVar3.getClass();
                return Boolean.valueOf(aVar3 instanceof in.swiggy.android.menupage.widgetviewmodel.c);
            case 25:
                in.swiggy.android.commons.utils.w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, (Throwable) obj);
                return Unit.f87273a;
            case 26:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.matchhours_kit.state.f fVar2 = (in.swiggy.matchhours_kit.state.f) obj;
                fVar2.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.w(fVar2));
            case 28:
                NudgeOfferDetails nudgeOfferDetails2 = (NudgeOfferDetails) obj;
                nudgeOfferDetails2.getClass();
                MenuProgressBarState menuProgressBarState = in.swiggy.android.feature.menuprogressbar.a.f49569a;
                Boolean boolValueOf = Boolean.valueOf(nudgeOfferDetails2.getIsForwardProgress());
                try {
                    NudgeOfferDetails nudgeOfferDetails3 = in.swiggy.android.feature.menuprogressbar.a.b;
                    int size = (nudgeOfferDetails3 == null || (offerNudgePresentationInfo6 = nudgeOfferDetails3.getOfferNudgePresentationInfo()) == null) ? 0 : offerNudgePresentationInfo6.size();
                    int iIntValue = (size <= 0 || (nudgeOfferDetails = in.swiggy.android.feature.menuprogressbar.a.b) == null || (offerNudgePresentationInfo4 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null || (offerNudgePresentationInfo5 = (OfferNudgePresentationInfo) offerNudgePresentationInfo4.get(size - 1)) == null || (progress4 = offerNudgePresentationInfo5.getProgress()) == null) ? 0 : progress4.intValue();
                    List offerNudgePresentationInfo7 = nudgeOfferDetails2.getOfferNudgePresentationInfo();
                    int size2 = offerNudgePresentationInfo7 != null ? offerNudgePresentationInfo7.size() : 0;
                    if (size2 == 1 && boolValueOf.equals(Boolean.TRUE)) {
                        List offerNudgePresentationInfo8 = nudgeOfferDetails2.getOfferNudgePresentationInfo();
                        int iIntValue2 = (offerNudgePresentationInfo8 == null || (offerNudgePresentationInfo3 = (OfferNudgePresentationInfo) offerNudgePresentationInfo8.get(0)) == null || (progress3 = offerNudgePresentationInfo3.getProgress()) == null) ? 100 : progress3.intValue();
                        if (iIntValue != 100 || iIntValue2 >= 100) {
                            return null;
                        }
                    } else {
                        if (size2 <= 1) {
                            return null;
                        }
                        List offerNudgePresentationInfo9 = nudgeOfferDetails2.getOfferNudgePresentationInfo();
                        int iIntValue3 = (offerNudgePresentationInfo9 == null || (offerNudgePresentationInfo2 = (OfferNudgePresentationInfo) offerNudgePresentationInfo9.get(size2 + (-1))) == null || (progress2 = offerNudgePresentationInfo2.getProgress()) == null) ? 100 : progress2.intValue();
                        List offerNudgePresentationInfo10 = nudgeOfferDetails2.getOfferNudgePresentationInfo();
                        int iIntValue4 = (offerNudgePresentationInfo10 == null || (offerNudgePresentationInfo = (OfferNudgePresentationInfo) offerNudgePresentationInfo10.get(size2 + (-2))) == null || (progress = offerNudgePresentationInfo.getProgress()) == null) ? 0 : progress.intValue();
                        if ((!boolValueOf.equals(Boolean.TRUE) || iIntValue4 != 100 || iIntValue3 >= 100) && (!boolValueOf.equals(Boolean.FALSE) || iIntValue3 >= 100)) {
                            return null;
                        }
                    }
                    return "NUDGE_WITH_TWO_CIRCLE";
                } catch (Exception e2) {
                    if (in.swiggy.android.feature.menuprogressbar.a.class.isAnonymousClass()) {
                        name = in.swiggy.android.feature.menuprogressbar.a.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = in.swiggy.android.feature.menuprogressbar.a.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.commons.utils.w.e(name, e2.toString());
                    return null;
                }
            default:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                sharedPreferences.getClass();
                return in.swiggy.android.feature.menuprogressbar.a.a(sharedPreferences);
        }
    }

    public /* synthetic */ r1(Object obj, int i2) {
        this.f53876a = i2;
    }
}
