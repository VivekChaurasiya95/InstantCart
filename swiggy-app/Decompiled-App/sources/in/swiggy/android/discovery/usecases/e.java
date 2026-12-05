package in.swiggy.android.discovery.usecases;

import android.os.Handler;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.h f42803a;
    public final in.swiggy.android.mndutils.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f42804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f42805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f42808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f42809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f42810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f42811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42813l;

    public e(in.swiggy.android.mndutils.h hVar, in.swiggy.android.mndutils.n nVar, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, Handler handler) {
        hVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        handler.getClass();
        this.f42803a = hVar;
        this.b = nVar;
        this.f42804c = bVar;
        this.f42805d = iFeatureFlags;
        this.f42806e = kVar;
        this.f42807f = aVar;
        this.f42808g = str;
        this.f42809h = handler;
        final int i2 = 0;
        this.f42810i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        boolean zE = Intrinsics.e(eVar.f42808g, "food-page");
                        in.swiggy.android.repositories.interfaces.b bVar2 = eVar.f42804c;
                        return Integer.valueOf(zE ? com.facebook.appevents.j.S(0, ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("food_search_shake_animation_inactive_seconds", "0")) : com.facebook.appevents.j.S(0, ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("auto_transition_search_inactive_seconds", "0")));
                    default:
                        String value = eVar.f42805d.getValue("auto_transition_search_toast_message");
                        return value == null ? "Hey! Moving you to the search page..." : value;
                }
            }
        });
        final int i3 = 1;
        this.f42811j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        boolean zE = Intrinsics.e(eVar.f42808g, "food-page");
                        in.swiggy.android.repositories.interfaces.b bVar2 = eVar.f42804c;
                        return Integer.valueOf(zE ? com.facebook.appevents.j.S(0, ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("food_search_shake_animation_inactive_seconds", "0")) : com.facebook.appevents.j.S(0, ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("auto_transition_search_inactive_seconds", "0")));
                    default:
                        String value = eVar.f42805d.getValue("auto_transition_search_toast_message");
                        return value == null ? "Hey! Moving you to the search page..." : value;
                }
            }
        });
    }
}
