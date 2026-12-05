package in.swiggy.android.apputils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.play.core.integrity.d f30298a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f30299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f30300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f30301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f30302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f30303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f30304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f30305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.koordinates.core.e f30306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f30307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f30308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f30309m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    public c0(dagger.a aVar) {
        aVar.getClass();
        final int i2 = 4;
        this.f30298a = new com.google.android.play.core.integrity.d(4);
        this.b = aVar;
        final int i3 = 0;
        this.f30301e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i4 = i3;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i4) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i5 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i5 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i5, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i4 = 1;
        this.f30302f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i5 = i4;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i5) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i6 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i6 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i6, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i5 = 2;
        this.f30307k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i6 = i5;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i6) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i7 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i7 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i7, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i6 = 3;
        this.f30308l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i7 = i6;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i7) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i8 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i8 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i8, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        this.f30309m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i7 = i2;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i7) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i8 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i8 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i8, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i7 = 5;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i8 = i7;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i8) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i9 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i9 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i9, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i8 = 6;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i9 = i8;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i9) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i10 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i10 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i10, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i9 = 7;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i10 = i9;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i10) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i11 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i11 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i11, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i10 = 8;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i11 = i10;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i11) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i12 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i12 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i12, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
        final int i11 = 9;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.apputils.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00df  */
            /* JADX WARN: Code duplicated, block: B:75:0x018b  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i12 = i11;
                Object objB = null;
                boolean z = true;
                c0 c0Var = this.b;
                switch (i12) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_filter_auto_scroll_fix"), false);
                    case 1:
                        return com.airbnb.lottie.compose.a.i("veg_mode_enhancement", ((IFeatureFlags) c0Var.a().get()).getValue("veg_mode_enhancement"), false);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("disable_variants_v2_addons_fix_v2"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 3:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("toing_pc_filter_is_tabbed_ui_enabled"), true)) {
                            dagger.a aVar2 = c0Var.f30300d;
                            if (aVar2 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a());
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        String value2 = ((IFeatureFlags) c0Var.a().get()).getValue("android_enable_overlay_v2");
                        return Boolean.valueOf(value2 != null && com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 5:
                        String value3 = ((IFeatureFlags) c0Var.a().get()).getValue("android_in_session_personalization");
                        return Boolean.valueOf(value3 != null && com.facebook.appevents.j.O(value3, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && (value = ((IFeatureFlags) c0Var.a().get()).getValue("food_in_session_personalization_enabled")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    case 6:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "tooltip_interaction_guard_enabled_v2", false);
                    case 7:
                        if (com.facebook.appevents.j.O(((IFeatureFlags) c0Var.a().get()).getValue("android_jank_stats_v3"), com.facebook.appevents.j.O("true", false))) {
                            dagger.a aVar3 = c0Var.f30300d;
                            if (aVar3 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).f()) {
                                int i13 = 10;
                                try {
                                    kotlin.k kVar = Result.b;
                                    String value4 = ((IFeatureFlags) c0Var.a().get()).getValue("enable_jank_stats_log_percentage");
                                    if (value4 != null) {
                                        i13 = Integer.parseInt(value4);
                                    }
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th);
                                }
                                Random.f87473a.getClass();
                                int iC = Random.b.c(100);
                                if (iC < 0 || iC >= kotlin.ranges.r.d(i13, 0, 100)) {
                                    z = false;
                                }
                            }
                            break;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        String value5 = ((IFeatureFlags) c0Var.a().get()).getValue("im_session_replay_config");
                        if (value5 != null && !StringsKt.T(value5)) {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b(value5, a0.Companion.serializer());
                            } catch (Throwable th2) {
                                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                            }
                            break;
                        }
                        a0 a0Var = (a0) objB;
                        return Boolean.valueOf(a0Var != null ? a0Var.a() : false);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) c0Var.a().get(), "im_session_replay_kill_switch", true);
                }
            }
        });
    }

    public final dagger.a a() {
        dagger.a aVar = this.f30299c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final boolean b() {
        return ((Boolean) this.f30309m.getF87262a()).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) this.f30302f.getF87262a()).booleanValue();
    }

    public final boolean d() {
        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) this.b.get());
        return !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) cVar.o).a()) && cVar.s("pmmHeaderEnabled");
    }

    public final boolean e() {
        return ((Boolean) this.n.getF87262a()).booleanValue();
    }

    public final boolean f() {
        String value = ((IFeatureFlags) a().get()).getValue("enable_landing_collection_migration_v2");
        if (value == null) {
            value = "true";
        }
        return com.facebook.appevents.j.O(value, false);
    }

    public final boolean g() {
        return ((Boolean) this.o.getF87262a()).booleanValue();
    }

    public final boolean h() {
        dagger.a aVar = this.f30300d;
        if (aVar != null) {
            return ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a() == AppType.Swiggy;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }
}
