package in.swiggy.android.widget.page.section.navigator.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f76063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f76065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f76066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f76067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f76069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeColorMode f76070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76072m;

    public e(String str, ArrayList arrayList, String str2, TextColor textColor, a aVar, b bVar, String str3, float f2, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        textColor.getClass();
        themeColorMode.getClass();
        this.f76062c = str;
        this.f76063d = arrayList;
        this.f76064e = str2;
        this.f76065f = textColor;
        this.f76066g = aVar;
        this.f76067h = bVar;
        this.f76068i = str3;
        this.f76069j = f2;
        this.f76070k = themeColorMode;
        this.f76071l = k2Var;
        this.f76072m = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f76062c, eVar.f76062c) && Intrinsics.e(this.f76063d, eVar.f76063d) && Intrinsics.e(this.f76064e, eVar.f76064e) && this.f76065f == eVar.f76065f && Intrinsics.e(this.f76066g, eVar.f76066g) && Intrinsics.e(this.f76067h, eVar.f76067h) && Intrinsics.e(this.f76068i, eVar.f76068i) && Float.compare(this.f76069j, eVar.f76069j) == 0 && this.f76070k == eVar.f76070k && Intrinsics.e(this.f76071l, eVar.f76071l) && Intrinsics.e(this.f76072m, eVar.f76072m);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f76063d, this.f76062c.hashCode() * 31, 31);
        String str = this.f76064e;
        int iHashCode = (this.f76067h.hashCode() + ((this.f76066g.hashCode() + x0.c(this.f76065f, (iC + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31)) * 31;
        String str2 = this.f76068i;
        return this.f76072m.hashCode() + h.c(this.f76071l, (this.f76070k.hashCode() + a1.c(this.f76069j, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_page_section_navigator";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76072m;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76062c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76071l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageSectionNavigatorUiItem(id=");
        sb.append(this.f76062c);
        sb.append(", tabs=");
        sb.append(this.f76063d);
        sb.append(", initialSelectedTabId=");
        o6.y(sb, this.f76064e, ", containerColor=", this.f76065f, ", cornerRadiusDp=");
        sb.append(this.f76066g);
        sb.append(", containerMarginDp=");
        sb.append(this.f76067h);
        sb.append(", separatorColorHex=");
        sb.append(this.f76068i);
        sb.append(", separatorHeightDp=");
        sb.append(this.f76069j);
        sb.append(", themeColorMode=");
        sb.append(this.f76070k);
        sb.append(", widthDimension=");
        sb.append(this.f76071l);
        sb.append(", heightDimension=");
        sb.append(this.f76072m);
        sb.append(")");
        return sb.toString();
    }
}
