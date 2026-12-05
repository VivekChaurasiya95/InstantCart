package in.swiggy.android.viewmodelfactoryutils.error;

import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.illustration.Action;
import in.swiggy.android.commonsui.view.illustration.m;
import in.swiggy.android.commonsui.view.illustration.n;
import in.swiggy.android.tejas.commons.error.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68418a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f68419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f68420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f68421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f68422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f68423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f68425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f68426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f68427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f68428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f68429m;
    public dagger.b n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    public j(int i2, String str, Function0 function0, Function0 function1, Function0 function2) {
        str.getClass();
        this.f68418a = i2;
        this.b = str;
        this.f68419c = function0;
        this.f68420d = function1;
        this.f68421e = function2;
        final int i3 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.h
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
                        in.swiggy.android.viewmodelfactoryutils.d dVar = new in.swiggy.android.viewmodelfactoryutils.d(jVar.f68418a, jVar.b);
                        dagger.b bVar = jVar.n;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("errorDetailsViewModelMembersInjector");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f68429m;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 990);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f68427k;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commonsui.ui.h.image_placeholder, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = jVar.f68429m;
                        if (jVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 990);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = jVar.f68427k;
                        if (iVar2 != null) {
                            return new in.swiggy.android.dls.imageloading.a(aVarA, iVar2.a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        dagger.a aVar = jVar.f68425i;
                        if (aVar == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String string = ((SharedPreferences) obj).getString("error_messages_v2", null);
                        if (string == null) {
                            string = "";
                        }
                        return com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
                }
            }
        });
        final int i4 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.h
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
                        in.swiggy.android.viewmodelfactoryutils.d dVar = new in.swiggy.android.viewmodelfactoryutils.d(jVar.f68418a, jVar.b);
                        dagger.b bVar = jVar.n;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("errorDetailsViewModelMembersInjector");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f68429m;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 990);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f68427k;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commonsui.ui.h.image_placeholder, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = jVar.f68429m;
                        if (jVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 990);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = jVar.f68427k;
                        if (iVar2 != null) {
                            return new in.swiggy.android.dls.imageloading.a(aVarA, iVar2.a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        dagger.a aVar = jVar.f68425i;
                        if (aVar == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String string = ((SharedPreferences) obj).getString("error_messages_v2", null);
                        if (string == null) {
                            string = "";
                        }
                        return com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
                }
            }
        });
        final int i5 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                j jVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.viewmodelfactoryutils.d dVar = new in.swiggy.android.viewmodelfactoryutils.d(jVar.f68418a, jVar.b);
                        dagger.b bVar = jVar.n;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("errorDetailsViewModelMembersInjector");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f68429m;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 990);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f68427k;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commonsui.ui.h.image_placeholder, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = jVar.f68429m;
                        if (jVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 990);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = jVar.f68427k;
                        if (iVar2 != null) {
                            return new in.swiggy.android.dls.imageloading.a(aVarA, iVar2.a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        dagger.a aVar = jVar.f68425i;
                        if (aVar == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String string = ((SharedPreferences) obj).getString("error_messages_v2", null);
                        if (string == null) {
                            string = "";
                        }
                        return com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
                }
            }
        });
        final int i6 = 3;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                j jVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.viewmodelfactoryutils.d dVar = new in.swiggy.android.viewmodelfactoryutils.d(jVar.f68418a, jVar.b);
                        dagger.b bVar = jVar.n;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("errorDetailsViewModelMembersInjector");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f68429m;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 990);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f68427k;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commonsui.ui.h.image_placeholder, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = jVar.f68429m;
                        if (jVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 990);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = jVar.f68427k;
                        if (iVar2 != null) {
                            return new in.swiggy.android.dls.imageloading.a(aVarA, iVar2.a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        dagger.a aVar = jVar.f68425i;
                        if (aVar == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String string = ((SharedPreferences) obj).getString("error_messages_v2", null);
                        if (string == null) {
                            string = "";
                        }
                        return com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
                }
            }
        });
        final int i7 = 4;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.h
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                j jVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.viewmodelfactoryutils.d dVar = new in.swiggy.android.viewmodelfactoryutils.d(jVar.f68418a, jVar.b);
                        dagger.b bVar = jVar.n;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("errorDetailsViewModelMembersInjector");
                        throw null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = jVar.f68429m;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Instamart, null, null, false, false, 990);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar = jVar.f68427k;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commonsui.ui.h.image_placeholder, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = jVar.f68429m;
                        if (jVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 990);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = jVar.f68427k;
                        if (iVar2 != null) {
                            return new in.swiggy.android.dls.imageloading.a(aVarA, iVar2.a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    default:
                        dagger.a aVar = jVar.f68425i;
                        if (aVar == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String string = ((SharedPreferences) obj).getString("error_messages_v2", null);
                        if (string == null) {
                            string = "";
                        }
                        return com.facebook.appevents.j.T(string, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
                }
            }
        });
    }

    public final void a() {
        c().onCleared();
    }

    public final in.swiggy.android.mvvm.services.k b() {
        in.swiggy.android.mvvm.services.k kVar = this.f68423g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final in.swiggy.android.viewmodelfactoryutils.d c() {
        return (in.swiggy.android.viewmodelfactoryutils.d) this.o.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0122  */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0137  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:60:0x0165  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c A[LOOP:1: B:61:0x0176->B:63:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0256  */
    /* JADX WARN: Code duplicated, block: B:98:0x025c  */
    public final in.swiggy.android.viewmodelfactoryutils.d d(s sVar, in.swiggy.android.logging.error.a aVar, Integer num) {
        String str;
        dagger.a aVar2;
        n nVarA;
        in.swiggy.android.repositories.interfaces.a aVar3;
        m mVar;
        m mVar2;
        String str2;
        List list;
        in.swiggy.android.widget.grid.meals.view.di.a cVar;
        ArrayList arrayList;
        sVar.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (sVar instanceof in.swiggy.android.tejas.commons.error.g) {
            str = "internal-server-error";
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
            str = "click-location-unserviceable-retry";
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
            str = "service-error";
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.l) {
            str = "internet-error";
        } else {
            str = sVar instanceof o ? "throttle-error" : "miscellaneous_error";
        }
        ref$ObjectRef.f87429a = str;
        int iIntValue = num != null ? num.intValue() : sVar instanceof in.swiggy.android.tejas.commons.error.c ? ((in.swiggy.android.tejas.commons.error.c) sVar).a() : -1;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        LinkedHashSet<in.swiggy.android.commonsui.view.illustration.c> linkedHashSet = new LinkedHashSet();
        HashMap mapE = p0.e(new Pair("bl", "IM"));
        if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
            ref$ObjectRef2.f87429a = b().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry_instamart);
            ref$ObjectRef3.f87429a = b().getString(in.swiggy.android.viewmodelfactoryutils.k.instamart_unavailable);
            cVar = new in.swiggy.android.commonsui.model.c(in.swiggy.android.viewmodelfactoryutils.h.instamart_unserviceable_placeholder);
            linkedHashSet.add(new in.swiggy.android.commonsui.view.illustration.c(b().getString(in.swiggy.android.viewmodelfactoryutils.k.change_location), Action.CHANGE_LOCATION.getKey()));
        } else if (sVar instanceof q) {
            in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f68422f;
            if (cVar2 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()) {
                aVar2 = this.f68426j;
                if (aVar2 != null) {
                    Intrinsics.l("internalNetworkErrorMessageHelper");
                    throw null;
                }
                nVarA = ((in.swiggy.android.commonsui.view.illustration.o) aVar2.get()).a(iIntValue, (String) this.s.getF87262a(), in.swiggy.android.constants.e.a("store-menu-instamart"));
                aVar3 = this.f68428l;
                if (aVar3 != null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T()) {
                    if (nVarA != null) {
                        mVar = nVarA.f32856a;
                    } else {
                        mVar = null;
                    }
                } else if (nVarA == null) {
                    if (nVarA != null) {
                        mVar = nVarA.f32856a;
                    } else {
                        mVar = null;
                    }
                } else if (nVarA != null) {
                    mVar = nVarA.f32856a;
                } else {
                    mVar = null;
                }
                if (mVar == null) {
                    mVar = in.swiggy.android.constants.e.b;
                }
                ref$ObjectRef2.f87429a = mVar.b;
                ref$ObjectRef3.f87429a = mVar.f32853c;
                str2 = mVar.f32854d;
                if (str2 == null) {
                    str2 = "InstamartAssets/Somethingwentwrong.png";
                }
                in.swiggy.android.commonsui.model.d dVar = new in.swiggy.android.commonsui.model.d(new in.swiggy.android.dls.imageloading.e(str2, (in.swiggy.android.dls.imageloading.h) this.p.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.q.getF87262a()));
                list = mVar.f32855e;
                if (list != null) {
                    List<in.swiggy.android.commonsui.view.illustration.c> list2 = list;
                    arrayList = new ArrayList(b0.q(list2, 10));
                    for (in.swiggy.android.commonsui.view.illustration.c cVar3 : list2) {
                        arrayList.add(new in.swiggy.android.commonsui.view.illustration.c(cVar3.f32841a, cVar3.b));
                    }
                    linkedHashSet.addAll(arrayList);
                }
                cVar = dVar;
            } else {
                ref$ObjectRef2.f87429a = b().getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet);
                ref$ObjectRef3.f87429a = b().getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet_description);
                cVar = new in.swiggy.android.commonsui.model.c(in.swiggy.android.viewmodelfactoryutils.h.no_internet);
                linkedHashSet.add(new in.swiggy.android.commonsui.view.illustration.c(b().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh), Action.REFRESH_PAGE.getKey()));
                ref$ObjectRef.f87429a = "internet-error";
            }
        } else {
            aVar2 = this.f68426j;
            if (aVar2 != null) {
                Intrinsics.l("internalNetworkErrorMessageHelper");
                throw null;
            }
            nVarA = ((in.swiggy.android.commonsui.view.illustration.o) aVar2.get()).a(iIntValue, (String) this.s.getF87262a(), in.swiggy.android.constants.e.a("store-menu-instamart"));
            aVar3 = this.f68428l;
            if (aVar3 != null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T()) {
                if (nVarA != null) {
                    mVar = nVarA.f32856a;
                } else {
                    mVar = null;
                }
            } else if (nVarA == null && (mVar2 = nVarA.b) != null) {
                mVar = mVar2;
            } else if (nVarA != null) {
                mVar = nVarA.f32856a;
            } else {
                mVar = null;
            }
            if (mVar == null) {
                mVar = in.swiggy.android.constants.e.b;
            }
            ref$ObjectRef2.f87429a = mVar.b;
            ref$ObjectRef3.f87429a = mVar.f32853c;
            str2 = mVar.f32854d;
            if (str2 == null) {
                str2 = "InstamartAssets/Somethingwentwrong.png";
            }
            in.swiggy.android.commonsui.model.d dVar2 = new in.swiggy.android.commonsui.model.d(new in.swiggy.android.dls.imageloading.e(str2, (in.swiggy.android.dls.imageloading.h) this.p.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.q.getF87262a()));
            list = mVar.f32855e;
            if (list != null) {
                List<in.swiggy.android.commonsui.view.illustration.c> list3 = list;
                arrayList = new ArrayList(b0.q(list3, 10));
                while (r0.hasNext()) {
                    arrayList.add(new in.swiggy.android.commonsui.view.illustration.c(cVar3.f32841a, cVar3.b));
                }
                linkedHashSet.addAll(arrayList);
            }
            cVar = dVar2;
        }
        in.swiggy.android.analytics.interfaces.a aVar4 = this.f68424h;
        if (aVar4 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.logging.error.b.e(aVar4, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef3.f87429a, (String) ref$ObjectRef.f87429a, aVar, mapE, null, 64);
        for (in.swiggy.android.commonsui.view.illustration.c cVar4 : linkedHashSet) {
            in.swiggy.android.analytics.interfaces.a aVar5 = this.f68424h;
            if (aVar5 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            HashMap map = mapE;
            in.swiggy.android.logging.error.b.c(aVar5, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef3.f87429a, cVar4.f32841a, (String) ref$ObjectRef.f87429a, aVar, map);
            in.swiggy.android.widget.grid.meals.view.di.a aVar6 = cVar;
            mapE = map;
            Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef2;
            Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef3;
            final in.swiggy.android.commonapp.search.compose.suggestion.b bVar = new in.swiggy.android.commonapp.search.compose.suggestion.b(this, ref$ObjectRef4, ref$ObjectRef5, cVar4, ref$ObjectRef, aVar, mapE);
            String str3 = cVar4.b;
            if (Intrinsics.e(str3, Action.REFRESH_PAGE.getKey())) {
                final int i2 = 0;
                cVar4.f32842c = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.i
                    public final /* synthetic */ j b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = i2;
                        in.swiggy.android.commonapp.search.compose.suggestion.b bVar2 = bVar;
                        j jVar = this.b;
                        switch (i3) {
                            case 0:
                                Function0 function0 = jVar.f68420d;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                bVar2.invoke();
                                break;
                            case 1:
                                Function0 function1 = jVar.f68419c;
                                if (function1 != null) {
                                    function1.invoke();
                                }
                                bVar2.invoke();
                                break;
                            default:
                                Function0 function2 = jVar.f68421e;
                                if (function2 != null) {
                                    function2.invoke();
                                }
                                bVar2.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else if (Intrinsics.e(str3, Action.CHANGE_LOCATION.getKey())) {
                final int i3 = 1;
                cVar4.f32842c = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.i
                    public final /* synthetic */ j b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        in.swiggy.android.commonapp.search.compose.suggestion.b bVar2 = bVar;
                        j jVar = this.b;
                        switch (i4) {
                            case 0:
                                Function0 function0 = jVar.f68420d;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                bVar2.invoke();
                                break;
                            case 1:
                                Function0 function1 = jVar.f68419c;
                                if (function1 != null) {
                                    function1.invoke();
                                }
                                bVar2.invoke();
                                break;
                            default:
                                Function0 function2 = jVar.f68421e;
                                if (function2 != null) {
                                    function2.invoke();
                                }
                                bVar2.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else if (Intrinsics.e(str3, Action.LOGIN_WITH_PHONE_NUMBER.getKey())) {
                final int i4 = 2;
                cVar4.f32842c = new Function0(this) { // from class: in.swiggy.android.viewmodelfactoryutils.error.i
                    public final /* synthetic */ j b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        in.swiggy.android.commonapp.search.compose.suggestion.b bVar2 = bVar;
                        j jVar = this.b;
                        switch (i5) {
                            case 0:
                                Function0 function0 = jVar.f68420d;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                bVar2.invoke();
                                break;
                            case 1:
                                Function0 function1 = jVar.f68419c;
                                if (function1 != null) {
                                    function1.invoke();
                                }
                                bVar2.invoke();
                                break;
                            default:
                                Function0 function2 = jVar.f68421e;
                                if (function2 != null) {
                                    function2.invoke();
                                }
                                bVar2.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            ref$ObjectRef2 = ref$ObjectRef4;
            ref$ObjectRef3 = ref$ObjectRef5;
            cVar = aVar6;
        }
        in.swiggy.android.widget.grid.meals.view.di.a aVar7 = cVar;
        Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef3;
        in.swiggy.android.viewmodelfactoryutils.d dVarC = c();
        String str4 = (String) ref$ObjectRef2.f87429a;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) ref$ObjectRef6.f87429a;
        dVarC.S3(str4, str5 != null ? str5 : "", aVar7, linkedHashSet);
        return c();
    }
}
