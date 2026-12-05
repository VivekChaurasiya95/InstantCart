package in.swiggy.android.blpathways;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f30523a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f30524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f30525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f30528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f30529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30530i;

    public b(dagger.a aVar, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f30523a = aVar;
        this.b = iFeatureFlags;
        final int i2 = 0;
        this.f30524c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.blpathways.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        return (SharedPreferences) bVar.f30523a.get();
                    default:
                        return in.swiggy.android.restaurantlistingpage.repeatitems.e.B(bVar.b);
                }
            }
        });
        final int i3 = 1;
        this.f30525d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.blpathways.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return (SharedPreferences) bVar.f30523a.get();
                    default:
                        return in.swiggy.android.restaurantlistingpage.repeatitems.e.B(bVar.b);
                }
            }
        });
        this.f30530i = true;
    }

    public final void a() {
        this.f30526e = null;
        this.f30528g = null;
        this.f30527f = null;
        this.f30529h = null;
    }

    public final String b() {
        return this.f30526e;
    }

    public final String c() {
        return this.f30527f;
    }

    public final String d() {
        if (!this.f30530i || !h()) {
            return null;
        }
        String str = this.f30526e;
        if (str != null) {
            return str;
        }
        String string = g().getString("food_bl_pathways_lastSelectedDeeplink", "");
        String str2 = string != null ? string : "";
        this.f30526e = str2;
        return str2;
    }

    public final String e() {
        if (!this.f30530i || !h()) {
            return null;
        }
        String str = this.f30527f;
        if (str != null) {
            return str;
        }
        String string = g().getString("food_bl_pathways_lastSelectedTabValue", "");
        String str2 = string != null ? string : "";
        this.f30527f = str2;
        return str2;
    }

    public final String f() {
        if (!this.f30530i || !h()) {
            return null;
        }
        String str = this.f30528g;
        if (str != null) {
            return str;
        }
        String string = g().getString("food_bl_pathways_lastSelectedTabType", "");
        String str2 = string != null ? string : "";
        this.f30528g = str2;
        return str2;
    }

    public final SharedPreferences g() {
        return (SharedPreferences) this.f30524c.getF87262a();
    }

    public final boolean h() {
        long jLongValue;
        Long l2 = this.f30529h;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = g().getLong("food_bl_pathways_lastSelectedTimestamp", 0L);
            this.f30529h = Long.valueOf(jLongValue);
        }
        if (jLongValue <= 0) {
            return false;
        }
        long millis = TimeUnit.DAYS.toMillis(((in.swiggy.android.blpathways.datamodel.h) this.f30525d.getF87262a()).getLastSelectedTabCacheTtlInDays());
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jLongValue > jCurrentTimeMillis || jCurrentTimeMillis - jLongValue > millis;
        if (z) {
            a();
            this.f30529h = 0L;
            SharedPreferences.Editor editorEdit = g().edit();
            editorEdit.remove("food_bl_pathways_lastSelectedDeeplink");
            editorEdit.remove("food_bl_pathways_lastSelectedTabType");
            editorEdit.remove("food_bl_pathways_lastSelectedTabValue");
            editorEdit.remove("food_bl_pathways_lastSelectedTimestamp");
            editorEdit.apply();
        }
        return !z;
    }

    public final void i(in.swiggy.android.blpathways.viewmodel.c cVar) {
        cVar.getClass();
        in.swiggy.android.tejas.feature.blpathways.model.c cVar2 = cVar.f30751l;
        this.f30527f = cVar2.i();
        this.f30528g = cVar2.j();
        this.f30526e = cVar2.c();
        this.f30529h = Long.valueOf(System.currentTimeMillis());
        SharedPreferences.Editor editorEdit = g().edit();
        editorEdit.putString("food_bl_pathways_lastSelectedDeeplink", this.f30526e);
        editorEdit.putString("food_bl_pathways_lastSelectedTabType", this.f30528g);
        editorEdit.putString("food_bl_pathways_lastSelectedTabValue", this.f30527f);
        Long l2 = this.f30529h;
        editorEdit.putLong("food_bl_pathways_lastSelectedTimestamp", l2 != null ? l2.longValue() : 0L);
        editorEdit.apply();
    }
}
