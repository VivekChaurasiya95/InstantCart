package in.swiggy.android.fragments;

import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.HttpHeaders;
import in.swiggy.android.commonapp.databinding.n0;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/DirectionsToReachBottomDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/viewmodels/address/g;", "Lin/swiggy/android/commonapp/databinding/n0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DirectionsToReachBottomDialogFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.mvvm.viewmodels.address.g, n0> {
    public boolean Z1;
    public final in.swiggy.android.commonapp.navigator.e a2;
    public final in.swiggy.android.commonapp.navigator.e b2;
    public final in.swiggy.android.commonapp.navigator.e c2;
    public String d2;
    public Function2 e2;
    public dagger.b f2;
    public in.swiggy.android.analytics.newrelic.b g2;
    public final Lazy h2;
    public final in.swiggy.android.permission.e i2;
    public static final /* synthetic */ k[] k2 = {new MutablePropertyReference1Impl(DirectionsToReachBottomDialogFragment.class, "address", "getAddress()Lin/swiggy/android/tejas/feature/address/model/Address;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, DirectionsToReachBottomDialogFragment.class, HttpHeaders.OPERATION_TYPE, "getOperationType()Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;", 0), new MutablePropertyReference1Impl(DirectionsToReachBottomDialogFragment.class, "source", "getSource()Ljava/lang/String;", 0)};
    public static final in.swiggy.android.commonapp.navigator.d j2 = new in.swiggy.android.commonapp.navigator.d(18);

    public DirectionsToReachBottomDialogFragment() {
        super(in.swiggy.android.commonapp.i.directions_to_reach_bottom_dialog_fragment, q.a(in.swiggy.android.mvvm.viewmodels.address.g.class));
        this.a2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.b2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.c2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.d2 = "";
        this.h2 = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 26));
        this.i2 = new in.swiggy.android.permission.e(this, z.c("android.permission.RECORD_AUDIO"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dagger.b bVar = this.f2;
        if (bVar == null) {
            Intrinsics.l("voiceDirectionsControllerServiceMembersInjector");
            throw null;
        }
        Lazy lazy = this.h2;
        bVar.injectMembers((in.swiggy.android.controllerservices.impl.b) lazy.getF87262a());
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).d4((in.swiggy.android.controllerservices.impl.b) lazy.getF87262a());
        in.swiggy.android.mvvm.viewmodels.address.g gVar = (in.swiggy.android.mvvm.viewmodels.address.g) E1();
        k[] kVarArr = k2;
        gVar.b4((String) this.c2.getValue(this, kVarArr[2]));
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).c4((Address) this.a2.getValue(this, kVarArr[0]));
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).a4(this.d2);
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).Z3(this.Z1);
        Function2 function2 = this.e2;
        if (function2 != null) {
            ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).X3(function2);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setStatusBarColor(dialogOnCreateDialog.getContext().getColor(in.swiggy.android.commonsui.ui.f.transparent));
        }
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).S3()).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).O3();
        super.onPause();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).P3();
        super.onResume();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i2 = 0;
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).T3().f(Integer.valueOf(this.P ? 4 : 0));
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).U3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(24, new Function1(this) { // from class: in.swiggy.android.fragments.c
            public final /* synthetic */ DirectionsToReachBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = DirectionsToReachBottomDialogFragment.j2;
                        ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).O3();
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.d dVar2 = DirectionsToReachBottomDialogFragment.j2;
                        Function2 function2 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).u;
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, String.valueOf(((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).f58045i.b));
                        }
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.d dVar3 = DirectionsToReachBottomDialogFragment.j2;
                        in.swiggy.android.mvvm.viewmodels.address.k kVarW3 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).W3();
                        jVar.getClass();
                        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVarW3.s;
                        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = kVarW3.f58054d;
                        String str = kVarW3.n;
                        String str2 = kVarW3.f58057g;
                        if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            kVarW3.Z3();
                            kVarW3.b4();
                        } else if (jVar instanceof in.swiggy.android.permission.h) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            voiceDirectionsDetailAnalyticsData.g(String.valueOf(kVarW3.V3().a()), "False", "Record Audio Permission Denied");
                            in.swiggy.android.utils.c.j(str2, voiceDirectionsDetailAnalyticsData, str, kVarW3.T3());
                            kVarW3.K = androidx.core.app.d.y(kVarW3.V3().f39082a, "android.permission.RECORD_AUDIO");
                            kVarW3.u.f(true);
                            kVarW3.w.f(kVarW3.f58056f.getString(m.string_audio_permissions_needed_for_feature));
                            kVarW3.v.f(true);
                        }
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar4 = DirectionsToReachBottomDialogFragment.j2;
                        if (((Boolean) obj).booleanValue()) {
                            directionsToReachBottomDialogFragment.i2.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).V3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(24, new Function1(this) { // from class: in.swiggy.android.fragments.c
            public final /* synthetic */ DirectionsToReachBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = DirectionsToReachBottomDialogFragment.j2;
                        ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).O3();
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.d dVar2 = DirectionsToReachBottomDialogFragment.j2;
                        Function2 function2 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).u;
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, String.valueOf(((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).f58045i.b));
                        }
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.d dVar3 = DirectionsToReachBottomDialogFragment.j2;
                        in.swiggy.android.mvvm.viewmodels.address.k kVarW3 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).W3();
                        jVar.getClass();
                        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVarW3.s;
                        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = kVarW3.f58054d;
                        String str = kVarW3.n;
                        String str2 = kVarW3.f58057g;
                        if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            kVarW3.Z3();
                            kVarW3.b4();
                        } else if (jVar instanceof in.swiggy.android.permission.h) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            voiceDirectionsDetailAnalyticsData.g(String.valueOf(kVarW3.V3().a()), "False", "Record Audio Permission Denied");
                            in.swiggy.android.utils.c.j(str2, voiceDirectionsDetailAnalyticsData, str, kVarW3.T3());
                            kVarW3.K = androidx.core.app.d.y(kVarW3.V3().f39082a, "android.permission.RECORD_AUDIO");
                            kVarW3.u.f(true);
                            kVarW3.w.f(kVarW3.f58056f.getString(m.string_audio_permissions_needed_for_feature));
                            kVarW3.v.f(true);
                        }
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar4 = DirectionsToReachBottomDialogFragment.j2;
                        if (((Boolean) obj).booleanValue()) {
                            directionsToReachBottomDialogFragment.i2.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i4 = 2;
        this.i2.d().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(24, new Function1(this) { // from class: in.swiggy.android.fragments.c
            public final /* synthetic */ DirectionsToReachBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = DirectionsToReachBottomDialogFragment.j2;
                        ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).O3();
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.d dVar2 = DirectionsToReachBottomDialogFragment.j2;
                        Function2 function2 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).u;
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, String.valueOf(((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).f58045i.b));
                        }
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.d dVar3 = DirectionsToReachBottomDialogFragment.j2;
                        in.swiggy.android.mvvm.viewmodels.address.k kVarW3 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).W3();
                        jVar.getClass();
                        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVarW3.s;
                        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = kVarW3.f58054d;
                        String str = kVarW3.n;
                        String str2 = kVarW3.f58057g;
                        if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            kVarW3.Z3();
                            kVarW3.b4();
                        } else if (jVar instanceof in.swiggy.android.permission.h) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            voiceDirectionsDetailAnalyticsData.g(String.valueOf(kVarW3.V3().a()), "False", "Record Audio Permission Denied");
                            in.swiggy.android.utils.c.j(str2, voiceDirectionsDetailAnalyticsData, str, kVarW3.T3());
                            kVarW3.K = androidx.core.app.d.y(kVarW3.V3().f39082a, "android.permission.RECORD_AUDIO");
                            kVarW3.u.f(true);
                            kVarW3.w.f(kVarW3.f58056f.getString(m.string_audio_permissions_needed_for_feature));
                            kVarW3.v.f(true);
                        }
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar4 = DirectionsToReachBottomDialogFragment.j2;
                        if (((Boolean) obj).booleanValue()) {
                            directionsToReachBottomDialogFragment.i2.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i5 = 3;
        ((in.swiggy.android.mvvm.viewmodels.address.g) E1()).W3().U3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(24, new Function1(this) { // from class: in.swiggy.android.fragments.c
            public final /* synthetic */ DirectionsToReachBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = DirectionsToReachBottomDialogFragment.j2;
                        ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).O3();
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.d dVar2 = DirectionsToReachBottomDialogFragment.j2;
                        Function2 function2 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).u;
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, String.valueOf(((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).f58045i.b));
                        }
                        directionsToReachBottomDialogFragment.dismissAllowingStateLoss();
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.d dVar3 = DirectionsToReachBottomDialogFragment.j2;
                        in.swiggy.android.mvvm.viewmodels.address.k kVarW3 = ((in.swiggy.android.mvvm.viewmodels.address.g) directionsToReachBottomDialogFragment.E1()).W3();
                        jVar.getClass();
                        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVarW3.s;
                        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = kVarW3.f58054d;
                        String str = kVarW3.n;
                        String str2 = kVarW3.f58057g;
                        if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            kVarW3.Z3();
                            kVarW3.b4();
                        } else if (jVar instanceof in.swiggy.android.permission.h) {
                            in.swiggy.android.utils.c.h(str2, voiceDirectionsBaseAnalyticsData, str, kVarW3.T3());
                            voiceDirectionsDetailAnalyticsData.g(String.valueOf(kVarW3.V3().a()), "False", "Record Audio Permission Denied");
                            in.swiggy.android.utils.c.j(str2, voiceDirectionsDetailAnalyticsData, str, kVarW3.T3());
                            kVarW3.K = androidx.core.app.d.y(kVarW3.V3().f39082a, "android.permission.RECORD_AUDIO");
                            kVarW3.u.f(true);
                            kVarW3.w.f(kVarW3.f58056f.getString(m.string_audio_permissions_needed_for_feature));
                            kVarW3.v.f(true);
                        }
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar4 = DirectionsToReachBottomDialogFragment.j2;
                        if (((Boolean) obj).booleanValue()) {
                            directionsToReachBottomDialogFragment.i2.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
    }
}
