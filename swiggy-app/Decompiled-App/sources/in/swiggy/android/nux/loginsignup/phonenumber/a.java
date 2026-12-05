package in.swiggy.android.nux.loginsignup.phonenumber;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {
    public final /* synthetic */ int C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.feature.otprequest.usecase.c cVar, in.swiggy.android.tejas.feature.otprequest.usecase.d dVar, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.commons.utils.a aVar2, dagger.a aVar3, int i2) {
        super(fVar, aVar, kVar, cVar, dVar, bVar, aVar2, aVar3);
        this.C2 = i2;
    }

    @Override // in.swiggy.android.nux.loginsignup.phonenumber.k
    public ImageView.ScaleType V3() {
        switch (this.C2) {
            case 0:
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return super.V3();
        }
    }
}
