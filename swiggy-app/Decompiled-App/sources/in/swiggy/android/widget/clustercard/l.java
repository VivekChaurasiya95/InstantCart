package in.swiggy.android.widget.clustercard;

import androidx.compose.foundation.pager.h0;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69461a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f69462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f69463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f69464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f69465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f69466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f69467h;

    public l(int i2, int i3, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.mvvm.services.k kVar, h0 h0Var) {
        iVar.getClass();
        jVar.getClass();
        kVar.getClass();
        this.f69461a = i2;
        this.b = i3;
        this.f69462c = iVar;
        this.f69463d = jVar;
        this.f69464e = kVar;
        this.f69465f = h0Var;
        final int i4 = 0;
        this.f69466g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f69462c, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.PASSIVE, false, 26);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f69463d, BusinessLine.Instamart, Integer.valueOf(lVar.f69464e.n(v.dimen_170dp)), null, false, false, 1018);
                }
            }
        });
        final int i5 = 1;
        this.f69467h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f69462c, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.PASSIVE, false, 26);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f69463d, BusinessLine.Instamart, Integer.valueOf(lVar.f69464e.n(v.dimen_170dp)), null, false, false, 1018);
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
