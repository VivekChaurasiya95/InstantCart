package androidx.compose.ui.graphics.vector.compat;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import androidx.work.impl.model.m;
import com.bumptech.glide.d;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParser f7272a;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f7273c = new m(1);

    public a(XmlResourceParser xmlResourceParser) {
        this.f7272a = xmlResourceParser;
    }

    public final float a(TypedArray typedArray, String str, int i2, float f2) {
        if (d.Y(this.f7272a, str)) {
            f2 = typedArray.getFloat(i2, f2);
        }
        b(typedArray.getChangingConfigurations());
        return f2;
    }

    public final void b(int i2) {
        this.b = i2 | this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f7272a, aVar.f7272a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f7272a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f7272a);
        sb.append(", config=");
        return w.o(sb, this.b, ')');
    }
}
