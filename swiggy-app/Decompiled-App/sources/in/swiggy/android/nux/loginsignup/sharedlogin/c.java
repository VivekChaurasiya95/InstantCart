package in.swiggy.android.nux.loginsignup.sharedlogin;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.nux.databinding.r;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.nux.onboarding.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60807a;
    public in.swiggy.dls.componentkit.snackbar.helpers.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f60808c;

    public c(SharedLoginOnboardingFragment sharedLoginOnboardingFragment, in.swiggy.android.commons.utils.a aVar) {
        sharedLoginOnboardingFragment.getClass();
        aVar.getClass();
        this.f60807a = aVar;
        this.f60808c = LazyKt.lazy(new b(sharedLoginOnboardingFragment, 1));
    }

    @Override // in.swiggy.android.nux.onboarding.services.interfaces.a
    public final void a(String str) {
        str.getClass();
    }

    @Override // in.swiggy.android.nux.onboarding.services.interfaces.a
    public final void h(g gVar) {
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.b;
        if (eVar != null) {
            eVar.b();
        }
        Lazy lazy = this.f60808c;
        Context context = ((r) lazy.getF87262a()).f10142e.getContext();
        if (context != null) {
            Drawable drawable = context.getDrawable(h.ic_close_icon_explicit_signal);
            if (drawable != null && gVar.f82057c == null) {
                gVar = g.a(gVar, new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new b(this, 0)), null, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
            }
            g gVar2 = gVar;
            boolean zC0 = com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.f60807a).a());
            try {
                View view = ((r) lazy.getF87262a()).f10142e;
                view.getClass();
                this.b = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar2, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, zC0, 12);
            } catch (Throwable th) {
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar2 = this.b;
                if (eVar2 != null) {
                    eVar2.b();
                }
                w.h("SharedLoginOnboardingFragmentBindingService", th.getMessage());
            }
            in.swiggy.dls.componentkit.snackbar.helpers.e eVar3 = this.b;
            if (eVar3 != null) {
                eVar3.c();
            }
        }
    }
}
