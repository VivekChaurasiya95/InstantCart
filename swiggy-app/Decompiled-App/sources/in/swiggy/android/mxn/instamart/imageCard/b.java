package in.swiggy.android.mxn.instamart.imageCard;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.dls.im.componentkit.items.w0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f59877a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f59881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f59882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f59883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f59884i;

    public b(dagger.a aVar, dagger.a aVar2, e eVar, int i2, int i3, int i4) {
        aVar.getClass();
        aVar2.getClass();
        eVar.getClass();
        this.f59877a = aVar2;
        this.b = eVar;
        this.f59878c = i2;
        this.f59879d = i3;
        this.f59880e = i4;
        final int i5 = 0;
        this.f59881f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.imageCard.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        return bVar.b.f45173a;
                    default:
                        return bVar.b.b;
                }
            }
        });
        this.f59882g = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(18, aVar, this));
        final int i6 = 1;
        this.f59883h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.imageCard.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                b bVar = this.b;
                switch (i7) {
                    case 0:
                        return bVar.b.f45173a;
                    default:
                        return bVar.b.b;
                }
            }
        });
        this.f59884i = new ObservableField();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        dagger.a aVar = this.f59877a;
        int iN = ((k) aVar.get()).n(this.f59878c);
        int iN2 = ((k) aVar.get()).n(this.f59879d);
        int iN3 = ((k) aVar.get()).n(this.f59880e);
        this.f59884i.f(new w0(this.b, Integer.valueOf(iN), Integer.valueOf(iN2), Integer.valueOf(iN3), new in.swiggy.android.mxn.feature.reels.analytics.a(10)));
    }
}
