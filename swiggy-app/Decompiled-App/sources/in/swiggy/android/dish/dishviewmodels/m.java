package in.swiggy.android.dish.dishviewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43621a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f43622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43623d;

    public m(in.swiggy.android.mvvm.services.k kVar, String str, String str2, boolean z) {
        str.getClass();
        this.f43621a = str;
        this.b = str2;
        this.f43622c = z;
        float fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str);
        int i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
        if (3.0f <= fR && fR < 4.0f) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
        } else if (fR >= 4.0f) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
        }
        this.f43623d = kVar.a(i2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
