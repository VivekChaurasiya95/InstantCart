package in.swiggy.android.swiggylytics;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f66108a;
    public final dagger.a b;

    public a(dagger.a aVar, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        aVar.getClass();
        this.f66108a = iFeatureFlags;
        this.b = aVar;
    }

    public final Set a() {
        String value = this.f66108a.getValue("is_custom_events_pipeline_enabled");
        if (value == null) {
            value = "true";
        }
        if (!j.O(value, false)) {
            return EmptySet.f87282a;
        }
        Object obj = this.b.get();
        obj.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((EventHandler) obj2).k()) {
                arrayList.add(obj2);
            }
        }
        return CollectionsKt.I0(arrayList);
    }
}
