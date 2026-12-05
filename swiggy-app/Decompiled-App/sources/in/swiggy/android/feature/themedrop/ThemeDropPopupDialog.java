package in.swiggy.android.feature.themedrop;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.moengage.sdk.debugger.e;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.clusterwidget.databinding.j;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/themedrop/ThemeDropPopupDialog;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/themedrop/c;", "Lin/swiggy/android/clusterwidget/databinding/j;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeDropPopupDialog extends BaseBottomSheetDialogFragment<c, j> {
    public boolean Z1;
    public in.swiggy.android.commons.utils.contextservice.c a2;
    public in.swiggy.android.deeplink.c b2;
    public in.swiggy.android.analytics.interfaces.a c2;
    public final in.swiggy.android.commonapp.navigator.a d2;
    public final in.swiggy.android.commonapp.navigator.a e2;
    public static final /* synthetic */ k[] g2 = {new MutablePropertyReference1Impl(ThemeDropPopupDialog.class, "popupInfo", "getPopupInfo()Lin/swiggy/android/tejas/commons/listing/grid/model/PopupInfo;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, ThemeDropPopupDialog.class, "sourceScreen", "getSourceScreen()Ljava/lang/String;", 0)};
    public static final d f2 = new d(17);
    public static final String h2 = q.a(ThemeDropPopupDialog.class).f();

    public ThemeDropPopupDialog() {
        super(t.theme_drop_popup, q.a(c.class));
        this.Z1 = true;
        this.d2 = in.swiggy.android.instamart_widgets.di.a.g(this);
        this.e2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        super.F1();
        ViewParent parent = requireView().getParent();
        parent.getClass();
        ((ViewGroup) parent).getLayoutParams().height = -1;
    }

    public final in.swiggy.android.analytics.interfaces.a L1() {
        in.swiggy.android.analytics.interfaces.a aVar = this.c2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        if (this.Z1) {
            in.swiggy.android.analytics.interfaces.a aVarL1 = L1();
            in.swiggy.android.analytics.interfaces.a aVarL2 = L1();
            String str = (String) this.e2.getValue(this, g2[1]);
            if (str == null) {
                str = "-";
            }
            aVarL1.d(aVarL2.q(str, "click-theme-drop-popup", "", "", "Close"));
        } else {
            this.Z1 = true;
        }
        super.dismiss();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PopupInfo popupInfo = (PopupInfo) this.d2.getValue(this, g2[0]);
        if (popupInfo != null) {
            ((c) E1()).T3(popupInfo);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.analytics.interfaces.a aVarL1 = L1();
        in.swiggy.android.analytics.interfaces.a aVarL2 = L1();
        final int i2 = 1;
        String str = (String) this.e2.getValue(this, g2[1]);
        if (str == null) {
            str = "-";
        }
        aVarL1.a(aVarL2.g(str, "impression-theme-drop-popup", "", ""));
        final int i3 = 0;
        this.X = false;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.a2;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        ((in.swiggy.android.commons.utils.contextservice.b) cVar).O(500L);
        ((c) E1()).S3().observe(getViewLifecycleOwner(), new e(22, new Function1(this) { // from class: in.swiggy.android.feature.themedrop.a
            public final /* synthetic */ ThemeDropPopupDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AppCompatActivity appCompatActivityO;
                Context f30397e;
                int i4 = i3;
                ThemeDropPopupDialog themeDropPopupDialog = this.b;
                switch (i4) {
                    case 0:
                        d dVar = ThemeDropPopupDialog.f2;
                        if (((Boolean) obj).booleanValue()) {
                            themeDropPopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                    default:
                        Cta cta = (Cta) obj;
                        d dVar2 = ThemeDropPopupDialog.f2;
                        in.swiggy.android.analytics.interfaces.a aVarL3 = themeDropPopupDialog.L1();
                        in.swiggy.android.analytics.interfaces.a aVarL4 = themeDropPopupDialog.L1();
                        String str2 = (String) themeDropPopupDialog.e2.getValue(themeDropPopupDialog, ThemeDropPopupDialog.g2[1]);
                        if (str2 == null) {
                            str2 = "-";
                        }
                        aVarL3.d(aVarL4.q(str2, "click-theme-drop-popup", "", "", "Proceed"));
                        String upperCase = cta.getType().toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        if (upperCase.equals("DEEPLINK") && ((StringsKt.K(cta.getLink(), "http", false) || StringsKt.K(cta.getLink(), "swiggy://", false)) && (appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(themeDropPopupDialog)) != null)) {
                            in.swiggy.android.deeplink.c cVar2 = themeDropPopupDialog.b2;
                            if (cVar2 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(cta.getLink()));
                            if (cVar2.a(intent, appCompatActivityO, true) == null && (f30397e = themeDropPopupDialog.getF30397e()) != null) {
                                in.swiggy.android.orderdetails.utils.b.a0(f30397e, "Please try again later", 0);
                            }
                            themeDropPopupDialog.Z1 = false;
                            themeDropPopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                }
            }
        }));
        ((c) E1()).R3().observe(getViewLifecycleOwner(), new e(22, new Function1(this) { // from class: in.swiggy.android.feature.themedrop.a
            public final /* synthetic */ ThemeDropPopupDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AppCompatActivity appCompatActivityO;
                Context f30397e;
                int i4 = i2;
                ThemeDropPopupDialog themeDropPopupDialog = this.b;
                switch (i4) {
                    case 0:
                        d dVar = ThemeDropPopupDialog.f2;
                        if (((Boolean) obj).booleanValue()) {
                            themeDropPopupDialog.dismiss();
                        }
                        return Unit.f87273a;
                    default:
                        Cta cta = (Cta) obj;
                        d dVar2 = ThemeDropPopupDialog.f2;
                        in.swiggy.android.analytics.interfaces.a aVarL3 = themeDropPopupDialog.L1();
                        in.swiggy.android.analytics.interfaces.a aVarL4 = themeDropPopupDialog.L1();
                        String str2 = (String) themeDropPopupDialog.e2.getValue(themeDropPopupDialog, ThemeDropPopupDialog.g2[1]);
                        if (str2 == null) {
                            str2 = "-";
                        }
                        aVarL3.d(aVarL4.q(str2, "click-theme-drop-popup", "", "", "Proceed"));
                        String upperCase = cta.getType().toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        if (upperCase.equals("DEEPLINK") && ((StringsKt.K(cta.getLink(), "http", false) || StringsKt.K(cta.getLink(), "swiggy://", false)) && (appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(themeDropPopupDialog)) != null)) {
                            in.swiggy.android.deeplink.c cVar2 = themeDropPopupDialog.b2;
                            if (cVar2 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(cta.getLink()));
                            if (cVar2.a(intent, appCompatActivityO, true) == null && (f30397e = themeDropPopupDialog.getF30397e()) != null) {
                                in.swiggy.android.orderdetails.utils.b.a0(f30397e, "Please try again later", 0);
                            }
                            themeDropPopupDialog.Z1 = false;
                            themeDropPopupDialog.dismiss();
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
