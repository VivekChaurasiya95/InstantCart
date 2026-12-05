package in.swiggy.android.instamart_widgets.userpasswidget;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.userpass.UserPassWidgetEntity;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f54946a;

    public g(dagger.b bVar) {
        bVar.getClass();
        this.f54946a = bVar;
    }

    public final f a(UserPassWidgetEntity userPassWidgetEntity, int i2, AnalyticsData analyticsData, Function0 function0, Map map, int i3, int i4) {
        userPassWidgetEntity.getClass();
        f fVar = new f(userPassWidgetEntity.getData(), i2, analyticsData, map, new in.swiggy.android.widget.instamart.item.kit.b(1, 1, i2, 0), function0, i3, i4);
        this.f54946a.injectMembers(fVar);
        return fVar;
    }
}
