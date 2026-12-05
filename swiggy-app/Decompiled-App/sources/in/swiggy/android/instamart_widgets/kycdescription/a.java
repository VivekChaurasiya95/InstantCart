package in.swiggy.android.instamart_widgets.kycdescription;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.dls.im.componentkit.c;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54686a;
    public final /* synthetic */ i b;

    public /* synthetic */ a(i iVar, int i2) {
        this.f54686a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f54686a) {
            case 0:
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                return i.c(this.b, c.im_ck_placeholder_grey, true, bucketKey$BucketKeyValue, false, 24);
            default:
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = BucketKey$BucketKeyValue.MODERATE_HIGH;
                return i.c(this.b, c.im_ck_placeholder_grey, true, bucketKey$BucketKeyValue2, false, 24);
        }
    }
}
