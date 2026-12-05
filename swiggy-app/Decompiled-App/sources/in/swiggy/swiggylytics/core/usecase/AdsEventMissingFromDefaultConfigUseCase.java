package in.swiggy.swiggylytics.core.usecase;

import android.content.Context;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsNewRelicProvider;
import in.swiggy.swiggylytics.core.models.config.BasicEvent;
import in.swiggy.swiggylytics.core.models.config.Config;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/usecase/AdsEventMissingFromDefaultConfigUseCase;", "", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdsEventMissingFromDefaultConfigUseCase {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f85684d = x.U(new String[]{"item-swipe-ad", "click-dish-search-full-menu-sld-ad", "paybill-cta-ad", "impression_RIG-sld-ad"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f85685a;
    public volatile int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ISwiggylyticsNewRelicUtil f85686c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/swiggylytics/core/usecase/AdsEventMissingFromDefaultConfigUseCase$Companion;", "", "", "TAG", "Ljava/lang/String;", "AD_SUFFIX", "ADS_EVENT_MISSING_DEFAULT_CONFIG", "", "EXCLUDED_AD_EVENTS", "Ljava/util/Set;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public AdsEventMissingFromDefaultConfigUseCase(Context context) {
        Object applicationContext;
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.f85685a = setNewSetFromMap;
        this.b = -1;
        ISwiggylyticsNewRelicUtil iSwiggylyticsNewRelicUtilG = null;
        if (context != null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Exception unused) {
            }
        } else {
            applicationContext = null;
        }
        SwiggylyticsNewRelicProvider swiggylyticsNewRelicProvider = applicationContext instanceof SwiggylyticsNewRelicProvider ? (SwiggylyticsNewRelicProvider) applicationContext : null;
        if (swiggylyticsNewRelicProvider != null) {
            iSwiggylyticsNewRelicUtilG = swiggylyticsNewRelicProvider.g();
        }
        this.f85686c = iSwiggylyticsNewRelicUtilG;
    }

    public final void a(Config config) {
        Config.ConfigData configData;
        this.f85685a.clear();
        List<BasicEvent> list = (config == null || (configData = config.b) == null) ? null : configData.b;
        if (list == null) {
            this.b = -1;
            return;
        }
        Iterator<BasicEvent> it = list.iterator();
        while (it.hasNext()) {
            String strB = it.next().b();
            if (strB.length() != 0 && strB.length() > 1) {
                this.f85685a.add(strB);
            }
        }
        this.b = list.size();
    }
}
