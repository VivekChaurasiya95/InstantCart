package in.swiggy.android.activities;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/activities/AddressActivityV5;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Lin/swiggy/address/ui/addAddress/b;", "locationPermissionState", "Lin/swiggy/address/v5/ui/errorDialog/data/k;", "errorDialogState", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressActivityV5 extends DaggerAppCompatActivity {
    public static final /* synthetic */ int y = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f29747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.bureau.backendconfig.di.c f29748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f29749m;
    public in.swiggy.android.commons.utils.a n;
    public in.swiggy.android.apputils.d0 o;
    public final Lazy p;
    public final in.swiggy.android.permission.b q;
    public final in.swiggy.android.permission.gps.a r;
    public final Lazy s;
    public final Lazy t;
    public final androidx.activity.result.b u;
    public final androidx.activity.result.b v;
    public final androidx.activity.result.b w;
    public BusinessLine x;

    public AddressActivityV5() {
        e eVar = new e(this, kotlin.jvm.internal.q.a(in.swiggy.address.v5.e.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.p = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) eVar);
        this.q = new in.swiggy.android.permission.b(this, kotlin.collections.a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        final int i2 = 0;
        this.r = new in.swiggy.android.permission.gps.a(this, new a(this, i2));
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.c
            public final /* synthetic */ AddressActivityV5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                AddressActivityV5 addressActivityV5 = this.b;
                switch (i3) {
                    case 0:
                        int i4 = AddressActivityV5.y;
                        return new in.swiggy.address.v5.actionHandler.a(addressActivityV5.C0());
                    default:
                        int i5 = AddressActivityV5.y;
                        return new in.swiggy.address.v5.actionHandler.b(addressActivityV5.C0());
                }
            }
        });
        final int i3 = 1;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.activities.c
            public final /* synthetic */ AddressActivityV5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                AddressActivityV5 addressActivityV5 = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AddressActivityV5.y;
                        return new in.swiggy.address.v5.actionHandler.a(addressActivityV5.C0());
                    default:
                        int i6 = AddressActivityV5.y;
                        return new in.swiggy.address.v5.actionHandler.b(addressActivityV5.C0());
                }
            }
        });
        int i4 = 2;
        this.u = registerForActivityResult(new androidx.activity.result.contract.k(i4), new d(this, i2));
        this.v = registerForActivityResult(new androidx.activity.result.contract.k(i4), new d(this, i3));
        this.w = registerForActivityResult(new androidx.activity.result.contract.k(i4), new d(this, i4));
        this.x = BusinessLine.Food;
    }

    public final in.swiggy.address.v5.e C0() {
        return (in.swiggy.address.v5.e) this.p.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        AppType appType;
        AddressPageMetaData addressPageMetaData;
        com.facebook.appevents.cloudbridge.c m2Var;
        androidx.activity.u.b(this);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            serializableExtra = (BusinessLine) getIntent().getSerializableExtra("extra_business_line", BusinessLine.class);
            if (serializableExtra == null) {
                serializableExtra = BusinessLine.Food;
            }
        } else {
            serializableExtra = getIntent().getSerializableExtra("extra_business_line");
            if (serializableExtra == null) {
                serializableExtra = BusinessLine.Food;
            }
        }
        serializableExtra.getClass();
        BusinessLine businessLine = (BusinessLine) serializableExtra;
        this.x = businessLine;
        Context applicationContext = getApplicationContext();
        if ((applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        setTheme(in.swiggy.android.apputils.c.i(8, appType, businessLine));
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        Bundle extras = getIntent().getExtras();
        if (i2 >= 33) {
            if (extras != null) {
                addressPageMetaData = (AddressPageMetaData) extras.getParcelable("ADDRESS_PAGE_META_DATA", AddressPageMetaData.class);
            } else {
                addressPageMetaData = null;
            }
        } else if (extras != null) {
            addressPageMetaData = (AddressPageMetaData) extras.getParcelable("ADDRESS_PAGE_META_DATA");
        } else {
            addressPageMetaData = null;
        }
        C0().T3(addressPageMetaData);
        boolean z = false;
        com.facebook.appevents.c.b0(getWindow(), false);
        BusinessLine businessLine2 = this.x;
        BusinessLine businessLine3 = BusinessLine.Dineout;
        if (businessLine2 == businessLine3) {
            in.swiggy.android.apputils.d0 d0Var = this.o;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var.i()) {
                z = true;
            }
        }
        if (this.x == businessLine3) {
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
        } else {
            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, true);
        }
        int i4 = 2;
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new in.swiggy.android.accounts.components.ui.activeOrder.a(this, z, i4), true, -1622984385));
        this.q.d().observe(this, new com.moengage.sdk.debugger.e(2, new a(this, i4)));
        C0().Q3().observe(this, new com.moengage.sdk.debugger.e(2, new a(this, 3)));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AddressActivityV5$observeNavigationStateChanges$1(this, null), 3);
        C0().S3(in.swiggy.android.widget.griddishfirst.view.di.a.B(this) instanceof in.swiggy.address.ui.addAddress.a);
    }
}
