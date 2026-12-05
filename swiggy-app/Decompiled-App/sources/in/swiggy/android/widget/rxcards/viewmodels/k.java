package in.swiggy.android.widget.rxcards.viewmodels;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.theme.ThemeColorMode;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77990a;
    public final /* synthetic */ p b;

    public /* synthetic */ k(p pVar, int i2) {
        this.f77990a = i2;
        this.b = pVar;
    }

    public final in.swiggy.android.dls.imageloading.e a(ThemeColorMode themeColorMode) {
        int i2 = this.f77990a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                themeColorMode.getClass();
                String strG = pVar.f78003h.g();
                strG.getClass();
                return new in.swiggy.android.dls.imageloading.e(strG, in.swiggy.android.commonsui.utils.dls.j.b(pVar.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(pVar.y, 0, true, BucketKey$BucketKeyValue.PASSIVE, false, 25));
            case 1:
                themeColorMode.getClass();
                return new in.swiggy.android.dls.imageloading.e(pVar.u2, in.swiggy.android.commonsui.utils.dls.j.b(pVar.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(pVar.y, 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 25));
            default:
                themeColorMode.getClass();
                return new in.swiggy.android.dls.imageloading.e(pVar.e1, in.swiggy.android.commonsui.utils.dls.j.b(pVar.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(pVar.y, 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 25));
        }
    }
}
