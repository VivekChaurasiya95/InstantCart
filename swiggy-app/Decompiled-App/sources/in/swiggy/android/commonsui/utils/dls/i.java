package in.swiggy.android.commonsui.utils.dls;

import android.content.Context;
import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f32596a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f32597c;

    public i(SharedPreferences sharedPreferences, Context context, in.swiggy.android.commons.utils.contextservice.c cVar) {
        sharedPreferences.getClass();
        context.getClass();
        cVar.getClass();
        this.f32596a = sharedPreferences;
        this.b = context;
        this.f32597c = cVar;
    }

    public static /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a b(i iVar, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, Integer num, int i2) {
        if ((i2 & 1) != 0) {
            bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        return iVar.a(bucketKey$BucketKeyValue, num);
    }

    public static g c(i iVar, int i2, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z2, int i3) {
        if ((i3 & 1) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 2) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i3 & 4) != 0) {
            bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = bucketKey$BucketKeyValue;
        Map mapC = p0.c();
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        iVar.getClass();
        bucketKey$BucketKeyValue2.getClass();
        return new g(iVar, z3, i4, mapC, bucketKey$BucketKeyValue2, z2);
    }

    public static h d(i iVar, int i2, String str, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, int i3) {
        if ((i3 & 1) != 0) {
            i2 = -1;
        }
        iVar.getClass();
        str.getClass();
        bucketKey$BucketKeyValue.getClass();
        return new h(iVar, i2, str, z, bucketKey$BucketKeyValue);
    }

    public static g e(i iVar, int i2, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, BusinessLine businessLine) {
        iVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        businessLine.getClass();
        return new g(iVar, i2, businessLine, z, bucketKey$BucketKeyValue, false);
    }

    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a a(BucketKey$BucketKeyValue bucketKey$BucketKeyValue, Integer num) {
        bucketKey$BucketKeyValue.getClass();
        return new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(this, num, bucketKey$BucketKeyValue, false, 21);
    }
}
