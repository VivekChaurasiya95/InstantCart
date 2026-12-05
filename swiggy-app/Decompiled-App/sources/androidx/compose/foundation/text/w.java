package androidx.compose.foundation.text;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5261a;

    public /* synthetic */ w(int i2) {
        this.f5261a = i2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f5261a) {
            case 0:
                Function2 function2 = (Function2) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).i(function2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    function2.invoke(i0Var, Integer.valueOf(iIntValue & 14));
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                Function2 function3 = (Function2) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).i(function3) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    function3.invoke(i0Var2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                Function2 function4 = (Function2) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).i(function4) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    function4.invoke(i0Var3, Integer.valueOf(iIntValue3 & 14));
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).intValue();
                ((Integer) obj3).intValue();
                ((String) obj).getClass();
                return Boolean.FALSE;
            case 4:
                in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                ((String) obj).getClass();
                ((Exception) obj2).getClass();
                ((String) obj3).getClass();
                return Unit.f87273a;
            case 5:
                View view = (View) obj;
                androidx.core.view.k2 k2Var = (androidx.core.view.k2) obj2;
                view.getClass();
                k2Var.getClass();
                ((in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj3).getClass();
                androidx.core.graphics.c cVarG = k2Var.f9964a.g(2);
                cVarG.getClass();
                int i2 = cVarG.f9753d;
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context = view.getContext();
                    context.getClass();
                    int iP = com.bumptech.glide.d.P(context);
                    if (iP > 0) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = iP;
                        view.setLayoutParams(layoutParams);
                    } else {
                        view.setVisibility(8);
                    }
                } else if (i2 > 0) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    layoutParams2.height = i2;
                    view.setLayoutParams(layoutParams2);
                } else {
                    view.setVisibility(8);
                }
                return Unit.f87273a;
            default:
                View view2 = (View) obj;
                androidx.core.view.k2 k2Var2 = (androidx.core.view.k2) obj2;
                view2.getClass();
                k2Var2.getClass();
                ((in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj3).getClass();
                androidx.core.graphics.c cVarG2 = k2Var2.f9964a.g(2);
                cVarG2.getClass();
                int i3 = cVarG2.f9753d;
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context2 = view2.getContext();
                    context2.getClass();
                    int iP2 = com.bumptech.glide.d.P(context2);
                    if (iP2 > 0) {
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        layoutParams3.height = iP2;
                        view2.setLayoutParams(layoutParams3);
                        view2.setVisibility(0);
                    } else {
                        view2.setVisibility(8);
                    }
                } else if (i3 > 0) {
                    ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                    layoutParams4.height = i3;
                    view2.setLayoutParams(layoutParams4);
                    view2.setVisibility(0);
                } else {
                    view2.setVisibility(8);
                }
                return Unit.f87273a;
        }
    }
}
