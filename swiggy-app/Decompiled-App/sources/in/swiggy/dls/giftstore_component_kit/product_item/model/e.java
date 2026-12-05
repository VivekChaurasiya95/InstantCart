package in.swiggy.dls.giftstore_component_kit.product_item.model;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83378a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable.Orientation f83379c;

    public e(List list, List list2, GradientDrawable.Orientation orientation) {
        list.getClass();
        list2.getClass();
        orientation.getClass();
        this.f83378a = list;
        this.b = list2;
        this.f83379c = orientation;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    public final GradientDrawable a() {
        Object objValueOf;
        int iArgb;
        List list = this.f83378a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            String str = (String) obj;
            if (i2 >= 0) {
                List list2 = this.b;
                if (i2 < list2.size()) {
                    objValueOf = list2.get(i2);
                } else {
                    objValueOf = Float.valueOf(1.0f);
                }
            } else {
                objValueOf = Float.valueOf(1.0f);
            }
            float fFloatValue = ((Number) objValueOf).floatValue();
            str.getClass();
            try {
                int color = Color.parseColor(str);
                iArgb = Color.argb(r.d((int) (fFloatValue * 255.0f), 0, 255), Color.red(color), Color.green(color), Color.blue(color));
            } catch (IllegalArgumentException unused) {
                iArgb = 0;
            }
            arrayList.add(Integer.valueOf(iArgb));
            i2 = i3;
        }
        return new GradientDrawable(this.f83379c, CollectionsKt.D0(arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f83378a, eVar.f83378a) && Intrinsics.e(this.b, eVar.b) && this.f83379c == eVar.f83379c;
    }

    public final int hashCode() {
        return this.f83379c.hashCode() + l.d(this.f83378a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbN = k.n(this.f83378a, this.b, "ProductImgBackgroundGradient(colors=", ", opacities=", ", orientation=");
        sbN.append(this.f83379c);
        sbN.append(")");
        return sbN.toString();
    }
}
