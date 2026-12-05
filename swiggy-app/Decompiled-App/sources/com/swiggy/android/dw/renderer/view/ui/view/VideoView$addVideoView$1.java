package com.swiggy.android.dw.renderer.view.ui.view;

import com.swiggy.android.dw.schema.properties.f7;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class VideoView$addVideoView$1 extends FunctionReferenceImpl implements Function1<j7, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer numValueOf;
        j7 j7Var = (j7) obj;
        j7Var.getClass();
        s sVar = (s) this.receiver;
        com.swiggy.android.dw.renderer.view.h viewContext = sVar.getViewContext();
        int i2 = sVar.getLayoutParams().width;
        int i3 = sVar.getLayoutParams().height;
        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar = viewContext.f25695f;
        if (j7Var instanceof f7) {
            return ((f7) j7Var).b;
        }
        Integer numValueOf2 = null;
        if (!(j7Var instanceof i7)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        i7 i7Var = (i7) j7Var;
        boolean z = i7Var.f26189e;
        String str = i7Var.b;
        Float f2 = i7Var.f26188d;
        Float f3 = i7Var.f26187c;
        if (f3 == null && f2 == null) {
            return bVar.a(str, Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            if (z) {
                fFloatValue *= viewContext.c();
            }
            numValueOf = Integer.valueOf((int) fFloatValue);
        } else {
            numValueOf = null;
        }
        if (f2 != null) {
            float fFloatValue2 = f2.floatValue();
            if (z) {
                fFloatValue2 *= viewContext.c();
            }
            numValueOf2 = Integer.valueOf((int) fFloatValue2);
        }
        return bVar.a(str, numValueOf2, numValueOf);
    }
}
