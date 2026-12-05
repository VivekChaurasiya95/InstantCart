package in.swiggy.android.instamart.imapplauncher;

import android.content.SharedPreferences;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.utils.s;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f53958a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f53959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f53960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f53961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f53962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f53963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f53964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f53965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f53966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f53967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f53968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f53969m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public d0 p;
    public u1 q;

    public d(k kVar, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, s sVar) {
        b bVar;
        String lottieUrl;
        String repeatCount;
        kVar.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        sVar.getClass();
        this.f53958a = kVar;
        this.b = iFeatureFlags;
        this.f53959c = sharedPreferences;
        this.f53960d = sVar;
        final int i2 = 0;
        this.f53961e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart.imapplauncher.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        ButtonType buttonType = ButtonType.Primary;
                        String str = (String) dVar.f53968l.getValue();
                        if (str == null) {
                            str = "Add my Instamart shortcut";
                        }
                        return new in.swiggy.android.dls.button.c(buttonType, str, null, null, true, null, 224);
                    default:
                        return dVar.f53958a.f(com.bumptech.glide.d.Q());
                }
            }
        });
        String str = "";
        this.f53962f = new MutableLiveData(new a(false, ""));
        this.f53963g = new MutableLiveData(8);
        this.f53964h = new MutableLiveData();
        int i3 = -1;
        this.f53965i = new MutableLiveData(-1);
        this.f53966j = new MutableLiveData();
        this.f53967k = new MutableLiveData("");
        this.f53968l = new MutableLiveData("");
        final int i4 = 1;
        this.f53969m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart.imapplauncher.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        ButtonType buttonType = ButtonType.Primary;
                        String str2 = (String) dVar.f53968l.getValue();
                        if (str2 == null) {
                            str2 = "Add my Instamart shortcut";
                        }
                        return new in.swiggy.android.dls.button.c(buttonType, str2, null, null, true, null, 224);
                    default:
                        return dVar.f53958a.f(com.bumptech.glide.d.Q());
                }
            }
        });
        this.n = new MutableLiveData("");
        this.o = new MutableLiveData();
        String value = iFeatureFlags.getValue("instamart_app_launcher_info");
        try {
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(value == null ? "{\n    \"title\": \"Open Instamart instantly next time!\",\n    \"descriptionPartOne\": \"On popular demand, now order instantly with your own \",\n    \"descriptionPartTwo\": \"Instamart app shortcut\",\n    \"positiveCtaText\": \"Add my Instamart shortcut\",\n    \"negativeCtaText\": \"No, I prefer my usual way\",\n    \"lottieInfo\": {\n        \"lottieUrl\": \"https://instamart-media-assets.swiggy.com/IM-app-launcher/explainer_lottie_launcher_compressed.json\",\n        \"repeatCount\": \"-1\",\n        \"repeatMode\": \"LOTTE_REPEAT_MODE_RESTART\"\n      }\n}" : value, b.class);
            objA.getClass();
            bVar = (b) objA;
        } catch (Exception unused) {
            bVar = new b("Open Instamart instantly next time.", "On popular demand, now order instantly with your own ", "Instamart app shortcut", "Add my Instamart shortcut", "No, I prefer my usual way", new b.a("https://instamart-media-assets.swiggy.com/IM-app-launcher/explainer_lottie_launcher_compressed.json", "-1", "LOTTE_REPEAT_MODE_RESTART"));
        }
        try {
            MutableLiveData mutableLiveData = this.n;
            String str2 = bVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(str2);
                }
            } else if (mutableLiveData != null) {
                mutableLiveData.postValue(str2);
            }
            String descriptionPartOne = bVar.getDescriptionPartOne();
            descriptionPartOne = descriptionPartOne == null ? "" : descriptionPartOne;
            String descriptionPartTwo = bVar.getDescriptionPartTwo();
            if (descriptionPartTwo != null) {
                str = descriptionPartTwo;
            }
            e eVar = new e();
            eVar.i(descriptionPartOne);
            eVar.h(TextStyleV2.BODY1_NEUTRAL_REGULAR);
            eVar.i(str);
            eVar.h(TextStyleV2.BODY1_NEUTRAL_BOLD);
            MutableLiveData mutableLiveData2 = this.o;
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData2 != null) {
                    mutableLiveData2.setValue(eVar);
                }
            } else if (mutableLiveData2 != null) {
                mutableLiveData2.postValue(eVar);
            }
            MutableLiveData mutableLiveData3 = this.f53963g;
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData3 != null) {
                    mutableLiveData3.setValue(0);
                }
            } else if (mutableLiveData3 != null) {
                mutableLiveData3.postValue(0);
            }
            MutableLiveData mutableLiveData4 = this.f53967k;
            String negativeCtaText = bVar.getNegativeCtaText();
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData4 != null) {
                    mutableLiveData4.setValue(negativeCtaText);
                }
            } else if (mutableLiveData4 != null) {
                mutableLiveData4.postValue(negativeCtaText);
            }
            MutableLiveData mutableLiveData5 = this.f53968l;
            String positiveCtaText = bVar.getPositiveCtaText();
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData5 != null) {
                    mutableLiveData5.setValue(positiveCtaText);
                }
            } else if (mutableLiveData5 != null) {
                mutableLiveData5.postValue(positiveCtaText);
            }
            b.a lottieInfo = bVar.getLottieInfo();
            if (lottieInfo == null || (lottieUrl = lottieInfo.getLottieUrl()) == null) {
                return;
            }
            MutableLiveData mutableLiveData6 = this.f53964h;
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData6 != null) {
                    mutableLiveData6.setValue(lottieUrl);
                }
            } else if (mutableLiveData6 != null) {
                mutableLiveData6.postValue(lottieUrl);
            }
            MutableLiveData mutableLiveData7 = this.f53965i;
            b.a lottieInfo2 = bVar.getLottieInfo();
            if (lottieInfo2 != null && (repeatCount = lottieInfo2.getRepeatCount()) != null) {
                i3 = Integer.parseInt(repeatCount);
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData7 != null) {
                    mutableLiveData7.setValue(numValueOf);
                }
            } else if (mutableLiveData7 != null) {
                mutableLiveData7.postValue(numValueOf);
            }
            i4 = Intrinsics.e(bVar.getLottieInfo().getRepeatMode(), "LOTTE_REPEAT_MODE_REVERSE") ? 2 : 1;
            MutableLiveData mutableLiveData8 = this.f53966j;
            Integer numValueOf2 = Integer.valueOf(i4);
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData8 != null) {
                    mutableLiveData8.setValue(numValueOf2);
                }
            } else if (mutableLiveData8 != null) {
                mutableLiveData8.postValue(numValueOf2);
            }
        } catch (Exception e2) {
            w.g(e2.getMessage());
        }
    }

    public final MutableLiveData a() {
        return this.f53962f;
    }

    public final void b() {
        u1 u1Var = this.q;
        if (u1Var != null) {
            u1Var.e(null);
        }
        d0 d0Var = this.p;
        this.q = d0Var != null ? n.w(d0Var, null, null, new InstamartAppLauncherHalfCardHandler$onPositiveCtaClicked$1(this, null), 3) : null;
    }
}
