package in.swiggy.android.permission.gps;

import androidx.activity.result.ActivityResult;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.PermissionStatus;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.e;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62166a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f62166a = i2;
        this.b = obj;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        int i2 = this.f62166a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj2).invoke(Boolean.valueOf(((ActivityResult) obj).f189a == -1));
                break;
            default:
                e eVar = (e) obj2;
                int i3 = 17;
                if (!((Boolean) obj).booleanValue()) {
                    PermissionStatus permissionStatus = PermissionStatus.DENIED;
                    String str = eVar.f65803i;
                    SwiggyLynxWebView swiggyLynxWebView = eVar.f65802h;
                    in.swiggy.android.mvvm.viewmodels.address.e eVar2 = new in.swiggy.android.mvvm.viewmodels.address.e(permissionStatus, i3);
                    if (str != null && swiggyLynxWebView != null) {
                        eVar2.invoke(str, swiggyLynxWebView);
                    }
                    eVar.f65803i = null;
                    eVar.f65802h = null;
                } else {
                    PermissionStatus permissionStatus2 = PermissionStatus.GRANTED;
                    String str2 = eVar.f65803i;
                    SwiggyLynxWebView swiggyLynxWebView2 = eVar.f65802h;
                    in.swiggy.android.mvvm.viewmodels.address.e eVar3 = new in.swiggy.android.mvvm.viewmodels.address.e(permissionStatus2, i3);
                    if (str2 != null && swiggyLynxWebView2 != null) {
                        eVar3.invoke(str2, swiggyLynxWebView2);
                    }
                    eVar.f65803i = null;
                    eVar.f65802h = null;
                }
                break;
        }
    }
}
