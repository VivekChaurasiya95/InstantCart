package in.swiggy.android.web.loader;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.airbnb.lottie.n;
import com.facebook.appevents.j;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.track.v4.service.a0;
import java.io.File;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends b {
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f68589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f68590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f68591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f68592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f68593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f68594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f68595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SpannableStringBuilder f68596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f68597l;

    /* JADX WARN: Code duplicated, block: B:14:0x0087  */
    public a(SharedPreferences sharedPreferences, io.reactivex.disposables.a aVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.web.utility.a aVar2, int i2) {
        float fR;
        boolean z;
        sharedPreferences.getClass();
        aVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        IFeatureFlags iFeatureFlags = aVar2.f68644c;
        this.b = sharedPreferences;
        this.f68588c = i2;
        this.f68589d = new ObservableField();
        this.f68590e = new ObservableBoolean(false);
        this.f68591f = new ObservableField();
        Context context = aVar2.f68643a;
        try {
            fR = j.R(Float.parseFloat("1.0"), iFeatureFlags.getValue("android_instamart_loader_scale"));
        } catch (NumberFormatException unused) {
            fR = Float.parseFloat("1.0");
        }
        this.f68592g = fR;
        this.f68593h = aVar2.b.f(in.swiggy.android.web.d.instamart_lottie_placeholder);
        this.f68594i = 100;
        this.f68595j = LazyKt.lazy(new a0(14));
        String value = iFeatureFlags.getValue("android_instamart_loader_url");
        String str = "";
        value = value == null ? "" : value;
        if (Boolean.parseBoolean(iFeatureFlags.getValue("android_instamart_loader_config_enabled"))) {
            File cacheDir = context.getCacheDir();
            cacheDir.getClass();
            if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(cacheDir, value)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            this.f68589d.f(value);
        } else {
            aVar2.a();
            n.c(context, "instamart_nux_webp.lottie").b(new com.swiggy.android.dw.renderer.view.ui.view.d(this, 3));
        }
        this.f68590e.f(z);
        Pattern pattern = in.swiggy.android.commonsui.utils.a0.f32549a;
        String string = this.b.getString("android_instamart_loader_text", "Loading items from\nthe nearest Instamart store...");
        this.f68596k = in.swiggy.android.commonsui.utils.a0.a(string == null ? "" : string, dVar);
        this.f68597l = new ObservableBoolean(false);
        try {
            String string2 = this.b.getString("android_instamart_loader_text_delay", APIConstants.AUTH_OUTSIDE_PAYU);
            if (string2 != null) {
                str = string2;
            }
            Long.parseLong(str);
        } catch (NumberFormatException unused2) {
            Long.parseLong(APIConstants.AUTH_OUTSIDE_PAYU);
        }
    }

    @Override // in.swiggy.android.web.loader.b
    public final Function1 a() {
        return null;
    }

    @Override // in.swiggy.android.web.loader.b
    public final void d() {
        d0 d0VarA = f.a();
        e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new InstamartLoaderViewModel$initiateTimerForHidingLoader$1(this, null), 2);
        super.d();
    }

    public /* synthetic */ a(SharedPreferences sharedPreferences, io.reactivex.disposables.a aVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.web.utility.a aVar2) {
        this(sharedPreferences, aVar, dVar, aVar2, 0);
    }
}
