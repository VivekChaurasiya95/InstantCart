package in.swiggy.android.fragments.actionButton;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.databinding.b0;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dlsutils.g;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/actionButton/ActionButtonDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/fragments/actionButton/c;", "Lin/swiggy/android/databinding/b0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionButtonDialogFragment extends BaseBottomSheetDialogFragment<c, b0> {
    public final e Z1;
    public final e a2;
    public final e b2;
    public k c2;
    public p d2;
    public in.swiggy.android.discovery.services.a e2;
    public d0 f2;
    public static final /* synthetic */ kotlin.reflect.k[] h2 = {new MutablePropertyReference1Impl(ActionButtonDialogFragment.class, "dataHolder", "getDataHolder()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, ActionButtonDialogFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(ActionButtonDialogFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0)};
    public static final e g2 = new e(19);

    public ActionButtonDialogFragment() {
        super(t.fragment_action_button_dialog, q.a(c.class));
        this.Z1 = new e(27);
        this.a2 = new e(27);
        this.b2 = new e(27);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        super.F1();
        if (L1() == BusinessLine.Events) {
            d0 d0Var = this.f2;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            J1(d0Var.e(L1(), null, (String) this.a2.getValue(this, h2[1])));
        }
    }

    public final BusinessLine L1() {
        return (BusinessLine) this.b2.getValue(this, h2[2]);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        d0 d0Var = this.f2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(L1(), null, (String) this.a2.getValue(this, h2[1]));
        int i3 = themeTypeE == null ? -1 : g.b[themeTypeE.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i2;
        Resources resources;
        view.getClass();
        super.onViewCreated(view, bundle);
        d0 d0Var = this.f2;
        DisplayMetrics displayMetrics = null;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        kotlin.reflect.k[] kVarArr = h2;
        ThemeType themeTypeE = d0Var.e(L1(), null, (String) this.a2.getValue(this, kVarArr[1]));
        c cVar = (c) E1();
        cVar.getClass();
        themeTypeE.getClass();
        int i3 = in.swiggy.android.foodcartcommons.services.c.F(themeTypeE) ? f.canvasSecondary : f.colorBackgroundSecondary;
        ObservableField observableField = cVar.f51367h;
        in.swiggy.android.mvvm.services.k kVar = cVar.f51366g;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int i4 = g.b[themeTypeE.ordinal()];
        if (i4 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i2 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        observableField.f(Integer.valueOf(kVar.t(i3, i2)));
        List<CTA> actionList = ((ActionButtonData) this.Z1.getValue(this, kVarArr[0])).getActionList();
        if (actionList != null) {
            RecyclerView recyclerView = ((b0) D1()).x;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.h(new in.swiggy.dls.componentkit.util.c(recyclerView.getResources().getDimensionPixelSize(in.swiggy.android.q.ttlm_default_elevation), (byte) 0, 1));
            Context context = recyclerView.getContext();
            context.getClass();
            j jVar = ((c) E1()).f51364e;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, L1(), null, null, false, false, 1022);
            i iVar = ((c) E1()).f51365f;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            recyclerView.setAdapter(new in.swiggy.android.dogallery.ui.i(context, actionList, aVarA, i.c(iVar, 0, false, null, false, 31), new b(this, 2)));
        }
        ((c) E1()).f51370k.f(Integer.valueOf(this.P ? 4 : 0));
        ((c) E1()).f51369j.observe(this, new l(26, new b(this, 0)));
        p pVar = this.d2;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        pVar.f().observe(getViewLifecycleOwner(), new m(new b(this, 1)));
        Context f30397e = getF30397e();
        if (f30397e != null && (resources = f30397e.getResources()) != null) {
            displayMetrics = resources.getDisplayMetrics();
        }
        ((b0) D1()).y.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(TypedValue.applyDimension(1, 24.0f, displayMetrics), 4));
        ((b0) D1()).y.setClipToOutline(false);
    }
}
