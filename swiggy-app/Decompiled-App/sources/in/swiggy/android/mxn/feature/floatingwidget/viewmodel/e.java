package in.swiggy.android.mxn.feature.floatingwidget.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f58859a;
    public final in.swiggy.android.mxn.feature.floatingwidget.datamodel.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f58860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f58861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f58862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f58863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f58864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f58865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f58866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f58867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f58868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f58869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f58870m;
    public final Lazy n;
    public final Lazy o;
    public final ObservableField p;
    public final b q;
    public final b r;
    public in.swiggy.android.menupage.provider.c s;
    public final d t;
    public final d u;
    public final Lazy v;
    public j w;
    public final ObservableFloat x;

    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Type inference failed for: r10v5, types: [in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b] */
    /* JADX WARN: Type inference failed for: r10v6, types: [in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b] */
    public e(Context context, in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar) {
        LottieRepeatMode repeatMode;
        context.getClass();
        aVar.getClass();
        LottieStyle lottieStyle = aVar.f58844h;
        CrossButton crossButton = aVar.b;
        this.f58859a = context;
        this.b = aVar;
        final int i2 = 0;
        this.f58860c = new ObservableBoolean(false);
        MediaCreativeType mediaCreativeType = aVar.f58841e;
        final int i3 = 1;
        this.f58861d = new ObservableBoolean(mediaCreativeType == MediaCreativeType.Image);
        this.f58862e = new ObservableBoolean(mediaCreativeType == MediaCreativeType.Lottie);
        crossButton.getClass();
        this.f58863f = new ObservableInt((StringsKt.T(crossButton.getImageId()) || crossButton.getPosition() == CrossButtonPosition.Invalid || crossButton.getPosition() == CrossButtonPosition.None) ? 8 : 0);
        this.f58864g = context.getDrawable(f.transparent);
        this.f58865h = LazyKt.lazy(new a(this, i2));
        this.f58866i = "FloatyWidgetViewModel";
        this.f58867j = LazyKt.lazy(new a(this, i3));
        int i4 = 2;
        this.f58868k = LazyKt.lazy(new a(this, i4));
        int i5 = 3;
        if (lottieStyle == null || (repeatMode = lottieStyle.getRepeatMode()) == null) {
            i4 = 1;
        } else {
            int i6 = c.f58857a[repeatMode.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    i4 = 1;
                } else {
                    if (i6 != 3) {
                        p.j();
                        throw null;
                    }
                    i4 = -1;
                }
            }
        }
        this.f58869l = i4;
        this.f58870m = lottieStyle != null ? lottieStyle.getRepeatCount() : -1;
        this.n = LazyKt.lazy(new a(this, i5));
        this.o = LazyKt.lazy(new a(this, 4));
        int dimension = (int) context.getResources().getDimension(g.dimen_24dp);
        this.p = new ObservableField(aVar.f58839c.b.b(dimension, dimension, crossButton.getImageId()));
        this.q = new View.OnClickListener(this) { // from class: in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i2;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar2 = eVar.b;
                        aVar2.f58847k.invoke();
                        aVar2.f58848l.a();
                        break;
                    default:
                        in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar3 = eVar.b;
                        aVar3.f58846j.invoke();
                        aVar3.f58848l.b();
                        break;
                }
            }
        };
        this.r = new View.OnClickListener(this) { // from class: in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i3;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar2 = eVar.b;
                        aVar2.f58847k.invoke();
                        aVar2.f58848l.a();
                        break;
                    default:
                        in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar3 = eVar.b;
                        aVar3.f58846j.invoke();
                        aVar3.f58848l.b();
                        break;
                }
            }
        };
        this.t = new d(this, i2);
        this.u = new d(this, i3);
        this.v = LazyKt.lazy(new a(this, 5));
        this.x = new ObservableFloat(a() * 22.0f);
    }

    public final float a() {
        return ((Number) this.f58865h.getF87262a()).floatValue();
    }
}
