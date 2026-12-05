package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends l {
    public final void c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
            TypedArray typedArrayM0 = com.bumptech.glide.d.m0(resources, theme, attributeSet, a.f12151d);
            String string = typedArrayM0.getString(0);
            if (string != null) {
                this.b = string;
            }
            String string2 = typedArrayM0.getString(1);
            if (string2 != null) {
                this.f12185a = androidx.transition.o.p(string2);
            }
            this.f12186c = com.bumptech.glide.d.Y(xmlPullParser, "fillType") ? typedArrayM0.getInt(2, 0) : 0;
            typedArrayM0.recycle();
        }
    }
}
