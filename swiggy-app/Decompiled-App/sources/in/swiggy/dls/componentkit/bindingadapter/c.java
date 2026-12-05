package in.swiggy.dls.componentkit.bindingadapter;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.h2;
import androidx.core.view.k2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80241a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f80242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f80243d;

    public /* synthetic */ c(ViewGroup viewGroup, boolean z, boolean z2, boolean z3) {
        this.f80241a = z;
        this.b = z2;
        this.f80242c = viewGroup;
        this.f80243d = z3;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        k2 k2Var = (k2) obj2;
        a aVar = (a) obj3;
        ((View) obj).getClass();
        k2Var.getClass();
        aVar.getClass();
        int i2 = aVar.f80237c;
        int i3 = aVar.b;
        int i4 = aVar.f80236a;
        int i5 = aVar.f80238d;
        h2 h2Var = k2Var.f9964a;
        androidx.core.graphics.c cVarG = h2Var.g(519);
        androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
        boolean z = this.f80241a;
        int iMax = z ? Math.max(cVarG.b, cVarD.b) : 0;
        boolean z2 = this.b;
        int iMax2 = z2 ? Math.max(cVarG.f9753d, cVarD.f9753d) : 0;
        boolean z3 = z2 && !z;
        ViewGroup viewGroup = this.f80242c;
        boolean zE = Intrinsics.e(viewGroup.getTag(), "paddingApplied");
        if (Build.VERSION.SDK_INT <= 29 && z3 && !zE) {
            Context context = viewGroup.getContext();
            context.getClass();
            int iA = i5 + u.A(context);
            if (viewGroup.getPaddingBottom() != iA) {
                viewGroup.setTag("paddingApplied");
                viewGroup.setPadding(i4, i3, i2, iA);
            }
        } else if (viewGroup.getPaddingLeft() != i4 || viewGroup.getPaddingTop() != i3 + iMax || viewGroup.getPaddingBottom() != i5 + iMax2 || viewGroup.getPaddingRight() != i2) {
            boolean z4 = this.f80243d;
            if (!zE || z4) {
                viewGroup.setTag("paddingApplied");
                if (z4) {
                    viewGroup.setPadding(0, iMax, 0, iMax2);
                } else {
                    viewGroup.setPadding(i4, i3 + iMax, i2, i5 + iMax2);
                }
            }
        }
        return Unit.f87273a;
    }
}
