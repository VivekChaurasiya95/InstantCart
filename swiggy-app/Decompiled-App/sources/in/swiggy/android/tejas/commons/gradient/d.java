package in.swiggy.android.tejas.commons.gradient;

import com.swiggy.gandalf.widgets.v2.LinearGradient;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LinearGradient linearGradient = (LinearGradient) obj;
        linearGradient.getClass();
        if (linearGradient.equals(new LinearGradient(null, null, null, null, 15, null))) {
            return null;
        }
        return new b(linearGradient.getGradient_direction(), linearGradient.getColours(), linearGradient.getOpacities());
    }
}
