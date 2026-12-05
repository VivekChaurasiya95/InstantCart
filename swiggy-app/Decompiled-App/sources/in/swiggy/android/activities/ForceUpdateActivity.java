package in.swiggy.android.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.appbar.AppBarLayout;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.dagger.a2;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/activities/ForceUpdateActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "", "<init>", "()V", "_COROUTINE/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ForceUpdateActivity extends DaggerAppCompatActivity {
    public static final String A = "ForceUpdateActivity";
    public static final String B = "ForceUpdateActivity.forced";
    public static final String C = "ForceUpdateActivity.optional";
    public static final String x = "ForceUpdateActivity.earlyCrash";
    public static final String y = "ForceUpdateActivity.newPopup";
    public static final String z = "ForceUpdateActivity.recoveryStack";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f29766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f29767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.splashcommon.models.a f29768m;
    public dagger.a n;
    public in.swiggy.android.apputils.appUpdate.e o;
    public a2 p;
    public final Lazy q;
    public String r;
    public Toolbar s;
    public AppBarLayout t;
    public RelativeLayout u;
    public boolean v;
    public boolean w;

    public ForceUpdateActivity() {
        m mVar = new m(this, kotlin.jvm.internal.q.a(in.swiggy.android.mvvm.viewmodels.forceupdate.d.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.q = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) mVar);
        this.r = "ForceUpdateActivity.forced";
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(in.swiggy.android.commonapp.i.activity_force_update);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String string = extras.getString("ForceUpdateActivity", "ForceUpdateActivity.forced");
            string.getClass();
            this.r = string;
            this.v = extras.getBoolean("ForceUpdateActivity.earlyCrash");
            this.w = extras.getBoolean("ForceUpdateActivity.newPopup");
        }
        this.u = (RelativeLayout) findViewById(in.swiggy.android.commonapp.h.splash_image_layout);
        final int i2 = 2;
        final int i3 = 0;
        if (this.v) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(in.swiggy.android.commonapp.h.swiggy_splash_image);
            int i4 = Build.VERSION.SDK_INT;
            in.swiggy.android.splashcommon.models.a aVar = this.f29768m;
            if (i4 >= 31) {
                if (aVar == null) {
                    Intrinsics.l("splashAppAssetReference");
                    throw null;
                }
                appCompatImageView.setImageResource(aVar.f64520e);
            } else {
                if (aVar == null) {
                    Intrinsics.l("splashAppAssetReference");
                    throw null;
                }
                appCompatImageView.setImageResource(aVar.f64519d);
            }
            RelativeLayout relativeLayout = this.u;
            if (relativeLayout != null) {
                androidx.work.impl.utils.a.q(relativeLayout, false);
            }
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new ForceUpdateActivity$sendEarlyCrashEvents$1(this, null), 2);
            Lazy lazy = this.q;
            ((in.swiggy.android.mvvm.viewmodels.forceupdate.d) lazy.getF87262a()).K3().observe(this, new l(i3, new j(this, i3)));
            ((in.swiggy.android.mvvm.viewmodels.forceupdate.d) lazy.getF87262a()).J3();
        }
        this.t = (AppBarLayout) findViewById(in.swiggy.android.commonapp.h.appbar);
        Toolbar toolbar = (Toolbar) findViewById(in.swiggy.android.commonapp.h.app_toolbar);
        this.s = toolbar;
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            Toolbar toolbar2 = this.s;
            if (toolbar2 != null) {
                toolbar2.setNavigationIcon(in.swiggy.android.commonapp.g.ic_arrow_back_black_24dp);
            }
            Toolbar toolbar3 = this.s;
            if (toolbar3 != null) {
                toolbar3.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activities.i
                    public final /* synthetic */ ForceUpdateActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        in.swiggy.android.apputils.appUpdate.e eVar2;
                        int i5 = i2;
                        ForceUpdateActivity forceUpdateActivity = this.b;
                        switch (i5) {
                            case 0:
                                String str = ForceUpdateActivity.x;
                                int i6 = HomeActivity.r2;
                                String strA = in.swiggy.android.constants.h.a("ForceUpdateActivity");
                                Intent intent = new Intent(forceUpdateActivity, (Class<?>) HomeActivity.class);
                                intent.addFlags(603979776);
                                intent.putExtra("launchReferrer", strA);
                                forceUpdateActivity.startActivity(intent);
                                forceUpdateActivity.finish();
                                break;
                            case 1:
                                if (forceUpdateActivity.v && (eVar2 = forceUpdateActivity.o) != null) {
                                    eVar2.f30284a.a().g(new com.google.firebase.crashlytics.internal.concurrency.b(new androidx.navigation.p0(7, eVar2, forceUpdateActivity), 23));
                                } else {
                                    in.swiggy.android.tejas.network.utils.i.r(forceUpdateActivity);
                                    forceUpdateActivity.finish();
                                }
                                break;
                            default:
                                String str2 = ForceUpdateActivity.x;
                                forceUpdateActivity.onBackPressed();
                                break;
                        }
                    }
                });
            }
        }
        Toolbar toolbar4 = this.s;
        if (toolbar4 != null) {
            toolbar4.setTitle("App Update");
        }
        AppBarLayout appBarLayout = this.t;
        if (appBarLayout != null) {
            appBarLayout.setElevation(getResources().getDimension(in.swiggy.android.commonapp.f.toolbar_elevation));
        }
        TextView textView = (TextView) findViewById(in.swiggy.android.commonapp.h.activity_force_update_now_button);
        TextView textView2 = (TextView) findViewById(in.swiggy.android.commonapp.h.activity_force_update_not_today_button);
        final int i5 = 1;
        if (kotlin.text.x.q("ForceUpdateActivity.optional", this.r, true)) {
            dagger.a aVar2 = this.f29766k;
            if (aVar2 == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            ((SharedPreferences) aVar2.get()).edit().putInt("update_type_optional_day", Calendar.getInstance().get(5)).apply();
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activities.i
                public final /* synthetic */ ForceUpdateActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    in.swiggy.android.apputils.appUpdate.e eVar2;
                    int i6 = i3;
                    ForceUpdateActivity forceUpdateActivity = this.b;
                    switch (i6) {
                        case 0:
                            String str = ForceUpdateActivity.x;
                            int i7 = HomeActivity.r2;
                            String strA = in.swiggy.android.constants.h.a("ForceUpdateActivity");
                            Intent intent = new Intent(forceUpdateActivity, (Class<?>) HomeActivity.class);
                            intent.addFlags(603979776);
                            intent.putExtra("launchReferrer", strA);
                            forceUpdateActivity.startActivity(intent);
                            forceUpdateActivity.finish();
                            break;
                        case 1:
                            if (forceUpdateActivity.v && (eVar2 = forceUpdateActivity.o) != null) {
                                eVar2.f30284a.a().g(new com.google.firebase.crashlytics.internal.concurrency.b(new androidx.navigation.p0(7, eVar2, forceUpdateActivity), 23));
                            } else {
                                in.swiggy.android.tejas.network.utils.i.r(forceUpdateActivity);
                                forceUpdateActivity.finish();
                            }
                            break;
                        default:
                            String str2 = ForceUpdateActivity.x;
                            forceUpdateActivity.onBackPressed();
                            break;
                    }
                }
            });
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activities.i
            public final /* synthetic */ ForceUpdateActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.android.apputils.appUpdate.e eVar2;
                int i6 = i5;
                ForceUpdateActivity forceUpdateActivity = this.b;
                switch (i6) {
                    case 0:
                        String str = ForceUpdateActivity.x;
                        int i7 = HomeActivity.r2;
                        String strA = in.swiggy.android.constants.h.a("ForceUpdateActivity");
                        Intent intent = new Intent(forceUpdateActivity, (Class<?>) HomeActivity.class);
                        intent.addFlags(603979776);
                        intent.putExtra("launchReferrer", strA);
                        forceUpdateActivity.startActivity(intent);
                        forceUpdateActivity.finish();
                        break;
                    case 1:
                        if (forceUpdateActivity.v && (eVar2 = forceUpdateActivity.o) != null) {
                            eVar2.f30284a.a().g(new com.google.firebase.crashlytics.internal.concurrency.b(new androidx.navigation.p0(7, eVar2, forceUpdateActivity), 23));
                        } else {
                            in.swiggy.android.tejas.network.utils.i.r(forceUpdateActivity);
                            forceUpdateActivity.finish();
                        }
                        break;
                    default:
                        String str2 = ForceUpdateActivity.x;
                        forceUpdateActivity.onBackPressed();
                        break;
                }
            }
        });
        getOnBackPressedDispatcher().b(new androidx.activity.compose.internal.b(this, i5), this);
    }
}
