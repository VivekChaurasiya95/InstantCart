package in.swiggy.android.feature.scratchCards.ui;

import android.R;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.j0;
import androidx.activity.u;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.a0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.screenshotcapture.kit.c0;
import in.swiggy.dls.componentkit.view.lightraysview.ui.DlsCkLightRaysView;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/scratchCards/ui/ScratchCardsActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/feature/scratchCards/ui/p;", "Lin/swiggy/android/commonapp/databinding/h;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScratchCardsActivity extends BaseMvvmActivity<p, in.swiggy.android.commonapp.databinding.h> {
    public static final /* synthetic */ int O = 0;
    public String A;
    public String B;
    public boolean C;
    public boolean D;
    public boolean E;
    public String F;
    public String G;
    public boolean H;
    public String I;
    public final Lazy J;
    public in.swiggy.android.dls.tilt.c K;
    public j0 L;
    public androidx.camera.core.imagecapture.k M;
    public final f N;
    public in.swiggy.android.mvvm.services.k v;
    public dagger.a w;
    public String x;
    public boolean y;
    public boolean z;

    /* JADX WARN: Type inference failed for: r0v4, types: [in.swiggy.android.feature.scratchCards.ui.f] */
    public ScratchCardsActivity() {
        super(in.swiggy.android.commonapp.i.activity_scratch_cards, q.a(p.class));
        this.x = "";
        this.A = "";
        this.B = "";
        this.F = "";
        this.G = "";
        this.I = "";
        this.J = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.feature.scratchCards.ui.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                ScratchCardsActivity scratchCardsActivity = this.f50105a;
                int i2 = ScratchCardsActivity.O;
                try {
                    dagger.a aVar = scratchCardsActivity.w;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a();
                    Object obj = scratchCardsActivity.N0().get();
                    obj.getClass();
                    IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
                    appTypeA.getClass();
                    if (j.f50110a[appTypeA.ordinal()] == 1) {
                        value = iFeatureFlags.getValue("scratch_card_config_v2_toing");
                        if (value == null) {
                            value = "{\"overlayV1UnscratchedBackground\":\"Toing/toingscratchcard.png\",\n\"overlayV1BetterLuckNextTimeAsset\":\"scratch-cards-3p/temp_betterlucknexttime.png\",\n\"overlayV1FtueLottieURL\":\"https://media-assets.swiggy.com/TSv4/test/ftue_lottie_scratch_card_fix.lottie\",\n\"overlayV2UnscratchedBackgroundAsset\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-v2-4.png\",\n\"overlayV2BackgroundAsset\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v2-3.png\",\n\"overlayV2TiltConfig\":{\"isEnabled\":true,\"intensity\":15.0,\"sensitivity\":0.7,\"enableX\":true,\"enableY\":true,\"smoothing\":0.15,\"holographicColors\":[\"#4DFFFFFF\"],\"glareIntensity\":1.2,\"glareWidth\":1.0,\"angle\":135.0,\"speed\":0.4}}";
                        }
                    } else {
                        value = iFeatureFlags.getValue("scratch_card_config_v3");
                        if (value == null) {
                            value = "{\"overlayV1UnscratchedBackground\":\"android/static-assets/images/scratch-card/wrapper-scratch-card-v2.png\",\n\"overlayV1BetterLuckNextTimeAsset\":\"android/static-assets/images/scratch-card/scratch-better-luck-white.png\",\n\"overlayV1FtueLottieURL\":\"https://media-assets.swiggy.com/android/static-assets/others/pink_scratch_card_ftue_v2.lottie\",\n\"overlayV2UnscratchedBackgroundAsset\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-v2-4.png\",\n\"overlayV2BackgroundAsset\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v2-3.png\",\n\"overlayV1AlternativeBackground\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v1.png\",\n\"overlayV1AlternativeBetterLuck\":\"android/static-assets/images/scratch-card/scratch-better-luck-blue.png\",\n\"overlayV2TiltConfig\":{\"isEnabled\":true,\"intensity\":15.0,\"sensitivity\":0.7,\"enableX\":true,\"enableY\":true,\"smoothing\":0.15,\"holographicColors\":[\"#4DFFFFFF\"],\"glareIntensity\":1.2,\"glareWidth\":1.0,\"angle\":135.0,\"speed\":0.4}}";
                        }
                    }
                    r rVar = t.f32023a;
                    rVar.getClass();
                    return (in.swiggy.android.feature.scratchCards.model.f) rVar.b(value, in.swiggy.android.feature.scratchCards.model.f.Companion.serializer());
                } catch (Exception e2) {
                    w.l("ScratchCardsActivity", e2);
                    return new in.swiggy.android.feature.scratchCards.model.f();
                }
            }
        });
        this.N = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: in.swiggy.android.feature.scratchCards.ui.f
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i2 = ScratchCardsActivity.O;
                ScratchCardsActivity scratchCardsActivity = this.f50106a;
                if (((in.swiggy.android.commonapp.databinding.h) scratchCardsActivity.C0()).E.getMeasuredWidth() <= 0 || ((in.swiggy.android.commonapp.databinding.h) scratchCardsActivity.C0()).E.getMeasuredHeight() <= 0) {
                    return;
                }
                FrameLayout frameLayout = ((in.swiggy.android.commonapp.databinding.h) scratchCardsActivity.C0()).E;
                frameLayout.getClass();
                int[] iArr = new int[2];
                frameLayout.getLocationInWindow(iArr);
                int width = (frameLayout.getWidth() / 2) + iArr[0];
                int height = (frameLayout.getHeight() / 2) + iArr[1];
                DlsCkLightRaysView dlsCkLightRaysView = ((in.swiggy.android.commonapp.databinding.h) scratchCardsActivity.C0()).A;
                dlsCkLightRaysView.f82292i = width;
                dlsCkLightRaysView.f82293j = height;
                dlsCkLightRaysView.invalidate();
                ((p) scratchCardsActivity.D0()).l4();
            }
        };
    }

    public final in.swiggy.android.feature.scratchCards.model.f U0() {
        return (in.swiggy.android.feature.scratchCards.model.f) this.J.getF87262a();
    }

    public final void W0() {
        if (((p) D0()).k4()) {
            Intent intent = new Intent();
            intent.putExtra("track_refresh_for_scratch_card", true);
            setResult(this.C ? 992 : 991, intent);
        }
        finish();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.b(this);
        Intent intent = getIntent();
        int i2 = 0;
        if (intent != null) {
            String stringExtra = intent.getStringExtra("KEY_REWARD_ID");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.x = stringExtra;
            String stringExtra2 = intent.getStringExtra("KEY_FTUE");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.y = com.facebook.appevents.j.O(stringExtra2, false);
            this.z = intent.getBooleanExtra("KEY_FROM_ACCOUNT", false);
            String stringExtra3 = intent.getStringExtra("source");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            this.A = stringExtra3;
            String stringExtra4 = intent.getStringExtra("KEY_SOURCE");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            this.B = stringExtra4;
            this.C = intent.getBooleanExtra("KEY_FROM_IMMERSIVE_ADS", false);
            this.D = intent.getBooleanExtra("KEY_IS_IMMERSIVE_REVAMP", false);
            this.E = intent.getBooleanExtra("KEY_IS_V2", false);
            this.H = intent.getBooleanExtra("KEY_IS_AUTO_OPEN", false);
            String stringExtra5 = intent.getStringExtra("KEY_TITLE");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            this.F = stringExtra5;
            String stringExtra6 = intent.getStringExtra("KEY_LOGO");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            this.G = stringExtra6;
            String stringExtra7 = intent.getStringExtra("KEY_SCREEN_NAME");
            this.I = stringExtra7 != null ? stringExtra7 : "";
        }
        if (this.E) {
            Window window = getWindow();
            window.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#67000000")));
            window.addFlags(2);
            window.setDimAmount(0.65f);
        }
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) C0();
        in.swiggy.android.feature.scratchCards.model.f fVarU0 = U0();
        in.swiggy.android.mvvm.services.k kVar = this.v;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.M = new androidx.camera.core.imagecapture.k(hVar, this, fVarU0, kVar);
        if (!StringsKt.T(this.B)) {
            ((p) D0()).e4(this.B);
        }
        if (!StringsKt.T(this.x)) {
            ((p) D0()).Z3(U0().a(), this.y);
            ((p) D0()).a4(this.x, this.I, this.z);
            ((p) D0()).c4(Intrinsics.e(this.A, "LynxScreen"));
            boolean z = this.E;
            boolean z2 = this.C;
            if (!z) {
                z2 = z2 && this.D;
            }
            ((p) D0()).Y3(z2);
            ((p) D0()).d4(this.E);
            ((p) D0()).b4(this.H);
            ((p) D0()).R3(this.x);
            ((p) D0()).g4(U0());
            FrameLayout frameLayout = ((in.swiggy.android.commonapp.databinding.h) C0()).E;
            frameLayout.getClass();
            frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(this.N);
            if (this.E) {
                ((p) D0()).j4(this.F, this.G);
                ((p) D0()).f4(U0().c());
            } else {
                ((p) D0()).f4(U0().b());
            }
            ((p) D0()).i4(U0());
            androidx.camera.core.imagecapture.k kVar2 = this.M;
            if (kVar2 == null) {
                Intrinsics.l("scratchCardsService");
                throw null;
            }
            kVar2.I(this.E);
            androidx.camera.core.imagecapture.k kVar3 = this.M;
            if (kVar3 == null) {
                Intrinsics.l("scratchCardsService");
                throw null;
            }
            kVar3.D(this.H);
            FrameLayout frameLayout2 = ((in.swiggy.android.commonapp.databinding.h) C0()).E;
            frameLayout2.getClass();
            androidx.work.impl.utils.a.q(frameLayout2, false);
            androidx.camera.core.imagecapture.k kVar4 = this.M;
            if (kVar4 == null) {
                Intrinsics.l("scratchCardsService");
                throw null;
            }
            kVar4.J(this.C, this.E);
            ((p) D0()).U3().observe(this, new in.swiggy.android.activities.l(22, new i(this, i2)));
            View view = this.E ? ((in.swiggy.android.commonapp.databinding.h) C0()).H : ((in.swiggy.android.commonapp.databinding.h) C0()).G;
            view.getClass();
            view.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.commonsui.bindingadapters.f(3, view, this));
            androidx.camera.core.imagecapture.k kVar5 = this.M;
            if (kVar5 == null) {
                Intrinsics.l("scratchCardsService");
                throw null;
            }
            this.K = kVar5.K(this.E, isDestroyed(), isFinishing(), this.K);
            final ConstraintLayout constraintLayout = ((in.swiggy.android.commonapp.databinding.h) C0()).B;
            constraintLayout.post(new Runnable() { // from class: in.swiggy.android.feature.scratchCards.ui.g
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = ScratchCardsActivity.O;
                    ConstraintLayout constraintLayout2 = constraintLayout;
                    in.swiggy.android.analytics.mixpanel.b.d(constraintLayout2, "scratch_card_screen");
                    c0.b(constraintLayout2);
                }
            });
        }
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        String str = in.swiggy.android.analytics.mixpanel.b.f30074a;
        in.swiggy.android.analytics.mixpanel.b.a(((in.swiggy.android.commonapp.databinding.h) C0()).B, "scratch_card_screen");
        Set set = c0.f63332a;
        c0.a(((in.swiggy.android.commonapp.databinding.h) C0()).B);
        ImageView imageView = ((in.swiggy.android.commonapp.databinding.h) C0()).z;
        imageView.getClass();
        androidx.work.impl.utils.a.j(imageView);
        ConstraintLayout constraintLayout = ((in.swiggy.android.commonapp.databinding.h) C0()).B;
        constraintLayout.getClass();
        androidx.work.impl.utils.a.j(constraintLayout);
        FrameLayout frameLayout = ((in.swiggy.android.commonapp.databinding.h) C0()).E;
        frameLayout.getClass();
        androidx.work.impl.utils.a.j(frameLayout);
        j0 j0Var = this.L;
        if (j0Var != null) {
            j0Var.remove();
        }
        this.L = null;
        ((in.swiggy.android.commonapp.databinding.h) C0()).w.setListener(null);
        ((in.swiggy.android.commonapp.databinding.h) C0()).x.setListener(null);
        in.swiggy.android.dls.tilt.c cVar = this.K;
        if (cVar != null) {
            cVar.c();
        }
        this.K = null;
        ((in.swiggy.android.commonapp.databinding.h) C0()).E.getViewTreeObserver().removeOnGlobalLayoutListener(this.N);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        in.swiggy.android.dls.tilt.c cVar = this.K;
        if (cVar != null) {
            cVar.c();
        }
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        final int i2 = 0;
        ((in.swiggy.android.commonapp.databinding.h) C0()).z.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.scratchCards.ui.h
            public final /* synthetic */ ScratchCardsActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ScratchCardsActivity scratchCardsActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ScratchCardsActivity.O;
                        ((p) scratchCardsActivity.D0()).X3();
                        scratchCardsActivity.W0();
                        break;
                    default:
                        int i5 = ScratchCardsActivity.O;
                        ((p) scratchCardsActivity.D0()).X3();
                        scratchCardsActivity.W0();
                        break;
                }
            }
        });
        final int i3 = 1;
        ((in.swiggy.android.commonapp.databinding.h) C0()).B.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.scratchCards.ui.h
            public final /* synthetic */ ScratchCardsActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                ScratchCardsActivity scratchCardsActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = ScratchCardsActivity.O;
                        ((p) scratchCardsActivity.D0()).X3();
                        scratchCardsActivity.W0();
                        break;
                    default:
                        int i6 = ScratchCardsActivity.O;
                        ((p) scratchCardsActivity.D0()).X3();
                        scratchCardsActivity.W0();
                        break;
                }
            }
        });
        ((in.swiggy.android.commonapp.databinding.h) C0()).E.setOnClickListener(new a0(3));
        this.L = com.google.android.play.core.splitinstall.o.u(getOnBackPressedDispatcher(), this, new i(this, i3));
        androidx.camera.core.imagecapture.k kVar = this.M;
        if (kVar != null) {
            this.K = kVar.K(this.E, isDestroyed(), isFinishing(), this.K);
        } else {
            Intrinsics.l("scratchCardsService");
            throw null;
        }
    }
}
