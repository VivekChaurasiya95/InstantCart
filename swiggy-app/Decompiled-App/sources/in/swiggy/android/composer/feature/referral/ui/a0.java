package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.z2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f38359a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f38360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f38362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f38363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f38364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f38365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f38366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function2 f38367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function0 f38368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function0 f38369l;

    public a0(List list, float f2, Function0 function0, Function1 function1, Function1 function2, Function2 function3, Function0 function4, h1 h1Var, Function1 function5, Function2 function6, Function0 function7, Function0 function8) {
        this.f38359a = list;
        this.b = f2;
        this.f38360c = function0;
        this.f38361d = function1;
        this.f38362e = function2;
        this.f38363f = function3;
        this.f38364g = function4;
        this.f38365h = h1Var;
        this.f38366i = function5;
        this.f38367j = function6;
        this.f38368k = function7;
        this.f38369l = function8;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((androidx.compose.runtime.i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((androidx.compose.runtime.i0) mVar).e(iIntValue) ? 32 : 16;
        }
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            Object obj5 = this.f38359a.get(iIntValue);
            i0Var.j0(333999270);
            boolean z = obj5 instanceof in.swiggy.android.composer.feature.referral.data.g0;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(333979987);
                in.swiggy.android.composer.feature.referral.data.g0 g0Var = (in.swiggy.android.composer.feature.referral.data.g0) obj5;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                c.m(g0Var, this.b, this.f38360c, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7), i0Var, 0);
                i0Var.s(false);
            } else {
                boolean z2 = obj5 instanceof in.swiggy.android.composer.feature.referral.data.o0;
                Function1 function1 = this.f38361d;
                if (z2) {
                    i0Var.j0(-959044652);
                    e.r((in.swiggy.android.composer.feature.referral.data.o0) obj5, function1, this.f38362e, i0Var, 0);
                    i0Var.s(false);
                } else if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.b0) {
                    i0Var.j0(334684679);
                    e.i((in.swiggy.android.composer.feature.referral.data.b0) obj5, this.f38363f, this.f38362e, this.f38364g, this.f38365h, this.f38366i, i0Var, 0);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.c0) {
                    i0Var.j0(335224141);
                    c.d((in.swiggy.android.composer.feature.referral.data.c0) obj5, this.f38366i, this.f38367j, this.f38368k, this.f38369l, i0Var, 0);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.d0) {
                    i0Var.j0(335700642);
                    e.j((in.swiggy.android.composer.feature.referral.data.d0) obj5, this.f38362e, this.f38363f, this.f38367j, this.f38368k, this.f38369l, this.f38366i, i0Var, 0);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.v) {
                    i0Var.j0(-958984105);
                    c.j((in.swiggy.android.composer.feature.referral.data.v) obj5, function1, i0Var, 0);
                    i0Var.s(false);
                } else {
                    if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.w) {
                        i0Var.j0(-958976915);
                        i0Var.j0(1043118094);
                        z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                        in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
                        i0Var.s(false);
                        d0Var2.getClass();
                        e.f((in.swiggy.android.composer.feature.referral.data.w) obj5, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), i0Var, 0);
                    } else {
                        i0Var.j0(330208992);
                    }
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
