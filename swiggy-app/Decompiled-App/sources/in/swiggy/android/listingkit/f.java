package in.swiggy.android.listingkit;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.analytics.g;
import in.swiggy.android.commonsui.bindingadapters.x;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.repositories.saveablecontexts.h;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f55430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f55431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f55432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f55433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f55434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f55435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f55436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f55437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f55438l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List list, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, Integer num, Integer num2, boolean z, BusinessLine businessLine, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z2) {
        super(businessLine, z2, aVar);
        list.getClass();
        businessLine.getClass();
        this.f55430d = list;
        this.f55431e = bVar;
        this.f55432f = iFeatureFlags;
        this.f55433g = num;
        this.f55434h = num2;
        this.f55435i = z;
        final int i2 = 0;
        this.f55436j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.listingkit.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                in.swiggy.android.commonsui.analytics.d dVar = null;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = fVar.f55432f;
                        return Boolean.valueOf(j.O(iFeatureFlags2 != null ? iFeatureFlags2.getValue("perc_tracker_kill_switch") : null, false));
                    case 1:
                        boolean zD = fVar.d();
                        in.swiggy.android.repositories.interfaces.b bVar2 = fVar.f55431e;
                        return e.C(bVar2 != null ? ((h) bVar2).b("perc_tracker_config", "{\"hPerc\":100,\"vPerc\":100}") : null, zD);
                    default:
                        g gVarE = fVar.e();
                        if (gVarE != null) {
                            dVar = new in.swiggy.android.commonsui.analytics.d(gVarE, fVar.f55430d.size(), new com.google.android.material.snackbar.e(fVar, 24));
                            dVar.f32102a = true;
                            Integer num3 = fVar.f55433g;
                            dVar.f32105e = num3 != null ? num3.intValue() : 0;
                            Integer num4 = fVar.f55434h;
                            dVar.f32106f = num4 != null ? num4.intValue() : 0;
                            dVar.f32104d = fVar.f55435i;
                        }
                        return dVar;
                }
            }
        });
        final int i3 = 1;
        this.f55437k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.listingkit.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                in.swiggy.android.commonsui.analytics.d dVar = null;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = fVar.f55432f;
                        return Boolean.valueOf(j.O(iFeatureFlags2 != null ? iFeatureFlags2.getValue("perc_tracker_kill_switch") : null, false));
                    case 1:
                        boolean zD = fVar.d();
                        in.swiggy.android.repositories.interfaces.b bVar2 = fVar.f55431e;
                        return e.C(bVar2 != null ? ((h) bVar2).b("perc_tracker_config", "{\"hPerc\":100,\"vPerc\":100}") : null, zD);
                    default:
                        g gVarE = fVar.e();
                        if (gVarE != null) {
                            dVar = new in.swiggy.android.commonsui.analytics.d(gVarE, fVar.f55430d.size(), new com.google.android.material.snackbar.e(fVar, 24));
                            dVar.f32102a = true;
                            Integer num3 = fVar.f55433g;
                            dVar.f32105e = num3 != null ? num3.intValue() : 0;
                            Integer num4 = fVar.f55434h;
                            dVar.f32106f = num4 != null ? num4.intValue() : 0;
                            dVar.f32104d = fVar.f55435i;
                        }
                        return dVar;
                }
            }
        });
        final int i4 = 2;
        this.f55438l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.listingkit.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                in.swiggy.android.commonsui.analytics.d dVar = null;
                f fVar = this.b;
                switch (i5) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = fVar.f55432f;
                        return Boolean.valueOf(j.O(iFeatureFlags2 != null ? iFeatureFlags2.getValue("perc_tracker_kill_switch") : null, false));
                    case 1:
                        boolean zD = fVar.d();
                        in.swiggy.android.repositories.interfaces.b bVar2 = fVar.f55431e;
                        return e.C(bVar2 != null ? ((h) bVar2).b("perc_tracker_config", "{\"hPerc\":100,\"vPerc\":100}") : null, zD);
                    default:
                        g gVarE = fVar.e();
                        if (gVarE != null) {
                            dVar = new in.swiggy.android.commonsui.analytics.d(gVarE, fVar.f55430d.size(), new com.google.android.material.snackbar.e(fVar, 24));
                            dVar.f32102a = true;
                            Integer num3 = fVar.f55433g;
                            dVar.f32105e = num3 != null ? num3.intValue() : 0;
                            Integer num4 = fVar.f55434h;
                            dVar.f32106f = num4 != null ? num4.intValue() : 0;
                            dVar.f32104d = fVar.f55435i;
                        }
                        return dVar;
                }
            }
        });
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.h
    public final boolean a() {
        return d();
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.x
    public final void c(int i2) {
        List list = this.f55430d;
        if (((i2 < 0 || i2 >= list.size()) ? null : list) != null) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(i2);
            if (aVar instanceof s) {
                ((s) aVar).n();
            }
        }
    }

    public boolean d() {
        return ((Boolean) this.f55436j.getF87262a()).booleanValue();
    }

    public g e() {
        return (g) this.f55437k.getF87262a();
    }

    public final in.swiggy.android.commonsui.analytics.d f() {
        return (in.swiggy.android.commonsui.analytics.d) this.f55438l.getF87262a();
    }

    public /* synthetic */ f(List list, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, Integer num, Integer num2, BusinessLine businessLine, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z, int i2) {
        this(list, (i2 & 2) != 0 ? null : bVar, (i2 & 4) != 0 ? null : iFeatureFlags, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) == 0, (i2 & 64) != 0 ? BusinessLine.Food : businessLine, (i2 & 128) != 0 ? null : aVar, (i2 & 256) != 0 ? false : z);
    }
}
