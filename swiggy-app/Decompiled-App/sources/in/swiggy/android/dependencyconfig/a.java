package in.swiggy.android.dependencyconfig;

import android.app.Application;
import android.content.SharedPreferences;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.swiggylytics.core.models.config.BasicEvent;
import java.util.ArrayList;
import java.util.RandomAccess;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f41462a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f41463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f41464d;

    public a(Application application, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.differentialapps.b bVar2, IFeatureFlags iFeatureFlags) {
        application.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        this.f41462a = sharedPreferences;
        this.b = cVar;
        this.f41463c = bVar2;
        this.f41464d = iFeatureFlags;
    }

    public final ArrayList a() {
        RandomAccess randomAccess;
        IFeatureFlags iFeatureFlags = ((in.swiggy.android.differentialapps.c) this.f41463c).b;
        r rVar = in.swiggy.android.swiggylytics.e.f66122a;
        iFeatureFlags.getClass();
        try {
            String value = iFeatureFlags.getValue("swiggylytics_event_config_list");
            if (value == null) {
                value = APIConstants.AUTHENTICATION_INFO_VALUE;
            }
            if (StringsKt.T(value)) {
                randomAccess = EmptyList.f87280a;
            } else {
                r rVar2 = in.swiggy.android.swiggylytics.e.f66122a;
                rVar2.getClass();
                Iterable<in.swiggy.android.swiggylytics.d> iterable = (Iterable) rVar2.b(value, new kotlinx.serialization.internal.e(in.swiggy.android.swiggylytics.d.Companion.serializer(), 0));
                ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
                for (in.swiggy.android.swiggylytics.d dVar : iterable) {
                    BasicEvent basicEvent = new BasicEvent();
                    basicEvent.f85629a = dVar.f66121a;
                    basicEvent.b = dVar.b;
                    arrayList.add(basicEvent);
                }
                randomAccess = arrayList;
            }
        } catch (Exception e2) {
            w.l(iFeatureFlags.getClass().getSimpleName(), new Throwable(defpackage.w.k("remoteRealTimeEventsFromSwiggylyticsConfig() Exception ", e2.getMessage())));
            randomAccess = EmptyList.f87280a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : (Iterable) randomAccess) {
            if (obj instanceof BasicEvent) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final boolean b() {
        return v.t(this.f41462a, "android_appsflyer_enabled", "true");
    }
}
