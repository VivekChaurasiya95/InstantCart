package in.swiggy.android.imOverlay.ui;

import androidx.lifecycle.Observer;
import in.swiggy.android.imPdp.views.i;
import in.swiggy.android.menupage.fragment.e;
import in.swiggy.android.referral.n;
import in.swiggy.android.swiggylynx.ui.fragment.g;
import in.swiggy.android.track.v4.fragment.m;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Observer, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52680a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ c(int i2, Function1 function1) {
        this.f52680a = i2;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        switch (this.f52680a) {
            case 0:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 3:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 4:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 5:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 6:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 7:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 8:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 9:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 10:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 11:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 12:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 13:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 14:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 15:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 16:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof Observer) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final f getFunctionDelegate() {
        int i2 = this.f52680a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.food.feature.offers.bottomsheet.a) function1;
            case 1:
                return (i) function1;
            case 2:
                return (in.swiggy.android.irctc.fragment.a) function1;
            case 3:
                return (e) function1;
            case 4:
                return (in.swiggy.android.menupage.service.a) function1;
            case 5:
                return (in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.c) function1;
            case 6:
                return (in.swiggy.android.nux.loginsignup.sharedlogin.a) function1;
            case 7:
                return (in.swiggy.android.referral.i) function1;
            case 8:
                return (n) function1;
            case 9:
                return (in.swiggy.android.referral.xml.a) function1;
            case 10:
                return (in.swiggy.android.splashrevamped.fragment.a) function1;
            case 11:
                return (g) function1;
            case 12:
                return (in.swiggy.android.swiggylynx.webchromeclient.a) function1;
            case 13:
                return (in.swiggy.android.swiggylynx.webchromeclient.a) function1;
            case 14:
                return (in.swiggy.android.track.v4.fragment.c) function1;
            case 15:
                return (m) function1;
            case 16:
                return (in.swiggy.android.orderdetails.viewmodel.account.c) function1;
            default:
                return (in.swiggy.android.widget.grid.dish.first.compose.factory.j) function1;
        }
    }

    public final int hashCode() {
        switch (this.f52680a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i2 = this.f52680a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.food.feature.offers.bottomsheet.a) function1).invoke(obj);
                break;
            case 1:
                ((i) function1).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.irctc.fragment.a) function1).invoke(obj);
                break;
            case 3:
                ((e) function1).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.menupage.service.a) function1).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.c) function1).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.nux.loginsignup.sharedlogin.a) function1).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.referral.i) function1).invoke(obj);
                break;
            case 8:
                ((n) function1).invoke(obj);
                break;
            case 9:
                ((in.swiggy.android.referral.xml.a) function1).invoke(obj);
                break;
            case 10:
                ((in.swiggy.android.splashrevamped.fragment.a) function1).invoke(obj);
                break;
            case 11:
                ((g) function1).invoke(obj);
                break;
            case 12:
                ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
                break;
            case 13:
                ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.track.v4.fragment.c) function1).invoke(obj);
                break;
            case 15:
                ((m) function1).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.orderdetails.viewmodel.account.c) function1).invoke(obj);
                break;
            default:
                ((in.swiggy.android.widget.grid.dish.first.compose.factory.j) function1).invoke(obj);
                break;
        }
    }
}
