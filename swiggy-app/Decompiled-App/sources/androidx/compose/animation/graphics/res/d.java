package androidx.compose.animation.graphics.res;

import android.R;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.BounceInterpolator;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.s;
import androidx.compose.animation.core.x;
import androidx.compose.animation.core.z;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f2724a = new x(1);
    public static final x b = new x(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f2725c = new b(new BounceInterpolator());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f2726d = new x(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f2727e;

    static {
        Integer numValueOf = Integer.valueOf(R.anim.linear_interpolator);
        z zVar = a0.f2464d;
        Pair pair = new Pair(numValueOf, zVar);
        Integer numValueOf2 = Integer.valueOf(R.interpolator.fast_out_linear_in);
        s sVar = a0.f2463c;
        Pair pair2 = new Pair(numValueOf2, sVar);
        Integer numValueOf3 = Integer.valueOf(R.interpolator.fast_out_slow_in);
        s sVar2 = a0.f2462a;
        Pair pair3 = new Pair(numValueOf3, sVar2);
        Pair pair4 = new Pair(Integer.valueOf(R.interpolator.linear), zVar);
        Integer numValueOf4 = Integer.valueOf(R.interpolator.linear_out_slow_in);
        s sVar3 = a0.b;
        f2727e = p0.e(pair, pair2, pair3, pair4, new Pair(numValueOf4, sVar3), new Pair(numValueOf2, sVar), new Pair(numValueOf3, sVar2), new Pair(numValueOf4, sVar3));
    }

    public static final androidx.compose.animation.graphics.vector.e a(int i2, Resources.Theme theme, Resources resources) throws XmlPullParserException, IOException {
        XmlResourceParser xml = resources.getXml(i2);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        in.swiggy.android.widget.grid.meals.view.di.a.G(xml);
        String name = xml.getName();
        if (Intrinsics.e(name, "set")) {
            return androidx.compose.animation.graphics.vector.compat.e.e(theme, resources, xml, attributeSetAsAttributeSet);
        }
        if (Intrinsics.e(name, "objectAnimator")) {
            return androidx.compose.animation.graphics.vector.compat.e.f(theme, resources, xml, attributeSetAsAttributeSet);
        }
        throw new XmlPullParserException("Unknown tag: " + xml.getName());
    }
}
