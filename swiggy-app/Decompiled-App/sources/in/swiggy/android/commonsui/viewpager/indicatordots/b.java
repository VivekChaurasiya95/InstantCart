package in.swiggy.android.commonsui.viewpager.indicatordots;

import androidx.compose.foundation.lazy.b0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.dynamicanimation.animation.h;
import androidx.dynamicanimation.animation.i;
import androidx.viewpager.widget.f;
import in.swiggy.android.dagger.generated.c;
import in.swiggy.android.orderdetails.viewmodel.account.g;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33044a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f33044a = i2;
        this.b = obj;
    }

    @Override // androidx.viewpager.widget.f
    public final void a(float f2, int i2) {
        float f3;
        switch (this.f33044a) {
            case 0:
                WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) this.b;
                int i3 = wormDotsIndicator.f33040k;
                int i4 = wormDotsIndicator.f33034e;
                int i5 = (wormDotsIndicator.f33035f * 2) + i4;
                if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 < 0.1f) {
                    f3 = (i2 * i5) + i3;
                } else if (f2 >= 0.1f && f2 <= 0.9f) {
                    f3 = (i2 * i5) + i3;
                    i4 += i5;
                } else if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i2++;
                    f3 = (i2 * i5) + i3;
                }
                float f4 = i4;
                h hVar = wormDotsIndicator.f33041l;
                i iVar = hVar.f10512l;
                if (((float) iVar.f10521i) != f3) {
                    iVar.f10521i = f3;
                }
                i iVar2 = wormDotsIndicator.f33042m.f10512l;
                if (((float) iVar2.f10521i) != f4) {
                    iVar2.f10521i = f4;
                }
                if (!hVar.f10506f) {
                    hVar.h();
                }
                h hVar2 = wormDotsIndicator.f33042m;
                if (!hVar2.f10506f) {
                    hVar2.h();
                }
                break;
        }
    }

    @Override // androidx.viewpager.widget.f
    public final void b(int i2) {
        int i3 = this.f33044a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.f
    public final void c(int i2) {
        int i3 = this.f33044a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                return;
            case 1:
                in.swiggy.android.dash.alternativeselection.f fVar = (in.swiggy.android.dash.alternativeselection.f) obj;
                ObservableField observableField = fVar.s;
                ObservableArrayList observableArrayList = fVar.f40753l;
                observableField.f(((in.swiggy.android.dash.alternativeselection.list.a) observableArrayList.get(i2)).b.b);
                int i4 = 0;
                for (Object obj2 : observableArrayList) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.dash.alternativeselection.list.a aVar = (in.swiggy.android.dash.alternativeselection.list.a) obj2;
                    if (i4 == i2) {
                        b0 b0Var = new b0(fVar, i2, 8);
                        aVar.getClass();
                        aVar.f40755a = b0Var;
                    } else {
                        c cVar = new c(2);
                        aVar.getClass();
                        aVar.f40755a = cVar;
                    }
                    i4 = i5;
                }
                return;
            case 2:
                ((in.swiggy.android.feature.search.srp.improductdescription.b) obj).S.f(i2);
                return;
            default:
                ((g) obj).O.f(i2);
                return;
        }
    }

    private final void d(int i2) {
    }

    private final void e(int i2) {
    }

    private final void f(int i2) {
    }

    private final void g(int i2) {
    }

    private final void k(int i2) {
    }

    private final void h(float f2, int i2) {
    }

    private final void i(float f2, int i2) {
    }

    private final void j(float f2, int i2) {
    }
}
