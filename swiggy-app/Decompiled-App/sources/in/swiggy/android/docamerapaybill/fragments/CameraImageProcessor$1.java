package in.swiggy.android.docamerapaybill.fragments;

import android.media.Image;
import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CameraImageProcessor$1 extends FunctionReferenceImpl implements Function2<Image, Integer, InputImage> {
    public static final CameraImageProcessor$1 b = new CameraImageProcessor$1(2, InputImage.class, "fromMediaImage", "fromMediaImage(Landroid/media/Image;I)Lcom/google/mlkit/vision/common/InputImage;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Image image = (Image) obj;
        int iIntValue = ((Number) obj2).intValue();
        image.getClass();
        return InputImage.fromMediaImage(image, iIntValue);
    }
}
