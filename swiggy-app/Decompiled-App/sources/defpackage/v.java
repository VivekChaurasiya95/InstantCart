package defpackage;

import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.payu.otpparser.d;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.c;
import in.swiggy.address.searchLocation.ui.headerButton.h;
import in.swiggy.address.ui.addAddress.b;
import in.swiggy.android.compose.screen.host.e9;
import in.swiggy.android.compose.screen.host.k9;
import in.swiggy.android.composer.feature.referral.data.e;
import in.swiggy.android.composer.feature.referral.ui.n0;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.compose.inputfield.model.a;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91121a = 2;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f91122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f91123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f91124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f91125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f91126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f91127h;

    public /* synthetic */ v(j0 j0Var, m0 m0Var, boolean z, Function0 function0, Function0 function1, Function0 function2, Function1 function3, int i2) {
        this.f91123d = j0Var;
        this.f91124e = m0Var;
        this.b = z;
        this.f91122c = function0;
        this.f91125f = function1;
        this.f91126g = function2;
        this.f91127h = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f2;
        int i2 = this.f91121a;
        Object obj3 = this.f91127h;
        Object obj4 = this.f91126g;
        Object obj5 = this.f91125f;
        Object obj6 = this.f91122c;
        Object obj7 = this.f91124e;
        Object obj8 = this.f91123d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                i.g((ButtonType) obj8, (String) obj7, (q) obj5, (NormalButtonSize) obj4, this.b, (Haptic) obj3, (Function0) obj6, (m) obj, j.t(3079));
                break;
            case 1:
                ((Integer) obj2).getClass();
                d.m((c) obj8, this.b, (Function0) obj6, (Function0) obj7, (Function0) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                h.c((q) obj5, (in.swiggy.address.searchLocation.sources.data.c) obj8, (b) obj7, this.b, (Function0) obj6, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.screen.v.c((Function0) obj6, (Function0) obj8, (Function0) obj7, (Function0) obj5, this.b, (y) obj4, (Function0) obj3, (m) obj, j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                e9.b((k9) obj8, (Function0) obj6, (Function0) obj7, (Function0) obj4, (Function1) obj3, this.b, (q) obj5, (m) obj, j.t(1));
                break;
            case 5:
                h1 h1Var = (h1) obj8;
                Function0 function0 = (Function0) obj6;
                d0 d0Var = (d0) obj5;
                Function2 function2 = (Function2) obj4;
                String str = (String) obj7;
                Function1 function1 = (Function1) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (this.b) {
                        i0Var.j0(-2146075950);
                        i0Var.j0(1043118094);
                        com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a), false);
                        f2 = 12.0f;
                    } else {
                        i0Var.j0(-2146075089);
                        i0Var.s(false);
                        f2 = 68.0f;
                    }
                    q qVarO = k.o(n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                    g.N0.getClass();
                    Function0 function3 = f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function3);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, a0VarA, f.f7797g);
                    j.r(i0Var, kVarM, f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
                    j.q(i0Var, f.f7801k);
                    j.r(i0Var, qVarD, f.f7794d);
                    in.swiggy.android.composer.feature.referral.data.j jVar = (in.swiggy.android.composer.feature.referral.data.j) h1Var.getValue();
                    boolean z = jVar instanceof in.swiggy.android.composer.feature.referral.data.h;
                    w0 w0Var = l.f6605a;
                    if (z || Intrinsics.e(jVar, in.swiggy.android.composer.feature.referral.data.d.f38179a)) {
                        i0Var.j0(-1773173854);
                        List list = (List) function0.invoke();
                        k0 k0Var = n2.f3607c;
                        boolean zI = i0Var.i(list) | i0Var.g(function2) | i0Var.g(str) | i0Var.g(h1Var);
                        Object objU = i0Var.U();
                        if (zI || objU == w0Var) {
                            objU = new n0(list, h1Var, function2, str);
                            i0Var.t0(objU);
                        }
                        s.a(k0Var, d0Var, null, null, null, null, false, null, (Function1) objU, i0Var, 6, 508);
                        i0Var.s(false);
                    } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.f) {
                        i0Var.j0(-1771952485);
                        in.swiggy.android.composer.feature.referral.data.l lVar = ((in.swiggy.android.composer.feature.referral.data.f) jVar).f38211a;
                        boolean zG = i0Var.g(h1Var) | i0Var.g(function1);
                        Object objU2 = i0Var.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.composer.feature.referral.ui.i0(h1Var, function1, 0);
                            i0Var.t0(objU2);
                        }
                        in.swiggy.android.composer.feature.referral.ui.c.r(lVar, (Function0) objU2, i0Var, 0);
                        i0Var.s(false);
                    } else if (jVar instanceof e) {
                        i0Var.j0(-1771637525);
                        in.swiggy.android.composer.feature.referral.ui.c.g(((e) jVar).f38192a, i0Var, 0);
                        i0Var.s(false);
                    } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.i) {
                        i0Var.j0(-1771490709);
                        in.swiggy.android.composer.feature.referral.ui.c.g(((in.swiggy.android.composer.feature.referral.data.i) jVar).f38236a, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1771384131);
                        i0Var.s(false);
                    }
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b((a) obj8, (q) obj5, (Function1) obj7, (Function1) obj4, (h1) obj3, (r) obj6, this.b, (m) obj, j.t(24577));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.inputfield.core.d.a((a) obj8, this.b, (Function1) obj7, (Function1) obj5, (r) obj4, (androidx.compose.ui.text.input.y) obj3, (Function1) obj6, (m) obj, j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.z.f((j0) obj8, (m0) obj7, this.b, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ v(c cVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i2) {
        this.f91123d = cVar;
        this.b = z;
        this.f91122c = function0;
        this.f91124e = function1;
        this.f91125f = function2;
        this.f91126g = function3;
        this.f91127h = function4;
    }

    public /* synthetic */ v(k9 k9Var, Function0 function0, Function0 function1, Function0 function2, Function1 function3, boolean z, q qVar, int i2) {
        this.f91123d = k9Var;
        this.f91122c = function0;
        this.f91124e = function1;
        this.f91126g = function2;
        this.f91127h = function3;
        this.b = z;
        this.f91125f = qVar;
    }

    public /* synthetic */ v(ButtonType buttonType, String str, q qVar, NormalButtonSize normalButtonSize, boolean z, Haptic haptic, Function0 function0, int i2) {
        this.f91123d = buttonType;
        this.f91124e = str;
        this.f91125f = qVar;
        this.f91126g = normalButtonSize;
        this.b = z;
        this.f91127h = haptic;
        this.f91122c = function0;
    }

    public /* synthetic */ v(a aVar, q qVar, Function1 function1, Function1 function2, h1 h1Var, r rVar, boolean z, int i2) {
        this.f91123d = aVar;
        this.f91125f = qVar;
        this.f91124e = function1;
        this.f91126g = function2;
        this.f91127h = h1Var;
        this.f91122c = rVar;
        this.b = z;
    }

    public /* synthetic */ v(a aVar, boolean z, Function1 function1, Function1 function2, r rVar, androidx.compose.ui.text.input.y yVar, Function1 function3, int i2) {
        this.f91123d = aVar;
        this.b = z;
        this.f91124e = function1;
        this.f91125f = function2;
        this.f91126g = rVar;
        this.f91127h = yVar;
        this.f91122c = function3;
    }

    public /* synthetic */ v(q qVar, in.swiggy.address.searchLocation.sources.data.c cVar, b bVar, boolean z, Function0 function0, Function0 function1, Function0 function2, int i2) {
        this.f91125f = qVar;
        this.f91123d = cVar;
        this.f91124e = bVar;
        this.b = z;
        this.f91122c = function0;
        this.f91126g = function1;
        this.f91127h = function2;
    }

    public /* synthetic */ v(Function0 function0, Function0 function1, Function0 function2, Function0 function3, boolean z, y yVar, Function0 function4, int i2) {
        this.f91122c = function0;
        this.f91123d = function1;
        this.f91124e = function2;
        this.f91125f = function3;
        this.b = z;
        this.f91126g = yVar;
        this.f91127h = function4;
    }

    public /* synthetic */ v(boolean z, h1 h1Var, Function0 function0, d0 d0Var, Function2 function2, String str, Function1 function1) {
        this.b = z;
        this.f91123d = h1Var;
        this.f91122c = function0;
        this.f91125f = d0Var;
        this.f91126g = function2;
        this.f91124e = str;
        this.f91127h = function1;
    }
}
