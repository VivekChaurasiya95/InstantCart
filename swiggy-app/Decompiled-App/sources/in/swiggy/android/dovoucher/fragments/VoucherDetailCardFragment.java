package in.swiggy.android.dovoucher.fragments;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.emoji2.text.j;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.g;
import com.moengage.sdk.debugger.e;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.bottomhalfcards.f;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dovoucher.viewmodels.k;
import in.swiggy.android.dovoucher.viewmodels.p;
import in.swiggy.android.screenshotcapture.kit.c0;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dovoucher/fragments/VoucherDetailCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/dovoucher/viewmodels/p;", "Lin/swiggy/android/dovoucher/databinding/b;", "<init>", "()V", "do-voucher"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VoucherDetailCardFragment extends BaseBottomSheetDialogFragment<p, in.swiggy.android.dovoucher.databinding.b> {
    public static final /* synthetic */ int c2 = 0;
    public DineoutRestaurantDetailActivity Z1;
    public in.swiggy.android.discovery.services.a a2;
    public d0 b2;

    public VoucherDetailCardFragment() {
        super(in.swiggy.android.dovoucher.c.fragment_voucher_detail_dialog, q.a(p.class));
    }

    public static void M1(FrameLayout frameLayout) {
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(frameLayout);
        bottomSheetBehaviorY.K();
        bottomSheetBehaviorY.E(false);
        bottomSheetBehaviorY.F(true);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = -2;
        frameLayout.setLayoutParams(layoutParams);
        bottomSheetBehaviorY.L(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1(boolean z) {
        SkuData skuData;
        Pair pair = (Pair) ((p) E1()).d4().getValue();
        if (pair == null || (skuData = (SkuData) pair.b) == null) {
            return;
        }
        SkuInfoData info = skuData.getInfo();
        ((p) E1()).e4(info != null ? info.getDeal() : null, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1() {
        Pair pair = (Pair) ((p) E1()).d4().getValue();
        if (pair == null) {
            return;
        }
        ((p) E1()).h4((SkuData) pair.b, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 8));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        this.Z1 = context instanceof DineoutRestaurantDetailActivity ? (DineoutRestaurantDetailActivity) context : null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        H1(false, false, true, false);
        super.onCreate(bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new f((g) dialogOnCreateDialog, this));
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        d0 d0Var = this.b2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, d0Var.b()));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view = getView();
        if (view != null) {
            in.swiggy.android.analytics.mixpanel.b.a(view, "voucher_detail_card");
            c0.a(view);
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        N1();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        p pVar = (p) E1();
        d0 d0Var = this.b2;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        pVar.j4(d0Var.i());
        in.swiggy.android.analytics.mixpanel.b.d(view, "voucher_detail_card");
        c0.b(view);
        final int i2 = 1;
        setCancelable(true);
        ((in.swiggy.android.dovoucher.databinding.b) D1()).Z(((p) E1()).U3());
        p pVar2 = (p) E1();
        in.swiggy.android.discovery.services.a aVar = this.a2;
        if (aVar == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        pVar2.i4(aVar);
        final int i3 = 3;
        ((p) E1()).V3().observe(getViewLifecycleOwner(), new e(15, new Function1(this) { // from class: in.swiggy.android.dovoucher.fragments.a
            public final /* synthetic */ VoucherDetailCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FrameLayout frameLayout;
                int i4 = i3;
                VoucherDetailCardFragment voucherDetailCardFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(false);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        int i6 = VoucherDetailCardFragment.c2;
                        if (pair != null) {
                            in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.e) pair.f87263a;
                            SkuData skuData = (SkuData) pair.b;
                            ((p) voucherDetailCardFragment.E1()).u.f(true);
                            DetailHalfCardView detailHalfCardView = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            detailHalfCardView.getClass();
                            detailHalfCardView.setVisibility(0);
                            DetailHalfCardView detailHalfCardView2 = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            String str = eVar.A;
                            if (str == null) {
                                str = "";
                            }
                            t tVar = str.length() > 0 ? new t(28, voucherDetailCardFragment, skuData, str) : null;
                            boolean z = eVar.S;
                            l lVar = z ? new l(24, voucherDetailCardFragment, skuData) : null;
                            Boolean bool = eVar.f83312a;
                            double d2 = eVar.b;
                            double d3 = eVar.f83313c;
                            DoTextInfoV2 doTextInfoV2 = eVar.f83314d;
                            DoTextInfoV2 doTextInfoV3 = eVar.f83315e;
                            String str2 = eVar.f83316f;
                            in.swiggy.android.dls.imageloading.e eVar2 = eVar.f83317g;
                            int i7 = eVar.f83318h;
                            Function0 function0 = eVar.f83319i;
                            Function0 function1 = eVar.f83320j;
                            w wVar = eVar.f83321k;
                            ExpiryTimerDataModel expiryTimerDataModel = eVar.f83322l;
                            Boolean bool2 = eVar.f83323m;
                            Boolean bool3 = eVar.n;
                            Boolean bool4 = eVar.o;
                            DoTextInfoV2 doTextInfoV4 = eVar.p;
                            String str3 = eVar.q;
                            in.swiggy.android.dls.imageloading.e eVar3 = eVar.r;
                            in.swiggy.android.dls.imageloading.e eVar4 = eVar.s;
                            DoTextInfoV2 doTextInfoV5 = eVar.t;
                            DoTextInfoV2 doTextInfoV6 = eVar.u;
                            in.swiggy.dls.common_component_kit.model.c cVar = eVar.v;
                            Function1 function2 = eVar.w;
                            String str4 = eVar.x;
                            String str5 = eVar.y;
                            List list = eVar.z;
                            String str6 = eVar.A;
                            String str7 = eVar.B;
                            String str8 = eVar.C;
                            ObservableInt observableInt = eVar.D;
                            ObservableField observableField = eVar.E;
                            ObservableField observableField2 = eVar.F;
                            ObservableField observableField3 = eVar.G;
                            ObservableField observableField4 = eVar.H;
                            boolean z2 = eVar.I;
                            boolean z3 = eVar.J;
                            k kVar = eVar.K;
                            k kVar2 = eVar.L;
                            boolean z4 = eVar.N;
                            in.swiggy.android.dls.imageloading.e eVar5 = eVar.O;
                            in.swiggy.android.commonsui.swipeslider.c cVar2 = eVar.P;
                            in.swiggy.android.commonsui.swipeslider.b bVar = eVar.Q;
                            ObservableBoolean observableBoolean = eVar.T;
                            ObservableBoolean observableBoolean2 = eVar.U;
                            boolean z5 = eVar.V;
                            list.getClass();
                            detailHalfCardView2.setDataModel(new in.swiggy.dls.do_component_kit.vouchercard.datamodel.e(bool, d2, d3, doTextInfoV2, doTextInfoV3, str2, eVar2, i7, function0, function1, wVar, expiryTimerDataModel, bool2, bool3, bool4, doTextInfoV4, str3, eVar3, eVar4, doTextInfoV5, doTextInfoV6, cVar, function2, str4, str5, list, str6, str7, str8, observableInt, observableField, observableField2, observableField3, observableField4, z2, z3, kVar, kVar2, tVar, z4, eVar5, cVar2, bVar, lVar, z, observableBoolean, observableBoolean2, z5));
                            Dialog dialog = voucherDetailCardFragment.getDialog();
                            g gVar = dialog instanceof g ? (g) dialog : null;
                            if (gVar != null && (frameLayout = (FrameLayout) gVar.findViewById(com.google.android.material.f.design_bottom_sheet)) != null) {
                                frameLayout.post(new b(voucherDetailCardFragment, frameLayout));
                            }
                        }
                        break;
                    case 2:
                        int i8 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(true);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    default:
                        int i9 = VoucherDetailCardFragment.c2;
                        if (((Boolean) obj).booleanValue()) {
                            voucherDetailCardFragment.dismissAllowingStateLoss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i4 = 0;
        ((p) E1()).X3().observe(getViewLifecycleOwner(), new e(15, new Function1(this) { // from class: in.swiggy.android.dovoucher.fragments.a
            public final /* synthetic */ VoucherDetailCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FrameLayout frameLayout;
                int i5 = i4;
                VoucherDetailCardFragment voucherDetailCardFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(false);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        int i7 = VoucherDetailCardFragment.c2;
                        if (pair != null) {
                            in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.e) pair.f87263a;
                            SkuData skuData = (SkuData) pair.b;
                            ((p) voucherDetailCardFragment.E1()).u.f(true);
                            DetailHalfCardView detailHalfCardView = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            detailHalfCardView.getClass();
                            detailHalfCardView.setVisibility(0);
                            DetailHalfCardView detailHalfCardView2 = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            String str = eVar.A;
                            if (str == null) {
                                str = "";
                            }
                            t tVar = str.length() > 0 ? new t(28, voucherDetailCardFragment, skuData, str) : null;
                            boolean z = eVar.S;
                            l lVar = z ? new l(24, voucherDetailCardFragment, skuData) : null;
                            Boolean bool = eVar.f83312a;
                            double d2 = eVar.b;
                            double d3 = eVar.f83313c;
                            DoTextInfoV2 doTextInfoV2 = eVar.f83314d;
                            DoTextInfoV2 doTextInfoV3 = eVar.f83315e;
                            String str2 = eVar.f83316f;
                            in.swiggy.android.dls.imageloading.e eVar2 = eVar.f83317g;
                            int i8 = eVar.f83318h;
                            Function0 function0 = eVar.f83319i;
                            Function0 function1 = eVar.f83320j;
                            w wVar = eVar.f83321k;
                            ExpiryTimerDataModel expiryTimerDataModel = eVar.f83322l;
                            Boolean bool2 = eVar.f83323m;
                            Boolean bool3 = eVar.n;
                            Boolean bool4 = eVar.o;
                            DoTextInfoV2 doTextInfoV4 = eVar.p;
                            String str3 = eVar.q;
                            in.swiggy.android.dls.imageloading.e eVar3 = eVar.r;
                            in.swiggy.android.dls.imageloading.e eVar4 = eVar.s;
                            DoTextInfoV2 doTextInfoV5 = eVar.t;
                            DoTextInfoV2 doTextInfoV6 = eVar.u;
                            in.swiggy.dls.common_component_kit.model.c cVar = eVar.v;
                            Function1 function2 = eVar.w;
                            String str4 = eVar.x;
                            String str5 = eVar.y;
                            List list = eVar.z;
                            String str6 = eVar.A;
                            String str7 = eVar.B;
                            String str8 = eVar.C;
                            ObservableInt observableInt = eVar.D;
                            ObservableField observableField = eVar.E;
                            ObservableField observableField2 = eVar.F;
                            ObservableField observableField3 = eVar.G;
                            ObservableField observableField4 = eVar.H;
                            boolean z2 = eVar.I;
                            boolean z3 = eVar.J;
                            k kVar = eVar.K;
                            k kVar2 = eVar.L;
                            boolean z4 = eVar.N;
                            in.swiggy.android.dls.imageloading.e eVar5 = eVar.O;
                            in.swiggy.android.commonsui.swipeslider.c cVar2 = eVar.P;
                            in.swiggy.android.commonsui.swipeslider.b bVar = eVar.Q;
                            ObservableBoolean observableBoolean = eVar.T;
                            ObservableBoolean observableBoolean2 = eVar.U;
                            boolean z5 = eVar.V;
                            list.getClass();
                            detailHalfCardView2.setDataModel(new in.swiggy.dls.do_component_kit.vouchercard.datamodel.e(bool, d2, d3, doTextInfoV2, doTextInfoV3, str2, eVar2, i8, function0, function1, wVar, expiryTimerDataModel, bool2, bool3, bool4, doTextInfoV4, str3, eVar3, eVar4, doTextInfoV5, doTextInfoV6, cVar, function2, str4, str5, list, str6, str7, str8, observableInt, observableField, observableField2, observableField3, observableField4, z2, z3, kVar, kVar2, tVar, z4, eVar5, cVar2, bVar, lVar, z, observableBoolean, observableBoolean2, z5));
                            Dialog dialog = voucherDetailCardFragment.getDialog();
                            g gVar = dialog instanceof g ? (g) dialog : null;
                            if (gVar != null && (frameLayout = (FrameLayout) gVar.findViewById(com.google.android.material.f.design_bottom_sheet)) != null) {
                                frameLayout.post(new b(voucherDetailCardFragment, frameLayout));
                            }
                        }
                        break;
                    case 2:
                        int i9 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(true);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    default:
                        int i10 = VoucherDetailCardFragment.c2;
                        if (((Boolean) obj).booleanValue()) {
                            voucherDetailCardFragment.dismissAllowingStateLoss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i5 = 2;
        ((p) E1()).Y3().observe(getViewLifecycleOwner(), new e(15, new Function1(this) { // from class: in.swiggy.android.dovoucher.fragments.a
            public final /* synthetic */ VoucherDetailCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FrameLayout frameLayout;
                int i6 = i5;
                VoucherDetailCardFragment voucherDetailCardFragment = this.b;
                switch (i6) {
                    case 0:
                        int i7 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(false);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        int i8 = VoucherDetailCardFragment.c2;
                        if (pair != null) {
                            in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.e) pair.f87263a;
                            SkuData skuData = (SkuData) pair.b;
                            ((p) voucherDetailCardFragment.E1()).u.f(true);
                            DetailHalfCardView detailHalfCardView = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            detailHalfCardView.getClass();
                            detailHalfCardView.setVisibility(0);
                            DetailHalfCardView detailHalfCardView2 = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            String str = eVar.A;
                            if (str == null) {
                                str = "";
                            }
                            t tVar = str.length() > 0 ? new t(28, voucherDetailCardFragment, skuData, str) : null;
                            boolean z = eVar.S;
                            l lVar = z ? new l(24, voucherDetailCardFragment, skuData) : null;
                            Boolean bool = eVar.f83312a;
                            double d2 = eVar.b;
                            double d3 = eVar.f83313c;
                            DoTextInfoV2 doTextInfoV2 = eVar.f83314d;
                            DoTextInfoV2 doTextInfoV3 = eVar.f83315e;
                            String str2 = eVar.f83316f;
                            in.swiggy.android.dls.imageloading.e eVar2 = eVar.f83317g;
                            int i9 = eVar.f83318h;
                            Function0 function0 = eVar.f83319i;
                            Function0 function1 = eVar.f83320j;
                            w wVar = eVar.f83321k;
                            ExpiryTimerDataModel expiryTimerDataModel = eVar.f83322l;
                            Boolean bool2 = eVar.f83323m;
                            Boolean bool3 = eVar.n;
                            Boolean bool4 = eVar.o;
                            DoTextInfoV2 doTextInfoV4 = eVar.p;
                            String str3 = eVar.q;
                            in.swiggy.android.dls.imageloading.e eVar3 = eVar.r;
                            in.swiggy.android.dls.imageloading.e eVar4 = eVar.s;
                            DoTextInfoV2 doTextInfoV5 = eVar.t;
                            DoTextInfoV2 doTextInfoV6 = eVar.u;
                            in.swiggy.dls.common_component_kit.model.c cVar = eVar.v;
                            Function1 function2 = eVar.w;
                            String str4 = eVar.x;
                            String str5 = eVar.y;
                            List list = eVar.z;
                            String str6 = eVar.A;
                            String str7 = eVar.B;
                            String str8 = eVar.C;
                            ObservableInt observableInt = eVar.D;
                            ObservableField observableField = eVar.E;
                            ObservableField observableField2 = eVar.F;
                            ObservableField observableField3 = eVar.G;
                            ObservableField observableField4 = eVar.H;
                            boolean z2 = eVar.I;
                            boolean z3 = eVar.J;
                            k kVar = eVar.K;
                            k kVar2 = eVar.L;
                            boolean z4 = eVar.N;
                            in.swiggy.android.dls.imageloading.e eVar5 = eVar.O;
                            in.swiggy.android.commonsui.swipeslider.c cVar2 = eVar.P;
                            in.swiggy.android.commonsui.swipeslider.b bVar = eVar.Q;
                            ObservableBoolean observableBoolean = eVar.T;
                            ObservableBoolean observableBoolean2 = eVar.U;
                            boolean z5 = eVar.V;
                            list.getClass();
                            detailHalfCardView2.setDataModel(new in.swiggy.dls.do_component_kit.vouchercard.datamodel.e(bool, d2, d3, doTextInfoV2, doTextInfoV3, str2, eVar2, i9, function0, function1, wVar, expiryTimerDataModel, bool2, bool3, bool4, doTextInfoV4, str3, eVar3, eVar4, doTextInfoV5, doTextInfoV6, cVar, function2, str4, str5, list, str6, str7, str8, observableInt, observableField, observableField2, observableField3, observableField4, z2, z3, kVar, kVar2, tVar, z4, eVar5, cVar2, bVar, lVar, z, observableBoolean, observableBoolean2, z5));
                            Dialog dialog = voucherDetailCardFragment.getDialog();
                            g gVar = dialog instanceof g ? (g) dialog : null;
                            if (gVar != null && (frameLayout = (FrameLayout) gVar.findViewById(com.google.android.material.f.design_bottom_sheet)) != null) {
                                frameLayout.post(new b(voucherDetailCardFragment, frameLayout));
                            }
                        }
                        break;
                    case 2:
                        int i10 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(true);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    default:
                        int i11 = VoucherDetailCardFragment.c2;
                        if (((Boolean) obj).booleanValue()) {
                            voucherDetailCardFragment.dismissAllowingStateLoss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        ((p) E1()).d4().observe(getViewLifecycleOwner(), new e(15, new Function1(this) { // from class: in.swiggy.android.dovoucher.fragments.a
            public final /* synthetic */ VoucherDetailCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FrameLayout frameLayout;
                int i6 = i2;
                VoucherDetailCardFragment voucherDetailCardFragment = this.b;
                switch (i6) {
                    case 0:
                        int i7 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(false);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        int i8 = VoucherDetailCardFragment.c2;
                        if (pair != null) {
                            in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.e) pair.f87263a;
                            SkuData skuData = (SkuData) pair.b;
                            ((p) voucherDetailCardFragment.E1()).u.f(true);
                            DetailHalfCardView detailHalfCardView = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            detailHalfCardView.getClass();
                            detailHalfCardView.setVisibility(0);
                            DetailHalfCardView detailHalfCardView2 = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                            String str = eVar.A;
                            if (str == null) {
                                str = "";
                            }
                            t tVar = str.length() > 0 ? new t(28, voucherDetailCardFragment, skuData, str) : null;
                            boolean z = eVar.S;
                            l lVar = z ? new l(24, voucherDetailCardFragment, skuData) : null;
                            Boolean bool = eVar.f83312a;
                            double d2 = eVar.b;
                            double d3 = eVar.f83313c;
                            DoTextInfoV2 doTextInfoV2 = eVar.f83314d;
                            DoTextInfoV2 doTextInfoV3 = eVar.f83315e;
                            String str2 = eVar.f83316f;
                            in.swiggy.android.dls.imageloading.e eVar2 = eVar.f83317g;
                            int i9 = eVar.f83318h;
                            Function0 function0 = eVar.f83319i;
                            Function0 function1 = eVar.f83320j;
                            w wVar = eVar.f83321k;
                            ExpiryTimerDataModel expiryTimerDataModel = eVar.f83322l;
                            Boolean bool2 = eVar.f83323m;
                            Boolean bool3 = eVar.n;
                            Boolean bool4 = eVar.o;
                            DoTextInfoV2 doTextInfoV4 = eVar.p;
                            String str3 = eVar.q;
                            in.swiggy.android.dls.imageloading.e eVar3 = eVar.r;
                            in.swiggy.android.dls.imageloading.e eVar4 = eVar.s;
                            DoTextInfoV2 doTextInfoV5 = eVar.t;
                            DoTextInfoV2 doTextInfoV6 = eVar.u;
                            in.swiggy.dls.common_component_kit.model.c cVar = eVar.v;
                            Function1 function2 = eVar.w;
                            String str4 = eVar.x;
                            String str5 = eVar.y;
                            List list = eVar.z;
                            String str6 = eVar.A;
                            String str7 = eVar.B;
                            String str8 = eVar.C;
                            ObservableInt observableInt = eVar.D;
                            ObservableField observableField = eVar.E;
                            ObservableField observableField2 = eVar.F;
                            ObservableField observableField3 = eVar.G;
                            ObservableField observableField4 = eVar.H;
                            boolean z2 = eVar.I;
                            boolean z3 = eVar.J;
                            k kVar = eVar.K;
                            k kVar2 = eVar.L;
                            boolean z4 = eVar.N;
                            in.swiggy.android.dls.imageloading.e eVar5 = eVar.O;
                            in.swiggy.android.commonsui.swipeslider.c cVar2 = eVar.P;
                            in.swiggy.android.commonsui.swipeslider.b bVar = eVar.Q;
                            ObservableBoolean observableBoolean = eVar.T;
                            ObservableBoolean observableBoolean2 = eVar.U;
                            boolean z5 = eVar.V;
                            list.getClass();
                            detailHalfCardView2.setDataModel(new in.swiggy.dls.do_component_kit.vouchercard.datamodel.e(bool, d2, d3, doTextInfoV2, doTextInfoV3, str2, eVar2, i9, function0, function1, wVar, expiryTimerDataModel, bool2, bool3, bool4, doTextInfoV4, str3, eVar3, eVar4, doTextInfoV5, doTextInfoV6, cVar, function2, str4, str5, list, str6, str7, str8, observableInt, observableField, observableField2, observableField3, observableField4, z2, z3, kVar, kVar2, tVar, z4, eVar5, cVar2, bVar, lVar, z, observableBoolean, observableBoolean2, z5));
                            Dialog dialog = voucherDetailCardFragment.getDialog();
                            g gVar = dialog instanceof g ? (g) dialog : null;
                            if (gVar != null && (frameLayout = (FrameLayout) gVar.findViewById(com.google.android.material.f.design_bottom_sheet)) != null) {
                                frameLayout.post(new b(voucherDetailCardFragment, frameLayout));
                            }
                        }
                        break;
                    case 2:
                        int i10 = VoucherDetailCardFragment.c2;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((p) voucherDetailCardFragment.E1()).b4()).T()) {
                            voucherDetailCardFragment.L1(true);
                        } else {
                            voucherDetailCardFragment.dismiss();
                        }
                        break;
                    default:
                        int i11 = VoucherDetailCardFragment.c2;
                        if (((Boolean) obj).booleanValue()) {
                            voucherDetailCardFragment.dismissAllowingStateLoss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        getViewLifecycleOwner().getLifecycle().addObserver(new j(this));
        this.W = true;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        return true;
    }
}
