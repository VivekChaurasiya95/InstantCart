package coil.util;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.work.impl.model.p;
import coil.size.Precision;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final coil.request.b f13419a = new coil.request.b();

    public static final boolean a(coil.request.k kVar) {
        ImageView imageView;
        Precision precision = kVar.f13357h;
        coil.target.b bVar = kVar.f13352c;
        coil.size.g gVar = kVar.y;
        int i2 = d.f13418a[precision.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    p.j();
                    return false;
                }
                if ((kVar.E.f13329a != null || !(gVar instanceof coil.size.c)) && (!(bVar instanceof coil.target.a) || !(gVar instanceof coil.size.e) || (imageView = ((coil.target.a) bVar).b) == null || imageView != ((coil.size.e) gVar).b)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final Drawable b(coil.request.k kVar, Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        Drawable drawableQ = com.bumptech.glide.e.q(kVar.f13351a, num.intValue());
        if (drawableQ != null) {
            return drawableQ;
        }
        p.g(Intrinsics.i(num, "Invalid resource ID: "));
        return null;
    }
}
