package in.swiggy.android.dodigitalmenu.ui.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dodigitalmenu.viewmodel.r0;
import in.swiggy.android.dodigitalmenu.viewmodel.s0;
import in.swiggy.dls.dodigitalmenu.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dodigitalmenu/ui/bottomsheet/TablePinBottomSheetFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "Companion", "in/swiggy/android/dodigitalmenu/ui/bottomsheet/c", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TablePinBottomSheetFragment extends DaggerDialogFragment {
    public final in.swiggy.android.commonapp.navigator.a O;
    public final in.swiggy.android.commonapp.navigator.a P;
    public final in.swiggy.android.commonapp.navigator.a Q;
    public final in.swiggy.android.commonapp.navigator.a R;
    public final in.swiggy.android.commonapp.navigator.a S;
    public final in.swiggy.android.commonapp.navigator.a T;
    public in.swiggy.android.dodigitalmenu.ui.fragment.b U;
    public com.bureau.backendconfig.di.c V;
    public final Lazy W;
    public static final /* synthetic */ k[] X = {new MutablePropertyReference1Impl(TablePinBottomSheetFragment.class, "tablePin", "getTablePin()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, TablePinBottomSheetFragment.class, "hostName", "getHostName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(TablePinBottomSheetFragment.class, "mode", "getMode()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(TablePinBottomSheetFragment.class, "themeString", "getThemeString()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(TablePinBottomSheetFragment.class, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(TablePinBottomSheetFragment.class, DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "getTableId()Ljava/lang/String;", 0)};

    @NotNull
    public static final c Companion = new c();

    public TablePinBottomSheetFragment() {
        int i2 = 28;
        this.O = new in.swiggy.android.commonapp.navigator.a(i2);
        this.P = new in.swiggy.android.commonapp.navigator.a(i2);
        this.Q = new in.swiggy.android.commonapp.navigator.a(i2);
        this.R = new in.swiggy.android.commonapp.navigator.a(i2);
        this.S = new in.swiggy.android.commonapp.navigator.a(i2);
        this.T = new in.swiggy.android.commonapp.navigator.a(i2);
        d dVar = new d(this, q.a(s0.class), this);
        Lazy lazy = p.f32020a;
        this.W = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, g.BottomSheetDialogStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new f(new a(this, 1), true, 1892127596));
        return composeView;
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

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object bVar;
        view.getClass();
        super.onViewCreated(view, bundle);
        Lazy lazy = this.W;
        s0 s0Var = (s0) lazy.getF87262a();
        k[] kVarArr = X;
        int i2 = 0;
        String str = (String) this.O.getValue(this, kVarArr[0]);
        String str2 = (String) this.P.getValue(this, kVarArr[1]);
        String str3 = (String) this.Q.getValue(this, kVarArr[2]);
        String str4 = (String) this.S.getValue(this, kVarArr[4]);
        String str5 = (String) this.T.getValue(this, kVarArr[5]);
        in.swiggy.android.mvvm.services.k kVar = s0Var.f46490a;
        if (str == null) {
            str = "";
        }
        s0Var.f46495g = str;
        if (str2 == null) {
            str2 = "";
        }
        s0Var.f46496h = str2;
        if (str4 == null) {
            str4 = "";
        }
        s0Var.f46497i = str4;
        if (str5 == null) {
            str5 = "";
        }
        s0Var.f46498j = str5;
        q0 q0Var = s0Var.f46491c;
        if (Intrinsics.e(str3, "show")) {
            bVar = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b(s0Var.f46495g, kVar.getString(in.swiggy.dls.dodigitalmenu.f.table_pin_title), kVar.getString(in.swiggy.dls.dodigitalmenu.f.table_pin_subtitle), kVar.getString(in.swiggy.dls.dodigitalmenu.f.ok_got_it_message), new in.swiggy.android.dodigitalmenu.viewmodel.q0(s0Var, 0), 112);
        } else if (Intrinsics.e(str3, "enter")) {
            bVar = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a(s0Var.f46496h, s0Var.f46495g.length(), new r0(s0Var, 0), new in.swiggy.android.dodigitalmenu.viewmodel.q0(s0Var, 1), 28);
        } else {
            bVar = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b(s0Var.f46495g, kVar.getString(in.swiggy.dls.dodigitalmenu.f.table_pin_title), kVar.getString(in.swiggy.dls.dodigitalmenu.f.table_pin_subtitle), kVar.getString(in.swiggy.dls.dodigitalmenu.f.ok_got_it_message), new in.swiggy.android.dodigitalmenu.viewmodel.q0(s0Var, 2), 112);
        }
        q0Var.getClass();
        q0Var.l(null, bVar);
        ((s0) lazy.getF87262a()).f46499k = new a(this, i2);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TablePinBottomSheetFragment$observeExternalTrigger$1(this, null), 3);
    }
}
