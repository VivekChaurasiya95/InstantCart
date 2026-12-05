package in.swiggy.android.searchcommons.tabs;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends g {
    public final Lazy A0;
    public final Lazy C0;
    public final Lazy Z;
    public final Lazy c0;
    public final Lazy c1;
    public final Lazy p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Tab tab, String str, Function2 function2, int i2, AnalyticsData analyticsData, int i3, boolean z, boolean z2) {
        super(tab, str, function2, i2, analyticsData, i3, z, z2);
        tab.getClass();
        final int i4 = 0;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fN;
                float fJ;
                int i5 = i4;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                        fJ = iVar.j();
                        break;
                    case 1:
                        return new ObservableInt(iVar.i());
                    case 2:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                        fJ = iVar.j();
                        break;
                    case 3:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                        fJ = iVar.j();
                        break;
                    default:
                        return new ObservableInt(iVar.h());
                }
                return Integer.valueOf((int) (fJ * fN));
            }
        });
        final int i5 = 1;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fN;
                float fJ;
                int i6 = i5;
                i iVar = this.b;
                switch (i6) {
                    case 0:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                        fJ = iVar.j();
                        break;
                    case 1:
                        return new ObservableInt(iVar.i());
                    case 2:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                        fJ = iVar.j();
                        break;
                    case 3:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                        fJ = iVar.j();
                        break;
                    default:
                        return new ObservableInt(iVar.h());
                }
                return Integer.valueOf((int) (fJ * fN));
            }
        });
        this.p0 = LazyKt.lazy(new androidx.compose.foundation.contextmenu.j(z2, this, 9));
        final int i6 = 2;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fN;
                float fJ;
                int i7 = i6;
                i iVar = this.b;
                switch (i7) {
                    case 0:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                        fJ = iVar.j();
                        break;
                    case 1:
                        return new ObservableInt(iVar.i());
                    case 2:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                        fJ = iVar.j();
                        break;
                    case 3:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                        fJ = iVar.j();
                        break;
                    default:
                        return new ObservableInt(iVar.h());
                }
                return Integer.valueOf((int) (fJ * fN));
            }
        });
        final int i7 = 3;
        this.C0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fN;
                float fJ;
                int i8 = i7;
                i iVar = this.b;
                switch (i8) {
                    case 0:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                        fJ = iVar.j();
                        break;
                    case 1:
                        return new ObservableInt(iVar.i());
                    case 2:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                        fJ = iVar.j();
                        break;
                    case 3:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                        fJ = iVar.j();
                        break;
                    default:
                        return new ObservableInt(iVar.h());
                }
                return Integer.valueOf((int) (fJ * fN));
            }
        });
        final int i8 = 4;
        this.c1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fN;
                float fJ;
                int i9 = i8;
                i iVar = this.b;
                switch (i9) {
                    case 0:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
                        fJ = iVar.j();
                        break;
                    case 1:
                        return new ObservableInt(iVar.i());
                    case 2:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                        fJ = iVar.j();
                        break;
                    case 3:
                        fN = iVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
                        fJ = iVar.j();
                        break;
                    default:
                        return new ObservableInt(iVar.h());
                }
                return Integer.valueOf((int) (fJ * fN));
            }
        });
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final LinkedHashMap c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(super.c());
        linkedHashMap.put("multiIntent", "T");
        return linkedHashMap;
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final int e() {
        return ((Number) this.p0.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final ObservableInt f() {
        return (ObservableInt) this.c1.getF87262a();
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final ObservableInt g() {
        return (ObservableInt) this.c0.getF87262a();
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final int h() {
        return ((Number) this.C0.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final int i() {
        return ((Number) this.Z.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final int m() {
        return ((Number) this.A0.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.searchcommons.tabs.g
    public final void o() {
        super.o();
        if (this.f63552d != 0) {
            this.J.f(p(in.swiggy.android.commonsui.ui.g.dimen_24dp));
        }
    }
}
