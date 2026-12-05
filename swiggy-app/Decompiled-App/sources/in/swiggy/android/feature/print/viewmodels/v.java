package in.swiggy.android.feature.print.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.feature.print.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f49843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f49844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f49845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f49846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f49847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f49848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f49849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f49850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Haptic f49851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f49852m;
    public final Lazy n;
    public final t o;
    public final in.swiggy.android.commonsui.view.decorations.a p;
    public final u q;

    public v(androidx.constraintlayout.core.motion.utils.f fVar, r rVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        fVar.getClass();
        this.f49843d = fVar;
        this.f49844e = rVar;
        this.f49845f = cVar;
        this.f49846g = new ObservableArrayList();
        this.f49847h = new ObservableInt();
        this.f49849j = "";
        this.f49850k = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_30dp);
        this.f49851l = Haptic.Weak;
        final int i2 = 0;
        this.f49852m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.print.viewmodels.s
            public final /* synthetic */ v b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                v vVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) vVar.f49845f).b.d()) * 0.5d * 1.39d));
                    default:
                        return Float.valueOf(((in.swiggy.android.commons.utils.contextservice.b) vVar.f49845f).b.d() * 0.5f * 0.7f);
                }
            }
        });
        final int i3 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.print.viewmodels.s
            public final /* synthetic */ v b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                v vVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) vVar.f49845f).b.d()) * 0.5d * 1.39d));
                    default:
                        return Float.valueOf(((in.swiggy.android.commons.utils.contextservice.b) vVar.f49845f).b.d() * 0.5f * 0.7f);
                }
            }
        });
        this.o = new t(this);
        this.p = new in.swiggy.android.commonsui.view.decorations.a(this, 2);
        this.q = new u(this, 0);
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void i1(in.swiggy.android.feature.print.model.k kVar) {
        kVar.getClass();
        ArrayList arrayList = kVar.b;
        int size = arrayList.size();
        ObservableArrayList<h> observableArrayList = this.f49846g;
        if (observableArrayList.size() != size) {
            int i2 = size - 1;
            if (this.f49848i > i2) {
                String strB = ((in.swiggy.android.feature.print.model.j) arrayList.get(i2)).f49741a.b();
                strB.getClass();
                this.f49849j = strB;
            }
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            int i4 = 0;
            for (Object obj : arrayList) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarH = this.f49843d.h((in.swiggy.android.feature.print.model.j) obj, i4);
                aVarH.getClass();
                arrayList2.add((h) aVarH);
                i4 = i5;
            }
            observableArrayList.clear();
            observableArrayList.addAll(arrayList2);
            int length = this.f49849j.length();
            ObservableInt observableInt = this.f49847h;
            if (length > 0) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (Intrinsics.e(((in.swiggy.android.feature.print.model.j) it.next()).f49741a.d().a(), this.f49849j)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    i3 = this.f49848i;
                }
                observableInt.f(i3);
                this.f49849j = "";
            } else {
                observableInt.f(this.f49848i);
                observableInt.b();
            }
        }
        for (h hVar : observableArrayList) {
            if (hVar != null) {
                hVar.i1(kVar);
            }
        }
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void x1(String str, in.swiggy.android.feature.print.model.i iVar) {
        str.getClass();
        iVar.getClass();
        for (h hVar : this.f49846g) {
            if (hVar != null) {
                hVar.x1(str, iVar);
            }
        }
    }
}
