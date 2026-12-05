package in.swiggy.android.feature.instamart.usecase;

import android.os.Handler;
import com.facebook.appevents.j;
import in.swiggy.android.commonsui.swipeslider.e;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f49210a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f49211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f49213e;

    public b(in.swiggy.android.repositories.interfaces.b bVar) {
        bVar.getClass();
        this.f49210a = bVar;
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.instamart.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        zO = j.O(((h) bVar2.f49210a).b("native_imstamart_separate_xp", "true"), false);
                        break;
                    default:
                        zO = j.O(((h) bVar2.f49210a).b("im_home_hide_bottombar_onscroll", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i3 = 1;
        this.f49211c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.instamart.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        zO = j.O(((h) bVar2.f49210a).b("native_imstamart_separate_xp", "true"), false);
                        break;
                    default:
                        zO = j.O(((h) bVar2.f49210a).b("im_home_hide_bottombar_onscroll", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        this.f49212d = true;
    }

    public final boolean a() {
        return this.f49213e ? ((Boolean) this.f49211c.getF87262a()).booleanValue() : j.O(((h) this.f49210a).b("im_home_hide_bottombar_onscroll", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
    }

    public final boolean b() {
        return ((Boolean) this.b.getF87262a()).booleanValue() && this.f49212d;
    }

    public final void c() {
        this.f49212d = false;
        new Handler().postDelayed(new e(this, 21), 5000L);
    }
}
