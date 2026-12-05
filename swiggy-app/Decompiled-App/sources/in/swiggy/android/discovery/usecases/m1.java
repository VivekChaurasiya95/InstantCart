package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f42888a;
    public final f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f42889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f42890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f42891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f42892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f42894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f42895i;

    public m1(in.swiggy.android.commons.utils.contextservice.c cVar, f0 f0Var) {
        cVar.getClass();
        this.f42888a = cVar;
        this.b = f0Var;
        this.f42889c = new ObservableField();
        this.f42890d = new ObservableBoolean(false);
        this.f42891e = new ObservableInt(-1);
        this.f42892f = new ObservableInt(0);
    }

    public final void a(int i2, IScrollAnchor iScrollAnchor) {
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        iScrollAnchor.getClass();
        if (this.f42893g && (aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) this.f42889c.b) != null) {
            aVar.K0(i2, iScrollAnchor);
        }
    }

    public final void b(boolean z) {
        if (this.f42893g) {
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) this.f42889c.b;
            if (aVar != null) {
                aVar.T0();
            }
            if (z) {
                this.f42890d.f(false);
            }
            String str = this.f42894h;
            if (str == null) {
                return;
            }
            this.f42894h = null;
            this.f42895i = true;
            Integer numD = d(str);
            if (numD != null) {
                e(numD.intValue());
            }
        }
    }

    public final void c(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar) {
        aVar.getClass();
        this.f42893g = true;
        this.f42889c.f(aVar);
        this.f42892f.f(com.google.android.play.core.appupdate.b.Q(157.0f, ((in.swiggy.android.commons.utils.contextservice.b) this.f42888a).f31949a));
        aVar.B = new k(this, 2);
    }

    public final Integer d(String str) {
        ArrayList arrayList;
        Object next;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) this.f42889c.b;
        if (aVar != null && (arrayList = aVar.w) != null) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Pair) next).b, str));
            Pair pair = (Pair) next;
            if (pair != null) {
                return (Integer) pair.f87263a;
            }
        }
        return null;
    }

    public final void e(int i2) {
        Object next;
        String str;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) this.f42889c.b;
        if (aVar != null) {
            aVar.A = true;
        }
        if (aVar != null && i2 != -1) {
            Iterator it = aVar.w.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) ((Pair) next).f87263a).intValue() != i2);
            Pair pair = (Pair) next;
            if (pair != null && (str = (String) pair.b) != null) {
                aVar.Q0(str);
            }
        }
        this.f42890d.f(true);
        ObservableInt observableInt = this.f42891e;
        observableInt.f(i2);
        observableInt.b();
    }
}
