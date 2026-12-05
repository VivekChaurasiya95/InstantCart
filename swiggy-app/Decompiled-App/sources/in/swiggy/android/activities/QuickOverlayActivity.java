package in.swiggy.android.activities;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonapp.databinding.h2;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.databinding.b2;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.instamart_overlay_kit.util.PDPType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/activities/QuickOverlayActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/fragments/quickoverlay/v;", "Lin/swiggy/android/databinding/h;", "Lin/swiggy/android/deeplink/interfaces/f;", "", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "com/google/android/gms/measurement/internal/x", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class QuickOverlayActivity extends BaseMvvmActivity<in.swiggy.android.fragments.quickoverlay.v, in.swiggy.android.databinding.h> implements in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.commoninterfaces.c {
    public static final /* synthetic */ int L = 0;
    public dagger.a A;
    public in.swiggy.android.imOverlay.multivariant.a B;
    public in.swiggy.android.commonapp_kit.feature.header.location.a C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final /* synthetic */ com.google.android.gms.dynamic.d v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public dagger.a z;

    static {
        new com.google.android.gms.measurement.internal.x(27);
    }

    public QuickOverlayActivity() {
        super(in.swiggy.android.t.activity_quick_overlay, kotlin.jvm.internal.q.a(in.swiggy.android.fragments.quickoverlay.v.class));
        final int i2 = 0;
        this.v = new com.google.android.gms.dynamic.d(i2);
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i3 = i2;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i5 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i6 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i7 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i7 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i8 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i9 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i9);
                    case 4:
                        int i10 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i11 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i12 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i13 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i3 = 1;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i4 = i3;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i6 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i7 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i8 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i8 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i9 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i10 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i10);
                    case 4:
                        int i11 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i12 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i13 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i14 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i4 = 2;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i5 = i4;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i7 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i8 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i9 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i9 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i10 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i11 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i11);
                    case 4:
                        int i12 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i13 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i14 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i15 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i5 = 3;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i6 = i5;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i8 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i9 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i10 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i10 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i11 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i12 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i12);
                    case 4:
                        int i13 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i14 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i15 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i16 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i6 = 4;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i7 = i6;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i9 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i10 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i11 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i11 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i12 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i13 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i13);
                    case 4:
                        int i14 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i15 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i16 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i17 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i7 = 5;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i8 = i7;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i8) {
                    case 0:
                        int i9 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i10 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i11 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i12 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i12 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i13 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i14 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i14);
                    case 4:
                        int i15 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i16 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i17 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i18 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i8 = 6;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i9 = i8;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i9) {
                    case 0:
                        int i10 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i11 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i12 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i13 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i13 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i14 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i15 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i15);
                    case 4:
                        int i16 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i17 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i18 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i19 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
        final int i9 = 7;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.j0
            public final /* synthetic */ QuickOverlayActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String string;
                int i10 = i9;
                PDPType pDPTypeValueOf = null;
                QuickOverlayActivity quickOverlayActivity = this.b;
                switch (i10) {
                    case 0:
                        int i11 = QuickOverlayActivity.L;
                        return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) quickOverlayActivity.K0().get())).u().z();
                    case 1:
                        int i12 = QuickOverlayActivity.L;
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.l(quickOverlayActivity, quickOverlayActivity.Y0(), (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                    case 2:
                        int i13 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY0 = quickOverlayActivity.Y0();
                        int i14 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        dagger.a aVar = quickOverlayActivity.y;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = i14 - ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                        Integer num = (Integer) quickOverlayActivity.D.getF87262a();
                        num.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar, b2VarY0, iN - num.intValue());
                    case 3:
                        int i15 = QuickOverlayActivity.L;
                        in.swiggy.android.fragments.quickoverlay.v vVar2 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0();
                        b2 b2VarY1 = quickOverlayActivity.Y0();
                        int i16 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).f51504f).u().f12685c).heightPixels;
                        Integer num2 = (Integer) quickOverlayActivity.D.getF87262a();
                        num2.getClass();
                        return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.i(quickOverlayActivity, vVar2, b2VarY1, num2.intValue() + i16);
                    case 4:
                        int i17 = QuickOverlayActivity.L;
                        QuickOverlayActivity quickOverlayActivity2 = this.b;
                        in.swiggy.android.fragments.quickoverlay.v vVar3 = (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity2.D0();
                        b2 b2VarY2 = quickOverlayActivity2.Y0();
                        String str = ((Boolean) quickOverlayActivity2.I.getF87262a()).booleanValue() ? "store-item-view-instamart" : "store-item-view-gifting";
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = quickOverlayActivity2.C;
                        if (aVar2 != null) {
                            return new in.swiggy.android.activityservices.impl.quickOverlayAnimation.g(quickOverlayActivity2, vVar3, b2VarY2, str, aVar2);
                        }
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    case 5:
                        int i18 = QuickOverlayActivity.L;
                        try {
                            kotlin.k kVar = Result.b;
                            PDPType pDPType = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).C1;
                            if (pDPType == PDPType.INVALID) {
                                pDPType = null;
                            }
                            if (pDPType == null) {
                                Bundle extras = quickOverlayActivity.getIntent().getExtras();
                                if (extras != null && (string = extras.getString("KEY_PDP_TYPE")) != null) {
                                    pDPTypeValueOf = PDPType.valueOf(string);
                                }
                                pDPType = pDPTypeValueOf == null ? PDPType.INSTAMART : pDPTypeValueOf;
                            }
                            failure = Boolean.valueOf(pDPType == PDPType.INSTAMART);
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.TRUE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        return (Boolean) failure;
                    case 6:
                        int i19 = QuickOverlayActivity.L;
                        b2 b2Var = (b2) androidx.databinding.h.d(LayoutInflater.from(new ContextThemeWrapper(quickOverlayActivity, ((Boolean) quickOverlayActivity.I.getF87262a()).booleanValue() ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), in.swiggy.android.t.quick_overlay_main, ((in.swiggy.android.databinding.h) quickOverlayActivity.C0()).w, false, null);
                        b2Var.Z((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0());
                        return b2Var;
                    default:
                        int i110 = QuickOverlayActivity.L;
                        return new in.swiggy.android.commonsui.lifecycle.a(quickOverlayActivity);
                }
            }
        });
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final void H0() {
        overridePendingTransition(in.swiggy.android.commonapp.d.quick_overlay_fade_in, in.swiggy.android.commonapp.d.quick_overlay_fade_out);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString("KEY_LAUNCH_TYPE") : null;
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -520198116) {
                if (iHashCode == 729012675 && string.equals("HALFCARD")) {
                    return Transition.NO_ANIMATION;
                }
            } else if (string.equals("FULL_SCREEN")) {
                return Transition.BOTTOM_IN_OVERSHOOT_BOTTOM_OUT;
            }
        }
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    public final void U0() {
        if ((((in.swiggy.android.fragments.quickoverlay.v) D0()).X4() == null && ((in.swiggy.android.fragments.quickoverlay.v) D0()).y4() == null) || ((in.swiggy.android.fragments.quickoverlay.v) D0()).K4() == PDPLaunchType.INVALID) {
            finishAfterTransition();
        }
    }

    public final in.swiggy.android.activityservices.impl.quickOverlayAnimation.g W0() {
        return (in.swiggy.android.activityservices.impl.quickOverlayAnimation.g) this.H.getF87262a();
    }

    public final b2 Y0() {
        Object f87262a = this.J.getF87262a();
        f87262a.getClass();
        return (b2) f87262a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0039  */
    @Override // android.app.Activity
    public final void finishAfterTransition() {
        ((in.swiggy.android.activityservices.impl.quickOverlayAnimation.l) this.E.getF87262a()).c();
        if (((in.swiggy.android.fragments.quickoverlay.v) D0()).K4() == PDPLaunchType.HALFCARD) {
            BottomSheetBehavior.y(Y0().E).L(5);
        } else if (((in.swiggy.android.fragments.quickoverlay.v) D0()).K4() == PDPLaunchType.HALFCARD_WITH_TRANSITION) {
            View view = Y0().H.f10142e;
            view.getClass();
            if (view.getVisibility() != 0) {
                BottomSheetBehavior.y(Y0().E).L(5);
            }
        }
        super.finishAfterTransition();
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return ((Boolean) this.I.getF87262a()).booleanValue() ? "instamart" : "gifting";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        ((in.swiggy.android.databinding.h) C0()).w.addView(Y0().f10142e);
        ((in.swiggy.android.fragments.quickoverlay.v) D0()).x5(getIntent().getExtras());
        ((in.swiggy.android.fragments.quickoverlay.v) D0()).y5();
        if (bundle != null) {
            ((in.swiggy.android.fragments.quickoverlay.v) D0()).O5();
        }
        int i2 = k0.f29851a[((in.swiggy.android.fragments.quickoverlay.v) D0()).K4().ordinal()];
        Lazy lazy = this.F;
        final int i3 = 0;
        final int i4 = 1;
        if (i2 == 1) {
            postponeEnterTransition();
            ((in.swiggy.android.activityservices.impl.quickOverlayAnimation.l) this.E.getF87262a()).b();
            U0();
            W0().i();
            ((in.swiggy.android.activityservices.impl.quickOverlayAnimation.i) lazy.getF87262a()).b();
            startPostponedEnterTransition();
            Y0().x.setOnClickListener(new h0(this, i3));
        } else if (i2 == 2) {
            U0();
            W0().i();
            ((in.swiggy.android.activityservices.impl.quickOverlayAnimation.i) lazy.getF87262a()).b();
            Y0().x.setOnClickListener(new h0(this, i3));
        } else if (i2 != 3) {
            finishAfterTransition();
        } else {
            W0().j();
            ((in.swiggy.android.activityservices.impl.quickOverlayAnimation.i) this.G.getF87262a()).b();
        }
        W0().c();
        W0().d();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuickOverlayActivity$listenCartFailures$1(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuickOverlayActivity$listenCouponLessOffers$1(this, null), 3);
        W0().a();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuickOverlayActivity$listenToFlashSaleRedemption$1(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuickOverlayActivity$listenToFlashSaleRedemption$2(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuickOverlayActivity$listenToFlashSaleRedemption$3(this, null), 3);
        if (((Boolean) this.I.getF87262a()).booleanValue()) {
            Object obj = ((in.swiggy.android.fragments.quickoverlay.v) D0()).G4().get();
            obj.getClass();
            h1 h1Var = (h1) obj;
            Y0().C.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.activities.i0
                public final /* synthetic */ QuickOverlayActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view) {
                    int i5 = i3;
                    QuickOverlayActivity quickOverlayActivity = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = QuickOverlayActivity.L;
                            androidx.databinding.z zVar = (androidx.databinding.z) quickOverlayActivity.Y0().C.b;
                            if (zVar instanceof in.swiggy.android.commonapp_kit.databinding.b) {
                                in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) zVar;
                                bVar.N(89, (in.swiggy.android.imCart.crouton.f) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).D3.getF87262a());
                                bVar.J(quickOverlayActivity);
                            }
                            break;
                        default:
                            int i7 = QuickOverlayActivity.L;
                            androidx.databinding.z zVar2 = (androidx.databinding.z) quickOverlayActivity.Y0().B.b;
                            if (zVar2 instanceof h2) {
                                h2 h2Var = (h2) zVar2;
                                h2Var.N(225, (in.swiggy.android.giftingCart.crouton.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).E3.getF87262a());
                                h2Var.J(quickOverlayActivity);
                            }
                            break;
                    }
                }
            });
            ViewStub viewStub = (ViewStub) Y0().C.f6552a;
            if (viewStub != null) {
                viewStub.setVisibility(0);
            }
            h1Var.k(true);
        } else {
            Y0().B.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.activities.i0
                public final /* synthetic */ QuickOverlayActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view) {
                    int i5 = i4;
                    QuickOverlayActivity quickOverlayActivity = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = QuickOverlayActivity.L;
                            androidx.databinding.z zVar = (androidx.databinding.z) quickOverlayActivity.Y0().C.b;
                            if (zVar instanceof in.swiggy.android.commonapp_kit.databinding.b) {
                                in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) zVar;
                                bVar.N(89, (in.swiggy.android.imCart.crouton.f) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).D3.getF87262a());
                                bVar.J(quickOverlayActivity);
                            }
                            break;
                        default:
                            int i7 = QuickOverlayActivity.L;
                            androidx.databinding.z zVar2 = (androidx.databinding.z) quickOverlayActivity.Y0().B.b;
                            if (zVar2 instanceof h2) {
                                h2 h2Var = (h2) zVar2;
                                h2Var.N(225, (in.swiggy.android.giftingCart.crouton.b) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).E3.getF87262a());
                                h2Var.J(quickOverlayActivity);
                            }
                            break;
                    }
                }
            });
            ViewStub viewStub2 = (ViewStub) Y0().B.f6552a;
            if (viewStub2 != null) {
                viewStub2.setVisibility(0);
            }
            Object obj2 = ((in.swiggy.android.fragments.quickoverlay.v) D0()).z4().get();
            obj2.getClass();
            in.swiggy.android.discovery.gifting.f.g((in.swiggy.android.discovery.gifting.f) obj2);
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuickOverlayActivity$observeHalfCardEvent$1(this, null), 3);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        dagger.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        ((in.swiggy.android.mndutils.interfaces.p) aVar.get()).f().removeObservers(this);
        ((in.swiggy.android.fragments.quickoverlay.v) D0()).releasePlayer();
        ((in.swiggy.android.fragments.quickoverlay.v) D0()).J5();
        super.onDestroy();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (((in.swiggy.android.fragments.quickoverlay.v) D0()).A5()) {
            ((in.swiggy.android.fragments.quickoverlay.v) D0()).k3().b();
        } else {
            ((in.swiggy.android.fragments.quickoverlay.v) D0()).k3().d();
        }
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        return ((in.swiggy.android.fragments.quickoverlay.v) D0()).j();
    }
}
