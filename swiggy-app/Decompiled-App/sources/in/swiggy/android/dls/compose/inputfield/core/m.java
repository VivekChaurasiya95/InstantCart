package in.swiggy.android.dls.compose.inputfield.core;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class m implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f44379a = new m();

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        b1Var.getClass();
        list.getClass();
        final t1 t1VarR = ((y0) list.get(0)).R(j2);
        final t1 t1VarR2 = ((y0) list.get(1)).R(j2);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        if (list.size() == 4) {
            ref$ObjectRef.f87429a = ((y0) list.get(2)).R(j2);
            ref$ObjectRef2.f87429a = ((y0) list.get(3)).R(j2);
        }
        int i2 = t1VarR.f7711a;
        int i3 = t1VarR.b;
        t1 t1Var = (t1) ref$ObjectRef2.f87429a;
        return b1Var.c0(i2, i3 + (t1Var != null ? t1Var.b : 0), p0.c(), new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                t1 t1Var2 = (t1) ref$ObjectRef.f87429a;
                t1 t1Var3 = t1VarR;
                if (t1Var2 != null) {
                    s1Var.f(t1Var2, 0, t1Var3.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                s1Var.f(t1Var3, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                t1 t1Var4 = (t1) ref$ObjectRef2.f87429a;
                if (t1Var4 != null) {
                    s1Var.f(t1Var4, 0, t1Var3.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                s1Var.f(t1VarR2, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            }
        });
    }
}
