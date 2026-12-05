package in.swiggy.android.web.loader;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.track.v4.service.a0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends b {
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f68600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f68601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f68602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f68603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f68604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f68605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f68606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f68607j;

    /* JADX WARN: Multi-variable type inference failed */
    public d(k kVar, SharedPreferences sharedPreferences) {
        kVar.getClass();
        sharedPreferences.getClass();
        this.b = sharedPreferences;
        final Object[] objArr = 0 == true ? 1 : 0;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.web.loader.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                int i2 = objArr;
                d dVar = this.b;
                switch (i2) {
                    case 0:
                        try {
                            String string = dVar.b.getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            boolean zBooleanValue = false;
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar2 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar3 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new QuizLoaderViewModel$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new QuizLoaderViewModel$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) dVar.f68600c.getF87262a();
                        if (dVar2 != null) {
                            return dVar2.getLoaderLottieUrl();
                        }
                        return null;
                }
            }
        });
        this.f68600c = lazy;
        final int i2 = 1;
        this.f68601d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.web.loader.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        try {
                            String string = dVar.b.getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            boolean zBooleanValue = false;
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar2 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar3 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new QuizLoaderViewModel$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new QuizLoaderViewModel$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) dVar.f68600c.getF87262a();
                        if (dVar2 != null) {
                            return dVar2.getLoaderLottieUrl();
                        }
                        return null;
                }
            }
        });
        this.f68602e = kVar.f(in.swiggy.android.web.d.instamart_lottie_placeholder);
        this.f68603f = 100;
        this.f68604g = LazyKt.lazy(new a0(14));
        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) lazy.getF87262a();
        this.f68605h = dVar != null ? dVar.getLoaderText() : null;
        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) lazy.getF87262a();
        String loaderText = dVar2 != null ? dVar2.getLoaderText() : null;
        this.f68606i = j.C(Boolean.valueOf(loaderText == null || StringsKt.T(loaderText)));
        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar3 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) lazy.getF87262a();
        this.f68607j = e.Q(dVar3 != null ? dVar3.getLoaderBgColor() : null, kVar.a(f.quiz_bg_color));
    }
}
