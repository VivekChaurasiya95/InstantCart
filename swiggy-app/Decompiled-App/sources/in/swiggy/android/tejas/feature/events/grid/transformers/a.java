package in.swiggy.android.tejas.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c linearGradientTransformer;

    public a(in.swiggy.android.tejas.commons.gradient.d dVar) {
        this.linearGradientTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BackgroundDetails backgroundDetails = (BackgroundDetails) obj;
        backgroundDetails.getClass();
        if (Intrinsics.e(backgroundDetails, new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null))) {
            return null;
        }
        String image = backgroundDetails.getImage();
        String color = backgroundDetails.getColor();
        String lottie = backgroundDetails.getLottie();
        LinearGradient linear_gradient = backgroundDetails.getLinear_gradient();
        if (linear_gradient == null) {
            linear_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return new BackgroundDetailsV2(image, color, lottie, (in.swiggy.android.tejas.commons.gradient.b) this.linearGradientTransformer.transform(linear_gradient), backgroundDetails.getBackground_color(), backgroundDetails.getText_color(), backgroundDetails.getIcon_color());
    }
}
