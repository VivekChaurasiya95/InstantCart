package in.swiggy.android.track.addressUpdate.handlers;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.track.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66183a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f66183a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66183a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                return bVar.f66184d.f(bVar.f66186f);
            case 1:
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) bVar.f66185e).a())) {
                    in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                    return in.swiggy.android.commons.utils.imageutil.g.l(BusinessLine.Food, "android/static-assets/others/track_screen/tickmark_toing.lottie");
                }
                in.swiggy.android.commons.utils.imageutil.g gVar2 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                return in.swiggy.android.commons.utils.imageutil.g.l(BusinessLine.Food, "android/static-assets/others/track_screen/tickmark.lottie");
            case 2:
                return new ObservableInt(com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) bVar.f66185e).a()) ? i.background_border_primary_rad_12dp_shell_app : i.background_border_orange_rad_12dp);
            default:
                bVar.f66187g.setValue(new l(f.f66204a));
                return Unit.f87273a;
        }
    }
}
