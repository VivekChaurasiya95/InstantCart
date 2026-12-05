package in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup;

import android.os.Build;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.internal.e;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.permission.d f60738a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f60739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f60740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f60741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f60742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f60743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f60744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f60745i;

    public d(LifecycleOwner lifecycleOwner, in.swiggy.android.permission.d dVar, dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        this.f60738a = dVar;
        this.b = aVar;
        this.f60739c = aVar2;
        this.f60740d = aVar3;
        this.f60741e = new WeakReference(lifecycleOwner);
        this.f60742f = LazyKt.lazy(new x(this, 29));
        this.f60743g = new MutableLiveData();
    }

    public final void a(NuxNotificationPermissionPopupManager$NotificationPermissionResult nuxNotificationPermissionPopupManager$NotificationPermissionResult) {
        String str;
        b bVar = (b) this.f60742f.getF87262a();
        bVar.getClass();
        nuxNotificationPermissionPopupManager$NotificationPermissionResult.getClass();
        int i2 = a.f60735a[nuxNotificationPermissionPopupManager$NotificationPermissionResult.ordinal()];
        if (i2 != 1) {
            str = i2 == 2 ? "click-dont-allow-pn" : "click-allow-pn";
            this.f60743g.setValue(new l(nuxNotificationPermissionPopupManager$NotificationPermissionResult));
        }
        String str2 = str;
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f60736a;
        aVar.d(aVar.f(9999, "pn_app_popup", str2, "-", "text: \"Allow Swiggy to send you notifications?\""));
        this.f60743g.setValue(new l(nuxNotificationPermissionPopupManager$NotificationPermissionResult));
    }

    public final void b() {
        Object obj = this.f60739c.get();
        obj.getClass();
        if (e.L((IFeatureFlags) obj)) {
            dagger.a aVar = this.b;
            ((in.swiggy.android.discovery.permissions.pushnotification.c) aVar.get()).getClass();
            if (in.swiggy.android.discovery.permissions.pushnotification.c.f42287i) {
                return;
            }
            boolean z = this.f60745i;
            in.swiggy.android.permission.d dVar = this.f60738a;
            if (!z) {
                this.f60745i = true;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f60741e.get();
                if (lifecycleOwner != null) {
                    dVar.f62156f.observe(lifecycleOwner, new in.swiggy.android.imOverlay.ui.c(5, new c(this, 0)));
                }
                dVar.f62157g = new c(this, 1);
            }
            ((in.swiggy.android.discovery.permissions.pushnotification.c) aVar.get()).getClass();
            in.swiggy.android.discovery.permissions.pushnotification.c.f42287i = true;
            if (dVar.a()) {
                a(NuxNotificationPermissionPopupManager$NotificationPermissionResult.ALREADY_GRANTED);
            } else {
                dVar.f62154d.invoke();
                this.f60744h = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(GiftIntrigueFragment giftIntrigueFragment, dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        List listC;
        aVar.getClass();
        aVar3.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            listC = z.c("android.permission.POST_NOTIFICATIONS");
        } else {
            listC = EmptyList.f87280a;
        }
        this(giftIntrigueFragment, new in.swiggy.android.permission.e(giftIntrigueFragment, listC), aVar, aVar2, aVar3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(HomeActivity homeActivity, dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        List listC;
        aVar.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            listC = z.c("android.permission.POST_NOTIFICATIONS");
        } else {
            listC = EmptyList.f87280a;
        }
        this(homeActivity, new in.swiggy.android.permission.b(homeActivity, listC), aVar, aVar2, aVar3);
    }
}
