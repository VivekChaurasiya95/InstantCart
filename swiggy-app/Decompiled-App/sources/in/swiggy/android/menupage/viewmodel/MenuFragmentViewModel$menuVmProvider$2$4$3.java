package in.swiggy.android.menupage.viewmodel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFragmentViewModel$menuVmProvider$2$4$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        s sVar = (s) this.receiver;
        sVar.getClass();
        boolean z = false;
        try {
            Restaurant restaurantA = sVar.Z4().a();
            if (restaurantA != null) {
                boolean zD0 = h0.d0(restaurantA, true);
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                boolean zB = in.swiggy.android.instamart_tooltip_kit.u.B(sVar.i5(), sVar.J4());
                boolean zB2 = in.swiggy.android.instamart_tooltip_kit.u.b(CKToolTipType.VALUESAVER);
                if (zD0 && zB && zB2) {
                    z = true;
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("MenuFragmentViewModel", e2);
        }
        return Boolean.valueOf(z);
    }
}
