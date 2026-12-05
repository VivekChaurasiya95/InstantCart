package in.swiggy.android.menupage.subpages.pockethero;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import dagger.android.support.DaggerDialogFragment;
import dagger.internal.e;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.menupage.f;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/menupage/subpages/pockethero/PocketHeroOfferPopUpFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PocketHeroOfferPopUpFragment extends DaggerDialogFragment {
    public e O;
    public final Lazy P;

    public PocketHeroOfferPopUpFragment() {
        b bVar = new b(this, q.a(c.class), this);
        Lazy lazy = p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) bVar);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, o.DialogStyle);
        setCancelable(true);
        c cVarU1 = u1();
        Bundle arguments = getArguments();
        cVarU1.getClass();
        if (arguments == null || !arguments.containsKey("pocketHeroMenuHeaderPopUp")) {
            return;
        }
        String string = arguments.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
        if (string == null) {
            string = "";
        }
        cVarU1.b = string;
        cVarU1.f56654a = (PocketHeroMenuHeaderPopUp) arguments.getParcelable("pocketHeroMenuHeaderPopUp");
        String string2 = arguments.getString("auto_show");
        cVarU1.f56655c = string2 != null ? string2 : "";
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String entityId;
        String entityType;
        Window window;
        Window window2;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        Dialog dialog3 = getDialog();
        int i2 = 0;
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(requireContext().getColor(f.black_transparent)));
        }
        c cVarU1 = u1();
        CappingMode cappingMode = CappingMode.VIEW;
        cVarU1.getClass();
        cappingMode.getClass();
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = cVarU1.f56654a;
        if ((pocketHeroMenuHeaderPopUp != null ? pocketHeroMenuHeaderPopUp.getEntityId() : null) != null) {
            in.swiggy.android.cappingsdk.b bVar = cVarU1.f56656d;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp2 = cVarU1.f56654a;
            String str = "";
            if (pocketHeroMenuHeaderPopUp2 == null || (entityId = pocketHeroMenuHeaderPopUp2.getEntityId()) == null) {
                entityId = "";
            }
            PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp3 = cVarU1.f56654a;
            if (pocketHeroMenuHeaderPopUp3 != null && (entityType = pocketHeroMenuHeaderPopUp3.getEntityType()) != null) {
                str = entityType;
            }
            PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp4 = cVarU1.f56654a;
            bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(entityId, str, pocketHeroMenuHeaderPopUp4 != null ? pocketHeroMenuHeaderPopUp4.getFrequencyCapping() : null, true));
        }
        c cVarU2 = u1();
        cVarU2.getClass();
        try {
            in.swiggy.android.analytics.interfaces.a aVar = cVarU2.f56659g;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(0, "menu", "impression_benefit_popup", cVarU2.b, in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair("category", "POCKETHERO"), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, cVarU2.b), new Pair("auto_show", cVarU2.f56655c))));
            in.swiggy.android.analytics.interfaces.a aVar2 = cVarU2.f56659g;
            if (aVar2 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            aVar2.a(cVarF);
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
            composeView.setContent(new androidx.compose.runtime.internal.f(new a(this, i2), true, -1634256500));
            return composeView;
        } catch (Exception e2) {
            w.l("PocketHeroOfferPopUpFragment", e2);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        u1().K3("Dismiss");
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    public final c u1() {
        return (c) this.P.getF87262a();
    }
}
