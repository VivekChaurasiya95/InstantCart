package in.swiggy.android.food.pmm;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l {
    public static final List n = a0.j("I want something sweet", "Pizza under 300 Rs", "Healthy food options");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f51054a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f51055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f51056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f51057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f51058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f51059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f51060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f51061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f51062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f51063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f51064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f51065m;

    public l(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, kotlin.jvm.functions.c cVar, Function2 function2) {
        AiSearchPmmUseCase$1 aiSearchPmmUseCase$1 = AiSearchPmmUseCase$1.b;
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f51054a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f51055c = cVar;
        this.f51056d = function2;
        this.f51057e = aiSearchPmmUseCase$1;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f51058f = mutableLiveData;
        this.f51059g = mutableLiveData;
        final int i2 = 1;
        this.f51060h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.food.pmm.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0030  */
            /* JADX WARN: Code duplicated, block: B:26:0x0045  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i3 = i2;
                l lVar = this.b;
                switch (i3) {
                    case 0:
                        k kVar = (k) lVar.f51061i.getF87262a();
                        String str2 = kVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                        if (str2 == null) {
                            str2 = "Search made\nsmarter for your cravings";
                        } else {
                            if (StringsKt.T(str2)) {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = "Search made\nsmarter for your cravings";
                            }
                        }
                        String str3 = str2;
                        String ctaText = kVar.getCtaText();
                        if (ctaText == null) {
                            str = "Search with AI";
                        } else {
                            str = StringsKt.T(ctaText) ? null : ctaText;
                            if (str == null) {
                                str = "Search with AI";
                            }
                        }
                        String str4 = str;
                        List queries = kVar.getQueries();
                        if (queries == null) {
                            queries = EmptyList.f87280a;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : queries) {
                            if (!StringsKt.T((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        boolean zIsEmpty = arrayList.isEmpty();
                        List list = arrayList;
                        if (zIsEmpty) {
                            list = l.n;
                        }
                        List list2 = list;
                        Long autoDismissDurationMs = kVar.getAutoDismissDurationMs();
                        long jLongValue = autoDismissDurationMs != null ? autoDismissDurationMs.longValue() : 6000L;
                        Long flipIntervalMs = kVar.getFlipIntervalMs();
                        return new m(str3, str4, list2, jLongValue, flipIntervalMs != null ? flipIntervalMs.longValue() : 1200L);
                    default:
                        String value = lVar.b.getValue("android_food_ai_search_pmm_config");
                        return value == null ? "{\"frequencyCap\":2,\"perDayFrequencyCap\":1,\"autoDismissDurationMs\":6000,\"flipIntervalMs\":1200,\"title\":\"Search made\\nsmarter for your cravings\",\"ctaText\":\"Search with AI\",\"queries\":[\"I want something sweet\",\"Pizza under ₹400\",\"Healthy food options\"]}" : value;
                }
            }
        });
        this.f51061i = LazyKt.lazy(new AiSearchPmmUseCase$rawConfig$2(0, this, l.class, "loadRawConfig", "loadRawConfig()Lin/swiggy/android/food/pmm/AiSearchPmmUseCase$RawAiSearchPmmConfig;", 0));
        final int i3 = 0;
        this.f51062j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.food.pmm.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0030  */
            /* JADX WARN: Code duplicated, block: B:26:0x0045  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i4 = i3;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        k kVar = (k) lVar.f51061i.getF87262a();
                        String str2 = kVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                        if (str2 == null) {
                            str2 = "Search made\nsmarter for your cravings";
                        } else {
                            if (StringsKt.T(str2)) {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = "Search made\nsmarter for your cravings";
                            }
                        }
                        String str3 = str2;
                        String ctaText = kVar.getCtaText();
                        if (ctaText == null) {
                            str = "Search with AI";
                        } else {
                            str = StringsKt.T(ctaText) ? null : ctaText;
                            if (str == null) {
                                str = "Search with AI";
                            }
                        }
                        String str4 = str;
                        List queries = kVar.getQueries();
                        if (queries == null) {
                            queries = EmptyList.f87280a;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : queries) {
                            if (!StringsKt.T((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        boolean zIsEmpty = arrayList.isEmpty();
                        List list = arrayList;
                        if (zIsEmpty) {
                            list = l.n;
                        }
                        List list2 = list;
                        Long autoDismissDurationMs = kVar.getAutoDismissDurationMs();
                        long jLongValue = autoDismissDurationMs != null ? autoDismissDurationMs.longValue() : 6000L;
                        Long flipIntervalMs = kVar.getFlipIntervalMs();
                        return new m(str3, str4, list2, jLongValue, flipIntervalMs != null ? flipIntervalMs.longValue() : 1200L);
                    default:
                        String value = lVar.b.getValue("android_food_ai_search_pmm_config");
                        return value == null ? "{\"frequencyCap\":2,\"perDayFrequencyCap\":1,\"autoDismissDurationMs\":6000,\"flipIntervalMs\":1200,\"title\":\"Search made\\nsmarter for your cravings\",\"ctaText\":\"Search with AI\",\"queries\":[\"I want something sweet\",\"Pizza under ₹400\",\"Healthy food options\"]}" : value;
                }
            }
        });
    }

    public static void e() {
        in.swiggy.android.discovery.pmm.a.f42307a.e(FoodPmmOrchestrator$PmmType.AI_SEARCH);
    }

    public final boolean a(boolean z) {
        if (com.facebook.appevents.j.O(this.b.getValue("xp_food_ai_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && z && !((m) this.f51062j.getF87262a()).f51067c.isEmpty()) {
            int i2 = this.f51054a.getInt("ai_search_pmm_shown_count", 0);
            Lazy lazy = this.f51061i;
            Integer frequencyCap = ((k) lazy.getF87262a()).getFrequencyCap();
            if (i2 < (frequencyCap != null ? frequencyCap.intValue() : 2)) {
                int iC = c(((Number) this.f51057e.invoke()).longValue());
                Integer perDayFrequencyCap = ((k) lazy.getF87262a()).getPerDayFrequencyCap();
                if (iC < (perDayFrequencyCap != null ? perDayFrequencyCap.intValue() : 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final MutableLiveData b() {
        return this.f51059g;
    }

    public final int c(long j2) {
        SharedPreferences sharedPreferences = this.f51054a;
        long j3 = sharedPreferences.getLong("ai_search_pmm_last_shown_timestamp", 0L);
        if (j3 > 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j3);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
                return sharedPreferences.getInt("ai_search_pmm_today_shown_count", 0);
            }
        }
        return 0;
    }

    public final void d() {
        if (this.f51063k) {
            in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.AI_SEARCH);
        } else {
            e();
        }
    }
}
