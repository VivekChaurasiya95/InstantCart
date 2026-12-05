package in.swiggy.android.discovery.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f43189a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f43190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f43191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f43192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f43194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f43195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f43196i;

    public i(IFeatureFlags iFeatureFlags, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar.getClass();
        this.f43189a = iFeatureFlags;
        this.b = aVar;
        this.f43190c = aVar2;
        this.f43191d = aVar3;
        this.f43192e = bVar;
        final int i2 = 0;
        this.f43194g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String name;
                boolean zO;
                int i3 = i2;
                String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i iVar = this.b;
                switch (i3) {
                    case 0:
                        String value = iVar.f43189a.getValue("enable_food_prefetch_experiment");
                        if (value != null) {
                            str = value;
                        }
                        zO = com.facebook.appevents.j.O(str, false);
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.r(zO);
                        break;
                    case 1:
                        String value2 = iVar.f43189a.getValue("android_enable_food_early_fetch");
                        if (value2 != null) {
                            str = value2;
                        }
                        zO = com.facebook.appevents.j.O(str, false);
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.q(zO);
                        break;
                    default:
                        try {
                            String value3 = iVar.f43189a.getValue("android_home_earlyfetch_config");
                            if (value3 == null) {
                                value3 = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.r rVar = t.f32023a;
                            rVar.getClass();
                            Object objB = rVar.b(value3, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.INSTANCE.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception e2) {
                            if (i.class.isAnonymousClass()) {
                                name = i.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = i.class.getSimpleName();
                                if (name.length() > 23) {
                                    name = name.substring(0, 23);
                                }
                            }
                            w.l(name, e2);
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i3 = 1;
        this.f43195h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String name;
                boolean zO;
                int i4 = i3;
                String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i iVar = this.b;
                switch (i4) {
                    case 0:
                        String value = iVar.f43189a.getValue("enable_food_prefetch_experiment");
                        if (value != null) {
                            str = value;
                        }
                        zO = com.facebook.appevents.j.O(str, false);
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.r(zO);
                        break;
                    case 1:
                        String value2 = iVar.f43189a.getValue("android_enable_food_early_fetch");
                        if (value2 != null) {
                            str = value2;
                        }
                        zO = com.facebook.appevents.j.O(str, false);
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.q(zO);
                        break;
                    default:
                        try {
                            String value3 = iVar.f43189a.getValue("android_home_earlyfetch_config");
                            if (value3 == null) {
                                value3 = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.r rVar = t.f32023a;
                            rVar.getClass();
                            Object objB = rVar.b(value3, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.INSTANCE.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception e2) {
                            if (i.class.isAnonymousClass()) {
                                name = i.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = i.class.getSimpleName();
                                if (name.length() > 23) {
                                    name = name.substring(0, 23);
                                }
                            }
                            w.l(name, e2);
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i4 = 2;
        this.f43196i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String name;
                boolean zO;
                int i5 = i4;
                String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        String value = iVar.f43189a.getValue("enable_food_prefetch_experiment");
                        if (value != null) {
                            str = value;
                        }
                        zO = com.facebook.appevents.j.O(str, false);
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.r(zO);
                        break;
                    case 1:
                        String value2 = iVar.f43189a.getValue("android_enable_food_early_fetch");
                        if (value2 != null) {
                            str = value2;
                        }
                        zO = com.facebook.appevents.j.O(str, false);
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.q(zO);
                        break;
                    default:
                        try {
                            String value3 = iVar.f43189a.getValue("android_home_earlyfetch_config");
                            if (value3 == null) {
                                value3 = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.r rVar = t.f32023a;
                            rVar.getClass();
                            Object objB = rVar.b(value3, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.INSTANCE.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception e2) {
                            if (i.class.isAnonymousClass()) {
                                name = i.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = i.class.getSimpleName();
                                if (name.length() > 23) {
                                    name = name.substring(0, 23);
                                }
                            }
                            w.l(name, e2);
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                }
                return Boolean.valueOf(zO);
            }
        });
    }

    public final boolean a() {
        return ((Boolean) this.f43194g.getF87262a()).booleanValue();
    }

    public final boolean b() {
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f43191d.get())).a())) {
            return ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) this.f43196i.getF87262a()).getToingEarlyFetchEnable();
        }
        boolean zA = a();
        dagger.a aVar = this.b;
        if (zA) {
            return ((in.swiggy.android.apputils.bottombar.d) aVar.get()).e();
        }
        if (!((Boolean) this.f43195h.getF87262a()).booleanValue() || !com.facebook.appevents.cloudbridge.c.C(((in.swiggy.android.discovery.datamanager.c) this.f43192e).i())) {
            return false;
        }
        List listB = ((in.swiggy.android.apputils.bottombar.d) aVar.get()).b();
        if ((listB instanceof Collection) && listB.isEmpty()) {
            return false;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (com.facebook.appevents.cloudbridge.c.C(((BottomBarInfo) it.next()).getCta().getLink())) {
                return true;
            }
        }
        return false;
    }
}
