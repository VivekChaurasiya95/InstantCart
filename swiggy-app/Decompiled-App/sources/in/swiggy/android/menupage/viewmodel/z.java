package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class z {
    public final ObservableBoolean A;
    public final Lazy B;
    public final int C;
    public final Lazy D;
    public final ObservableInt E;
    public final Lazy F;
    public Restaurant G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.grouporder.m f56954a;
    public final in.swiggy.grouporder.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FlowContext f56955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f56956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f56957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f56958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f56959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f56960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f56961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f56962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f56963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f56964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f56965m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final ObservableBoolean w;
    public int x;
    public final ObservableBoolean y;
    public final ObservableBoolean z;

    public z(in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar, FlowContext flowContext, f fVar, f fVar2, i iVar, i iVar2) {
        mVar.getClass();
        aVar.getClass();
        this.f56954a = mVar;
        this.b = aVar;
        this.f56955c = flowContext;
        this.f56956d = fVar;
        this.f56957e = fVar2;
        this.f56958f = iVar;
        this.f56959g = iVar2;
        this.n = new ObservableField("");
        this.o = new ObservableField("");
        this.p = new ObservableField(Boolean.FALSE);
        this.q = new ObservableField(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        this.r = new ObservableField(TextStyle.BODY1_MEDIUM);
        this.s = new ObservableField();
        this.t = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableBoolean(false);
        this.w = new ObservableBoolean(false);
        this.x = -1;
        this.y = new ObservableBoolean(false);
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = LazyKt.lazy(new y(this, 0));
        this.C = in.swiggy.android.dls.f.cornerRadiusS;
        this.D = LazyKt.lazy(new y(this, 1));
        this.E = new ObservableInt();
        this.F = LazyKt.lazy(new y(this, 2));
    }

    public final int a() {
        return ((Number) this.F.getF87262a()).intValue();
    }

    public final in.swiggy.android.mvvm.services.k b() {
        in.swiggy.android.mvvm.services.k kVar = this.f56961i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final boolean c() {
        return ((Boolean) this.B.getF87262a()).booleanValue();
    }

    public final void d(int i2, String str) {
        ObservableField observableField = this.o;
        if (Intrinsics.e(observableField.b, str == null ? "" : str)) {
            return;
        }
        boolean z = false;
        boolean z2 = str == null || StringsKt.T(str);
        ObservableField observableField2 = this.r;
        ObservableField observableField3 = this.q;
        if (z2) {
            observableField3.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            observableField2.f(TextStyle.BODY1_MEDIUM);
        } else {
            observableField3.f(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            observableField2.f(TextStyle.BODY3_REGULAR);
        }
        this.x = i2;
        Boolean boolValueOf = Boolean.valueOf(!z2);
        ObservableField observableField4 = this.p;
        observableField4.f(boolValueOf);
        if (str == null) {
            str = "";
        }
        observableField.f(str);
        if (Intrinsics.e(observableField4.b, Boolean.TRUE) && this.u.b) {
            z = true;
        }
        this.t.f(z);
    }
}
