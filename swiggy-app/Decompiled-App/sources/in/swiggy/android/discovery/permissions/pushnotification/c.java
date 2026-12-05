package in.swiggy.android.discovery.permissions.pushnotification;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.ads.y;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f42287i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f42288a;
    public in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f42290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.b f42291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f42292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f42294h;

    public final g a(Function0 function0) {
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a(b().getString(in.swiggy.android.nux_kit.c.notification_permission_granted_msg), b().getString(i.close_snackbar));
        Drawable drawableF = b().f(in.swiggy.android.dls.i.dls_generic_tick_24dp);
        drawableF.setTint(b().a(f.white));
        in.swiggy.dls.componentkit.snackbar.datamodels.d dVar = new in.swiggy.dls.componentkit.snackbar.datamodels.d(new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableF), new in.swiggy.dls.componentkit.snackbar.datamodels.c(b().n(in.swiggy.android.commonsui.ui.g.dimen_3dp)));
        Drawable drawableF2 = b().f(in.swiggy.android.dls.i.dls_generic_close_12dp);
        drawableF2.setTint(b().a(in.swiggy.android.foodcommons.b.white_80));
        return new g(b().getString(in.swiggy.android.nux_kit.c.notification_permission_granted_msg), (in.swiggy.dls.componentkit.snackbar.datamodels.e) dVar, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.d(new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableF2, function0), new in.swiggy.dls.componentkit.snackbar.datamodels.c(b().n(in.swiggy.android.commonsui.ui.g.dimen_3dp))), 3000L, false, aVar, new in.swiggy.dls.componentkit.snackbar.datamodels.f(Integer.valueOf(b().n(in.swiggy.android.commonsui.ui.g.dimen_14dp))));
    }

    public final k b() {
        k kVar = this.f42288a;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Fragment fragment) {
        String strJ;
        in.swiggy.android.permission.e eVar;
        PNPermissionHelper$initializePNPermissionManager$2 pNPermissionHelper$initializePNPermissionManager$2;
        if (this.f42292f != null) {
            return;
        }
        if (fragment instanceof e) {
            e eVar2 = (e) fragment;
            in.swiggy.android.permission.e eVarR0 = eVar2.r0();
            PNPermissionHelper$initializePNPermissionManager$2 pNPermissionHelper$initializePNPermissionManager$3 = new PNPermissionHelper$initializePNPermissionManager$2(fragment);
            strJ = eVar2.J();
            pNPermissionHelper$initializePNPermissionManager$2 = pNPermissionHelper$initializePNPermissionManager$3;
            eVar = eVarR0;
        } else {
            strJ = null;
            eVar = null;
            pNPermissionHelper$initializePNPermissionManager$2 = null;
        }
        if (eVar != null) {
            FragmentActivity activity = fragment.getActivity();
            activity.getClass();
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            b bVar = new b(this, 0);
            in.swiggy.android.commons.utils.a aVar = this.f42290d;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            d dVar = new d(eVar, appCompatActivity, pNPermissionHelper$initializePNPermissionManager$2, bVar, ((in.swiggy.android.dependencyconfig.d) aVar).a());
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f42289c;
            if (aVar2 == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            dVar.b(aVar2, strJ);
            k kVarB = b();
            in.swiggy.android.commons.utils.contextservice.c cVar = this.b;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            dVar.c(cVar, kVarB);
            this.f42292f = dVar;
        }
    }

    public final void d(Fragment fragment, in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar) {
        fragment.getClass();
        Context context = fragment.getContext();
        if (context == null || Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(context, "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        in.swiggy.android.commons.utils.a aVar2 = this.f42290d;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        ThemeType themeTypeF = y.F(((in.swiggy.android.dependencyconfig.d) aVar2).a());
        c(fragment);
        d dVar = this.f42292f;
        if (dVar != null) {
            dVar.d(fragment, aVar, themeTypeF, new PNPermissionHelper$launchPNPermissionDialog$1$1(this));
        }
    }
}
