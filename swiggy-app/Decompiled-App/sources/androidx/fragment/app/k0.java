package androidx.fragment.app;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.k2;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k0 implements l1, androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f10744a;

    public /* synthetic */ k0(Function2 function2) {
        this.f10744a = function2;
    }

    @Override // androidx.fragment.app.l1
    public void c(Bundle bundle, String str) {
        this.f10744a.invoke(str, bundle);
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        int iMax;
        view.getClass();
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.o0.m(view, null);
        float f2 = view.getContext().getResources().getDisplayMetrics().density;
        androidx.core.view.h2 h2Var = k2Var.f9964a;
        androidx.core.graphics.c cVarG = h2Var.g(519);
        androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
        int iMax2 = (int) (Math.max(cVarG.b, cVarD.b) / f2);
        if (Build.VERSION.SDK_INT <= 29) {
            Context context = view.getContext();
            context.getClass();
            iMax = com.bumptech.glide.d.P(context);
        } else {
            iMax = Math.max(cVarG.f9753d, cVarD.f9753d);
        }
        this.f10744a.invoke(Integer.valueOf(iMax2), Integer.valueOf((int) (iMax / f2)));
        return k2Var;
    }
}
