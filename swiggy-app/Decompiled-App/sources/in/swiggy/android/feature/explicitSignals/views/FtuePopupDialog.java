package in.swiggy.android.feature.explicitSignals.views;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.sdk.debugger.e;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.clusterwidget.databinding.i;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.explicitSignals.viewmodels.b;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.t;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/explicitSignals/views/FtuePopupDialog;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/explicitSignals/viewmodels/b;", "Lin/swiggy/android/clusterwidget/databinding/i;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FtuePopupDialog extends BaseBottomSheetDialogFragment<b, i> {
    public in.swiggy.android.analytics.interfaces.a Z1;
    public k a2;
    public final in.swiggy.android.commonapp.navigator.a b2;
    public final in.swiggy.android.commonapp.navigator.a c2;
    public final in.swiggy.android.commonapp.navigator.a d2;
    public boolean e2;
    public static final /* synthetic */ kotlin.reflect.k[] g2 = {new MutablePropertyReference1Impl(FtuePopupDialog.class, "sourceScreen", "getSourceScreen()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, FtuePopupDialog.class, "position", "getPosition()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(FtuePopupDialog.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0)};
    public static final in.swiggy.android.commonapp.navigator.a f2 = new in.swiggy.android.commonapp.navigator.a(14);
    public static final String h2 = q.a(FtuePopupDialog.class).f();

    public FtuePopupDialog() {
        super(t.explicit_ftue_popup, q.a(b.class));
        this.b2 = in.swiggy.android.instamart_widgets.di.a.g(this);
        this.c2 = in.swiggy.android.instamart_widgets.di.a.g(this);
        this.d2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        k kVar = this.a2;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String string = kVar.getString(in.swiggy.android.foodcommons.i.got_it_a11y_cta_content_description);
        k kVar2 = this.a2;
        if (kVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a(string, kVar2.getString(in.swiggy.android.foodcommons.i.got_it_a11y_cta_action));
        List list = (List) this.d2.getValue(this, g2[2]);
        if (list != null) {
            ((b) E1()).V3(list);
            ((b) E1()).U3(aVar);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i2 = 0;
        ((b) E1()).R3().f(Integer.valueOf(this.P ? 4 : 0));
        final int i3 = 1;
        if (!this.e2) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
            this.e2 = true;
        }
        ((b) E1()).S3().observe(this, new e(20, new Function1(this) { // from class: in.swiggy.android.feature.explicitSignals.views.a
            public final /* synthetic */ FtuePopupDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i2;
                View view2 = view;
                FtuePopupDialog ftuePopupDialog = this.b;
                Boolean bool = (Boolean) obj;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.a aVar = FtuePopupDialog.f2;
                        if (bool.booleanValue()) {
                            in.swiggy.android.analytics.interfaces.a aVar2 = ftuePopupDialog.Z1;
                            if (aVar2 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            if (aVar2 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            aVar2.a(aVar2.t((String) ftuePopupDialog.b2.getValue(ftuePopupDialog, FtuePopupDialog.g2[0]), "impression-close-hide-onboarding", "-", 9999));
                            in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                            ftuePopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.commonapp.navigator.a aVar3 = FtuePopupDialog.f2;
                        if (bool.booleanValue()) {
                            in.swiggy.android.analytics.interfaces.a aVar4 = ftuePopupDialog.Z1;
                            if (aVar4 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            if (aVar4 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            aVar4.d(aVar4.f(9999, (String) ftuePopupDialog.b2.getValue(ftuePopupDialog, FtuePopupDialog.g2[0]), "click-explicit-hide-onboarding", "-", "Got it"));
                            in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                            ftuePopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                }
            }
        }));
        ((b) E1()).T3().observe(this, new e(20, new Function1(this) { // from class: in.swiggy.android.feature.explicitSignals.views.a
            public final /* synthetic */ FtuePopupDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                View view2 = view;
                FtuePopupDialog ftuePopupDialog = this.b;
                Boolean bool = (Boolean) obj;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.a aVar = FtuePopupDialog.f2;
                        if (bool.booleanValue()) {
                            in.swiggy.android.analytics.interfaces.a aVar2 = ftuePopupDialog.Z1;
                            if (aVar2 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            if (aVar2 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            aVar2.a(aVar2.t((String) ftuePopupDialog.b2.getValue(ftuePopupDialog, FtuePopupDialog.g2[0]), "impression-close-hide-onboarding", "-", 9999));
                            in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                            ftuePopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.commonapp.navigator.a aVar3 = FtuePopupDialog.f2;
                        if (bool.booleanValue()) {
                            in.swiggy.android.analytics.interfaces.a aVar4 = ftuePopupDialog.Z1;
                            if (aVar4 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            if (aVar4 == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            aVar4.d(aVar4.f(9999, (String) ftuePopupDialog.b2.getValue(ftuePopupDialog, FtuePopupDialog.g2[0]), "click-explicit-hide-onboarding", "-", "Got it"));
                            in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                            ftuePopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                }
            }
        }));
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager fragmentManager, String str) {
        fragmentManager.getClass();
        in.swiggy.android.dodineoutwidgets.di.a.M(this, fragmentManager, str, true);
    }
}
