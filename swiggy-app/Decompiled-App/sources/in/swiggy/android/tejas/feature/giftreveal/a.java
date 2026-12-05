package in.swiggy.android.tejas.feature.giftreveal;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.feature.giftreveal.postsignup.c;
import in.swiggy.android.tejas.feature.giftreveal.postsignup.d;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    @NotNull
    private final d giftRevealPostSignUpRespository;

    public a(c cVar) {
        super(0);
        this.giftRevealPostSignUpRespository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        LatLng latLng = (LatLng) obj;
        latLng.getClass();
        return ((c) this.giftRevealPostSignUpRespository).a(latLng.f21233a, latLng.b);
    }
}
