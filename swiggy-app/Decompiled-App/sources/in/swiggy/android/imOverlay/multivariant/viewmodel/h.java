package in.swiggy.android.imOverlay.multivariant.viewmodel;

import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f52614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f52615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f52616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f52617g;

    public h(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        jVar.getClass();
        iVar.getClass();
        this.f52614d = jVar;
        this.f52615e = iVar;
        this.f52616f = new ObservableField();
        this.f52617g = new ObservableField("");
    }

    public final ObservableField R3() {
        return this.f52617g;
    }

    public final void S3(String str) {
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(this.f52614d, BusinessLine.Instamart, null, null, false, false, 1022);
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
        this.f52616f.f(new in.swiggy.android.dls.imageloading.e(str, aVarA, in.swiggy.android.commonsui.utils.dls.i.c(this.f52615e, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, bucketKey$BucketKeyValue, false, 24)));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
