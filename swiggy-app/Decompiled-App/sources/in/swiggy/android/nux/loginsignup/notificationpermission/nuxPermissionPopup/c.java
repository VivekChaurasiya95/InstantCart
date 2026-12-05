package in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup;

import in.swiggy.android.permission.g;
import in.swiggy.android.permission.h;
import in.swiggy.android.permission.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60737a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f60737a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f60737a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                if (Intrinsics.e(jVar, g.f62162a)) {
                    dVar.a(NuxNotificationPermissionPopupManager$NotificationPermissionResult.GRANTED);
                } else if ((jVar instanceof h) && dVar.f60744h) {
                    dVar.a(NuxNotificationPermissionPopupManager$NotificationPermissionResult.DENIED);
                }
                break;
            default:
                ((Exception) obj).getClass();
                dVar.f60744h = false;
                ((in.swiggy.android.discovery.permissions.pushnotification.c) dVar.b.get()).getClass();
                in.swiggy.android.discovery.permissions.pushnotification.c.f42287i = false;
                dVar.a(NuxNotificationPermissionPopupManager$NotificationPermissionResult.LAUNCH_FAILED);
                break;
        }
        return Unit.f87273a;
    }
}
