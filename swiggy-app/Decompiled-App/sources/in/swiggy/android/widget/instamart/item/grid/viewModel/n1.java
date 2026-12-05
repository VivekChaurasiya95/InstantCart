package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74251a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ n1(q1 q1Var, int i2) {
        this.f74251a = i2;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2;
        int i3;
        int i4 = this.f74251a;
        int iT = -1;
        q1 q1Var = this.b;
        switch (i4) {
            case 0:
                boolean z = q1Var.c1 == ThemeType.THEME_TYPE_DARK;
                int iA = q1Var.T0().f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30);
                int iA2 = q1Var.T0().f74130h.a(in.swiggy.android.widget_instamart_item.b.color_EAEAF1);
                if (!z) {
                    return new Pair(Integer.valueOf(iA), Integer.valueOf(iA2));
                }
                in.swiggy.android.mvvm.services.k kVar = q1Var.T0().f74130h;
                int i5 = in.swiggy.android.dls.f.colorBorderSecondaryInverse;
                in.swiggy.android.dls.theme.ThemeType themeType = in.swiggy.android.dls.theme.ThemeType.INSTAMART_DARK;
                iT = themeType != null ? in.swiggy.android.dlsutils.g.b[themeType.ordinal()] : -1;
                if (iT == 1) {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (iT != 2) {
                    i2 = iT != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                int iT2 = kVar.t(i5, i2);
                return new Pair(Integer.valueOf(iT2), Integer.valueOf(iT2));
            case 1:
                in.swiggy.android.mvvm.services.k kVar2 = q1Var.T0().f74130h;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                return new in.swiggy.android.instamart_tooltip_kit.m(kVar2, in.swiggy.android.instamart_tooltip_kit.u.h(q1Var.T0().f74131i), q1Var.y2(), q1Var.T0().f74126d);
            case 2:
                return q1Var.A1;
            case 3:
                return new in.swiggy.android.instamart_tooltip_kit.q1(q1Var.T0().f74131i, q1Var.T0().f74126d, q1Var.T0().D.g());
            case 4:
                return Float.valueOf(in.swiggy.android.utils.k.o(((in.swiggy.android.commons.utils.contextservice.b) q1Var.T0().b).b.d(), q1Var.T0().b));
            case 5:
                return Integer.valueOf((int) (((double) q1Var.v2()) * 1.1743d));
            default:
                if (q1Var.c1 == ThemeType.THEME_TYPE_DARK) {
                    in.swiggy.android.mvvm.services.k kVar3 = q1Var.T0().f74130h;
                    int i6 = in.swiggy.android.dls.f.containerBorderTertiary;
                    in.swiggy.android.dls.theme.ThemeType themeType2 = in.swiggy.android.dls.theme.ThemeType.INSTAMART_DARK;
                    iT = themeType2 != null ? in.swiggy.android.dlsutils.g.b[themeType2.ordinal()] : -1;
                    if (iT == 1) {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                    } else if (iT != 2) {
                        i3 = iT != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                    iT = kVar3.t(i6, i3);
                }
                return Integer.valueOf(iT);
        }
    }
}
