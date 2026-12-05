package in.swiggy.android.feature.rating;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.featureFlags.v2.constants.d;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import okio.b0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.ratingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f49900a;
    public in.swiggy.android.differentialapps.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f49901c;

    public b(SharedPreferences sharedPreferences, in.swiggy.android.commoninterfaces.a aVar) {
        sharedPreferences.getClass();
        aVar.getClass();
        this.f49900a = sharedPreferences;
        this.f49901c = LazyKt.lazy(new d(3));
    }

    public final void a(AppCompatActivity appCompatActivity, String str) {
        appCompatActivity.getClass();
        str.getClass();
        in.swiggy.android.differentialapps.b bVar = this.b;
        Object objB = null;
        if (bVar == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        SharedPreferences sharedPreferences = this.f49900a;
        boolean zA = in.swiggy.android.discovery.utils.b.a(sharedPreferences, bVar);
        if (!"true".equals(sharedPreferences.getString("enable_app_rating", "true")) || zA || Integer.parseInt(str) < 4) {
            return;
        }
        String string = sharedPreferences.getString("rate_config", "{\n        \"rate_title\": \"Loving Swiggy?\",\n        \"rate_subtitle\": \"Show us your love by rating us on the Play Store :)\",\n        \"rate_button_title\": \"rate us on play store\",\n        \"rate_skip_title\": \"skip for now\"\n    }");
        r rVar = t.f32023a;
        if (string != null && !StringsKt.T(string)) {
            try {
                r rVar2 = t.f32023a;
                objB = rVar2.b(string, b0.c(rVar2.b, q.a(in.swiggy.android.ratingkit.models.a.class)));
            } catch (Throwable th) {
                w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
            }
        }
        androidx.activity.a.z(objB);
    }

    public final void b(AppCompatActivity appCompatActivity, String str, EdmRatingType edmRatingType, int i2, DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs) {
        String name;
        appCompatActivity.getClass();
        edmRatingType.getClass();
        try {
            LynxData lynxData = new LynxData(a.b(this.f49900a, str, edmRatingType, i2, false, deliveryRatingClickEventNavArgs != null ? deliveryRatingClickEventNavArgs.getRatingSource() : null, deliveryRatingClickEventNavArgs != null ? deliveryRatingClickEventNavArgs.getPnTitle() : null, null, 64), false, 22, null, (Set) this.f49901c.getF87262a(), null, false, null, 234, null);
            int requestCode = lynxData.getRequestCode();
            Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
            intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
            if (requestCode == -9) {
                appCompatActivity.startActivity(intent, null);
            } else {
                appCompatActivity.startActivityForResult(intent, requestCode, null);
            }
        } catch (Exception e2) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.h(name, e2.getStackTrace().toString());
        }
    }

    public final void c(m mVar, String str, EdmRatingType edmRatingType, int i2, boolean z) {
        String name;
        mVar.getClass();
        str.getClass();
        try {
            LynxData lynxData = new LynxData(a.b(this.f49900a, str, edmRatingType, i2, z, edmRatingType.getSourceValue(), null, null, 96), false, 22, null, (Set) this.f49901c.getF87262a(), null, false, null, 234, null);
            int requestCode = lynxData.getRequestCode();
            Context context = mVar.getF30397e();
            context.getClass();
            Intent intent = new Intent(context, (Class<?>) LynxActivity.class);
            intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
            if (requestCode == -9) {
                mVar.q0(intent);
            } else {
                mVar.C(intent, requestCode);
            }
        } catch (Exception e2) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.h(name, e2.getStackTrace().toString());
        }
    }

    public final void d(String str) {
        int i2;
        try {
            i2 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            i2 = -1;
        }
        e.P(this.f49900a, "last_delivery_rating", Integer.valueOf(i2));
    }

    public final void e(String str) {
        int i2;
        try {
            i2 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            i2 = -1;
        }
        e.P(this.f49900a, "last_food_rating", Integer.valueOf(i2));
    }
}
