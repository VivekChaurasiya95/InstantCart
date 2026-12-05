package in.swiggy.android.pnrscan;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.l2;
import androidx.core.view.m0;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o0;
import androidx.core.view.o2;
import androidx.core.view.x0;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements in.swiggy.android.pnrscan_kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DaggerAppCompatActivity f62190a;
    public IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f62191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f62192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SwiggyLynxWebView f62194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f62195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f62196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f62197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f62198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f62199k;

    public j() {
        final int i2 = 0;
        this.f62197i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.pnrscan.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar = jVar.f62191c;
                        if (aVar != null) {
                            return new in.swiggy.android.pnrscan_kit.a(aVar);
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 1:
                        try {
                            IFeatureFlags iFeatureFlags = jVar.b;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value = iFeatureFlags.getValue("android_pnr_scan_config");
                            if (value == null) {
                                value = "{\"ocr\":{\"enabled\":true,\"threshold\":0.6},\"llm\":{\"enabled\":true,\"timeout\":10},\"regex\":[\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{3}-\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{10})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{3}\\\\s\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{3}-\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{10})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{3}\\\\s\\\\d{7})\\\\b\",\"\\\\b(\\\\d{3}-\\\\d{7})\\\\b\",\"\\\\b(\\\\d{10})\\\\b\"],\"quality\":60}";
                            }
                            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                            aVar2.getClass();
                            return (in.swiggy.android.pnrscan_kit.o) aVar2.b(value, in.swiggy.android.pnrscan_kit.o.Companion.serializer());
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("IrctcPnrScan", e2);
                            return new in.swiggy.android.pnrscan_kit.o();
                        }
                    default:
                        try {
                            IFeatureFlags iFeatureFlags2 = jVar.b;
                            if (iFeatureFlags2 == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value2 = iFeatureFlags2.getValue("android_pnr_scan_assets_config");
                            if (value2 == null) {
                                value2 = "{\"loaderLottie\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/irctc%20ticket%20scanner.lottie\",\"imTooLarge\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%201.png\",\"imNoPermission\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%202.png\",\"imUploadFailure\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%203.png\",\"imMultiplePnrs\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%204.png\",\"imCouldntDetect\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%205.png\",\"imSomethingWentWrong\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%206.png\"}";
                            }
                            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
                            aVar3.getClass();
                            return (in.swiggy.android.pnrscan_kit.k) aVar3.b(value2, in.swiggy.android.pnrscan_kit.k.Companion.serializer());
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l("IrctcPnrScan", e3);
                            return new in.swiggy.android.pnrscan_kit.k();
                        }
                }
            }
        });
        final int i3 = 1;
        this.f62198j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.pnrscan.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar = jVar.f62191c;
                        if (aVar != null) {
                            return new in.swiggy.android.pnrscan_kit.a(aVar);
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 1:
                        try {
                            IFeatureFlags iFeatureFlags = jVar.b;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value = iFeatureFlags.getValue("android_pnr_scan_config");
                            if (value == null) {
                                value = "{\"ocr\":{\"enabled\":true,\"threshold\":0.6},\"llm\":{\"enabled\":true,\"timeout\":10},\"regex\":[\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{3}-\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{10})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{3}\\\\s\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{3}-\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{10})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{3}\\\\s\\\\d{7})\\\\b\",\"\\\\b(\\\\d{3}-\\\\d{7})\\\\b\",\"\\\\b(\\\\d{10})\\\\b\"],\"quality\":60}";
                            }
                            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                            aVar2.getClass();
                            return (in.swiggy.android.pnrscan_kit.o) aVar2.b(value, in.swiggy.android.pnrscan_kit.o.Companion.serializer());
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("IrctcPnrScan", e2);
                            return new in.swiggy.android.pnrscan_kit.o();
                        }
                    default:
                        try {
                            IFeatureFlags iFeatureFlags2 = jVar.b;
                            if (iFeatureFlags2 == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value2 = iFeatureFlags2.getValue("android_pnr_scan_assets_config");
                            if (value2 == null) {
                                value2 = "{\"loaderLottie\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/irctc%20ticket%20scanner.lottie\",\"imTooLarge\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%201.png\",\"imNoPermission\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%202.png\",\"imUploadFailure\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%203.png\",\"imMultiplePnrs\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%204.png\",\"imCouldntDetect\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%205.png\",\"imSomethingWentWrong\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%206.png\"}";
                            }
                            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
                            aVar3.getClass();
                            return (in.swiggy.android.pnrscan_kit.k) aVar3.b(value2, in.swiggy.android.pnrscan_kit.k.Companion.serializer());
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l("IrctcPnrScan", e3);
                            return new in.swiggy.android.pnrscan_kit.k();
                        }
                }
            }
        });
        final int i4 = 2;
        this.f62199k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.pnrscan.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar = jVar.f62191c;
                        if (aVar != null) {
                            return new in.swiggy.android.pnrscan_kit.a(aVar);
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 1:
                        try {
                            IFeatureFlags iFeatureFlags = jVar.b;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value = iFeatureFlags.getValue("android_pnr_scan_config");
                            if (value == null) {
                                value = "{\"ocr\":{\"enabled\":true,\"threshold\":0.6},\"llm\":{\"enabled\":true,\"timeout\":10},\"regex\":[\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{3}-\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{10})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*\\\\n+\\\\s*(\\\\d{3}\\\\s\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{3}-\\\\d{7})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{10})\\\\b\",\"(?i)pnr\\\\s*[:#]?\\\\s*(\\\\d{3}\\\\s\\\\d{7})\\\\b\",\"\\\\b(\\\\d{3}-\\\\d{7})\\\\b\",\"\\\\b(\\\\d{10})\\\\b\"],\"quality\":60}";
                            }
                            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                            aVar2.getClass();
                            return (in.swiggy.android.pnrscan_kit.o) aVar2.b(value, in.swiggy.android.pnrscan_kit.o.Companion.serializer());
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("IrctcPnrScan", e2);
                            return new in.swiggy.android.pnrscan_kit.o();
                        }
                    default:
                        try {
                            IFeatureFlags iFeatureFlags2 = jVar.b;
                            if (iFeatureFlags2 == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            String value2 = iFeatureFlags2.getValue("android_pnr_scan_assets_config");
                            if (value2 == null) {
                                value2 = "{\"loaderLottie\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/irctc%20ticket%20scanner.lottie\",\"imTooLarge\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%201.png\",\"imNoPermission\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%202.png\",\"imUploadFailure\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%203.png\",\"imMultiplePnrs\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%204.png\",\"imCouldntDetect\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%205.png\",\"imSomethingWentWrong\":\"https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%206.png\"}";
                            }
                            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
                            aVar3.getClass();
                            return (in.swiggy.android.pnrscan_kit.k) aVar3.b(value2, in.swiggy.android.pnrscan_kit.k.Companion.serializer());
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l("IrctcPnrScan", e3);
                            return new in.swiggy.android.pnrscan_kit.k();
                        }
                }
            }
        });
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.a H() {
        return (in.swiggy.android.pnrscan_kit.a) this.f62197i.getF87262a();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan.network.d M() {
        dagger.a aVar = this.f62192d;
        if (aVar == null) {
            Intrinsics.l("pnrServerExtractorInstance");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.pnrscan.network.d) obj;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void P() {
        SwiggyLynxWebView swiggyLynxWebView;
        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "User chose manual PNR entry");
        String str = this.f62193e;
        if (str == null || (swiggyLynxWebView = this.f62194f) == null) {
            return;
        }
        this.f62194f = null;
        this.f62193e = null;
        swiggyLynxWebView.b(str, 0, null, new h(null), h.Companion.serializer());
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void U() {
        SwiggyLynxWebView swiggyLynxWebView;
        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "PNR scan failed or cancelled");
        String str = this.f62193e;
        if (str == null || (swiggyLynxWebView = this.f62194f) == null) {
            return;
        }
        this.f62193e = null;
        this.f62194f = null;
        swiggyLynxWebView.b(str, 0, null, new h(null), h.Companion.serializer());
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void X() {
        com.facebook.appevents.cloudbridge.c m2Var;
        if (this.f62195g != null) {
            return;
        }
        in.swiggy.android.pnrscan_kit.a aVar = (in.swiggy.android.pnrscan_kit.a) this.f62197i.getF87262a();
        aVar.getClass();
        in.swiggy.android.pnrscan_kit.a.c(aVar, "irctc_pnr_scan_loading", null, 6);
        DaggerAppCompatActivity daggerAppCompatActivity = this.f62190a;
        if (daggerAppCompatActivity == null) {
            Intrinsics.l("activity");
            throw null;
        }
        androidx.databinding.z zVarD = androidx.databinding.h.d(daggerAppCompatActivity.getLayoutInflater(), z.layout_irctc_pnr_scan_loader, null, false, null);
        zVarD.getClass();
        in.swiggy.android.pnrscan.databinding.c cVar = (in.swiggy.android.pnrscan.databinding.c) zVarD;
        ImageView imageView = cVar.w;
        View view = cVar.f10142e;
        imageView.setOnClickListener(new b(this, 1));
        cVar.x.setAnimationFromUrl(((in.swiggy.android.pnrscan_kit.k) this.f62199k.getF87262a()).f62236a);
        DaggerAppCompatActivity daggerAppCompatActivity2 = this.f62190a;
        if (daggerAppCompatActivity2 == null) {
            Intrinsics.l("activity");
            throw null;
        }
        com.google.android.exoplayer2.v vVar = new com.google.android.exoplayer2.v(daggerAppCompatActivity2.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 3);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(imageView, vVar);
        DaggerAppCompatActivity daggerAppCompatActivity3 = this.f62190a;
        if (daggerAppCompatActivity3 == null) {
            Intrinsics.l("activity");
            throw null;
        }
        daggerAppCompatActivity3.addContentView(view, new FrameLayout.LayoutParams(-1, -1));
        m0.c(view);
        this.f62195g = view;
        DaggerAppCompatActivity daggerAppCompatActivity4 = this.f62190a;
        if (daggerAppCompatActivity4 == null) {
            Intrinsics.l("activity");
            throw null;
        }
        Window window = daggerAppCompatActivity4.getWindow();
        DaggerAppCompatActivity daggerAppCompatActivity5 = this.f62190a;
        if (daggerAppCompatActivity5 == null) {
            Intrinsics.l("activity");
            throw null;
        }
        androidx.appcompat.app.v vVar2 = new androidx.appcompat.app.v(daggerAppCompatActivity5.getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar2);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar2);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar2) : new l2(window, vVar2);
        }
        this.f62196h = Boolean.valueOf(m2Var.B());
        m2Var.Z(true);
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void Z(SwiggyLynxWebView swiggyLynxWebView, String str) {
        str.getClass();
        IFeatureFlags iFeatureFlags = this.b;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_pnr_ocr"), true)) {
            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "PNR OCR feature flag disabled");
            swiggyLynxWebView.b(str, 0, "PNR OCR not enabled", new h(null), h.Companion.serializer());
            return;
        }
        this.f62193e = str;
        this.f62194f = swiggyLynxWebView;
        IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = new IrctcPnrScanHalfSheetFragment();
        DaggerAppCompatActivity daggerAppCompatActivity = this.f62190a;
        if (daggerAppCompatActivity != null) {
            in.swiggy.android.dodineoutwidgets.di.a.M(irctcPnrScanHalfSheetFragment, daggerAppCompatActivity.getSupportFragmentManager(), "IrctcPnrScanHalfSheet", false);
        } else {
            Intrinsics.l("activity");
            throw null;
        }
    }

    public final void a(AppCompatActivity appCompatActivity, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar, dagger.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f62190a = (DaggerAppCompatActivity) appCompatActivity;
        this.b = iFeatureFlags;
        this.f62191c = aVar;
        this.f62192d = aVar2;
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void g(String str) {
        SwiggyLynxWebView swiggyLynxWebView;
        str.getClass();
        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "PNR scan success: ".concat(str));
        String str2 = this.f62193e;
        if (str2 == null || (swiggyLynxWebView = this.f62194f) == null) {
            return;
        }
        this.f62193e = null;
        this.f62194f = null;
        swiggyLynxWebView.b(str2, 0, null, new h(str), h.Companion.serializer());
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void k() {
        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "User chose to retry upload");
        IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = new IrctcPnrScanHalfSheetFragment();
        DaggerAppCompatActivity daggerAppCompatActivity = this.f62190a;
        if (daggerAppCompatActivity != null) {
            in.swiggy.android.dodineoutwidgets.di.a.M(irctcPnrScanHalfSheetFragment, daggerAppCompatActivity.getSupportFragmentManager(), "IrctcPnrScanHalfSheet", false);
        } else {
            Intrinsics.l("activity");
            throw null;
        }
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.o k0() {
        return (in.swiggy.android.pnrscan_kit.o) this.f62198j.getF87262a();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final in.swiggy.android.pnrscan_kit.k m() {
        return (in.swiggy.android.pnrscan_kit.k) this.f62199k.getF87262a();
    }

    @Override // in.swiggy.android.pnrscan_kit.b
    public final void m0() {
        com.facebook.appevents.cloudbridge.c m2Var;
        View view = this.f62195g;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f62195g);
        }
        this.f62195g = null;
        Boolean bool = this.f62196h;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            DaggerAppCompatActivity daggerAppCompatActivity = this.f62190a;
            if (daggerAppCompatActivity == null) {
                Intrinsics.l("activity");
                throw null;
            }
            Window window = daggerAppCompatActivity.getWindow();
            DaggerAppCompatActivity daggerAppCompatActivity2 = this.f62190a;
            if (daggerAppCompatActivity2 == null) {
                Intrinsics.l("activity");
                throw null;
            }
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(daggerAppCompatActivity2.getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Z(zBooleanValue);
            this.f62196h = null;
        }
    }
}
