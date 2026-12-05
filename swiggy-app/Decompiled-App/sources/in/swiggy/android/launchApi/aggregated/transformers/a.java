package in.swiggy.android.launchApi.aggregated.transformers;

import com.swiggy.presentation.food.v2.ConfigurationGroup;
import com.swiggy.sf.foundation.gateway.v1.Dash;
import com.swiggy.sf.foundation.gateway.v1.Food;
import com.swiggy.sf.foundation.gateway.v1.LaunchResponse;
import com.swiggy.sf.foundation.gateway.v1.Notification;
import com.swiggy.sf.foundation.gateway.v1.UserServiceResponse;
import in.swiggy.android.accounts.order.b;
import in.swiggy.android.launchApi.aggregated.d;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.oldapi.network.responses.o;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f55380a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.launchApi.aggregated.transformers.abuse.a f55381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.launchApi.aggregated.transformers.abuse.a f55382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.launchApi.aggregated.transformers.abuse.a f55383e;

    public a(b bVar, b bVar2, in.swiggy.android.launchApi.aggregated.transformers.abuse.a aVar, in.swiggy.android.launchApi.aggregated.transformers.abuse.a aVar2, in.swiggy.android.launchApi.aggregated.transformers.abuse.a aVar3) {
        this.f55380a = bVar;
        this.b = bVar2;
        this.f55381c = aVar;
        this.f55382d = aVar2;
        this.f55383e = aVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LaunchResponse launchResponse = (LaunchResponse) obj;
        launchResponse.getClass();
        Food food = launchResponse.getFood();
        in.swiggy.android.tejas.commons.api.models.a aVar = food != null ? (in.swiggy.android.tejas.commons.api.models.a) this.f55380a.transform(food) : null;
        Dash dash = launchResponse.getDash();
        in.swiggy.android.tejas.commons.api.models.a aVar2 = dash != null ? (in.swiggy.android.tejas.commons.api.models.a) this.b.transform(dash) : null;
        UserServiceResponse abuse = launchResponse.getAbuse();
        in.swiggy.android.tejas.commons.api.models.a aVar3 = abuse != null ? (in.swiggy.android.tejas.commons.api.models.a) this.f55381c.transform(abuse) : null;
        Notification notification = launchResponse.getNotification();
        in.swiggy.android.nudgeFramework.network.models.c cVar = notification != null ? (in.swiggy.android.nudgeFramework.network.models.c) this.f55382d.transform(notification) : null;
        ConfigurationGroup configuration_v2 = launchResponse.getConfiguration_v2();
        o oVar = configuration_v2 != null ? (o) this.f55383e.transform(configuration_v2) : null;
        HashMap map = new HashMap();
        map.putAll(launchResponse.getApp_config_list());
        return new d(Integer.valueOf(launchResponse.getStatus_code()), launchResponse.getStatus_message(), aVar, aVar2, aVar3, cVar, oVar, map);
    }
}
