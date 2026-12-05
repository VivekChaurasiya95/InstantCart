package in.swiggy.android.discovery.permissions.pushnotification;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.activities.l;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f42295m = q.a(d.class).f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.permission.d f42296a;
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f42297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f42298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f42299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppType f42300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f42301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f42302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f42304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f42306l;

    public d(in.swiggy.android.permission.e eVar, AppCompatActivity appCompatActivity, kotlin.jvm.functions.c cVar, Function0 function0, BusinessLine businessLine, AppType appType) {
        businessLine.getClass();
        appType.getClass();
        this.f42296a = eVar;
        this.b = appCompatActivity;
        this.f42297c = cVar;
        this.f42298d = function0;
        this.f42299e = businessLine;
        this.f42300f = appType;
        this.f42306l = "";
        if (appCompatActivity == null || eVar == null) {
            return;
        }
        eVar.f62156f.observe(appCompatActivity, new l(9, new in.swiggy.android.dinersone.ui.scenes.a(this, 6)));
    }

    public final void a(String str, boolean z) {
        in.swiggy.android.permission.c cVar;
        this.f42305k = z;
        this.f42306l = str;
        in.swiggy.android.permission.d dVar = this.f42296a;
        if (dVar == null || (cVar = dVar.f62154d) == null) {
            return;
        }
        cVar.invoke();
    }

    public final void b(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        this.f42304j = str;
        this.f42303i = aVar;
    }

    public final void c(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        this.f42301g = kVar;
        this.f42302h = cVar;
    }

    public final void d(Fragment fragment, in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar, ThemeType themeType, Function2 function2) {
        FragmentManager supportFragmentManager;
        LabelFont font;
        LabelFont font2;
        fragment.getClass();
        themeType.getClass();
        if (aVar != null && fragment.getChildFragmentManager().findFragmentByTag("PN_PERMISSION_DIALOG") == null) {
            TextInfoV2 textInfoV2H = aVar.h();
            String title = textInfoV2H != null ? textInfoV2H.getTitle() : null;
            TextInfoV2 textInfoV2G = aVar.g();
            String title2 = textInfoV2G != null ? textInfoV2G.getTitle() : null;
            CTA ctaE = aVar.e();
            String text = ctaE != null ? ctaE.getText() : null;
            CTA ctaF = aVar.f();
            CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(2, title, title2, text, ctaF != null ? ctaF.getText() : null, false, false, true, false, themeType, null, 27584);
            int i2 = f.grey_white;
            Bundle arguments = customDialogV4M.getArguments();
            if (arguments != null) {
                arguments.putInt("closeIconBGTint", i2);
            }
            in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.b bVarB = aVar.b();
            if (bVarB != null) {
                in.swiggy.android.commons.utils.contextservice.c cVar = this.f42302h;
                customDialogV4M.z1(in.swiggy.android.utils.k.f(bVarB.c()), in.swiggy.android.utils.k.f(bVarB.a()), cVar != null ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), bVarB.b()) : null);
            }
            TextInfoV2 textInfoV2H2 = aVar.h();
            if (textInfoV2H2 != null && (font2 = textInfoV2H2.getFont()) != null) {
                DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font2, null);
                dlsFontZ.getClass();
                Bundle arguments2 = customDialogV4M.getArguments();
                if (arguments2 != null) {
                    arguments2.putInt("titleFontStyle", dlsFontZ.ordinal());
                }
            }
            TextInfoV2 textInfoV2G2 = aVar.g();
            if (textInfoV2G2 != null && (font = textInfoV2G2.getFont()) != null) {
                DlsFont dlsFontZ2 = in.swiggy.android.instamart_widgets.di.b.Z(font, null);
                dlsFontZ2.getClass();
                Bundle arguments3 = customDialogV4M.getArguments();
                if (arguments3 != null) {
                    arguments3.putInt("subtitleFontStyle", dlsFontZ2.ordinal());
                }
            }
            customDialogV4M.Q = new j(15, this, aVar);
            try {
                AppCompatActivity appCompatActivity = this.b;
                if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
                    return;
                }
                in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, supportFragmentManager, "PN_PERMISSION_DIALOG", false);
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f42303i;
                if (aVar2 != null) {
                    aVar2.a(aVar2.t(this.f42304j, "impression-swiggy-allow-notification", aVar.c(), 9999));
                }
                ((PNPermissionHelper$launchPNPermissionDialog$1$1) function2).invoke(CappingMode.VIEW, aVar);
            } catch (Exception e2) {
                w.l(f42295m, e2);
            }
        }
    }

    public /* synthetic */ d(in.swiggy.android.permission.e eVar, AppCompatActivity appCompatActivity, kotlin.jvm.functions.c cVar, b bVar, AppType appType) {
        this(eVar, appCompatActivity, cVar, bVar, BusinessLine.Food, appType);
    }
}
