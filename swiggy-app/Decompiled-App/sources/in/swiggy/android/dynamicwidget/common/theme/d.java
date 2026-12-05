package in.swiggy.android.dynamicwidget.common.theme;

import androidx.work.impl.model.p;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f47583a;
    public final in.swiggy.android.analytics.newrelic.b b;

    public d(k kVar, in.swiggy.android.analytics.newrelic.b bVar) {
        kVar.getClass();
        bVar.getClass();
        this.f47583a = kVar;
        this.b = bVar;
    }

    public final r a(int i2, k kVar) {
        DynamicWidgetThemeResolver$colorProvider$1 dynamicWidgetThemeResolver$colorProvider$1 = new DynamicWidgetThemeResolver$colorProvider$1(2, kVar, k.class, "getColorStringFromAttr", "getColorStringFromAttr(II)Ljava/lang/String;", 0);
        return new r(new a(i2, dynamicWidgetThemeResolver$colorProvider$1), i2, new in.swiggy.android.dodigitalmenu.navigator.b(this, 11));
    }

    public final b b(ThemeType themeType) {
        SystemTheme systemTheme;
        themeType.getClass();
        r rVarA = a(u.j0(themeType), this.f47583a);
        switch (c.b[themeType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                systemTheme = SystemTheme.DARK;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                systemTheme = SystemTheme.LIGHT;
                break;
            default:
                p.j();
                return null;
        }
        return new b(rVarA, systemTheme);
    }
}
