package in.swiggy.android.activities;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.q4;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0017²\u0006\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/activities/SearchLocationActivityV3;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "", "Lin/swiggy/address/searchLocation/sources/data/j;", "dataSet", "", "searchQuery", "", "keyboardVisible", "Lin/swiggy/address/searchLocation/ui/dialog/c;", "dialogState", "showPermissionPopUp", "Lin/swiggy/address/ui/addAddress/b;", "locationPermissionState", "searchBarAutoFocus", "isNuxJobRunning", "isLoading", "Lin/swiggy/koordinates/core/e;", "gpsLocation", "Lin/swiggy/address/searchLocation/sources/data/c;", "headerButtonItem", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchLocationActivityV3 extends DaggerAppCompatActivity {
    public static final /* synthetic */ int B = 0;
    public final in.swiggy.android.permission.gps.a A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f29819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f29820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f29821m;
    public in.swiggy.android.apputils.d0 n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public IFeatureFlags r;
    public q4 s;
    public in.swiggy.dls.componentkit.snackbar.helpers.e t;
    public final Lazy u;
    public final Lazy v;
    public final androidx.activity.result.b w;
    public final androidx.activity.result.b x;
    public final androidx.activity.result.b y;
    public final in.swiggy.android.permission.b z;

    public SearchLocationActivityV3() {
        s0 s0Var = new s0(this, kotlin.jvm.internal.q.a(in.swiggy.address.searchLocation.c.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.u = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) s0Var);
        this.v = LazyKt.lazy(new g(this, 3));
        final int i2 = 2;
        final int i3 = 0;
        this.w = registerForActivityResult(new androidx.activity.result.contract.k(i2), new androidx.activity.result.a(this) { // from class: in.swiggy.android.activities.p0
            public final /* synthetic */ SearchLocationActivityV3 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i4 = i3;
                SearchLocationActivityV3 searchLocationActivityV3 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i4) {
                    case 0:
                        int i5 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        in.swiggy.address.ui.addAddress.b bVarB = in.swiggy.android.widget.griddishfirst.view.di.a.B(searchLocationActivityV3);
                        boolean z = bVarB instanceof in.swiggy.address.ui.addAddress.a;
                        boolean z2 = bVarB instanceof in.swiggy.address.ui.addAddress.c;
                        if (z) {
                            searchLocationActivityV3.C0().S3();
                        } else if (z2) {
                            searchLocationActivityV3.C0().V3();
                        }
                        break;
                    case 1:
                        int i6 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        if (activityResult.f189a == -1) {
                            searchLocationActivityV3.C0().W3();
                            break;
                        }
                        break;
                    default:
                        int i7 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        searchLocationActivityV3.C0().U3();
                        break;
                }
            }
        });
        final int i4 = 1;
        this.x = registerForActivityResult(new androidx.activity.result.contract.k(i2), new androidx.activity.result.a(this) { // from class: in.swiggy.android.activities.p0
            public final /* synthetic */ SearchLocationActivityV3 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i5 = i4;
                SearchLocationActivityV3 searchLocationActivityV3 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i5) {
                    case 0:
                        int i6 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        in.swiggy.address.ui.addAddress.b bVarB = in.swiggy.android.widget.griddishfirst.view.di.a.B(searchLocationActivityV3);
                        boolean z = bVarB instanceof in.swiggy.address.ui.addAddress.a;
                        boolean z2 = bVarB instanceof in.swiggy.address.ui.addAddress.c;
                        if (z) {
                            searchLocationActivityV3.C0().S3();
                        } else if (z2) {
                            searchLocationActivityV3.C0().V3();
                        }
                        break;
                    case 1:
                        int i7 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        if (activityResult.f189a == -1) {
                            searchLocationActivityV3.C0().W3();
                            break;
                        }
                        break;
                    default:
                        int i8 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        searchLocationActivityV3.C0().U3();
                        break;
                }
            }
        });
        this.y = registerForActivityResult(new androidx.activity.result.contract.k(i2), new androidx.activity.result.a(this) { // from class: in.swiggy.android.activities.p0
            public final /* synthetic */ SearchLocationActivityV3 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i5 = i2;
                SearchLocationActivityV3 searchLocationActivityV3 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i5) {
                    case 0:
                        int i6 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        in.swiggy.address.ui.addAddress.b bVarB = in.swiggy.android.widget.griddishfirst.view.di.a.B(searchLocationActivityV3);
                        boolean z = bVarB instanceof in.swiggy.address.ui.addAddress.a;
                        boolean z2 = bVarB instanceof in.swiggy.address.ui.addAddress.c;
                        if (z) {
                            searchLocationActivityV3.C0().S3();
                        } else if (z2) {
                            searchLocationActivityV3.C0().V3();
                        }
                        break;
                    case 1:
                        int i7 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        if (activityResult.f189a == -1) {
                            searchLocationActivityV3.C0().W3();
                            break;
                        }
                        break;
                    default:
                        int i8 = SearchLocationActivityV3.B;
                        activityResult.getClass();
                        searchLocationActivityV3.C0().U3();
                        break;
                }
            }
        });
        this.z = new in.swiggy.android.permission.b(this, kotlin.collections.a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.A = new in.swiggy.android.permission.gps.a(this, new q0(this, i3));
    }

    public final in.swiggy.address.searchLocation.c C0() {
        return (in.swiggy.address.searchLocation.c) this.u.getF87262a();
    }

    public final void D0(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1426080047);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fA = z2.h(androidx.compose.foundation.layout.c.d(i0Var), i0Var).a();
            boolean zD = i0Var.d(fA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                objU = Float.valueOf(dVar.v0(fA) + dVar.v0(24.0f));
                i0Var.t0(objU);
            }
            float fFloatValue = ((Number) objU).floatValue();
            Float fValueOf = Float.valueOf(fFloatValue);
            boolean zI = i0Var.i(this) | i0Var.i(view) | i0Var.d(fFloatValue);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new SearchLocationActivityV3$observeActionStateChanges$1$1(this, view, fFloatValue, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, fValueOf, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r0(this, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:6:0x0023  */
    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SearchLocationV3MetaData searchLocationV3MetaData;
        boolean z;
        ThemeType themeType;
        com.facebook.appevents.cloudbridge.c m2Var;
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        Bundle extras = getIntent().getExtras();
        if (Build.VERSION.SDK_INT >= 33) {
            if (extras != null) {
                searchLocationV3MetaData = (SearchLocationV3MetaData) extras.getParcelable("search_location_v3_meta_data", SearchLocationV3MetaData.class);
            } else {
                searchLocationV3MetaData = null;
            }
        } else if (extras != null) {
            searchLocationV3MetaData = (SearchLocationV3MetaData) extras.getParcelable("search_location_v3_meta_data");
        } else {
            searchLocationV3MetaData = null;
        }
        ((in.swiggy.address.searchLocation.actionHandler.a) this.v.getF87262a()).a(in.swiggy.android.widget.griddishfirst.view.di.a.B(this));
        C0().P3(searchLocationV3MetaData);
        BusinessLine businessLineK3 = C0().K3();
        BusinessLine businessLine = BusinessLine.Dineout;
        int i2 = 1;
        if (businessLineK3 != businessLine) {
            z = false;
        } else {
            in.swiggy.android.apputils.d0 d0Var = this.n;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var.i()) {
                z = true;
            } else {
                z = false;
            }
        }
        if (businessLineK3 == businessLine) {
            Window window = getWindow();
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(getWindow().getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i3 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i3 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            boolean z2 = !z;
            m2Var.Z(z2);
            m2Var.Y(z2);
        }
        in.swiggy.android.commons.utils.a aVar = this.f29821m;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        appTypeA.getClass();
        if (businessLineK3 == BusinessLine.Instamart || com.bumptech.glide.d.c0(appTypeA)) {
            themeType = ThemeType.INSTAMART_LIGHT;
        } else if (businessLineK3 == businessLine) {
            themeType = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        } else {
            themeType = com.bumptech.glide.d.h0(appTypeA) ? ThemeType.TOING : ThemeType.DEFAULT;
        }
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new defpackage.o(businessLineK3, this, themeType, z, 5), true, -836243291));
        this.z.d().observe(this, new com.moengage.sdk.debugger.e(3, new q0(this, i2)));
        C0().M3().observe(this, new com.moengage.sdk.debugger.e(3, new q0(this, 2)));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SearchLocationActivityV3$observeNavigationStateChanges$1(this, null), 3);
    }
}
