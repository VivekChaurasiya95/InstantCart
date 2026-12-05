package in.swiggy.android.tejas.commons.gradient;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    public static GradientStyle a(com.swiggy.gandalf.widgets.v2.GradientStyle gradientStyle) {
        gradientStyle.getClass();
        if (gradientStyle.equals(new com.swiggy.gandalf.widgets.v2.GradientStyle(null, 0, null, 0, 0, null, 63, null))) {
            return null;
        }
        return new GradientStyle(gradientStyle.getColours(), gradientStyle.getGradient_angle(), gradientStyle.getType().getF27084a(), gradientStyle.getWidth(), gradientStyle.getHeight());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((com.swiggy.gandalf.widgets.v2.GradientStyle) obj);
    }
}
